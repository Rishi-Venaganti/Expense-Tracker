package com.expense.mapper;

import com.expense.dto.CategoryDto;
import com.expense.dto.ExpenseDto;
import com.expense.entity.Category;
import com.expense.entity.Expense;

public class ExpenseMapper {
	

	public static ExpenseDto mapToExpenseDto(Expense expense){
        return new ExpenseDto(
                expense.getId(),
                expense.getAmount(),
                expense.getExpenseDate(),
                new CategoryDto(
                        expense.getCategory().getId(),
                        expense.getCategory().getName()
                )
        );
    }
	
	public static Expense mapToExpense(ExpenseDto expenseDto) {
		
		Category category = new Category();
		category.setId(expenseDto.categoryDto().id());
		category.setName(expenseDto.categoryDto().name());
		
		return new Expense(
				expenseDto.id(),
				expenseDto.amount(),
				expenseDto.expenseDate(),
				category
				);

	}

}
