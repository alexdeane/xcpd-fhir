package scalaxb

import scala.concurrent.{ExecutionContext, Future}
import scala.concurrent.duration._
import sttp.client3._
import sttp.client3.asynchttpclient.future.AsyncHttpClientFutureBackend

import scala.concurrent._, duration._

trait SttpHttpClientsAsync extends HttpClientsAsync {
  lazy val httpClient: SttpHttpClient = new SttpHttpClient {}
  private def requestTimeout: Duration = 60.seconds
  private def connectionTimeout: Duration = 5.seconds

  trait SttpHttpClient extends HttpClient {
    // Keep it lazy. See https://github.com/eed3si9n/scalaxb/pull/279

    def request(in: String, address: java.net.URI, headers: Map[String, String])(
      implicit ec: ExecutionContext
    ): Future[String] = {
      val backend = AsyncHttpClientFutureBackend()

      val req = basicRequest
        .post(uri"${address.toString}")
        .headers(headers)
        .body(in)
        .response(asStringAlways)
        .readTimeout(requestTimeout)

      val f = req.send(backend).map(_.body)
      f.onComplete(_ => backend.close())
      f
    }
  }
}
