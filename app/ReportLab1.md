For this lab:
1) I built a Spring Boot application with an API controller
2) I launched `mvn clean package` to build a jar file
3) I ran `time docker build -t hello-app:v1 .` to measure time.

Result: 

```aiignore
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

```aiignore
(base) marinakrylova@Marinas-MacBook-Pro app % docker images hello-app:v1
REPOSITORY   TAG       IMAGE ID       CREATED         SIZE
hello-app    v1        d25cb1cfff36   2 minutes ago   846MB
```
5) Checked that it works
- `docker run -d --name hello-container -p 8080:8080 hello-app:v1`

Result:
```aiignore
(base) marinakrylova@Marinas-MacBook-Pro app % docker run -d --name hello-container -p 8080:8080 hello-app:v1
16c4699726aa113c44630c27a9e9d22c79c0fd03b913a436b694d3839ab99758
```


- `GET http://localhost:8080/api/v1/hello`

![img.png](img.png)


6) Checked the user `docker exec hello-container whoami`

Result:

```aiignore
(base) marinakrylova@Marinas-MacBook-Pro app % docker exec hello-container whoami
root
```

7) Changed the code https://github.com/extralucile/HighLoadHW2026/commit/538fb60b145e253941e14518eca63c87a8a29998

8) `mvn clean packge` and `time docker build -t hello-app:v2 .` again

```aiignore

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

```aiignore
(base) marinakrylova@Marinas-MacBook-Pro app % docker images hello-app
REPOSITORY   TAG       IMAGE ID       CREATED          SIZE
hello-app    v2        e6a9ffd840f2   15 minutes ago   846MB
hello-app    v1        d25cb1cfff36   15 minutes ago   846MB
```

10) Check the time of stopping

`docker run -d --name hello-container-v2 -p 8080:8080 hello-app:v2`
`GET http://localhost:8080/api/v1/hello`
`time docker stop hello-container-v2`

```aiignore
(base) marinakrylova@Marinas-MacBook-Pro app % time docker stop hello-container-v2
hello-container-v2
docker stop hello-container-v2  0.02s user 0.02s system 14% cpu 0.273 total
```

11) Add .dockerignore file
12) Build again `time docker build -t hello-app:v3 .`

```aiignore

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

```aiignore

(base) marinakrylova@Marinas-MacBook-Pro app % docker images hello-app
REPOSITORY   TAG       IMAGE ID       CREATED       SIZE
hello-app    v1        d25cb1cfff36   2 hours ago   846MB
hello-app    v2        e6a9ffd840f2   2 hours ago   846MB
hello-app    v3        4d8abd3561c7   2 hours ago   846MB

```

The sizes are the same because in my Dockerfile I only copy the app jar. 
It would be different if I used `COPY . .`.

14) Copied Dockerfile into Dockerfile.simple. Added layers, USER and STOPSIGNAL into Dockerfile.
Rebuilt `time docker build --progress=plain -t hello-app:v4 .`

Result:

```aiignore

(base) marinakrylova@Marinas-MacBook-Pro app % time docker build --progress=plain -t hello-app:v4 .
#0 building with "desktop-linux" instance using docker driver

#1 [internal] load build definition from Dockerfile
#1 transferring dockerfile: 724B done
#1 DONE 0.0s

#2 [internal] load metadata for docker.io/library/amazoncorretto:27-al2023-headless
#2 ...

#3 [auth] library/maven:pull token for registry-1.docker.io
#3 DONE 0.0s

#4 [auth] library/amazoncorretto:pull token for registry-1.docker.io
#4 DONE 0.0s

#5 [internal] load metadata for docker.io/library/maven:3-amazoncorretto-27
#5 DONE 4.3s

#2 [internal] load metadata for docker.io/library/amazoncorretto:27-al2023-headless
#2 DONE 4.6s

#6 [internal] load .dockerignore
#6 transferring context: 137B done
#6 DONE 0.0s

#7 [internal] load build context
#7 transferring context: 3.64kB done
#7 DONE 0.0s

#8 [builder 1/6] FROM docker.io/library/maven:3-amazoncorretto-27@sha256:0846eaf3051d49b641a91bd6c957982b2676f6e4de6efd10dfdb747be6259964
#8 resolve docker.io/library/maven:3-amazoncorretto-27@sha256:0846eaf3051d49b641a91bd6c957982b2676f6e4de6efd10dfdb747be6259964 0.0s done
#8 DONE 0.1s

