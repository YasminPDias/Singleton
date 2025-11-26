package model;

public class ConfiguradorDaSala {
	
 private static ConfiguradorDaSala instanciaUnica;
 
 private String temaPadrao = "Claro";

 private ConfiguradorDaSala() {
     System.out.println("Configurações da sala carregadas pela PRIMEIRA vez.");
 }
 
 public static ConfiguradorDaSala getInstance() {

     if (instanciaUnica == null) {
         instanciaUnica = new ConfiguradorDaSala();
     }
     return instanciaUnica;
 }

 public String getTemaPadrao() {
     return temaPadrao;
 }

 public void setTemaPadrao(String novoTema) {
     this.temaPadrao = novoTema;
 }
}
