/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projetomaioridade;
import java.util.Scanner;
/**
 *
 * @author Aluno
 */
public class PromoçãoLoja {
    
    public static void main(String[] args) {
    
        Scanner leitor = new Scanner(System.in);
        System.out.println("Qual o valor da compra");
        double valor = leitor.nextDouble();
        if (valor > 200 ) {
        double desconto = valor * 0.10;
        double valorfinal = valor - desconto;
      System.out.println("Valor com desconto: " + valorfinal);
        } else {   
      System.out.println("Valor da compra:" + valor);                   
        }
    }
 }
    
    

