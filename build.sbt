import scala.collection.immutable.Seq
// Example `build.sbt` snippet to generate from `src/main/resources/schema.xsd`
// (replace <version> and tweak package/options as needed)

ThisBuild / version := "0.1.0-SNAPSHOT"
ThisBuild / scalaVersion := "3.7.4"

// Soap / ScalaXB deps
libraryDependencies ++= Seq(
  "org.scala-lang.modules" %% "scala-xml" % "2.4.0",
  "org.scala-lang.modules" %% "scala-parser-combinators" % "2.4.0",
  // STTP 3 replaces Dispatch
  "com.softwaremill.sttp.client3" %% "core" % "3.11.0",
  "com.softwaremill.sttp.client3" %% "async-http-client-backend-future" % "3.11.0"
)

// Akka
libraryDependencies ++= Seq(
  "com.typesafe.akka" %% "akka-actor-typed" % "2.10.11",
  "com.typesafe.akka" %% "akka-http" % "10.7.3"
)