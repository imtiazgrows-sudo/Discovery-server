package com.mycapstone.mydiscovery.pojos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomerPlans
{
    String message;
    List<Plan> plans;
}
