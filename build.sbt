name := "my-spark-app"

version := "0.1"

scalaVersion := "2.12.18"

libraryDependencies ++= Seq(
  "org.apache.spark" % "spark-core_2.12" % "3.5.3",
  "org.apache.spark" % "spark-sql_2.12" % "3.5.3"
)

Compile / run / fork := true

Compile / run / javaOptions := Seq(
  "--add-exports=java.base/sun.nio.ch=ALL-UNNAMED",
  "--add-opens=java.base/java.nio=ALL-UNNAMED",
  "--add-opens=java.base/java.lang=ALL-UNNAMED"
)

Compile / run / javaOptions += "--add-opens=java.base/java.lang.invoke=ALL-UNNAMED"

Compile / run / javaOptions += "--add-opens=java.base/java.util=ALL-UNNAMED"
