package com.compliance.platform.compliance.platform.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.Setter;

@Entity
@Setter
public class FdaEnforcement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100)
    private String recallNumber;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String productDescription;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String reasonForRecall;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String distributionPattern;

    private String recallInitiationDate;
    
}
