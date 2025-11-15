package com.BMI.services;

import java.math.BigDecimal;
import java.math.RoundingMode;

import org.springframework.stereotype.Service;

import com.BMI.DTOs.UserRequestDto;
import com.BMI.DTOs.UserResponseDto;

@Service
public class BmiService {

    public UserResponseDto calculateBmi(UserRequestDto userRequestDto) {
        Double total_height = userRequestDto.getHeightCm() / 100;
        total_height = total_height * total_height;
        Double total_weight = userRequestDto.getWeightKg();
        Double bmi = total_weight / total_height;
        bmi = new BigDecimal(bmi).setScale(2, RoundingMode.HALF_UP).doubleValue();

        if (bmi < 18.5) {
            return new UserResponseDto().setBmivalue(bmi)
                    .setBmicatrgory("Underweight");
        } else if (bmi > 18.5 && bmi <= 24.9) {
            return new UserResponseDto().setBmivalue(bmi)
                    .setBmicatrgory("Normal");
        } else if (bmi > 24.9 && bmi <= 29.9) {
            return new UserResponseDto().setBmivalue(bmi)
                    .setBmicatrgory("OverWeight");
        }
        return new UserResponseDto().setBmivalue(bmi)
                .setBmicatrgory("Obese");

    }

}
