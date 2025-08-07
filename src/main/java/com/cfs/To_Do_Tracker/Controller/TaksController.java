package com.cfs.To_Do_Tracker.Controller;

import com.cfs.To_Do_Tracker.Model.Tasks;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/tasks")
public class TaksController {
    private Map<Integer,Tasks> taskDb = new HashMap<>();

    @GetMapping
    public ResponseEntity<List<Tasks>> getTasks(){
        return ResponseEntity.ok(new ArrayList<>(taskDb.values()));
    }
    @GetMapping("/due-Before/{date}")
    public ResponseEntity<List<Tasks>> getBeforeDue(@PathVariable("date") @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate date){
        List<Tasks> filttered = taskDb.values().stream().filter(tasks -> tasks.getDueDate() != null && tasks.getDueDate().isBefore(date)).collect(Collectors.toList());
     return ResponseEntity.ok(filttered);
    }

     @PostMapping
    public ResponseEntity<Tasks> changeTask(@RequestBody Tasks task){
        taskDb.put(task.getId(),task);
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }
     @PutMapping("/{id}")
    public ResponseEntity<Void> putmMapping(@PathVariable int id,@RequestBody Tasks task){
        Tasks existing = taskDb.get(id);
        if(existing == null){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }
        taskDb.put(id,task);
        return ResponseEntity.status(HttpStatus.CREATED).build();
       }
        @PatchMapping("/{id}/status")
       public ResponseEntity<Tasks> updateStatus(@PathVariable int id,@RequestBody String newStatus){
        Tasks task = taskDb.get(id);
        if(task == null)
            return ResponseEntity.notFound().build();
        task.setStatus(newStatus);
        taskDb.put(id,task);
        return ResponseEntity.ok(task);
       }
       @DeleteMapping("/{id}")
    public ResponseEntity<Tasks> delete(@PathVariable int id){
        Tasks existing = taskDb.remove(id);
        if(existing == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
       }

}
