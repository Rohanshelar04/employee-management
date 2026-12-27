package com.example.ems;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;

class EmployeeServiceTest {
    private final EmployeeRepository repository = mock(EmployeeRepository.class);
    private final EmployeeService service = new EmployeeService(repository);

    @Test
    void missingEmployeeThrows() {
        when(repository.findById(1L)).thenReturn(Optional.empty());
        assertThrows(ResponseStatusException.class, () -> service.get(1L));
    }

    @Test
    void createIgnoresClientId() {
        Employee e = new Employee();
        e.setId(99L);
        when(repository.save(e)).thenReturn(e);
        assertNull(service.create(e).getId());
    }
}
