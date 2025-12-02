/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/springframework/Controller.java to edit this template
 */
package org.uv.TCSWPractica05;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author carlos
 */
@RestController
@RequestMapping("/empleados")
public class ControllerEmpleados {
    
    @Autowired
    private RepositoryEmpleados repositoryEmpleados;
    
    @GetMapping()
    public List<Empleados> list(){
    return repositoryEmpleados.findAll();
    }
    
    @GetMapping("/{id}")
    public Object get(@PathVariable Long id){
    Optional<Empleados> optionalEmpleado=repositoryEmpleados.findById(id);
    if(!optionalEmpleado.isEmpty())
        return optionalEmpleado.get();
        else
            return null;
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Empleados> put(@PathVariable Long id, @RequestBody Empleados emp){
        Optional<Empleados> optionalEmpleado = repositoryEmpleados.findById(id);
        if (optionalEmpleado.isPresent()) {
        Empleados empExistente = optionalEmpleado.get();

        empExistente.setNombre(emp.getNombre());
        empExistente.setDireccion(emp.getDireccion());
        empExistente.setTelefono(emp.getTelefono());

        Empleados empActualizado = repositoryEmpleados.save(empExistente);

        return ResponseEntity.ok(empActualizado);
    } else {
        return null;
    }
    }
    
    
    @PostMapping
    public ResponseEntity<Empleados> post(@RequestBody Empleados emp){
        Empleados empNew=repositoryEmpleados.save(emp);
    return ResponseEntity.ok(empNew);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        Optional<Empleados> optionalEmpleado = repositoryEmpleados.findById(id);
         if (optionalEmpleado.isPresent()) {
        repositoryEmpleados.deleteById(id);
        return null;
    } else
    return null;
    }
    
    @ExceptionHandler(Exception.class)
    @ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR, reason = "Error message")
    public void handleError() {
    }
}
