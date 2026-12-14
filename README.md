# Media-Rater

## Overview
Media Rater is a desktop application that allows the user to keep a personal log of the movies, TV shows, and books they have consumed, along with a 1-5 star rating and an optional note for each. It is meant as a simple alternative to scattered notes or memory and a place to keep track of ratings for all types of media.


## Features
* **Add New Entries:** Log movies, TV shows, and books with a title, genre, 1–5 star rating, and custom notes.
* **Browse & Search:** View your entire catalog in one place and quickly search by title to find past entries.
* **Delete Records:** Easily remove entries from your list.
* **Offline Persistence:** Automatically saves and loads all records from a local `.txt` file.
* **Input Validation:** Ensures complete and properly formatted entries before saving to disk.

## Build and Run Instructions
Requires Java 11 or newer. From the project folder:

```bash
javac -d out *.java
java -cp out MainGUI
```

Ratings are saved to `ratings.txt` in the folder you run the program from.
