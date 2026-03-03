<!doctype html>
<html lang="fr">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width,initial-scale=1" />
    <title>Save Object Form</title>
</head>
<body>
<h2>Save Object (POST /dept/saveObj)</h2>
<form id="objForm" method="post" action="${pageContext.request.contextPath}/dept/saveObj">
    <label for="name">Name</label>
    <input type="text" id="name" name="name" />
    <br/>
    <label for="location">Location</label>
    <input type="text" id="location" name="location" />
    <br/>
    <input type="submit" value="Send as JSON (saveObj)" />
    <input type="submit" formmethod="post" formaction="${pageContext.request.contextPath}/dept/saveObjView" value="Send as View (saveObjView)" />
</form>
</body>
</html>