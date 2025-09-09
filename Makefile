COMMAND_LINUX_BASED=./mvnw
COMMAND_WINDOWS=.\mvnw.cmd

USED_COMMAND=""

UNAME := $(shell uname)


ifeq ($(OS),Windows_NT)
	USED_COMMAND=$(COMMAND_WINDOWS)
else
	USED_COMMAND=$(COMMAND_LINUX_BASED)
endif

main:
	$(USED_COMMAND) compile
install:
	$(USED_COMMAND) clean install
java:
	$(USED_COMMAND) exec:java
run:
	$(USED_COMMAND) compile
	$(USED_COMMAND) javafx:run
clean:
	$(USED_COMMAND) clean
package:
	$(USED_COMMAND) package shade:shade
test_db:
	sqlite3 -init src/main/resources/sql/database.sql temp.sqlite .quit
db:
	sqlite3 -init src/main/resources/sql/database.sql db.sqlite .quit
reset_db:
	sqlite3 -init src/main/resources/sql/reset.sql db.sqlite .quit
reset_test_db:
	sqlite3 -init src/main/resources/sql/reset.sql test_db.sqlite .quit




