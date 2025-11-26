package view;

import model.ConfiguradorDaSala;

public class Main {
	    public static void main(String[] args) {
	        ConfiguradorDaSala professorConfig = ConfiguradorDaSala.getInstance();
	        System.out.println("\n[Módulo Professor]: Tema atual: " + professorConfig.getTemaPadrao());
	        
	        professorConfig.setTemaPadrao("Escuro");
	        System.out.println("[Módulo Professor]: Tema alterado para: " + professorConfig.getTemaPadrao());

	        ConfiguradorDaSala alunoConfig = ConfiguradorDaSala.getInstance();
	        System.out.println("\n[Módulo Aluno]: Tentando acessar as configurações...");
	        
	        System.out.println("[Módulo Aluno]: Tema atual é: " + alunoConfig.getTemaPadrao());

	        System.out.println("\nAs instâncias são a mesma? " + (professorConfig == alunoConfig));

	    }
	}

