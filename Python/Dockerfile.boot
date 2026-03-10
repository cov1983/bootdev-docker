# This is the official solution from the Boot.dev Python course. 
# It is not the only way to solve the problem, but it is a good example of how to build a Docker image that includes a custom-built Python interpreter.
# Building the Python interpreter from source allows us to have more control over the version and configuration of Python that we are using, 
# but it also takes more time to build the image and results in a larger image size compared to using a pre-built Python image from the Debian repositories.
# Building time about 10 minutes, image size about 1.2GB.

# Build from a slim Debian/Linux image
FROM debian:stable-slim

# Update apt
RUN apt update
RUN apt upgrade -y

# Install build tooling
RUN apt install -y build-essential zlib1g-dev libncurses5-dev libgdbm-dev libnss3-dev libssl-dev libreadline-dev libffi-dev libsqlite3-dev wget libbz2-dev

# Download Python interpreter code and unpack it
RUN wget https://www.python.org/ftp/python/3.10.8/Python-3.10.8.tgz
RUN tar -xf Python-3.10.*.tgz

# Build the Python interpreter
RUN cd Python-3.10.8 && ./configure --enable-optimizations && make && make altinstall

# Copy our code into the image
COPY main.py main.py

# Copy our data dependencies
COPY books/ books/

# Run our Python script
CMD ["python3.10", "main.py"]