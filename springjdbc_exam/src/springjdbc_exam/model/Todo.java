package springjdbc_exam.model;

import java.io.Serializable;
import java.sql.Date;

import org.springframework.stereotype.Component;

@Component
public class Todo implements Serializable {
	
	public static final long serialVersionUID = 24912414285741949L;
	
	private int todoId;
	private String todoContent;
	private Date todoRegDate;
	private boolean todoCompleted;
	
	public Todo() {
	}
	
	

	public Todo(int todoId, String todoContent, Date todoRegDate, boolean todoCompleted) {
		super();
		this.todoId = todoId;
		this.todoContent = todoContent;
		this.todoRegDate = todoRegDate;
		this.todoCompleted = todoCompleted;
	}



	public int getTodoId() {
		return todoId;
	}

	public void setTodoId(int todoId) {
		this.todoId = todoId;
	}

	public String getTodoContent() {
		return todoContent;
	}

	public void setTodoContent(String todoContent) {
		this.todoContent = todoContent;
	}

	public Date getTodoRegDate() {
		return todoRegDate;
	}

	public void setTodoRegDate(Date todoRegDate) {
		this.todoRegDate = todoRegDate;
	}

	public boolean isTodoCompleted() {
		return todoCompleted;
	}

	public void setTodoCompleted(boolean todoCompleted) {
		this.todoCompleted = todoCompleted;
	}

	@Override
	public String toString() {
		return "Todo [todoId=" + todoId + ", todoContent=" + todoContent + ", todoRegDate=" + todoRegDate
				+ ", todoCompleted=" + todoCompleted + "]";
	}
	
	
	

}
