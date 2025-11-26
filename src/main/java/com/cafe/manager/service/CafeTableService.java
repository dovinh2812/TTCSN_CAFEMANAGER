/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cafe.manager.service;

// package: com.cafe.manager.service

import com.cafe.manager.dto.CafeTableDTO;
import java.util.List;

public interface CafeTableService {
    List<CafeTableDTO> findAll();
    CafeTableDTO findById(Long id);
    CafeTableDTO create(CafeTableDTO dto);
    CafeTableDTO update(Long id, CafeTableDTO dto);
    void delete(Long id);
}

