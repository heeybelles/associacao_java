package br.edu.fatecpg.associacao.model;

public class Compra {
   private String prod;
   private double valor;
   
   public Compra(String prod, double valor) {
	super();
	this.prod = prod;
	this.valor = valor;
   }

   public String finalizar(Cupom cupom) {
	   
	   return "Compra realizada, "+
       "Valor do produto: " + (this.valor - cupom.getValor());
   }
   
   @Override
   public String toString() {
	return "Compra [prod=" + prod + ", valor=" + valor + "]";
   }
   
   
   
   
}
