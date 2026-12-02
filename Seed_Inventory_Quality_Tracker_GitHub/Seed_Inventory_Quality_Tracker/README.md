# Seed Inventory Quality Tracker (JAVA-P039)

A simple Java console application to manage seed batches, stock quantities and germination quality.

## Project files

- `SeedBatch.java` – stores the details of one seed batch and checks its quality.
- `SeedInventory.java` – adds batches, updates incoming/outgoing stock and maintains variety-wise stock.
- `SeedReport.java` – displays low-stock batches, sorts inspected batches by germination and saves a report.
- `Main.java` – contains the `main()` method and demonstrates the application.
- `SeedReport.txt` – generated automatically when the program runs.

## Requirements

- Java JDK 8 or later
- Command Prompt / Terminal or any Java IDE

## Run using Command Prompt (Windows)

1. Extract the ZIP file.
2. Open the extracted `Seed_Inventory_Quality_Tracker` folder.
3. Click the folder address bar, type `cmd`, and press Enter.
4. Check Java is installed:

   ```bash
   java -version
   javac -version
   ```

5. Compile all Java files:

   ```bash
   javac *.java
   ```

6. Run the program:

   ```bash
   java Main
   ```

The program displays the inventory, variety-wise stock, low-stock batches and quality ranking. It also creates `SeedReport.txt` in the same folder.

## Run in an IDE

Open the folder in IntelliJ IDEA, Eclipse or VS Code with Java support. Run `Main.java`.

## Project rules used

- Germination percentage **80% or above** → `Good`
- Germination percentage **below 80%** → `Needs Review`
- Quantity **below 50** → Low-stock alert
- Outgoing stock cannot exceed the available quantity.
- Batch numbers must be unique.

## Upload to GitHub

After extracting the ZIP and opening a terminal in the project folder:

```bash
git init
git add .
git commit -m "Add Seed Inventory Quality Tracker Java project"
```

Create an empty repository on GitHub, then connect it (replace the URL with your own repository URL):

```bash
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

Do not upload generated `.class` files. The included `.gitignore` excludes them.
