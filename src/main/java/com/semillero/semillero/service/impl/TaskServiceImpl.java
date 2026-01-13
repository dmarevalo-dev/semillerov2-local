package com.semillero.semillero.service.impl;
 
import java.util.List;
 
import org.springframework.stereotype.Service;
 
import com.semillero.semillero.dto.TaskRequestDto;
import com.semillero.semillero.dto.TaskResponseDto;
import com.semillero.semillero.exception.BadRequestException;
import com.semillero.semillero.exception.ResourceNotFoundException;
import com.semillero.semillero.mappers.TaskMapper;
import com.semillero.semillero.models.TaskEntity;
import com.semillero.semillero.repository.IStateRepository;
import com.semillero.semillero.repository.ITaskRepository;
import com.semillero.semillero.service.ITaskService;
 
import lombok.RequiredArgsConstructor;
 
@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements ITaskService {
 
    private final ITaskRepository iTaskRepository;
    private final TaskMapper taskMapper;
    private final IStateRepository stateRepository;
 
    @Override
    public TaskResponseDto save(TaskRequestDto taskRequestDto) {
        
        var state = stateRepository.findById(taskRequestDto.getIdState());
        if (!state.isPresent()) {
            throw new BadRequestException(
                "No se puede crear la tarea. El State con id " + taskRequestDto.getIdState() + " no existe"
            );
        }
 
        TaskEntity taskEntity = taskMapper.toEntity(taskRequestDto);
        taskEntity.setState(state.get());
        
        TaskEntity savedEntity = iTaskRepository.save(taskEntity);
        return taskMapper.toDto(savedEntity);
    }



    @Override
    public TaskResponseDto update(Long id, TaskRequestDto requestDto) {

        TaskEntity existing = getById(id);
                if (requestDto.getIdState() != null) {
            if (existing.getState() == null || !requestDto.getIdState().equals(existing.getState().getIdState())) {
                var state = stateRepository.findById(requestDto.getIdState());
                if (!state.isPresent()) {
                    throw new BadRequestException(
                        "No se puede actualizar la tarea. El State con id " + requestDto.getIdState() + " no existe"
                    );
                }
                existing.setState(state.get());
            }
        }
        
        if (requestDto.getTaskTitle() != null) {
            existing.setTaskTitle(requestDto.getTaskTitle());
        }
        if (requestDto.getTaskDescription() != null) {
            existing.setTaskDescription(requestDto.getTaskDescription());
        }
        if (requestDto.getUserId() != null) {
            existing.setUserId(requestDto.getUserId());
        }
        
        TaskEntity updatedEntity = iTaskRepository.save(existing);
        return taskMapper.toDto(updatedEntity);
    }

    @Override
    public TaskResponseDto findById(Long id) {
        TaskEntity entity = getById(id);
        return taskMapper.toDto(entity);
    }

    @Override
    public TaskResponseDto delete(Long id) {
        TaskEntity existing = getById(id);
        
        iTaskRepository.deleteById(id);
        return taskMapper.toDto(existing);
    }

    @Override
    public List<TaskResponseDto> getAllTasksDto() {
        List<TaskEntity> tasks = iTaskRepository.findAll();
        return taskMapper.toDtoList(tasks);
    }
 
    private TaskEntity getById(Long id) {
        return iTaskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("La Tarea con id " + id + " no existe"));
    }

    @Override
    public List<TaskResponseDto> findByStateIdState(Long idState) {
        List<TaskEntity> tasks = iTaskRepository.findByStateIdState(idState);
        return taskMapper.toDtoList(tasks);
    }



    @Override
    public List<TaskResponseDto> findByStateIdStateOptimizado(Long idState) {
        return iTaskRepository.findByStateIdStateOptimizado(idState);
    }
    
}