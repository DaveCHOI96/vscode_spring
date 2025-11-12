package springmvc.person.conf;

import java.util.Collections;

import javax.servlet.ServletContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.paths.RelativePathProvider;
import springfox.documentation.spring.web.plugins.Docket;

@Configuration
@springfox.documentation.swagger2.annotations.EnableSwagger2
public class SwaggerConfig {

  @Autowired
  private ServletContext servletContext;

  @Bean
  public Docket api() {
    return new Docket(DocumentationType.SWAGGER_2)
        .pathProvider(new RelativePathProvider(servletContext) {
          @Override
          public String getApplicationBasePath() {
            String ctx = servletContext.getContextPath();
            return ctx;
          }
        })
        .select()
        .apis(RequestHandlerSelectors.basePackage("springmvc"))
        .paths(PathSelectors.any())
        .build()
        .apiInfo(new ApiInfo(
            "springmvc3 API 문서",
            "springmvc3 REST API 명세서",
            "1.0.0",
            "Terms of service",
            new Contact("Your Name", "https://example.com", "you@example.com"),
            "Apache 2.0", "https://www.apache.org/licenses/LICENSE-2.0",
            Collections.emptyList()
        ));
  }
}
