#!/usr/bin/env bash

set -euo pipefail

docker exec plataforma-rabbitmq sh -c '
  rabbitmqadmin \
    --username "$RABBITMQ_DEFAULT_USER" \
    --password "$RABBITMQ_DEFAULT_PASS" \
    --vhost "$RABBITMQ_DEFAULT_VHOST" \
    queues declare \
    --name ventas.queue \
    --type classic \
    --durable true \
    --auto-delete false
'
