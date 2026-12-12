build:
	mkdir -p bin
	javac -d bin src/*.java

run: build
	java -cp bin Main tests 4

clean:
	rm -rf bin *_out.txt
