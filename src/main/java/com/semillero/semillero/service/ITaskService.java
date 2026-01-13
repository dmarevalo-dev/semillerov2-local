package com.semillero.semillero.service;
 
import java.util.List;
 
import com.semillero.semillero.commons.ICrudCommonsDto;
import com.semillero.semillero.dto.TaskRequestDto;
import com.semillero.semillero.dto.TaskResponseDto;
 
public interface ITaskService extends ICrudCommonsDto<TaskRequestDto, TaskResponseDto, Long> {
 
    List<TaskResponseDto> getAllTasksDto();

    List<TaskResponseDto> findByStateIdState(Long idState);
     List<TaskResponseDto> findByStateIdStateOptimizado(Long idState);

}