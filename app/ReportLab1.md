For this lab:
1) I build a Spring Boot application with an API controller
2) I launched `mvn clean package` to build a jar file
3) I ran `time docker build -t hello-app:v1 .` to measure time.

Result: 

```
   (base) marinakrylova@Marinas-MacBook-Pro app % time docker build -t hello-app:v1 .
   [+] Building 52.7s (9/9) FINISHED                                                                                                                                                                   docker:desktop-linux
   => [internal] load build definition from Dockerfile                                                                                                                                                                0.0s
   => => transferring dockerfile: 157B                                                                                                                                                                                0.0s
   => [internal] load metadata for docker.io/library/amazoncorretto:27-jdk                                                                                                                                            4.1s
   => [auth] library/amazoncorretto:pull token for registry-1.docker.io                                                                                                                                               0.0s
   => [internal] load .dockerignore                                                                                                                                                                                   0.0s
   => => transferring context: 2B                                                                                                                                                                                     0.0s
   => [1/3] FROM docker.io/library/amazoncorretto:27-jdk@sha256:56c711cbbb21c8a8bacce96b406bbafb4c8ecabcfa77199166f19c1f83f0cb89                                                                                     46.5s
   => => resolve docker.io/library/amazoncorretto:27-jdk@sha256:56c711cbbb21c8a8bacce96b406bbafb4c8ecabcfa77199166f19c1f83f0cb89                                                                                      0.0s
   => => sha256:34c1071f386334f7918dd14e72a9f66087f87d0b1a61d261c41486a4bb8f7106 192.02MB / 192.02MB                                                                                                                 43.8s
   => => sha256:a7caf38424348cf245e3eb239b4cd9aa80cb046ecc56de494cc9790864795cfe 54.62MB / 54.62MB                                                                                                                   21.6s
   => => extracting sha256:a7caf38424348cf245e3eb239b4cd9aa80cb046ecc56de494cc9790864795cfe                                                                                                                           2.9s
   => => extracting sha256:34c1071f386334f7918dd14e72a9f66087f87d0b1a61d261c41486a4bb8f7106                                                                                                                           2.6s
   => [internal] load build context                                                                                                                                                                                   0.5s
   => => transferring context: 22.01MB                                                                                                                                                                                0.5s
   => [2/3] WORKDIR /app                                                                                                                                                                                              0.6s
   => [3/3] COPY target/*.jar app.jar                                                                                                                                                                                 0.1s
   => exporting to image                                                                                                                                                                                              1.2s
   => => exporting layers                                                                                                                                                                                             1.0s
   => => exporting manifest sha256:13c16d6b2ea2ba86a85efe880ceb9abbb3b7dbcad2519c4ad5a7f854153d59bf                                                                                                                   0.0s
   => => exporting config sha256:a019e370f1c97002baac698b6f38442280793e023c1b41734e5942136c04bb2b                                                                                                                     0.0s
   => => exporting attestation manifest sha256:56dc4eb4a80d8fa83b32b650d3b16278c3a9930cbec59f693a552bf81ecb493f                                                                                                       0.0s
   => => exporting manifest list sha256:d25cb1cfff363fb0fa4c7e0f94e5316aa49bf26d34fc92e2232565cee19801b0                                                                                                              0.0s
   => => naming to docker.io/library/hello-app:v1                                                                                                                                                                     0.0s
   => => unpacking to docker.io/library/hello-app:v1                                                                                                                                                                  0.2s
   docker build -t hello-app:v1 .  0.65s user 0.72s system 2% cpu 53.551 total   
```
4) Checked the size of the image `docker images hello-app:v1`

Result:

```
(base) marinakrylova@Marinas-MacBook-Pro app % docker images hello-app:v1
REPOSITORY   TAG       IMAGE ID       CREATED         SIZE
hello-app    v1        d25cb1cfff36   2 minutes ago   846MB
```
5) Checked that it works
- `docker run -d --name hello-container -p 8080:8080 hello-app:v1`

Result:
```
(base) marinakrylova@Marinas-MacBook-Pro app % docker run -d --name hello-container -p 8080:8080 hello-app:v1
16c4699726aa113c44630c27a9e9d22c79c0fd03b913a436b694d3839ab99758
```


- `GET http://localhost:8080/api/v1/hello`

![img.png](img.png)


6) Checked the user `docker exec hello-container whoami`

Result:

```
(base) marinakrylova@Marinas-MacBook-Pro app % docker exec hello-container whoami
root
```