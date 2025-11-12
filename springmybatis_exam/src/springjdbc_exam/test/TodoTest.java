package springjdbc_exam.test;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import springjdbc_exam.model.Todo;
import springjdbc_exam.service.TodoService;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = "classpath:springlayer/conf/applicationContext.xml")
public class TodoTest {
	
	@Autowired
	private ApplicationContext context;
	
	@Autowired
	private TodoService todoService;
	
	@Test
	public void testInsertTodo() {
		Todo todo = (Todo)context.getBean("todo");
		todo.setTodoContent("새로운 할일");
		assertNotNull(todoService.insertTodo(todo));
	}
	
//	@Test
//	public void testListTodo() {
//		assertNotNull(todoService.listTodo());
//	}
	
//	@Test
//	public void testGetTodo() {
//		assertNotNull(todoService.getTodo(3));
//	}	
	
//	@Test
//	public void testUpdateTodo() {
//		Todo todo = (Todo)context.getBean("todo");
//		todo.setTodoId(3);
//		todo.setTodoContent("수정된 할일");
//		todo.setTodoCompleted("Y");
//		assertTrue(todoService.updateTodo(todo)>0);
//	}
	
//	@Test
//	public void testDeleteTodo() {
//		assertTrue(todoService.deleteTodo(6)>0);
//	}

}
