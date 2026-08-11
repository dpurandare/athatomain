./b.sh | sort | awk 'BEGIN {}{ if ($1 == "*") print ; }'
