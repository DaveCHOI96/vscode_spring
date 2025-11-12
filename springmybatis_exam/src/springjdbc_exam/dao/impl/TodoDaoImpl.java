package springjdbc_exam.dao.impl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import springjdbc_exam.dao.TodoDao;
import springjdbc_exam.model.Todo;

@Repository("todoDao")
public class TodoDaoImpl implements TodoDao {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	@Override
	public List<Todo> listTodo() {
		String sql=" select * from todo order todoid by desc";
		return jdbcTemplate.query(sql, new RowMapper<Todo>() {
			@Override
			public Todo mapRow(ResultSet rs, int rowNum) throws SQLException {
				Todo todo = new Todo();
				todo.setTodoId(rs.getInt("todoId"));
				todo.setTodoContent(rs.getString("todoContent"));
				todo.setTodoRegDate(rs.getDate("todoRegDate"));
				todo.setTodoCompleted(rs.getBoolean("todoCompleted"));
				return todo;
			}
		});
	}
	
	@Override
	public Todo getTodo(int todoId) {
		String sql=" select * from todo where todoid=?";
		return jdbcTemplate.queryForObject(sql, new RowMapper<Todo>() {
			@Override
			public Todo mapRow(ResultSet rs, int rowNum) throws SQLException {
				Todo todo = new Todo();
				todo.setTodoId(rs.getInt("todoId"));
				todo.setTodoContent(rs.getString("todoContent"));
				todo.setTodoRegDate(rs.getDate("todoRegDate"));
				todo.setTodoCompleted(rs.getBoolean("todoCompleted"));
				return todo;
			}
		});
	}
	
	@Override
	public int insertTodo(Todo todo) {
		String sql=" insert into todo values(seq_todo.nextval, ?, systimestamp, 'N') ";
		return jdbcTemplate.update(sql, todo.getTodoContent());
	}
	
	@Override
	public int updatetTodo(Todo todo) {
		String sql=" update todo set todocontent=?, todocompleted='Y' where todoid=?";
		return jdbcTemplate.update(sql, todo.getTodoContent(), todo.getTodoId());
	}
	
	@Override
	public int deleteTodo(int todoId) {
		String sql=" delete todo where todoid=?";
		return TodoDao.super.deleteTodo(todoId);
	}
	
	

}
