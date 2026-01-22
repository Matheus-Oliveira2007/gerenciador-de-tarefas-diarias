package model.entities;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;

import model.enums.TaskStatus;

public class Task {
	private Integer id;
	private String titulo;
	private String descricao;
	private TaskStatus status;
	private LocalDateTime dataCriacao;
	
	private static DateTimeFormatter fmt =  DateTimeFormatter.ofPattern("dd/MM/yyyy");

	public Task() {
	}

	public Task(Integer id, String titulo, String descricao, TaskStatus status, LocalDateTime dataCriacao) {
		this.id = id;
		this.titulo = titulo;
		this.descricao = descricao;
		this.status = status;
		this.dataCriacao = dataCriacao;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public TaskStatus getStatus() {
		return status;
	}

	public void setStatus(TaskStatus status) {
		this.status = status;
	}

	public LocalDateTime getDataCriacao() {
		return dataCriacao;
	}

	public void setDataCriacao(LocalDateTime dataCriacao) {
		this.dataCriacao = dataCriacao;
	}
	
	@Override
	public String toString() {
		return "Task [id=" + id + ", titulo=" + titulo + ", descricao=" + descricao + ", status=" + status
				+ ", dataCriacao=" + dataCriacao.format(fmt) + "]";
	}
	
}
