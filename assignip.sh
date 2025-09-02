#!/bin/sh
IFACE=$1
BASE_IP=$2

# Split base IP
NET_PREFIX=$(echo "$BASE_IP" | cut -d. -f1-3)
LAST_OCTET=$(echo "$BASE_IP" | cut -d. -f4)

# Get bmc_position (offset)
OFFSET=$(fw_printenv -n bmc_position)

# New last octet = base last octet + offset
NEW_LAST_OCTET=$((LAST_OCTET + OFFSET))
echo "assginging ${NET_PREFIX}.${NEW_LAST_OCTET}/24 to dev $IFACE"
# Assign IP
ip addr flush dev "$IFACE" 2>/dev/null
ip addr add "${NET_PREFIX}.${NEW_LAST_OCTET}/24" dev "$IFACE"

# Verify
ip addr show $1
