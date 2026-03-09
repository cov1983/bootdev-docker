FROM debian:stable-slim

# COPY source destination
COPY goserver /bin/goserver

# set the PORT environment variable to 8991
ENV PORT=8991

# execute the goserver binary when the container runs
CMD ["/bin/goserver"]