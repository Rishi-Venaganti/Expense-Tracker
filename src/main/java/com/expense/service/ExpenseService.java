package com.expense.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.expense.dto.ExpenseDto;
import com.expense.entity.Category;
import com.expense.entity.Expense;
import com.expense.exception.ResourceNotFoundException;
import com.expense.mapper.ExpenseMapper;
import com.expense.repository.CategoryRepo;
import com.expense.repository.ExpenseRepo;

@Service
public class ExpenseService {
	
	private final ExpenseRepo expenseRepo;
	private final CategoryRepo categoryRepo;
	
	public ExpenseService(ExpenseRepo expenseRepo, CategoryRepo categoryRepo) {
		this.expenseRepo = expenseRepo;
		this.categoryRepo = categoryRepo;
	}
	
	public ExpenseDto save(ExpenseDto expenseDto) {
		Expense expense = ExpenseMapper.mapToExpense(expenseDto);
		
		Expense savedExpense = expenseRepo.save(expense);
		return ExpenseMapper.mapToExpenseDto(savedExpense);
	}
	
	public List<ExpenseDto> getAllExpense(){
		
		List<Expense> expenses = expenseRepo.findAll();
		
		return expenses.stream().map((expense)-> ExpenseMapper.mapToExpenseDto(expense))
				.collect(Collectors.toList());
		
	}
	
	public ExpenseDto getById(Long id) {
		Expense expense = expenseRepo.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("No Expense with given id:"+id));
		
		return ExpenseMapper.mapToExpenseDto(expense);
	}
	
	public ExpenseDto updateExpense(ExpenseDto expenseDto, Long id) {
		Expense expense = expenseRepo.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("No Expense with given id:"+ id));
		
		expense.setAmount(expenseDto.amount());
		expense.setExpenseDate(expenseDto.expenseDate());
		
		if(expenseDto.categoryDto() != null){
            Category category = categoryRepo.findById(expenseDto.categoryDto().id())
                    .orElseThrow(() -> new ResourceNotFoundException("Category not found with id:" + expenseDto.categoryDto().id()));

            expense.setCategory(category);
        }
		
		Expense Updatedexpense = expenseRepo.save(expense);
		return ExpenseMapper.mapToExpenseDto(Updatedexpense);
	}
	
	public void deleteExpense(Long id) {
		Expense expense = expenseRepo.findById(id)
				.orElseThrow(()-> new ResourceNotFoundException("No Expense with: "+id));
		
		expenseRepo.deleteById(id);
	}

}
