package controller;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import Entity.Departement;
import annotation.AnnotationController;
import annotation.AnnotationUrl;
import annotation.GetMapping;
import annotation.Json;
import annotation.PostMapping;
import annotation.RequestParam;
import methods.ModelVue;

@AnnotationController (annotationName =  "/dept")
public class DeptController {


    @GetMapping
    @AnnotationUrl (url = "/get")
    public ModelVue FormulaireDept() {
        ModelVue mv = new ModelVue("FormDept");
        return mv;
    }

    @PostMapping
    @AnnotationUrl (url = "/get")
    public String getVar2(@RequestParam("nom") Map<String, Object> nomMap, @RequestParam("age") Map<String, Object> ageMap) {
        return "Nom: " + nomMap.get("nom") + ", Age: " + ageMap.get("age");
    }

    @PostMapping
    @AnnotationUrl(url = "/saveMap")
    @Json
    public Map<String, Object> saveDeptMap(Map<String, Object> params) {
        return params;
    }

    @PostMapping
    @AnnotationUrl(url = "/saveMapView")
    public ModelVue saveDeptMapView(Map<String, Object> params) {
        return showResults();
    }

    @GetMapping
    @AnnotationUrl(url = "/results")
    public ModelVue showResults() {
        return new ModelVue("showResults");
    }

    @PostMapping
    @AnnotationUrl(url = "/saveObj")
    public Departement saveDeptObj(Departement dept) {
        return dept;
    }

    @PostMapping
    @AnnotationUrl(url = "/saveObjView")
    public String saveDeptObjView(Departement dept) {
        StringBuilder sb = new StringBuilder();
        sb.append("<h2>Departement reçu (vue HTML)</h2>");
        sb.append("<ul>");
        sb.append("<li><strong>name</strong> = ").append(dept.getName()).append("</li>");
        sb.append("<li><strong>location</strong> = ").append(dept.getLocation()).append("</li>");
        sb.append("</ul>");
        return sb.toString();
    }

    @GetMapping
    @AnnotationUrl(url = "/depts")
    @Json
    public List<Departement> listDepts() {
        List<Departement> list = new ArrayList<>();
        list.add(new Departement("Informatique", "Bâtiment A"));
        list.add(new Departement("Ressources Humaines", "Bâtiment B"));
        return list;
    }


}