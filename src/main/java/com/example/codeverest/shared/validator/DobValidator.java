package com.example.codeverest.shared.validator;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import jakarta.validation.ConstraintValidatorContext;

public class DobValidator implements jakarta.validation.ConstraintValidator<DobConstraint, java.time.LocalDate> {
    
    private int minAge;

    @Override
    public void initialize(DobConstraint constraintAnnotation) {
        // Lấy giá trị min age từ annotation
        this.minAge = constraintAnnotation.minAge();
    }

    @Override
    public boolean isValid(LocalDate dob, ConstraintValidatorContext context) {
        // Nếu dateOfBirth là null, coi như hợp lệ (dùng @NotNull để bắt lỗi null)
        if (dob == null) {
            return true;
        }

        LocalDate today = LocalDate.now(); // Ngày hiện tại
        LocalDate earliestValidDate = today.minusYears(150); // Ngày sinh hợp lệ nhất (150 tuổi)
        
        if (dob.isAfter(today)) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("DOB_NOT_IN_FUTURE")
                   .addConstraintViolation();
            return false; // Ngày sinh trong tương lai
        }
        if (dob.isBefore(earliestValidDate)) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("DOB_TOO_OLD")
                   .addConstraintViolation();
            return false; // Quá 150 tuổi
        }

        // 2. Tính tuổi và kiểm tra với tuổi tối thiểu
        long years = ChronoUnit.YEARS.between(dob, LocalDate.now());
        if (years < minAge) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate("DOB_UNDERAGE")
                   .addConstraintViolation();
            return false; // Dưới tuổi tối thiểu
        }
        
        return true; // Hợp lệ
    }

}
