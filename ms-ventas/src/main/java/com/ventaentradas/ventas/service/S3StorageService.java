package com.ventaentradas.ventas.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import software.amazon.awssdk.core.exception.SdkException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;
import software.amazon.awssdk.services.s3.model.S3Exception;

@Service
public class S3StorageService {

    private final S3Client s3Client;
    private final String bucket;

    public S3StorageService(
            S3Client s3Client,
            @Value("${app.aws.s3.bucket}") String bucket
    ) {
        this.s3Client = s3Client;
        this.bucket = bucket;
    }

    public String almacenarComprobante(
            Long ventaId,
            byte[] contenidoPdf
    ) {

        String key = "comprobantes/venta-"
                + ventaId + ".pdf";

        try {

            PutObjectRequest solicitud =
                    PutObjectRequest.builder()
                            .bucket(bucket)
                            .key(key)
                            .contentType("application/pdf")
                            .build();

            s3Client.putObject(
                    solicitud,
                    RequestBody.fromBytes(contenidoPdf)
            );

            return key;

        } catch (SdkException ex) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Error al almacenar comprobante en Amazon S3",
                    ex
            );
        }
    }

    public byte[] descargarComprobante(String key) {

        try {

            GetObjectRequest solicitud =
                    GetObjectRequest.builder()
                            .bucket(bucket)
                            .key(key)
                            .build();

            return s3Client
                    .getObjectAsBytes(solicitud)
                    .asByteArray();

        } catch (S3Exception ex) {

            if (ex.statusCode() == 404) {

                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Comprobante no encontrado en Amazon S3",
                        ex
                );
            }

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Error al recuperar comprobante desde Amazon S3",
                    ex
            );

        } catch (SdkException ex) {

            throw new ResponseStatusException(
                    HttpStatus.SERVICE_UNAVAILABLE,
                    "Error de comunicacion con Amazon S3",
                    ex
            );
        }
    }
}