#9 [runtime 1/4] FROM docker.io/library/amazoncorretto:27-al2023-headless@sha256:73459f9010a6158cc2c0b210bd9d046bd70fefd663156f55791566b4268a6d94
#9 resolve docker.io/library/amazoncorretto:27-al2023-headless@sha256:73459f9010a6158cc2c0b210bd9d046bd70fefd663156f55791566b4268a6d94 0.0s done
#9 sha256:8f5ca1006523529f974200c4526cefb46844410a4a64f8eb02f2fe8afe547ba0 0B / 105.24MB 0.2s
#9 sha256:8f5ca1006523529f974200c4526cefb46844410a4a64f8eb02f2fe8afe547ba0 1.05MB / 105.24MB 5.3s
#9 ...
...
the log is too long, I'm cutting it
...

#16 4.404 [INFO] --- compiler:3.14.1:testCompile (default-testCompile) @ rest-service ---
#16 4.412 [INFO] No sources to compile
#16 4.412 [INFO] 
#16 4.412 [INFO] --- surefire:3.5.6:test (default-test) @ rest-service ---
#16 4.551 [INFO] No tests to run.
#16 4.557 [INFO] 
#16 4.557 [INFO] --- jar:3.4.2:jar (default-jar) @ rest-service ---
#16 4.834 [INFO] Building jar: /build/target/rest-service-0.0.1-SNAPSHOT.jar
#16 4.882 [INFO] 
#16 4.882 [INFO] --- spring-boot:4.0.10:repackage (repackage) @ rest-service ---
#16 5.293 [INFO] Replacing main artifact /build/target/rest-service-0.0.1-SNAPSHOT.jar with repackaged archive, adding nested dependencies in BOOT-INF/.
#16 5.293 [INFO] The original artifact has been renamed to /build/target/rest-service-0.0.1-SNAPSHOT.jar.original
#16 5.293 [INFO] ------------------------------------------------------------------------
#16 5.293 [INFO] BUILD SUCCESS
#16 5.293 [INFO] ------------------------------------------------------------------------
#16 5.294 [INFO] Total time:  3.186 s
#16 5.294 [INFO] Finished at: 2026-12-15T13:57:10Z
#16 5.294 [INFO] ------------------------------------------------------------------------
#16 DONE 5.4s

#17 [runtime 4/4] COPY --from=builder --chown=user:user /build/target/*.jar app.jar
#17 DONE 0.1s

#18 exporting to image
#18 exporting layers
#18 exporting layers 0.8s done
#18 exporting manifest sha256:8bfaf5929c0fe9c7242f5ee0e6d68ad702b552a4619f6e991078c28de02bef22 done
#18 exporting config sha256:6b6f0874244ec6c1f560bb202293e29ccaa1ab603804422b4db9d9537ffcc041 done
#18 exporting attestation manifest sha256:3e137ce6c41b7f2b2375e4b2d7f817cfc8c830bd7b08119d8abf9eaf6239cac3 0.0s done
#18 exporting manifest list sha256:1fb7acf347a8af62da1036c619830aaa85b3184d243f706dabc417e44dca194c done
#18 naming to docker.io/library/hello-app:v4 done
#18 unpacking to docker.io/library/hello-app:v4
#18 unpacking to docker.io/library/hello-app:v4 0.3s done
#18 DONE 1.2s
docker build --progress=plain -t hello-app:v4 .  3.04s user 2.87s system 0% cpu 17:49.47 total

```

This took this long because now the build is inside Docker, it downloads all the dependencies and compiles the code.


Check size: `docker images hello-app`

```aiignore

(base) marinakrylova@Marinas-MacBook-Pro app % docker images hello-app
REPOSITORY   TAG       IMAGE ID       CREATED         SIZE
hello-app    v4        1fb7acf347a8   3 minutes ago   682MB
hello-app    v2        e6a9ffd840f2   3 hours ago     846MB
hello-app    v3        4d8abd3561c7   3 hours ago     846MB
hello-app    v1        d25cb1cfff36   3 hours ago     846MB

```

Check layers `docker history hello-app:v4`

```aiignore

