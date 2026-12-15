package com.nexustech.modules.system.application.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nexustech.modules.system.application.dto.request.RequestCreateAuditLogDTO;
import com.nexustech.modules.system.application.dto.response.ResponseAuditLogDTO;
import com.nexustech.shared.exception.ResourceNotFoundException;
import com.nexustech.modules.system.application.mapper.AuditLogMapper;
import com.nexustech.modules.iam.domain.model.Account;
import com.nexustech.modules.system.domain.model.AuditLog;
import com.nexustech.modules.iam.infrastructure.repository.AccountRepository;
import com.nexustech.modules.system.infrastructure.repository.AuditLogRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;
    private final AccountRepository accountRepository;
    private final AuditLogMapper auditLogMapper;

    @Transactional
    public ResponseAuditLogDTO createAuditLog(RequestCreateAuditLogDTO request) {
        AuditLog auditLog = auditLogMapper.toAuditLog(request);

        if (request.actorAccountId() != null) {
            Account actor = accountRepository.findById(request.actorAccountId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Actor account not found with id: " + request.actorAccountId()));
            auditLog.setActorAccount(actor);
        }

        AuditLog saved = auditLogRepository.save(auditLog);
        return auditLogMapper.toResponseAuditLogDTO(saved);
    }

    @Transactional(readOnly = true)
    public List<ResponseAuditLogDTO> getAllAuditLogs() {
        return auditLogRepository.findAllByOrderByCreatedAtDesc()
                .stream()
                .map(auditLogMapper::toResponseAuditLogDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public ResponseAuditLogDTO getAuditLogById(Long id) {
        return auditLogRepository.findById(id)
                .map(auditLogMapper::toResponseAuditLogDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Audit log not found with id: " + id));
    }

    @Transactional(readOnly = true)
    public List<ResponseAuditLogDTO> getAuditLogsByActorAccountId(Long actorAccountId) {
        if (!accountRepository.existsById(actorAccountId)) {
            throw new ResourceNotFoundException("Account not found with id: " + actorAccountId);
        }
        return auditLogRepository.findByActorAccountIdOrderByCreatedAtDesc(actorAccountId)
                .stream()
                .map(auditLogMapper::toResponseAuditLogDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ResponseAuditLogDTO> getAuditLogsByEntity(String entityType, Long entityId) {
        return auditLogRepository.findByEntityTypeAndEntityIdOrderByCreatedAtDesc(entityType, entityId)
                .stream()
                .map(auditLogMapper::toResponseAuditLogDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ResponseAuditLogDTO> getAuditLogsByAction(String action) {
        return auditLogRepository.findByActionIgnoreCaseOrderByCreatedAtDesc(action)
                .stream()
                .map(auditLogMapper::toResponseAuditLogDTO)
                .toList();
    }
}
