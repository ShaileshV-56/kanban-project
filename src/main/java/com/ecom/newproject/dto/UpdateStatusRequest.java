package com.ecom.newproject.dto;

import com.ecom.newproject.entity.TaskStatus;
import jakarta.validation.constraints.NotNull;

public record UpdateStatusRequest (@NotNull TaskStatus status){
}
