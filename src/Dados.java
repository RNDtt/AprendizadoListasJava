
public class Dados implements Comparable <Dados> {
	//constructor Jva lembrar como fazer
	private String nome;
	private String genero;
	private String curso;
	private Double nota;
	
	public Dados(String nome,  String genero,String curso, Double nota) {
			// instancias
			this.nome = nome;
			this.genero = genero;
			this.curso = curso;
			this.nota = nota;		
	}


	public String getNome() {
		return nome;
	}


	public void setNome(String nome) {
		this.nome = nome;
	}


	public String getGenero() {
		return genero;
	}


	public void setGenero(String genero) {
		this.genero = genero;
	}


	public String getCurso() {
		return curso;
	}


	public void setCurso(String curso) {
		this.curso = curso;
	}


	public Double getNota() {
		return nota;
	}


	public void setNota(Double nota) {
		this.nota = nota;
	}


	@Override
	public String toString() {
		return "Dados => nome=" + nome + ", genero=" + genero + ", curso=" + curso + ", nota=" + nota + "";
	}



}
