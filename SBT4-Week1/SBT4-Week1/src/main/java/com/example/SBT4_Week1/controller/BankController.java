package com.example.SBT4_Week1.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RestControllerAdvice
@RequestMapping("/api/v1")
@Tag(name = "Bank Controller", description = "APIs for Bank Customer Management")
public class BankController {

    List<String> customers = new ArrayList<>();

    @Operation(summary = "Get All Customers", description = "Retrieve a list of all bank customers")
    @GetMapping("/customers")
    public List<String> getCustomers(){
        return this.customers;
    }

    @ApiResponse(responseCode = "200", content = {@Content(mediaType = "application/text")})
    @PostMapping("/customers")
    public String addCustomer(@RequestBody String cust){
        this.customers.add(cust);
        return "Customer Added Successfully";
    }

    @PutMapping("/customers/{index}")
    public String updateCustomer(@Parameter @PathVariable int index, @RequestBody String cust){
        if(this.customers.get(index) == null){
            return "Customer not found at index: " + index;
        } else {
            this.customers.set(index, cust);
            return "Customer Updated Successfully";
        }
    }

    @DeleteMapping("/customers/delete")
    public String deleteCustomer(@RequestParam int index){
        if(this.customers.get(index) == null){
           return "Customer not found at index: " + index;
        } else {
            this.customers.remove(index);
            return "Customer Deleted Successfully";
        }
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleException(Exception e){
        return ResponseEntity.status(500).body("Error Occurred: " + e.getMessage());
    }

}
