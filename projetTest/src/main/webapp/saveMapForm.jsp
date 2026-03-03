<!doctype html>
<html lang="fr">
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width,initial-scale=1" />
    <title>Save Map Form</title>
</head>
<body>
<h2>Save Map (POST /dept/saveMap)</h2>
<form id="mapForm" method="post" action="${pageContext.request.contextPath}/dept/saveMap">
    <label for="name">Name</label>
    <input type="text" id="name" name="name" />
    <br/>
    <label for="location">Location</label>
    <input type="text" id="location" name="location" />
    <br/>
    <input type="submit" value="Send as JSON (saveMap)" />
    <input type="submit" formmethod="post" formaction="${pageContext.request.contextPath}/dept/saveMapView" value="Send as View (saveMapView)" />
</form>
</body>
</html>