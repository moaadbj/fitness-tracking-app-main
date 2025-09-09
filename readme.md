# Sport Tracker

This is the project of the **INFO-F307** (_Génie logiciel et gestion_) course at **ULB**.

## Description

The goal of this project is to create a software that allows users to track their sports activities. The software will
allow users to create a profile, add exercises, and track their progress. The software will also allow users to create
workouts programs, exercices and launch a workout seance.

## Requirements

This Project use **JAVA 21**.

If you wish to compile and run the code, you can use the following command:

```bash
make run
```

Keep in mind that you need to have the **JAVA 21** installed on your computer and have
previously installed all the dependencies using **Maven** with this command:

```bash
make install
```

If you already have ran the code once and the codebase has been updated since, you should execute
the following command before running the code:

```bash
make reset_db
```

> If you wish to launch the jar file **AND** you have done all the previous steps, you can use the following command:
>
> ```bash
> make package && java -jar target/infof307-2.0.jar
> ```

## Execution

Additionnaly, if just want the excutable file, you can just download the **jar** file inside the
_release section_ of the gitlab repo and run it using this command.

```bash
java -jar <name_of_jar_file>.jar
```
