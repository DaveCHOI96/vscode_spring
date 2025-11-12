package springjdbc_exam.dao;

import java.util.List;

import springjdbc_exam.model.Todo;

public interface TodoDao {
	
public default List<Todo> listTodo() {return null;}
	
	public default Todo getTodo(int todoId) {return null;}
	
	public default int insertTodo(Todo todo) {return 0;}
	
	public default int updatetTodo(Todo todo) {return 0;}
	
	public default int deleteTodo(int todoId) {return 0;}

}
