FROM postgres:16-alpine

ENV POSTGRES_DB=calculadora_db
ENV POSTGRES_USER=devops_user
ENV POSTGRES_PASSWORD=devops_pass

COPY init.sql /docker-entrypoint-initdb.d/

EXPOSE 5432
