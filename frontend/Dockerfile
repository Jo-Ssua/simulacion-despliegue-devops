# Etapa 1: Servir contenido estático con Nginx
FROM nginx:alpine

# Copiar archivos del Frontend (HTML, JS, CSS) al directorio por defecto de Nginx
COPY ./src /usr/share/nginx/html

# Exponer el puerto predeterminado de Nginx
EXPOSE 80

CMD ["nginx", "-g", "daemon off;"]
