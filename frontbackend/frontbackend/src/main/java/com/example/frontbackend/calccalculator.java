package com.example.frontbackend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class calccalculator {
    @GetMapping("calc/add/{a}/{b}")
    /*public String calc(@PathVariable int a,@PathVariable int b){
        int c=a+b;
        return "Addition: "+c;
    }*/
    public Map<String,Object>add(@PathVariable Integer a,@PathVariable Integer b){
        return Map.of("operation","add","result",a+b);
    }
    @GetMapping("calc/sub/{a}/{b}")
    public double sub(@PathVariable int a, @PathVariable int b) {
        return a - b;
    }

    @GetMapping("calc/mul/{a}/{b}")
    public double mul(@PathVariable int a, @PathVariable int b) {
        return a * b;
    }

    @GetMapping("calc/div/{a}/{b}")
    public double div(@PathVariable int a, @PathVariable int b) {
        return a / b;
    }



    @GetMapping("calc/square/{a}")
    public double square(@PathVariable int a) {
        return Math.pow(a, 2);
    }

    @GetMapping("calc/sin/{a}")
    public String sin(@PathVariable int a) {
        return String.format("%.1f", Math.sin(Math.toRadians(a)));
    }

    @GetMapping("calc/cos/{a}")
    public String cos(@PathVariable int a) {
        return String.format("%.1f", Math.cos(Math.toRadians(a)));
    }

    @GetMapping("calc/tan/{a}")
    public String tan(@PathVariable int a) {
        return String.format("%.1f", Math.tan(Math.toRadians(a)));
    }

    @GetMapping("calc/log/{a}")
    public double log(@PathVariable int a) {
        return Math.log10(a);
    }
    @GetMapping("/spiral")
    public int[] spiral() {
        int[][] matrix = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };
        int[] arr = new int[9];
        int top = 0;
        int bottom = 3 - 1;
        int left = 0;
        int right = 3 - 1;
        int k=0;
        System.out.println("Spiral Order:");
        while(top <= bottom && left <= right) {
            for(int i = left; i <= right; i++) {
                arr[k++]=matrix[top][i];
            }
            top++;
            for(int i = top; i <= bottom; i++) {
                arr[k++]=matrix[i][right];
            }
            right--;
            if(top <= bottom) {
                for(int i = right; i >= left; i--) {
                    arr[k++]=matrix[bottom][i] ;
                }
                bottom--;
            }
            if(left <= right) {
                for(int i = bottom; i >= top; i--) {
                   arr[k++]= matrix[i][left];
                }
                left++;
            }
        }
        return arr;
    }
}
