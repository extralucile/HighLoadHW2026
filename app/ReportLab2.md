1) Start

```aiignore

(base) marinakrylova@Marinas-MacBook-Pro app % docker compose up -d                      
[+] Running 2/2
 ✔ Container db                  Healthy                                                                                                                                                                            0.5s 
 ✔ Container hello-container-v6  Running                                                                                                                                                                            0.0s 
(base) marinakrylova@Marinas-MacBook-Pro app % docker ps
CONTAINER ID   IMAGE          COMMAND                  CREATED       STATUS                 PORTS                                         NAMES
90bd39a1d53d   hello-app:v6   "java -jar app.jar"      4 hours ago   Up 4 hours (healthy)   0.0.0.0:8080->8080/tcp, [::]:8080->8080/tcp   hello-container-v6
bba7cd2199fa   postgres:17    "docker-entrypoint.s…"   4 hours ago   Up 4 hours (healthy)   5432/tcp                                      db

```