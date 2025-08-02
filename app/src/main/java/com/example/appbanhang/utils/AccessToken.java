package com.example.appbanhang.utils;

import android.util.Log;

import com.google.auth.oauth2.GoogleCredentials;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;

public class AccessToken {
    private static final String firebaseMessagingScope =
            "https://www.googleapis.com/auth/firebase.messaging";

    public String getAccessToken() {
        try {
            String jsonString = "{\n" +
                    "  \"type\": \"service_account\",\n" +
                    "  \"project_id\": \"appbanhang-a5b4f\",\n" +
                    "  \"private_key_id\": \"dd2b6ef1b63c79aac6da6cb4d9016edd74eb60f2\",\n" +
                    "  \"private_key\": \"-----BEGIN PRIVATE KEY-----\\nMIIEvAIBADANBgkqhkiG9w0BAQEFAASCBKYwggSiAgEAAoIBAQCfpGmjnY1OZo8Y\\nRyoMxZIpXF5U7GsUTgEL1RHjKZ46YLGCF+14dGrn9A+rWA5zWXyrypD1kGiuh2fP\\nr02EDpyw1ECf24yL3hsicyPCHCsrI0+EoZC8CQkx2lvW656yl9opyU0IpEFg8Gyo\\nOAed9HvssvHrZkVrUznlEjlD1ldgr40MRFmZS8JBD7WIIdPGzUQqLVHv4aJDhJFI\\nfHjaEn2IjP97sBe1iWXJCe66+lw1pJcqpqcer/AYNUkqRdvCHJBr7c5eOcho+HBR\\nG/9/MpwO9i/kl52c+XTWCNTX0Bj6mCnU7li0eztC5yF1RKd1mAotgDe3b8QaffbF\\nksCpVKlzAgMBAAECggEAGo647jmbFNRV8MWB9s71UkEmBj2wUJfrb6L6D07QnkiQ\\nryI45KWFVWISK0CCYukbpt6Tf+6Oo54uBGxW2mWt5nLg71cQSgJghDogVD3oZoxA\\nwcE4+TcNmwgG6DmZVH+TkQkGci4VHEHS6acsiTfvV8CrIyyH1uNpCbUe5qylK5W1\\nd/hjvg3WCcNcVZ7EYu3QE0+BiKDwIlkYLD57kAyPijUvk5Hv316C9KGvERBG9mh1\\nbtrtzl+1xbqni2AhcKCox92eRq85zXkUe6waubllUfSgvbVPH4hEd3tJnirDqI33\\nxftJBK61wcHOTzRYQS2RJm1cEEvPm8VC2qN7l1AHNQKBgQDQSN9dvCZF9hR2ez/G\\np7KG/f+Vw/8JQ26G88kOlNIp2LQHsNxxVT5Ey+EEh2wzVoDnoonbqv9dxk7eekNr\\no63XXqr0EmRgVHFQQoITcqv9BKjs/HAj5oD/tSi+ho4LbHoBCdEeZA2ROOCr2n4B\\nKJ2zMaMiNmAG6xzVoKWHQWQ6XQKBgQDENtdmqvdL6IRQQCCprOyTU6joUvI6z9ne\\nxBQgJAXhh0dwTUA3CNR79kzV/YSOLOjqtTLu8qZ7rI+1D/vAEKufYvr5eMCgVey9\\nWW7EQ7/+5H+0kdxjO8whrvC1k8422bkjE7cxFkLNJNC+0VGBLUtvWGnFDhonrjnd\\n1rc8gqJWDwKBgD8v/GOJcusCjo6rMVvpACYn5GPhA/whcuSKDNLZnzCGx4cVxqqz\\nO6LPX0Jqew7QDWc4Ti5QIAyo3sBrwwxiqZiO5boJ4l2/AGli4+dWgIrP4ReUNckO\\nYtAwe13hoDIjBJhQDBr2K4+E+9PnAxcC5WS5iE4WxOcUaLj+dXklA20ZAoGAO/yY\\nNecm26omaXJxie44FYKKLRzOuXQ6I4TGslzQ/3YgPREhBLJKY+uU6gcrs1u/iaIE\\nBFFi3ISRGsXcLYfrMDtOh16HZX1fdzQUTSR5Wi/5avb87cmmStX0+U5KyTIfC75H\\nT1aC7bzHpM7RoDB803mwPHJnRKJbRpsSQgmeH7kCgYBVk5NaMB4VXa9MFakcRaGT\\npix+Y12QfyEjPTTinK2N9ySbj1fV1ehrugSQRtP2z+1iaybs++2/ue5QdnOli/I/\\nY26WBNYdL6wxpZTve77rmKebqythQE48zhAgGHioUvi4M+prs62IHuyQKVq29e6Y\\neIMFeIZifn6x+r0U2AoSnA==\\n-----END PRIVATE KEY-----\\n\",\n" +
                    "  \"client_email\": \"firebase-adminsdk-fbsvc@appbanhang-a5b4f.iam.gserviceaccount.com\",\n" +
                    "  \"client_id\": \"118095120531810137863\",\n" +
                    "  \"auth_uri\": \"https://accounts.google.com/o/oauth2/auth\",\n" +
                    "  \"token_uri\": \"https://oauth2.googleapis.com/token\",\n" +
                    "  \"auth_provider_x509_cert_url\": \"https://www.googleapis.com/oauth2/v1/certs\",\n" +
                    "  \"client_x509_cert_url\": \"https://www.googleapis.com/robot/v1/metadata/x509/firebase-adminsdk-fbsvc%40appbanhang-a5b4f.iam.gserviceaccount.com\",\n" +
                    "  \"universe_domain\": \"googleapis.com\"\n" +
                    "}\n" ; // chuỗi JSON key của bạn ở đây

            InputStream stream = new ByteArrayInputStream(jsonString.getBytes(StandardCharsets.UTF_8));
            List<String> scopes = Collections.singletonList(firebaseMessagingScope);

            GoogleCredentials googleCredentials = GoogleCredentials.fromStream(stream)
                    .createScoped(scopes);

            googleCredentials.refreshIfExpired();
            return googleCredentials.getAccessToken().getTokenValue();
        } catch (Exception e) {
            Log.e("AccessToken", "getAccessToken: " + e.getLocalizedMessage());
            return null;
        }
    }
}
