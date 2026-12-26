package com.danghung.ecommerce.service.impl;

import com.danghung.ecommerce.dto.response.PresignedUploadResponse;
import com.danghung.ecommerce.service.itf.AwsS3Service;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(prefix = "aws.s3", name = "enabled", havingValue = "false", matchIfMissing = true)
public class DisabledAwsS3Service implements AwsS3Service {
    @Override
    public PresignedUploadResponse generateUploadUrl(String folder, String contentType) {
        throw new UnsupportedOperationException("S3 is disabled");
    }

    @Override
    public String getFileUrl(String objectKey) {
        return null;
    }
}
