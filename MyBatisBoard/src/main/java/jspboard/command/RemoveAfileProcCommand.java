package jspboard.command;

import java.io.File;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import jspboard.model.Afile;
import jspboard.service.AfileService;
import jspboard.service.impl.AfileServiceImpl;

public class RemoveAfileProcCommand implements BoardCommand {
	
	private AfileService afileService;
	
	public RemoveAfileProcCommand() {
		afileService = new AfileServiceImpl();
	}
	
	@Override
	public String process(HttpServletRequest req, HttpServletResponse res) throws Exception {
		
		int aid = req.getParameter("aid")==null ? 0 :
			Integer.parseInt(req.getParameter("aid"));
		
		int afid = req.getParameter("afid")==null ? 0 :
			Integer.parseInt(req.getParameter("afid"));
		
		
		File file = new File(afileService.getAfile(afid).getAfsfname());
		if (file!=null && file.exists()) file.delete();
		
		afileService.removeAfile(afid);
		
		res.sendRedirect("/article/modifyArticle.do?aid=" + aid);
		
		return "";
	}

}





