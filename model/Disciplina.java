package br.edu.fatecpg.associacao.model;

public class Disciplina {
    private String nome;
    private String curso;
    private String anoSemestre;
    private Aluno aluno;
    
	public Disciplina(String nome, String curso, String anoSemestre, Aluno aluno) {
		super();
		this.nome = nome;
		this.curso = curso;
		this.anoSemestre = anoSemestre;
		this.aluno = aluno;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCurso() {
		return curso;
	}

	public void setCurso(String curso) {
		this.curso = curso;
	}

	public String getAnoSemestre() {
		return anoSemestre;
	}

	public void setAnoSemestre(String anoSemestre) {
		this.anoSemestre = anoSemestre;
	}

	public Aluno getAluno() {
		return aluno;
	}

	public void setAluno(Aluno aluno) {
		this.aluno = aluno;
	}

	@Override
	public String toString() {
		return "Disciplina [nome=" + nome + ", curso=" + curso + ", anoSemestre=" + anoSemestre + ", aluno=" + aluno
				+ "]";
	}
	
	
    
    
}
