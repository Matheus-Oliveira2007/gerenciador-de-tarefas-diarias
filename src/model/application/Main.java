package model.application;


import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import model.entities.Task;
import model.entities.TaskManeger;
import model.enums.TaskStatus;

public class Main {

	public static void main(String[] args) {
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		TaskManeger gerenciador = new TaskManeger();
		LocalDateTime dateTime = LocalDateTime.now();
		gerenciador.adicionarTarefa(new Task(1, "Lição de casa", null, TaskStatus.PENDENTE,dateTime));
		System.out.println(gerenciador.getList());
	}

}
