package controller;

import java.rmi.UnexpectedException;

import model.Pilha;

public class HistoricoController {

	public HistoricoController() {
		super();
	}
	
	public void inserirEndereco(Pilha p, String url)throws Exception{
		
		if(url.startsWith("https://") || (url.startsWith("http://"))) {
			
			if(((url.endsWith(".com")) || (url.endsWith(".co.uk")) || (url.endsWith(".com.br"))) && (url.contains("www")) ) {
				p.push(url);
			}else {
				System.err.println("endereco invalido");
			}
		}else {
			System.err.println("endereco invalido");
		}
		
	}
	
	public void removerEndereco(Pilha p)throws Exception{
		
		if(p.tamanho() > 1) {
			String pop = p.pop();
			System.out.println("Endereco removido: " + pop);
		}else {
			System.err.println("1 ou menos enderecos dentro do historico");
		}
		
	}
	
	public void consultaEndereco(Pilha p) {
		
		try {
			System.out.println("Ultimo endereco: " + p.top());
		}catch(Exception e) {
			System.err.println("Nao possui enderecos no historico");
		}
	}
	
	
}
