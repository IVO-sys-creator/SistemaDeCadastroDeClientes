package model;

public class Cliente {
	private int id;
	private String nome;
	private String email;
	private String telefone;
	private String cpf;
	
	
	public Cliente() {}
	
	public Cliente(int id, String nome, String email, String telefone, String cpf) {
		this.id = id;
		this.nome = nome;
		this.email = email;
		this.telefone = telefone;
		this.cpf = cpf;
	}
	
	public int getId() { return id; }
	public String getNome() { return nome; }
	public String getEmail() { return email; }
	public String getTelefone() { return telefone; }
	public String getCpf() { return cpf; }
	
	public void setId(int id) { this.id = id; }
	public void setNome(String nome) { this.nome = nome; }
	public void setEmail(String email) { this.email = email; }
	public void setTelefone(String telefone) { this.telefone = telefone; }
	public void setCpf(String cpf) { this.cpf = cpf; }

}
