package com.semillero.semillero.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.semillero.semillero.dto.TaskResponseDto;
import com.semillero.semillero.models.TaskEntity;

public interface ITaskRepository extends JpaRepository<TaskEntity, Long> {

    @Query("SELECT t FROM TaskEntity t WHERE t.state.idState = :idState")
    List<TaskEntity> findByStateIdState (@Param("idState") Long idState);


    @Query(
        """
        SELECT new com.semillero.semillero.dto.TaskResponseDto(t.idTask, t.taskTitle, t.taskDescription, s.idState, s.stateDescription, t.userId, t.createdAt, t.updatedAt)
        FROM TaskEntity t 
        JOIN StateEntity s 
        ON t.state.idState = s.idState 
        WHERE s.idState = :idState    
        """)

    List<TaskResponseDto> findByStateIdStateOptimizado (@Param("idState") Long idState);

    

}
