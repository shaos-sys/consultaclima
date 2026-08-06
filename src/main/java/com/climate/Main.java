package com.climate;

import java.util.Scanner;

import com.climate.services.ConsultaClimaClient;

public class Main {
  public static void main(String[] args) {
    Scanner scan = new Scanner(System.in, "CP850");

    ConsultaClimaClient consulta = new ConsultaClimaClient();
    String cidade;

    do {
      System.out.print("Informe a cidade para consultar (Ou 'n' para sair): ");
      cidade = scan.nextLine();

      if (cidade.equalsIgnoreCase("n")) {
        System.out.println("Encerrando...");
        break;
      }

      try {
        consulta.constularClima(cidade);
      } catch (Exception e) {
        System.out.println(e.getMessage());
      }

    } while (!cidade.equalsIgnoreCase("n"));

    scan.close();

  }
}