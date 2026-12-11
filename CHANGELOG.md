# Fiancé changelog

## Version 0.1.0.10

- Fix a bug where one more remaining budget was mistakenly added to the list of budgets, causing the program to not show affected budget lists at all.
  - One commit also fixed an issue where remaining budgets couldn't be selected.
- Upgraded Xerial's SQLite library from `sqlite-jdbc-3.54.1.0` to `sqlite-jdbc-3.55.0.0`.
  - Updated the readme accordingly
- The manage budget frame is no longer empty.
  - You can no longer edit "Remaining" budgets.
  - The finance type is now a combobox instead of a text field.
  - A bug has been fixed where the total income instead of the proportionate one was shown.
- ~~A searcher is almost implemented.~~

## Version 0.1.0.9

- Upgraded Xerial's SQLite library from `sqlite-jdbc-3.53.4.0` to `sqlite-jdbc-3.54.1.0`.
- The iteration manager now automatically updates itself upon closing the "Create Budget" window.
- You should be able to delete budgets now.
- The manage budget window can be opened (but it's useless rn).

## Version 0.1.0.8

- You can now create budgets.
- A bug has been fixed where the budgets can be bigger than the income in total.

## Version 0.1.0.7

- Added a column showing the amount of the budget.
- Started working on the income manager.
- You can create income entries now.
- The income table automatically reloads when income entries are created, deleted or updated.
- The income table creation had to be refactored for cleaner code.
- You can edit and delete income now.
- The iteration manager is now updated based on income.

## Version 0.1.0.6

- Preparing a new iteration form with insert.
- Now also for when a new month isn't there.
- Retrieve iterations possible
- Prepare form for after the iteration
- A finance type manager is in the works.
- The finance type table is created when needed.
- The time group database retrieval has been moved to its own package within the db package.
- Finance types can now be retrieved, updated, deleted and inserted.
- Total income of a time group, as well as budget percentages, can now be retrieved and shown.

## Version 0.1.0.5

- Prepared a time group iteration form.
- The time group table is now officially created by the SqliteManager when necessary.
- The time group retrieval is unfiltered, but functional for now.
- Some todo comments have been removed from the TimeGroupFrame.

## Version 0.1.0.4

- Fixed an issue regarding the months

## Version 0.1.0.3

- Added file checks to database connection initialiser.
- The exception messages on the database connection initialiser have been edited.
- Made an enum for months.
- Prepared time group table creation.

## Version 0.1.0.2

- Added SQLite Xerial library, which is licensed under both the Apache 2.0 and the BSD-2-Clause licenses
- Added SQLite functionality.
- Added multi-platform file path checker.
- Added .gitignore
- Added a way to create the Fiancé directory.

## Version 0.1.0.1

- Added readme (and updated it)

## Version 0.1.0

- Implemented basic objects
- Implemented basic UI for selecting the time period