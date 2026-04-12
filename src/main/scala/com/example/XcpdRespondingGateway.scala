package com.example

import com.ihe.schema.etc.{MCCI_MT000100UV01AttentionLine, MCCI_MT000100UV01Receiver, MCCI_MT000100UV01RespondTo, MCCI_MT000100UV01Sender}
import com.ihe.schema.prpa.{PRPA_IN201305UV02QUQI_MT021001UV01ControlActProcess, PRPA_IN201306UV02}

import scala.concurrent.{ExecutionContext, Future}

object XcpdRespondingGateway extends com.ihe.RespondingGateway_PortType {
  @main
  def main(): Unit =
    val service = (new com.ihe.`package`.RespondingGateway_Binding_Soap12Bindings with
      soap12.SoapClientsAsync with
      SttpHttpClientsAsync).service

  override def respondingGateway_PRPA_IN201305UV02
  (
    infrastructureRootElementsSequence1: InfrastructureRootElementsSequence,
    id: IIType,
    creationTime: TSable,
    securityText: Option[STable],
    versionCode: Option[CSType],
    interactionId: IIType,
    profileId: Seq[IIType],
    processingModeCode: CSType,
    processingCode: CSType,
    acceptAckCode: CSType,
    sequenceNumber: Option[INTable],
    attachmentText: Seq[EDable],
    receiver: Seq[MCCI_MT000100UV01Receiopever],
    respondTo: Seq[Option[MCCI_MT000100UV01RespondTo]],
    sender: MCCI_MT000100UV01Sender,
    attentionLine: Seq[Option[MCCI_MT000100UV01AttentionLine]],
    controlActProcess: PRPA_IN201305UV02QUQI_MT021001UV01ControlActProcess,
    nullFlavor: Option[String],
    itsVersion: String
  )(
    implicit ec: ExecutionContext
  ): Future[PRPA_IN201306UV02] = {
    ???
  }

  override def respondingGateway_PatientLocationQuery(requestedPatientId: IIType)(
    implicit ec: ExecutionContext
  ): Future[PatientLocationQueryResponseType] = {
    ???
  }
}

