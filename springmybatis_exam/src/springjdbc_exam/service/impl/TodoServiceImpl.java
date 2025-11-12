package springjdbc_exam.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import springjdbc_exam.dao.TodoDao;
import springjdbc_exam.model.Todo;
import springjdbc_exam.service.TodoService;

@Service("todoService")
public class TodoServiceImpl implements TodoService {
	
	@Autowired
	private TodoDao todoDao;
	
	@Override
	public List<Todo> listTodo() {
		return todoDao.listTodo();
	}
	
	@Override
	public Todo getTodo(int todoId) {
		return todoDao.getTodo(todoId);
	}
	
	@Override
	public int insertTodo(Todo todo) {
		return todoDao.insertTodo(todo);
	}
	
	@Override
	public int updatetTodo(Todo todo) {
		return todoDao.updatetTodo(todo);
	}
	
	@Override
	public int deleteTodo(int todoId) {
		return todoDao.deleteTodo(todoId);
	}
	
	

}
