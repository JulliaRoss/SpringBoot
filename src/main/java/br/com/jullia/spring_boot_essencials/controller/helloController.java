package br.com.jullia.spring_boot_essencials.controller;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/v1/hello")
public class helloController {

    @GetMapping ("/{id}")
    public ResponseEntity<String> get( @PathVariable String id ){
        return new ResponseEntity<>("hello world " + id, HttpStatus.OK);
    }


    @GetMapping
    public ResponseEntity<String> get2(@RequestParam (required = false)String name){
        return new ResponseEntity<>("hello world" + name, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> hellopost( @RequestBody String name){
        return new ResponseEntity<>("hello world post" + name, HttpStatus.CREATED);
    }

}
