package com.example.projection.JpaProjection.dto;

import com.example.projection.JpaProjection.entity.type.BloodGroupType;
import lombok.Data;

@Data
public class BloodGroupStats {

    private final BloodGroupType bloodGroupType;
    private final Long count;
}
