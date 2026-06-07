package com.re.session20_bai4.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CertificateRequest {

    private String studentName;

    private String courseTitle;
}
