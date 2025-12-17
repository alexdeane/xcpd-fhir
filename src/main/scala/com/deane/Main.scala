package com.deane

import akka.actor.ActorSystem
import akka.http.scaladsl.Http
import com.deane.Routes.routes

import scala.concurrent.ExecutionContextExecutor

@main
def main(): Unit =
  given system: ActorSystem = ActorSystem("soap-server")
  given ExecutionContextExecutor = system.dispatcher

  Http().newServerAt("0.0.0.0", 8080).bind(routes)
  println("SOAP server running at http://0.0.0.0:8080/soap")