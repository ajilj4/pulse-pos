package com.store.pulse_pos_backend.service.impliments;

import com.store.pulse_pos_backend.service.FileUploadService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class FileUploadServiceImp implements FileUploadService {

    private final S3Client s3Client;

    @Value("${aws.bucket.name}")
    private String bucketName;
    @Value("${aws.region.name}")
    private String region;

    @Override
    public String fileS3Upload(String path, MultipartFile file) {
        String fileExtension = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".")+1);
        String key =  path + "/" + UUID.randomUUID().toString() + "." + fileExtension;
        try{
            PutObjectRequest putObjectRequest = PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .contentType(file.getContentType())
                    .build();

            PutObjectResponse putObjectResponse = s3Client.putObject(putObjectRequest, RequestBody.fromBytes(file.getBytes()));
            return s3Client.utilities().getUrl(GetUrlRequest.builder().bucket(bucketName).key(key).build()).toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public Boolean deleteS3File(String fileUrl) {
try{
    String key = fileUrl.substring(fileUrl.indexOf(".amazonaws.com/") + ".amazonaws.com/".length());

    DeleteObjectRequest deleteObjectRequest = DeleteObjectRequest.builder()
            .bucket(bucketName)
            .key(key)
            .build();
    DeleteObjectResponse deleteObjectResponse =s3Client.deleteObject(deleteObjectRequest);
    return deleteObjectResponse.sdkHttpResponse().isSuccessful();
} catch (Exception e) {
    System.out.println("Something went wrong "+e);
    throw new RuntimeException(e);
}
    }
}
