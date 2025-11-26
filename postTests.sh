curl -H "Content-Type: application/json" -d '{"title":"Deltarune","subject":"Noelle"}' localhost:8080/tests
curl localhost:8080/tests
curl -X POST -H "Content-Type: application/json" -d '{"textDesc":"Are You Gae?","answer":"yes","choices":["Yes","No","Maybe"],"testId":1}' localhost:8080/questions
curl localhost:8080/tests
