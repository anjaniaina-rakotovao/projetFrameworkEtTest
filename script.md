Mon projet ci présent présente les codes source d'une framework, toutes les méthodes seront implémentés dans le frameWork, le framework servira justement à utiliser seulement comme utilisation du framework , sans aucune méhode mais juste l'utilisation du framework comme si j'utilisais le framework comme springboot, 

dans mon framework je veux que tu implante une méthodes, si l'argument du fonction dans le controller du projetTest soit map<String, Object> ou un hashmap, on vérifie si il retourne un string donc on retourne le string, donc les name des request et les valeurs de request sera ajouté dans le map, le key sera ke name du request et le value la valeur, ce map pourra être utilisé dans les autres fonction ou appleler une autre fonction comme save

dans le même méthode je veux que aussi au cas ou ce n'est pas hashMap mais un objet, si l'argupment du fonction dans le controleller soit un objet on peut faire de même que comme le map, mais les valeurs venant de request ou formulaire sera introduit dans les attributs , l'attribut sera les name de request et le valeurs des atttribut sera les valeurs des request(dans les request des jsp ), alors cela créera une objet que l'on pourra utiliser dans d'autres fonction en utilsant les attributs


si possible dans le projet test créée un fonction save de departement et au autre save de pesronne, l'autre utilisera hashmap et l'autre utilisera object


enfin crée un annotation de méthode @json, si le frontselvelt le voit, il ne retourena plus des modelVue ou string mais retournera les données en tant que json

met aussi un exemple pour ça