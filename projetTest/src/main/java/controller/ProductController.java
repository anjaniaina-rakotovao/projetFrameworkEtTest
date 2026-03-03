package controller;
import annotation.AnnotationController;
import annotation.AnnotationUrl;

@AnnotationController(annotationName =  "/products")
public class ProductController {
    @AnnotationUrl(url = "/list")
    public String listProducts() {
        return "<h1>Liste de produits de retour des list produits. La méthode retourne des string</h1>";
    }

    @AnnotationUrl(url = "/favorites")
    public void favoritesProducts() {
        // Logic to list favorite products
    }

    
    @AnnotationUrl(url = "/show/{id}")
    public String showDetails() {
        return "methode vers showDetails products marche";
    }

    
}
