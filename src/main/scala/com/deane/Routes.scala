package com.deane

import akka.http.scaladsl.server.Directives.{as, entity, path, post}
import akka.http.scaladsl.server.Route
import scalaxb.{SoapClientsAsync, SttpHttpClientsAsync}
import com.deane.ihe.{`package`}

object Routes {
  val routes: Route =
    path("XcpdRespondingGateway.svc") {
      post {
        entity(as[String]) { body =>
          try {
            // Parse the envelope somehow

            val service = (new `package`.RespondingGateway_Binding_Soap12Bindings with
              SoapClientsAsync with
              SttpHttpClientsAsync).service
          }
        }
      }
    }
}
