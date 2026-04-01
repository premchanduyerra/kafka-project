docker-compose down
docker volume prune   # (or delete /tmp/kraft-combined-logs if mounted)
docker-compose up -d