/*
 * Classe que representa um produto. 
 * A única modificação permitida é a criação de um novo método construtor, a fim de 
 * atender ao solicitado no enunciado. 
 * Demais modificações nessa classe NÃO DEVEM ser realizadas.
 * 
*/

class Produto {
	
	private String nome;
	private float pCompra;
	private float pVenda;
	
	public Produto (String nome, float pCompra) {
		
		setNome(nome);
		setPCompra(pCompra);
		pVenda = pCompra * 1.5f;
		
	}
	
	public void setNome (String nome) {
		
		if (nome.length() > 5){
			this.nome = nome; // atribui o nome se for válido
		} else {
			System.out.printf("Nome de produto inválido \n"); // mensagem de erro
		}
		
	}
	
	public String getNome() {
		return nome;
	}
	
	public void setPCompra (float pCompra) {
		
		if (pCompra > 0){
			this.pCompra = pCompra; 
		} else {
			System.out.printf("Preço de compra inválido \n"); 
		}
	}
	
	public float getPCompra () {
		return pCompra;
	}
	
	public void setPVenda (float pVenda) {
		
		if (pVenda > 0){
			this.pVenda = pVenda; 
		} else {
			System.out.printf("Preço de venda inválido \n"); 
		}
	}
	
	public float setPVenda () {
		return pVenda;
	}
		
	
	public String toString() {
		return "Produto: " + nome + 
			   "\nPreço custo R$: " + pCompra + 
			   "\nPreço venda: R$ " + pVenda + 
			   "\n-----\n"; 
	}
	

	public static void main (String args[]) {
		
		Produto p1 = new Produto("Doritos 210g", 6.99f);
		Produto p2 = new Produto("Pepsi 1L retornável", 3.89f);

		p1.setNome("Doritos 190g");
		p1.setPCompra(7.55f);
		p1.setPVenda(12.99f);

		System.out.printf(p1.toString());
		System.out.printf(p2.toString());
	}
	
}

