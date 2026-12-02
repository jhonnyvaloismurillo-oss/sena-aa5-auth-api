#!/usr/bin/env bash
set -euo pipefail
base=http://127.0.0.1:8080/api/auth
usuario="prueba_$(date +%s)_$$"
tmp=$(mktemp)
trap 'rm -f "$tmp"' EXIT
probar() {
  local ruta=$1 datos=$2 esperado=$3 mensaje=$4 codigo
  codigo=$(curl -sS -o "$tmp" -w '%{http_code}' -H 'Content-Type: application/json' -d "$datos" "$base/$ruta")
  printf '%s: HTTP %s ' "$ruta" "$codigo"; cat "$tmp"; printf '\n'
  [[ "$codigo" == "$esperado" ]] && grep -Fq "$mensaje" "$tmp" || { echo 'PRUEBA FALLIDA'; exit 1; }
}
correcto=$(printf '{"usuario":"%s","contrasena":"DemoCaso123!"}' "$usuario")
incorrecto=$(printf '{"usuario":"%s","contrasena":"Incorrecta123!"}' "$usuario")
probar registro "$correcto" 201 'Usuario registrado correctamente'
probar registro "$correcto" 409 'Usuario ya registrado'
probar login "$correcto" 200 'Autenticación satisfactoria'
probar login "$incorrecto" 401 'Error en la autenticación'
probar login "{\"usuario\":\"inexistente_$usuario\",\"contrasena\":\"DemoCaso123!\"}" 401 'Error en la autenticación'
probar registro '{"usuario":"","contrasena":""}' 400 'Campos obligatorios'
probar login '{"usuario":"","contrasena":""}' 400 'Campos obligatorios'
echo '7/7 pruebas satisfactorias'
