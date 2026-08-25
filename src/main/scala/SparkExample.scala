import org.apache.spark.sql.SparkSession

object SparkExample {

  def main(args: Array[String]): Unit = {

    val spark = SparkSession.builder()
      .appName("Spark Example")
      .master("local[*]")
      .getOrCreate()

    println("Spark started")

    Thread.sleep(60000)

    spark.stop()
  }
}
