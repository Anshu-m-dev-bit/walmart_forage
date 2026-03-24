# Advanced Data Structures & Systems Design Projects

## Overview

This repository contains a collection of projects completed as part of a software engineering simulation and independent technical practice. The work focuses on data structures, system design, database modeling, and ETL pipeline implementation.

The projects demonstrate strong fundamentals in algorithm design, object-oriented design principles, relational modeling, and data processing workflows.

---

# Projects Included

## 1️⃣ Power-of-Two Max Heap (Java)

### Description
Designed and implemented a configurable max heap where each parent node has `2^k` children (instead of the traditional binary heap).

### Key Highlights
- Configurable branching factor via exponent parameter
- Efficient array-backed heap implementation
- Optimized `insert` and `popMax` operations
- Maintains strict heap property
- Handles edge cases (large branching factor, empty heap, etc.)

### Concepts Demonstrated
- Advanced data structures
- Heap generalization (d-ary heap)
- Time complexity analysis
- Performance optimization
- Clean object-oriented design

---

## 2️⃣ UML Class Diagram – Configurable Data Processor

### Description
Designed a flexible processor system capable of switching between different operating modes and databases at runtime.

### Architecture Highlights
- Strategy pattern for processing modes
- Strategy pattern for database implementations
- Runtime configuration via enums
- Clean separation of concerns

### Supported Modes
- Dump Mode
- Passthrough Mode
- Validate Mode

### Supported Databases
- Postgres
- Redis
- Elastic

### Concepts Demonstrated
- UML class diagram design
- Strategy pattern
- Open/Closed Principle
- Dependency abstraction
- High cohesion, low coupling architecture

---

## 3️⃣ ER Diagram – Normalized Retail Database

### Description
Designed a normalized relational schema for a retail system handling:

- Multiple product types (food, toys, apparel)
- Customers and transactions
- Shipments between locations
- Product-animal relationships

### Design Features
- Subtype modeling (Product → Food, Toy, Apparel)
- Associative entities for many-to-many relationships
- Shipment tracking with quantity management
- Proper primary and foreign key constraints

### Concepts Demonstrated
- ER modeling
- Normalization principles
- Relational integrity
- Junction tables
- Database schema design

---

## 4️⃣ ETL Pipeline – SQLite Data Population (Python)

### Description
Implemented a complete ETL pipeline that:

- Reads structured spreadsheet data
- Transforms and groups shipment records
- Inserts cleaned data into a normalized SQLite database

### Workflow
1. Extract – Read CSV files using pandas
2. Transform – Merge and group shipment data
3. Load – Insert into database with transaction batching

### Technical Highlights
- Efficient foreign key mapping
- Transaction-based bulk insertion
- Clean modular structure in a single Python file
- Data integrity preservation

### Concepts Demonstrated
- ETL architecture
- SQLite operations
- Data transformation
- Batch processing
- Practical data engineering principles

---

# Technical Stack

- **Java** – Data structure implementation
- **Python** – ETL pipeline
- **SQLite** – Relational database
- **pandas** – Data manipulation
- **UML & ER Modeling** – System design

---

# Engineering Principles Applied

- Clean code structure
- Modularity
- Strategy pattern
- Normalized schema design
- Efficient algorithm implementation
- Transaction management
- Runtime configurability
- Performance awareness

---

# Summary

These projects collectively demonstrate:

- Strong data structure fundamentals
- Object-oriented system design
- Database architecture expertise
- Practical data engineering skills
- Ability to translate abstract requirements into structured implementations

This repository represents applied software engineering problem-solving across multiple domains: algorithms, system design, and data processing.