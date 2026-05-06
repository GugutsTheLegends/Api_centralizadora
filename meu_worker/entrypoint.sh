#!/bin/sh
# Espera 30 segundos para a API subir totalmente antes do primeiro ciclo
sleep 30

while true; do
  echo "Iniciando ciclo de processamento..."
  # Executa o Java apontando para a biblioteca JSON e para o pacote meu_worker
  java -cp /app:/app/lib/json.jar meu_worker.Main
  
  echo "Ciclo finalizado. Aguardando 30 segundos..."
  sleep 30
done