(base) marinakrylova@Marinas-MacBook-Pro app % docker history hello-app:v4
IMAGE          CREATED          CREATED BY                                      SIZE      COMMENT
1fb7acf347a8   4 minutes ago    ENTRYPOINT ["java" "-jar" "app.jar"]            0B        buildkit.dockerfile.v0
<missing>      4 minutes ago    STOPSIGNAL SIGTERM                              0B        buildkit.dockerfile.v0
<missing>      4 minutes ago    HEALTHCHECK &{\["CMD-SHELL" "curl -fsS http:/…   0B        buildkit.dockerfile.v0
<missing>      4 minutes ago    EXPOSE [8080/tcp]                               0B        buildkit.dockerfile.v0
<missing>      4 minutes ago    USER user                                       0B        buildkit.dockerfile.v0
<missing>      4 minutes ago    COPY --chown=user:user /build/target/*.jar a…   24.1MB    buildkit.dockerfile.v0
<missing>      13 minutes ago   WORKDIR /app                                    8.19kB    buildkit.dockerfile.v0
<missing>      13 minutes ago   RUN /bin/sh -c dnf install -y shadow-utils c…   11.1MB    buildkit.dockerfile.v0
<missing>      3 days ago       ENV JAVA_HOME=/usr/lib/jvm/java-27-amazon-co…   0B        buildkit.dockerfile.v0
<missing>      3 days ago       ENV LANG=C.UTF-8                                0B        buildkit.dockerfile.v0
<missing>      3 days ago       RUN |3 version=27.0.1.1.4-1 resource_version…   294MB     buildkit.dockerfile.v0
<missing>      3 days ago       ARG package_version=1                           0B        buildkit.dockerfile.v0
<missing>      3 days ago       ARG resource_version=27.0.1.1.4                 0B        buildkit.dockerfile.v0
<missing>      3 days ago       ARG version=27.0.1.1.4-1                        0B        buildkit.dockerfile.v0
<missing>      3 days ago       CMD ["/bin/bash"]                               0B        buildkit.dockerfile.v0
<missing>      3 days ago       COPY /rootfs/ / # buildkit                      167MB     buildkit.dockerfile.v0
```

14) Check user

`docker run -d \
  --name hello-container-v4 \
  --stop-timeout 30 \
  -p 8080:8080 \
  hello-app:v4`


`docker exec hello-container-v4 whoami`


```aiignore
(base) marinakrylova@Marinas-MacBook-Pro app % docker exec hello-container-v4 whoami
user
```

Check health:

```aiignore
GET http://localhost:8080/actuator/health
{
  "status" : "UP",
  "groups" : ["liveness", "readiness"]
}
```

15) Change code https://github.com/extralucile/HighLoadHW2026/commit/eadf379d467956c89a14d4c905893e5826091ae0

Build and check

```aiignore

(base) marinakrylova@Marinas-MacBook-Pro app % time docker build --progress=plain -t hello-app:v5 .
#0 building with "desktop-linux" instance using docker driver

#1 [internal] load build definition from Dockerfile
#1 transferring dockerfile: 724B done
#1 DONE 0.0s

#2 [internal] load metadata for docker.io/library/maven:3-amazoncorretto-27
#2 ...

#3 [auth] library/amazoncorretto:pull token for registry-1.docker.io
#3 DONE 0.0s

#4 [auth] library/maven:pull token for registry-1.docker.io
#4 DONE 0.0s

#5 [internal] load metadata for docker.io/library/amazoncorretto:27-al2023-headless
#5 ...

#2 [internal] load metadata for docker.io/library/maven:3-amazoncorretto-27
#2 DONE 4.6s

#5 [internal] load metadata for docker.io/library/amazoncorretto:27-al2023-headless
#5 DONE 4.6s

#6 [internal] load .dockerignore
#6 transferring context: 137B done
#6 DONE 0.0s

#7 [builder 1/6] FROM docker.io/library/maven:3-amazoncorretto-27@sha256:0846eaf3051d49b641a91bd6c957982b2676f6e4de6efd10dfdb747be6259964
#7 resolve docker.io/library/maven:3-amazoncorretto-27@sha256:0846eaf3051d49b641a91bd6c957982b2676f6e4de6efd10dfdb747be6259964 0.0s done
#7 DONE 0.0s

#8 [runtime 1/4] FROM docker.io/library/amazoncorretto:27-al2023-headless@sha256:73459f9010a6158cc2c0b210bd9d046bd70fefd663156f55791566b4268a6d94
#8 resolve docker.io/library/amazoncorretto:27-al2023-headless@sha256:73459f9010a6158cc2c0b210bd9d046bd70fefd663156f55791566b4268a6d94 0.0s done
#8 DONE 0.0s

#9 [internal] load build context
#9 transferring context: 959B done
#9 DONE 0.0s

#10 [builder 2/6] WORKDIR /build
#10 CACHED

#11 [builder 3/6] COPY pom.xml .
#11 CACHED

#12 [builder 4/6] RUN mvn -B dependency:go-offline
#12 CACHED

#13 [builder 5/6] COPY src ./src
#13 DONE 0.0s

#14 [builder 6/6] RUN mvn -B clean package
#14 1.548 [INFO] Scanning for projects...
#14 1.718 [INFO] Loaded 24897 auto-discovered prefixes for remote repository central (prefixes-central.txt)
#14 2.019 [INFO] 
#14 2.019 [INFO] ---------------------< com.highload:rest-service >----------------------
#14 2.019 [INFO] Building rest-service 0.0.1-SNAPSHOT
#14 2.019 [INFO]   from pom.xml
#14 2.019 [INFO] --------------------------------[ jar ]---------------------------------
#14 2.356 [INFO] 
#14 2.356 [INFO] --- clean:3.5.0:clean (default-clean) @ rest-service ---
#14 2.431 [INFO] 
#14 2.431 [INFO] --- resources:3.3.1:resources (default-resources) @ rest-service ---
#14 2.515 [INFO] skip non existing resourceDirectory /build/src/main/resources
#14 2.515 [INFO] skip non existing resourceDirectory /build/src/main/resources
#14 2.516 [INFO] 
#14 2.516 [INFO] --- compiler:3.14.1:compile (default-compile) @ rest-service ---
#14 2.658 [INFO] Recompiling the module because of changed source code.
#14 2.668 [INFO] Compiling 3 source files with javac [debug parameters release 27] to target/classes
#14 3.309 WARNING: A terminally deprecated method in sun.misc.Unsafe has been called
#14 3.309 WARNING: sun.misc.Unsafe::objectFieldOffset has been called by lombok.permit.Permit
#14 3.309 WARNING: Please consider reporting this to the maintainers of class lombok.permit.Permit
#14 3.309 WARNING: sun.misc.Unsafe::objectFieldOffset will be removed in a future release
#14 3.734 [INFO] 
#14 3.735 [INFO] --- resources:3.3.1:testResources (default-testResources) @ rest-service ---
#14 3.749 [INFO] skip non existing resourceDirectory /build/src/test/resources
#14 3.749 [INFO] 
#14 3.749 [INFO] --- compiler:3.14.1:testCompile (default-testCompile) @ rest-service ---
#14 3.762 [INFO] No sources to compile
#14 3.762 [INFO] 
#14 3.762 [INFO] --- surefire:3.5.6:test (default-test) @ rest-service ---
#14 3.961 [INFO] No tests to run.
#14 3.974 [INFO] 
#14 3.974 [INFO] --- jar:3.4.2:jar (default-jar) @ rest-service ---
#14 4.309 [INFO] Building jar: /build/target/rest-service-0.0.1-SNAPSHOT.jar
#14 4.355 [INFO] 
#14 4.355 [INFO] --- spring-boot:4.0.10:repackage (repackage) @ rest-service ---
#14 4.662 [INFO] Replacing main artifact /build/target/rest-service-0.0.1-SNAPSHOT.jar with repackaged archive, adding nested dependencies in BOOT-INF/.
#14 4.662 [INFO] The original artifact has been renamed to /build/target/rest-service-0.0.1-SNAPSHOT.jar.original
#14 4.662 [INFO] ------------------------------------------------------------------------
#14 4.663 [INFO] BUILD SUCCESS
#14 4.663 [INFO] ------------------------------------------------------------------------
#14 4.663 [INFO] Total time:  3.153 s
#14 4.664 [INFO] Finished at: 2026-12-15T14:13:07Z
#14 4.664 [INFO] ------------------------------------------------------------------------
#14 DONE 4.7s

#15 [runtime 2/4] RUN dnf install -y shadow-utils curl-minimal     && dnf clean all     && groupadd -g 10001 user     && useradd -u 10001 -g user -m user
#15 CACHED

#16 [runtime 3/4] WORKDIR /app
#16 CACHED

#17 [runtime 4/4] COPY --from=builder --chown=user:user /build/target/*.jar app.jar
#17 DONE 0.1s

#18 exporting to image
#18 exporting layers
#18 exporting layers 0.9s done
#18 exporting manifest sha256:b5092d61bfb14713d514cb344a54830a93eb7c05d37fef55376f6b21e7187fff done
#18 exporting config sha256:417f481dda483d252941e4057d250b559537c50e182dd4fa0c5f6d3689c8c2c2 done
#18 exporting attestation manifest sha256:2b768b02bcbc9fc08ccdd735cb4838a2cc4f9a15f917df2dd3013a33a1c2b727 0.0s done
#18 exporting manifest list sha256:ec5c3840ed7473dd0b6c2f82ba1b5abc236ea20cd2c3013c030ddf3c59752c82 done
#18 naming to docker.io/library/hello-app:v5 done
#18 unpacking to docker.io/library/hello-app:v5
#18 unpacking to docker.io/library/hello-app:v5 0.2s done
#18 DONE 1.1s
docker build --progress=plain -t hello-app:v5 .  0.29s user 0.42s system 5% cpu 11.977 total

```

```aiignore
(base) marinakrylova@Marinas-MacBook-Pro app % docker images
REPOSITORY   TAG       IMAGE ID       CREATED              SIZE
hello-app    v5        ec5c3840ed74   About a minute ago   682MB
hello-app    v4        1fb7acf347a8   16 minutes ago       682MB
hello-app    v1        d25cb1cfff36   3 hours ago          846MB
hello-app    v2        e6a9ffd840f2   3 hours ago          846MB
hello-app    v3        4d8abd3561c7   3 hours ago          846MB
```

## Comparison of Docker Builds

| Image | Build strategy | Image size | Build time | User | Healthcheck | Multi-stage |
|-------|----------------|------------|------------|------|-------------|-------------|
| v1 | Initial build | 846 MB | 53.551 s | root | No | No |
| v2 | Rebuild after code modification | 846 MB | 3.483 s | root | No | No |
| v3 | Build with `.dockerignore` | 846 MB | 7.311 s | root | No | No |
| v4 | Multi-stage build | 682 MB | 1069.470 s | user | Yes | Yes |
| v5 | Multi-stage rebuild after code modification | 682 MB | 11.977 s | user | Yes | Yes |

### Performance Comparison

| Metric | Result |
|--------|--------|
| Image size reduction (v1 -> v4) | 164 MB (19.39%) |
| Build speedup (v1 -> v2) | 15.37x |
| Build slowdown (v2 -> v3) | 2.10x |
| Build slowdown (v1 -> v4) | 19.97x |
| Build speedup (v4 -> v5) | 89.29x |
| Build time reduction (v4 -> v5) | 98.88% |

### Architectural Comparison

| Feature | v1–v3 | v4–v5 |
|---------|-------|-------|
| Build stages | Single-stage | Multi-stage |
| Base runtime image | `amazoncorretto:27-jdk` | `amazoncorretto:27-al2023-headless` |
| Maven compilation | Outside Docker | Inside Docker |
| Layer caching | Basic | Optimized |
| Dependency caching | Outside Docker | Docker layer cache |
| Runtime user | root | user |
| Healthcheck | No | Yes |
| Explicit SIGTERM configuration | No | Yes |
| Final image size | 846 MB | 682 MB |

### Notes

- The v2 build reused the cached JAR layer, so the source code
  modification may not have been included in the resulting image.
- The build times of v1-v3 do not include external Maven compilation.
- The initial v1 and v4 builds include downloading base images.
- The runtime user was explicitly verified for v1 and v4.


16) Create docker network

```aiignore

(base) marinakrylova@Marinas-MacBook-Pro app % docker network create lab-network
d5b596c90282291b2e35f9f386910e43a27d7b129c80534633e0da651e47bfd5
(base) marinakrylova@Marinas-MacBook-Pro app % docker network ls
NETWORK ID     NAME          DRIVER    SCOPE
6f3d1dfda31a   bridge        bridge    local
66575e5e75b4   host          host      local
d5b596c90282   lab-network   bridge    local
239f1380fee6   none          null      local
(base) marinakrylova@Marinas-MacBook-Pro app % docker network inspect lab-network
\[
    {
        "Name": "lab-network",
        "Id": "d5b596c90282291b2e35f9f386910e43a27d7b129c80534633e0da651e47bfd5",
        "Created": "2026-12-15T14:47:12.408840529Z",
        "Scope": "local",
        "Driver": "bridge",
        "EnableIPv4": true,
        "EnableIPv6": false,
        "IPAM": {
            "Driver": "default",
            "Options": {},
            "Config": \[
                {
                    "Subnet": "172.18.0.0/16",
                    "Gateway": "172.18.0.1"
                }
            \]
        },
        "Internal": false,
        "Attachable": false,
        "Ingress": false,
        "ConfigFrom": {
            "Network": ""
        },
        "ConfigOnly": false,
        "Containers": {},
        "Options": {
            "com.docker.network.enable_ipv4": "true",
            "com.docker.network.enable_ipv6": "false"
        },
        "Labels": {}
    }
\]

```

17) Build `time docker build --progress=plain -t hello-app:v6 .`

```aiignore
...
#14 3.802 WARNING: sun.misc.Unsafe::objectFieldOffset will be removed in a future release
#14 4.256 [INFO] 
#14 4.256 [INFO] --- resources:3.3.1:testResources (default-testResources) @ rest-service ---
#14 4.265 [INFO] skip non existing resourceDirectory /build/src/test/resources
#14 4.266 [INFO] 
#14 4.266 [INFO] --- compiler:3.14.1:testCompile (default-testCompile) @ rest-service ---
#14 4.277 [INFO] No sources to compile
#14 4.277 [INFO] 
#14 4.278 [INFO] --- surefire:3.5.6:test (default-test) @ rest-service ---
#14 4.444 [INFO] No tests to run.
#14 4.453 [INFO] 
#14 4.453 [INFO] --- jar:3.4.2:jar (default-jar) @ rest-service ---
#14 4.862 [INFO] Building jar: /build/target/rest-service-0.0.1-SNAPSHOT.jar
#14 4.916 [INFO] 
#14 4.916 [INFO] --- spring-boot:4.0.10:repackage (repackage) @ rest-service ---
#14 5.379 [INFO] Replacing main artifact /build/target/rest-service-0.0.1-SNAPSHOT.jar with repackaged archive, adding nested dependencies in BOOT-INF/.
#14 5.379 [INFO] The original artifact has been renamed to /build/target/rest-service-0.0.1-SNAPSHOT.jar.original
#14 5.380 [INFO] ------------------------------------------------------------------------
#14 5.380 [INFO] BUILD SUCCESS
#14 5.380 [INFO] ------------------------------------------------------------------------
#14 5.381 [INFO] Total time:  3.700 s
#14 5.381 [INFO] Finished at: 2026-12-15T15:07:21Z
#14 5.381 [INFO] ------------------------------------------------------------------------
#14 DONE 5.4s

#15 [runtime 2/4] RUN dnf install -y shadow-utils curl-minimal     && dnf clean all     && groupadd -g 10001 user     && useradd -u 10001 -g user -m user
#15 CACHED

#16 [runtime 3/4] WORKDIR /app
#16 CACHED

#17 [runtime 4/4] COPY --from=builder --chown=user:user /build/target/*.jar app.jar
#17 DONE 0.1s

#18 exporting to image
#18 exporting layers
#18 exporting layers 0.9s done
#18 exporting manifest sha256:9e6c68576170ff86f0cc9435169235f7e87be9fb66148361fba72dabd3879341 done
#18 exporting config sha256:ecc73346620111d084916cd6dd571583fe92dd36d84c80997ab50a88626ab8e8 done
#18 exporting attestation manifest sha256:6bc8177f6736408e2d924714128de51b9973bf2821c9a7e1d8bbfa75a1f84cbe 0.0s done
#18 exporting manifest list sha256:43a86c86b3d260f107ac1a1b7cb97e33329fb01fc7f0f00339a5429c6039462f done
#18 naming to docker.io/library/hello-app:v6 done
#18 unpacking to docker.io/library/hello-app:v6
#18 unpacking to docker.io/library/hello-app:v6 0.2s done
#18 DONE 1.2s
docker build --progress=plain -t hello-app:v6 .  0.62s user 0.72s system 1% cpu 1:43.00 total
(base) marinakrylova@Marinas-MacBook-Pro app % #16 [runtime 3/4] WORKDIR /app
#16 CACHED

#17 [runtime 4/4] COPY --from=builder --chown=user:user /build/target/*.jar app.jar
#17 DONE 0.1s

#18 exporting to image
#18 exporting layers
#18 exporting layers 0.9s done
#18 exporting manifest sha256:9e6c68576170ff86f0cc9435169235f7e87be9fb66148361fba72dabd3879341 done
#18 exporting config sha256:ecc73346620111d084916cd6dd571583fe92dd36d84c80997ab50a88626ab8e8 done
#18 exporting attestation manifest sha256:6bc8177f6736408e2d924714128de51b9973bf2821c9a7e1d8bbfa75a1f84cbe 0.0s done
#18 exporting manifest list sha256:43a86c86b3d260f107ac1a1b7cb97e33329fb01fc7f0f00339a5429c6039462f done
#18 naming to docker.io/library/hello-app:v6 done
#18 unpacking to docker.io/library/hello-app:v6
#18 unpacking to docker.io/library/hello-app:v6 0.2s done
#18 DONE 1.2s
docker build --progress=plain -t hello-app:v6 .  0.62s user 0.72s system 1% cpu 1:43.00 total

```


18) Postgres image

`docker pull postgres:17`

`docker run -d \
  --name db \
  --network lab-network \
  -e POSTGRES_DB=labdb \
  -e POSTGRES_USER=labuser \
  -e POSTGRES_PASSWORD=labpassword \
  -v lab-postgres-data:/var/lib/postgresql/data \
  postgres:17`

19) Run app v6

```aiignore

docker run -d \
  --name hello-container-v6 \
  --network lab-network \
  --stop-timeout 30 \
  -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://db:5432/labdb \
  -e SPRING_DATASOURCE_USERNAME=labuser \
  -e SPRING_DATASOURCE_PASSWORD=labpassword \
  -e SPRING_DATASOURCE_DRIVER_CLASS_NAME=org.postgresql.Driver \
  hello-app:v6
  
```

Container is running, healthchecks are okay

```aiignore
(base) marinakrylova@Marinas-MacBook-Pro app % docker inspect --format='{{.State.Health.Status}}' hello-container-v6
healthy
```

20) Stop db `docker stop db`

```aiignore

(base) marinakrylova@Marinas-MacBook-Pro app % docker ps
CONTAINER ID   IMAGE          COMMAND               CREATED         STATUS                     PORTS                                         NAMES
a8f358f2923c   hello-app:v6   "java -jar app.jar"   6 minutes ago   Up 6 minutes (unhealthy)   0.0.0.0:8080->8080/tcp, [::]:8080->8080/tcp   hello-container-v6

```

```aiignore

(base) marinakrylova@Marinas-MacBook-Pro ~ % curl http://localhost:8080/actuator/health
{"groups":["liveness","readiness"],"status":"DOWN"}

```

21) Start db again `docker start db`

```aiignore
(base) marinakrylova@Marinas-MacBook-Pro app % docker ps      
CONTAINER ID   IMAGE          COMMAND                  CREATED          STATUS                   PORTS                                         NAMES
a8f358f2923c   hello-app:v6   "java -jar app.jar"      8 minutes ago    Up 8 minutes (healthy)   0.0.0.0:8080->8080/tcp, [::]:8080->8080/tcp   hello-container-v6
41212d03aa7b   postgres:17    "docker-entrypoint.s…"   26 minutes ago   Up 12 seconds            5432/tcp                                      db
```

```aiignore
(base) marinakrylova@Marinas-MacBook-Pro ~ % curl http://localhost:8080/actuator/health
{"groups":["liveness","readiness"],"status":"UP"}
```

22) Create compose.yaml for docker compose

```aiignore

(base) marinakrylova@Marinas-MacBook-Pro app % docker compose up -d
[+] Running 2/2
 ✔ Container db                  Healthy                                                                                                                                                                            6.0s 
 ✔ Container hello-container-v6  Started   
 
```

```aiignore
(base) marinakrylova@Marinas-MacBook-Pro app % curl http://localhost:8080/api/v1/hello
Hello, user!%       

(base) marinakrylova@Marinas-MacBook-Pro app % curl http://localhost:8080/api/v1/db
labdb%   

(base) marinakrylova@Marinas-MacBook-Pro app % curl http://localhost:8080/actuator/health
{"groups":["liveness","readiness"],"status":"UP"}%    
```