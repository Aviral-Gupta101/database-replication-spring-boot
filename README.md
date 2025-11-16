# Database Replication Setup

Run the docker-compose.yaml file to start master and slave mysql instance. 

```bash 
docker compose up
```

## Mysql-Master 

Connect to mysql-master cli (shell/bash)
Inside the below folder create config file 

```
/etc/mysql/conf.d/<your_config_file_name>
```

and put the below data

```bash
[mysqld]
server-id=1
log_bin=binlog
binlog_format=ROW
gtid_mode=ON
enforce_gtid_consistency=ON
log_slave_updates=ON
```

Now connect to mysql using mysql client and run the below queries

```sql
CREATE USER 'repl'@'%' IDENTIFIED WITH mysql_native_password BY 'password';
GRANT REPLICATION SLAVE ON *.* TO 'repl'@'%';
FLUSH PRIVILEGES;
```

Restart the mysql-master container

## Mysql-Slave

Connect to mysql-slave cli (shell/bash)
Inside the below folder create config file 

```
/etc/mysql/conf.d/<your_config_file_name>
```

and put the below data

```bash
[mysqld]
server-id=2
gtid_mode=ON
enforce_gtid_consistency=ON
log_slave_updates=ON
relay_log=relay-bin
```

Restart the mysql-slave container

Now connect to mysql using mysql client and run the below queries

```sql
STOP REPLICA;

CHANGE MASTER TO
  MASTER_HOST='mysql-master',
  MASTER_USER='repl',
  MASTER_PASSWORD='password',
  MASTER_AUTO_POSITION=1;

START REPLICA;
```
