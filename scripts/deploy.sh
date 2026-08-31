#!/usr/bin/env bash
set -euo pipefail

echo "=========================================="
echo "  Iniciando script de despliegue en IasLab"
echo "  Directorio actual: $(pwd)"
echo "=========================================="

echo "1. Levantando contenedores Full-Stack con Docker..."
docker compose down --remove-orphans || true
docker compose build --no-cache
docker compose up -d --force-recreate

echo "2. Copiando la configuración de Nginx externo..."

DEST_DIR="$HOME/ingesoftV/johan"
mkdir -p "$DEST_DIR"
cp nginx.conf "$DEST_DIR/nginx.conf"
chmod -R 755 "$DEST_DIR"
echo "Configuración copiada exitosamente a $DEST_DIR"


echo "3. Ejecutando Healthchecks finales..."
# Damos 5 segundos para que Spring Boot y PostgreSQL terminen de arrancar
sleep 5

echo "--- A. Healthcheck Frontend ---"
curl -sI http://127.0.0.1:3000/ | head -n 5

echo "--- B. Healthcheck Backend (Spring Boot vía Nginx) ---"

HTTP_STATUS=$(curl -s -o /dev/null -w "%{http_code}" http://127.0.0.1:3000/iaslab/ingesoftV/johan/api/sumar || echo "000")

echo "Respuesta HTTP del Backend: ${HTTP_STATUS}"

if [ "$HTTP_STATUS" -eq 404 ] || [ "$HTTP_STATUS" -eq 502 ] || [ "$HTTP_STATUS" -eq 000 ]; then
  echo "ERROR: El Backend no está respondiendo correctamente (Status: ${HTTP_STATUS}). Revisar Nginx/Spring Boot."
  exit 1
else
  echo "Conexión con el Backend validada correctamente (Status: ${HTTP_STATUS})."
fi

echo "¡Despliegue completado con éxito!"