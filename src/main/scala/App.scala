import org.apache.spark.sql.SparkSession
import org.apache.spark.sql.functions._

object App {
  def main(args: Array[String]): Unit = {

    val spark = SparkSession.builder()
      .appName("Sales Analytics")
      .master("local[*]")
      .getOrCreate()

    import spark.implicits._

    val sales = Seq(
      ("Jaya", "Laptop", "Electronics", 60000, 2),
      ("Ravi", "Phone", "Electronics", 30000, 3),
      ("Kiran", "Chair", "Furniture", 5000, 5),
      ("Suresh", "Table", "Furniture", 8000, 2),
      ("Arun", "Laptop", "Electronics", 60000, 1),
      ("Rahul", "Phone", "Electronics", 30000, 2)
    ).toDF("customer", "product", "category", "price", "quantity")

    val result = sales
      .withColumn("total", $"price" * $"quantity")

    println("SALES DATA:")
    result.show()

    println("TOTAL SALES:")
    result.agg(sum("total").alias("total_sales")).show()

    println("SALES BY CATEGORY:")
    result
      .groupBy("category")
      .agg(sum("total").alias("category_sales"))
      .show()

    println("TOP PRODUCTS:")
    result
      .groupBy("product")
      .agg(sum("total").alias("product_sales"))
      .orderBy(desc("product_sales"))
      .show()

    spark.stop()
  }
}
