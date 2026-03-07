# MySQL Database Commands

## Connect to MySQL
```bash
mysql -u root
```

## Show all databases
```bash
mysql -u root -e "SHOW DATABASES;"
```

## Use the notesdb database
```bash
mysql -u root -e "USE notesdb; SHOW TABLES;"
```

## View all notes
```bash
mysql -u root -e "SELECT * FROM notesdb.notes;"
```

## View all users
```bash
mysql -u root -e "SELECT * FROM notesdb.user;"
```

## View table structure
```bash
mysql -u root -e "DESCRIBE notesdb.notes;"
```

## Interactive MySQL session
```bash
mysql -u root notesdb
```
Then you can run commands like:
- `SHOW TABLES;`
- `SELECT * FROM notes;`
- `SELECT * FROM user;`
- `EXIT;` (to quit)

## Count records
```bash
mysql -u root -e "SELECT COUNT(*) FROM notesdb.notes;"
```

## Delete all notes (careful!)
```bash
mysql -u root -e "DELETE FROM notesdb.notes;"
```

## Drop the database (careful!)
```bash
mysql -u root -e "DROP DATABASE notesdb;"
```
