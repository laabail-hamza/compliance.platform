package com.compliance.platform.compliance.platform.Service;

import org.springframework.stereotype.Service;

import com.compliance.platform.compliance.platform.Entity.FdaEnforcement;
import com.compliance.platform.compliance.platform.Repository.FdaEnforcementRepository;
import com.fasterxml.jackson.databind.ObjectMapper;


@Service
public class FdaSyncService {

    private final FdaApiService apiService;
    private final FdaEnforcementRepository repository;
    private final ObjectMapper objectMapper;

    public FdaSyncService(FdaApiService apiService,
                          FdaEnforcementRepository repository) {
        this.apiService = apiService;
        this.repository = repository;
        this.objectMapper = new ObjectMapper();
    }

    public void sync() throws Exception {

        String json = apiService.fetchEnforcements();

        com.fasterxml.jackson.databind.JsonNode root = objectMapper.readTree(json);
        com.fasterxml.jackson.databind.JsonNode results = root.get("results");

        for (com.fasterxml.jackson.databind.JsonNode node : results) {

            FdaEnforcement entity = new FdaEnforcement();

            entity.setRecallNumber(node.get("recall_number").asText());
            entity.setProductDescription(node.get("product_description").asText());
            entity.setReasonForRecall(node.get("reason_for_recall").asText());
            entity.setDistributionPattern(node.get("distribution_pattern").asText());
            entity.setRecallInitiationDate(node.get("recall_initiation_date").asText());

            repository.save(entity);
        }
    }
}
