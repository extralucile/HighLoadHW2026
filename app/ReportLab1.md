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

7) Changed the code https://github.com/extralucile/HighLoadHW2026/commit/538fb60b145e253941e14518eca63c87a8a29998

8) `mvn clean packge` and `time docker build -t hello-app:v2 .` again

```

(base) marinakrylova@Marinas-MacBook-Pro app % time docker build -t hello-app:v2 .
[+] Building 2.6s (9/9) FINISHED                                                                                                                                                                    docker:desktop-linux
 => [internal] load build definition from Dockerfile                                                                                                                                                                0.0s
 => => transferring dockerfile: 157B                                                                                                                                                                                0.0s 
 => [internal] load metadata for docker.io/library/amazoncorretto:27-jdk                                                                                                                                            2.4s 
 => [auth] library/amazoncorretto:pull token for registry-1.docker.io                                                                                                                                               0.0s
 => [internal] load .dockerignore                                                                                                                                                                                   0.0s
 => => transferring context: 2B                                                                                                                                                                                     0.0s 
 => [1/3] FROM docker.io/library/amazoncorretto:27-jdk@sha256:56c711cbbb21c8a8bacce96b406bbafb4c8ecabcfa77199166f19c1f83f0cb89                                                                                      0.0s 
 => => resolve docker.io/library/amazoncorretto:27-jdk@sha256:56c711cbbb21c8a8bacce96b406bbafb4c8ecabcfa77199166f19c1f83f0cb89                                                                                      0.0s 
 => [internal] load build context                                                                                                                                                                                   0.0s 
 => => transferring context: 88B                                                                                                                                                                                    0.0s 
 => CACHED [2/3] WORKDIR /app                                                                                                                                                                                       0.0s 
 => CACHED [3/3] COPY target/*.jar app.jar                                                                                                                                                                          0.0s
 => exporting to image                                                                                                                                                                                              0.1s 
 => => exporting layers                                                                                                                                                                                             0.0s 
 => => exporting manifest sha256:13c16d6b2ea2ba86a85efe880ceb9abbb3b7dbcad2519c4ad5a7f854153d59bf                                                                                                                   0.0s 
 => => exporting config sha256:a019e370f1c97002baac698b6f38442280793e023c1b41734e5942136c04bb2b                                                                                                                     0.0s 
 => => exporting attestation manifest sha256:bf86b13196d8a721960cc62412483407ddda342abd797ae8cdcb44a9245e332f                                                                                                       0.0s 
 => => exporting manifest list sha256:e6a9ffd840f2861f4f5a64467ef7e007d9e99b421885cc51d4073fc54787eccc                                                                                                              0.0s 
 => => naming to docker.io/library/hello-app:v2                                                                                                                                                                     0.0s
 => => unpacking to docker.io/library/hello-app:v2                                                                                                                                                                  0.0s 
docker build -t hello-app:v2 .  0.26s user 0.36s system 17% cpu 3.483 total  

```

9) Check the size

```
(base) marinakrylova@Marinas-MacBook-Pro app % docker images hello-app
REPOSITORY   TAG       IMAGE ID       CREATED          SIZE
hello-app    v2        e6a9ffd840f2   15 minutes ago   846MB
hello-app    v1        d25cb1cfff36   15 minutes ago   846MB
```

10) Check the time of stopping

`docker run -d --name hello-container-v2 -p 8080:8080 hello-app:v2`
`GET http://localhost:8080/api/v1/hello`
`time docker stop hello-container-v2`

```
(base) marinakrylova@Marinas-MacBook-Pro app % time docker stop hello-container-v2
hello-container-v2
docker stop hello-container-v2  0.02s user 0.02s system 14% cpu 0.273 total
```

11) Add .dockerignore file
12) Build again `time docker build -t hello-app:v3 .`

```

(base) marinakrylova@Marinas-MacBook-Pro app % time docker build -t hello-app:v3 .                              
[+] Building 2.6s (9/9) FINISHED                                                                                                                                                                    docker:desktop-linux
 => [internal] load build definition from Dockerfile                                                                                                                                                                0.0s
 => => transferring dockerfile: 157B                                                                                                                                                                                0.0s
 => [internal] load metadata for docker.io/library/amazoncorretto:27-jdk                                                                                                                                            2.4s
 => [auth] library/amazoncorretto:pull token for registry-1.docker.io                                                                                                                                               0.0s
 => [internal] load .dockerignore                                                                                                                                                                                   0.0s
 => => transferring context: 122B                                                                                                                                                                                   0.0s
 => [internal] load build context                                                                                                                                                                                   0.0s
 => => transferring context: 88B                                                                                                                                                                                    0.0s
 => [1/3] FROM docker.io/library/amazoncorretto:27-jdk@sha256:56c711cbbb21c8a8bacce96b406bbafb4c8ecabcfa77199166f19c1f83f0cb89                                                                                      0.0s
 => => resolve docker.io/library/amazoncorretto:27-jdk@sha256:56c711cbbb21c8a8bacce96b406bbafb4c8ecabcfa77199166f19c1f83f0cb89                                                                                      0.0s
 => CACHED [2/3] WORKDIR /app                                                                                                                                                                                       0.0s
 => CACHED [3/3] COPY target/*.jar app.jar                                                                                                                                                                          0.0s
 => exporting to image                                                                                                                                                                                              0.1s
 => => exporting layers                                                                                                                                                                                             0.0s 
 => => exporting manifest sha256:13c16d6b2ea2ba86a85efe880ceb9abbb3b7dbcad2519c4ad5a7f854153d59bf                                                                                                                   0.0s 
 => => exporting config sha256:a019e370f1c97002baac698b6f38442280793e023c1b41734e5942136c04bb2b                                                                                                                     0.0s 
 => => exporting attestation manifest sha256:a78f23df2cba0503b15192f8c337475cf5e5596a69951e89defd06d90f2ee1f3                                                                                                       0.0s 
 => => exporting manifest list sha256:4d8abd3561c7bb88b2eb3acbc053349ad676c18d8c52f95037f092aad157798d                                                                                                              0.0s 
 => => naming to docker.io/library/hello-app:v3                                                                                                                                                                     0.0s 
 => => unpacking to docker.io/library/hello-app:v3                                                                                                                                                                  0.0s 
docker build -t hello-app:v3 .  0.26s user 0.33s system 7% cpu 7.311 total  

```

13) Check size again

```

(base) marinakrylova@Marinas-MacBook-Pro app % docker images hello-app
REPOSITORY   TAG       IMAGE ID       CREATED       SIZE
hello-app    v1        d25cb1cfff36   2 hours ago   846MB
hello-app    v2        e6a9ffd840f2   2 hours ago   846MB
hello-app    v3        4d8abd3561c7   2 hours ago   846MB

```

The sizes are the same because in my Dockerfile I only copy the app jar. 
It would be different if I used `COPY . .`.

14) 