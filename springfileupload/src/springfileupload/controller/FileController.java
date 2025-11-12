package springfileupload.controller;

import java.io.File;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.Part;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import springfileupload.util.Thumbnail;

@Controller
public class FileController {

	private final ServletContext servletContext;

	public FileController(ServletContext servletContext) {
		this.servletContext = servletContext;
	}

	@GetMapping({ "/", "/upload" })
	public String form(Model model, HttpServletRequest request) {
		
		String uploadRoot = getUploadRoot();
		File root = new File(uploadRoot);
		if (!root.exists()) root.mkdirs();

		List<String> files = new ArrayList<>();
		File[] list = root.listFiles();
		if (list != null) {
			for (File f : list) {
				if (f.isFile()) {
					files.add("/uploadfiles/" + f.getName());
				}
			}
		}
		model.addAttribute("files", files);
		return "upload";
	}

	@PostMapping("/upload")
	public String upload(@RequestParam("files") List<Part> parts, Model model, HttpServletRequest request)
			throws Exception {
		String uploadRoot = getUploadRoot();
		File root = new File(uploadRoot);
		if (!root.exists()) root.mkdirs();

		List<UploadResult> results = new ArrayList<>();

		for (Part part : parts) {
			if (part == null || part.getSize() == 0)
				continue;

			String submitted = getSubmittedFileName(part);
			String ext = getExtension(submitted);
			String uuid = UUID.randomUUID().toString().replace("-", "");
			String safeName = uuid + (ext.isEmpty() ? "" : "." + ext.toLowerCase());

			Path target = Path.of(uploadRoot, safeName);
			try (InputStream in = part.getInputStream()) {
				Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
			}

			String contentType = part.getContentType();
			String thumbName = null;
			if (contentType != null && contentType.startsWith("image/")) {
				thumbName = uuid + "_thumb." + (ext.isEmpty() ? "jpg" : ext.toLowerCase());
				Path thumbTarget = Path.of(uploadRoot, thumbName);
				try {
					Thumbnail.makeThumbnail(target.toFile(), thumbTarget.toFile(), 320, 320);
				} catch (Exception e) {
					e.printStackTrace();
					thumbName = null;
				}
			}
			
			System.out.println(submitted);
			System.out.println(safeName);
			System.out.println(thumbName);

			results.add(new UploadResult(submitted, "/uploadfiles/" + safeName,
					thumbName == null ? null : "/uploadfiles/" + thumbName));
		}

		model.addAttribute("results", results);
		return "result";
	}

	private String getUploadRoot() {
		
		String fileuploadRealPath = "C:\\pub2504\\sts3_workspace\\springfileupload\\WebContent";
		
		String date = LocalDate.now().format(DateTimeFormatter.ISO_DATE);
		File dated = new File(fileuploadRealPath, "uploadfiles");
		if (!dated.exists())
			dated.mkdirs();
		return dated.getAbsolutePath();
	}

	private static String getSubmittedFileName(Part part) {
		String header = part.getHeader("content-disposition");
		if (header == null)
			return "unknown";
		for (String cd : header.split(";")) {
			cd = cd.trim();
			if (cd.startsWith("filename")) {
				String fn = cd.substring(cd.indexOf('=') + 1).trim().replace("\"", "");
				return fn.replace("\\", "/").substring(fn.lastIndexOf('/') + 1);
			}
		}
		return "unknown";
	}

	private static String getExtension(String filename) {
		int idx = filename.lastIndexOf('.');
		return (idx == -1) ? "" : filename.substring(idx + 1);
	}

	public static class UploadResult {
		public String originalName;
		public String url;
		public String thumbUrl;

		public UploadResult(String originalName, String url, String thumbUrl) {
			this.originalName = originalName;
			this.url = url;
			this.thumbUrl = thumbUrl;
		}

		public String getOriginalName() {
			return originalName;
		}

		public String getUrl() {
			return url;
		}

		public String getThumbUrl() {
			return thumbUrl;
		}
	}

}
