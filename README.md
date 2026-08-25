# My Spark App

A beginner-friendly Apache Spark project built with Scala and SBT.

## Project Overview

This project demonstrates core Apache Spark concepts and a small Sales Analytics application.

## Technologies

- Java 17
- Scala 2.12.18
- Apache Spark 3.5.3
- SBT
- Spark SQL
- RDD
- Parquet

## Concepts Covered

- SparkSession
- DataFrames
- select() and filter()
- withColumn()
- groupBy() and aggregations
- CSV processing
- Spark SQL
- DataFrame JOIN
- RDD Word Count
- Parquet
- Partitions and repartition()
- DataFrame caching
- Sales Analytics

## Sales Analytics Results

| Metric | Result |
|---|---:|
| Total Sales | 371,000 |
| Electronics | 330,000 |
| Furniture | 41,000 |
| Top Product | Laptop — 180,000 |

## How to Run

```bash
sbt compile
sbt run
