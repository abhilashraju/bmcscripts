ssh-keygen -t ed25519 -f ~/.ssh/id_rsa_rsync -N ""
ssh-copy-id -i ~/.ssh/id_rsa_rsync.pub service@"$1"
printf "Host peer\n\
    HostName %s\n\
    Port 22\n\
    IdentityFile /home/root/.ssh/id_rsa_rsync\n\
    User service\n" "$1" >> ~/.ssh/config
