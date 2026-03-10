# This is my solution.
# It's probably not the best way to solve the problem, here Python is installed from the Debian repositories.
# Building the images is way faster than building a custom Python interpreter, and image size is also only 211MB, which is not bad at all.

FROM debian:stable-slim
COPY main.py main.py
COPY books/ books/
RUN apt-get update && apt-get install -y python3
CMD ["python3", "main.py"]