package com.itau.Java10x.model;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class Estatistica {
    private long count;
    private double sum;
    private double avg;
    private double min;
    private double max;
}
