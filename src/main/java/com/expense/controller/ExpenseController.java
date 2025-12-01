package com.expense.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.expense.dto.ExpenseDto;
import com.expense.service.ExpenseService;

@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {
	
	private final ExpenseService expenseService;
	
	public ExpenseController(ExpenseService expenseService) {
		this.expenseService = expenseService;
	}
	
	@GetMapping
	public ResponseEntity<List<ExpenseDto>> getAllExpenses(){
		
		List<ExpenseDto> expenses = expenseService.getAllExpense();
		return ResponseEntity.ok(expenses);
		
	}
	
	@GetMapping("{id}")
	public ResponseEntity<ExpenseDto> getById(@PathVariable Long id){
		ExpenseDto expense = expenseService.getById(id);
		return ResponseEntity.ok(expense);
		
	}
	
	@PostMapping
	public ResponseEntity<ExpenseDto> create(@RequestBody  ExpenseDto expenseDto){
		ExpenseDto expense = expenseService.save(expenseDto);
		return new ResponseEntity<>(expense, HttpStatus.CREATED);
	}
	
	@PutMapping("{id}")
	public ResponseEntity<ExpenseDto> update(@PathVariable Long id, @RequestBody ExpenseDto expenseDto){
		ExpenseDto expense = expenseService.updateExpense(expenseDto, id);
		return ResponseEntity.ok(expense);
	}
	
	@DeleteMapping("{id}")
	public ResponseEntity<String> delete(@PathVariable Long id){
		expenseService.deleteExpense(id);
		return ResponseEntity.ok("Deleted Successfully");
	}

}
