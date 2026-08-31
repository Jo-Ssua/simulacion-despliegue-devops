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


echo "3. Ejecutando Healthcheck final..."
sleep 3
curl -sI http://127.0.0.1:3000/ | head -n 5

echo "¡Despliegue completado con éxito!"