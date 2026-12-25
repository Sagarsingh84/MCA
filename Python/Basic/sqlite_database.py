import sqlite3

with sqlite3.connect("students.db") as connection:
    connection.execute("""
        CREATE TABLE IF NOT EXISTS students (
            id INTEGER PRIMARY KEY,
            name TEXT NOT NULL,
            marks INTEGER NOT NULL
        )
    """)
    connection.execute(
        "INSERT INTO students (name, marks) VALUES (?, ?)",
        ("Sagar", 88)
    )
    rows = connection.execute("SELECT id, name, marks FROM students").fetchall()
    print(rows)
