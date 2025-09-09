# Team resources

In the following lines you will find all the useful informations for developpers.

# Questions pour le coach

- Qui dans les controllers (pour un même entité) devrait avoir acces à la db (ex ProfilesControllers)
- Est-ce que c'est la view qui doit checker les types des inputs ou bien le controllers ou bien le model

## Initialize the database

To set up the database on your computer, there is nothing to install. Launch the _Main.java_ file and it will create a
sqlite file with the database. If you want to visualize the database in intellij you can do it by opening the _db.sqlite_
file and click on the button **apply**.

## Add a table to the database

```sql
-- first write the code for the structure of the table
CREATE TABLE Exercise (
   id INT AUTO_INCREMENT PRIMARY KEY,
   nom VARCHAR(128) DEFAULT NULL,
   description TEXT DEFAULT NULL,
   image BLOB DEFAULT NULL,
   difficulty INT DEFAULT 0
);

-- then write the queries to add data to the table
INSERT INTO Exercise(nom, description, image, difficulty) VALUES ('pompes', 'ce sont des pompes', NULL, 0);
```
