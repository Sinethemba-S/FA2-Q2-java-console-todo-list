# Console-Based To-Do List Application
### Tech Stack: Java SE (NetBeans IDE)

## Project Overview
An interactive command-line task management system designed to store, view, search, update, and delete daily tasks. Built as a 1st-year Systems Development project at Boston City Campus, it focuses on data structures, parallel indexing, and strict input validation.

## Key Features
* **Task & Priority Tracking:** Stores tasks alongside priority levels (`LOW`, `MEDIUM`, `HIGH`) using parallel arrays (`String[]` and `TaskPriority[]`).
* **Keyword Search:** Searches active tasks via `String.contains()` and demonstrates `String` to `char[]` type conversion.
* **CRUD & Completion Tracking:** Allows updating tasks, confirming deletions, and archiving finished items into a dynamic `ArrayList<String>`.

## Java Concepts Demonstrated
* **Enumerations (`enum`):** Custom `TaskPriority` enum for type-safe priority assignment.
* **Control Flow & Loops:** Utilizes standard `for`, enhanced `for-each`, `while`, `do-while`, and nested validation loops.
* **Data Sanitization:** Automatically trims whitespace and standardizes text casing (`.toLowerCase()` / `.toUpperCase()`).
