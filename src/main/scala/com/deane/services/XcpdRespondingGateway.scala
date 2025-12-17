package com.deane.services

import com.deane.ihe.etc.{MCCI_MT000100UV01AttentionLine, MCCI_MT000100UV01Receiver, MCCI_MT000100UV01RespondTo, MCCI_MT000100UV01Sender}
import com.deane.ihe.prpa.{PRPA_IN201305UV02QUQI_MT021001UV01ControlActProcess, PRPA_IN201306UV02}
import com.deane.ihe.{CSType, EDable, IIType, INTable, InfrastructureRootElementsSequence, PatientLocationQueryResponseType, RespondingGateway_PortType, STable, TSable}

import scala.concurrent.{ExecutionContext, Future}

object XcpdRespondingGateway extends RespondingGateway_PortType {

  override def respondingGateway_PRPA_IN201305UV02
  (
    infrastructureRootElementsSequence1: InfrastructureRootElementsSequence,
    id: IIType,
    creationTime: TSable,
    securityText: Option[STable],
    versionCode: Option[CSType],
    interactionId: IIType,
    profileId: Seq[IIType],
    processingCode: CSType,
    processingModeCode: CSType,
    acceptAckCode: CSType,
    sequenceNumber: Option[INTable],
    attachmentText: Seq[EDable],
    receiver: Seq[MCCI_MT000100UV01Receiver],
    respondTo: Seq[Option[MCCI_MT000100UV01RespondTo]],
    sender: MCCI_MT000100UV01Sender,
    attentionLine: Seq[Option[MCCI_MT000100UV01AttentionLine]],
    controlActProcess: PRPA_IN201305UV02QUQI_MT021001UV01ControlActProcess,
    nullFlavor: Option[String],
    itsVersion: String
  )(
    implicit ec: ExecutionContext
  ): Future[PRPA_IN201306UV02] = {

  }

  override def respondingGateway_PatientLocationQuery(requestedPatientId: IIType)(
    implicit ec: ExecutionContext
  ): Future[PatientLocationQueryResponseType] = {

  }
}

