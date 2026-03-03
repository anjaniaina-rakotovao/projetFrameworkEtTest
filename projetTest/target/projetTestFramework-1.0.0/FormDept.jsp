

<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <meta content="width=device-width,initial-scale=1" name="viewport" />
    <title>Formulaire</title>
</head>
<body>
    <form id="deptForm" method="post" action="http://localhost:8081/projetTestFramework-1.0.0/dept/get">
        <label for="departement">Ajouter un profil</label>
        <label for="departement">Departement</label>
        <input type="text" id="departement" name="nom" />
        <br/>
        <label for="age">Age</label>
        <input type="text" id="age" name="age" />
        <input type="submit" value="save" />
    </form>

</body>
</html>
