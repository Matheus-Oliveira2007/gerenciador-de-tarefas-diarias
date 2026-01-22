package model.entities;

import java.util.ArrayList;
import java.util.List;

public class TaskManeger {

	List<Task> list = new ArrayList<>();

	public TaskManeger() {
	}
	
	public List<Task> getList() {
		return list;
	}
	
	public void adicionarTarefa(Task tarefa) {
		list.add(tarefa);
	}
	public void removerTarefa(Task tarefa) {
		list.remove(tarefa);
	}
	
}
