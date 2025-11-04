FROM ubuntu:latest

RUN apt-get update && apt-get install -y \
    x11-apps xauth openjdk-17-jdk \
    && rm -rf /var/lib/apt/lists/*

ENV DISPLAY=host.docker.internal:0

COPY ColorPicker.java .
RUN javac ColorPicker.java

CMD ["java", "-Dsun.java2d.xrender=false", "-Dsun.java2d.opengl=false", "ColorPicker"]
