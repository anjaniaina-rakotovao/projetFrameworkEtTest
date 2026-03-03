package controller;
import annotation.AnnotationController;
import annotation.AnnotationUrl;
import methods.ModelVue;



@AnnotationController(annotationName =  "/user")
public class UserController {
    @AnnotationUrl(url = "/create")
    public ModelVue createUser() {  
        ModelVue mv = new ModelVue("createUser");
        return mv;
    }
}
