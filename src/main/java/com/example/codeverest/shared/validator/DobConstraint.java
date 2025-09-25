package com.example.codeverest.shared.validator;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Target({ java.lang.annotation.ElementType.FIELD }) // Chỉ áp dụng cho các trường (fields)
@Retention(java.lang.annotation.RetentionPolicy.RUNTIME) // Giữ lại thông tin chú thích trong thời gian chạy
@Constraint(validatedBy = DobValidator.class) // Lớp validator sẽ xử lý logic kiểm tra
public @interface DobConstraint {
    // Thông điệp lỗi mặc định nếu validation thất bại
    String message() default "Invalid date of birth";

    // Độ tuổi tối thiểu
    int minAge() default 18;

    // Các thuộc tính cần thiết cho Constraint
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
