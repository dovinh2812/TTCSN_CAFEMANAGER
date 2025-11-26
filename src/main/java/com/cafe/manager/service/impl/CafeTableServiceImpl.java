package com.cafe.manager.service.impl;

import com.cafe.manager.dto.CafeTableDTO;
import com.cafe.manager.entity.CafeTable;
import com.cafe.manager.repository.CafeTableRepository;
import com.cafe.manager.service.CafeTableService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class CafeTableServiceImpl implements CafeTableService {

    private final CafeTableRepository repo;

    public CafeTableServiceImpl(CafeTableRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<CafeTableDTO> findAll() {
        return repo.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CafeTableDTO findById(Long id) {
        CafeTable t = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bàn"));
        return toDto(t);
    }

    @Override
    public CafeTableDTO create(CafeTableDTO dto) {
        CafeTable t = new CafeTable();
        apply(dto, t);
        return toDto(repo.save(t));
    }

    @Override
    public CafeTableDTO update(Long id, CafeTableDTO dto) {
        CafeTable t = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bàn"));
        apply(dto, t);
        return toDto(repo.save(t));
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    private CafeTableDTO toDto(CafeTable t) {
        CafeTableDTO dto = new CafeTableDTO();
        dto.setId(t.getId());
        dto.setTableName(t.getTableName());
        dto.setArea(t.getArea());
        dto.setStatus(t.getStatus());
        dto.setCapacity(t.getCapacity());
        dto.setNote(t.getNote());
        return dto;
    }

    private void apply(CafeTableDTO dto, CafeTable t) {
        t.setTableName(dto.getTableName());
        t.setArea(dto.getArea());
        t.setStatus(dto.getStatus() != null ? dto.getStatus() : "EMPTY");
        t.setCapacity(dto.getCapacity());
        t.setNote(dto.getNote());
    }
}
