

function listPerson() {
  axios.get('http://localhost:8888/person/')
    .then(function(response) {
      renderList(response.data.personList);
    });
}

function renderList(personList) {
  let listHtml = "";
  for (let i=0; i<personList.length; i++) {
    listHtml += "<tr>";
    listHtml += "<td>" + personList[i].pid + "</td>";
    listHtml += "<td><a href='/html/getPerson.html?pid=" + personList[i].pid  +"'>" + personList[i].name + "</a></td>";
    listHtml += "<td>" + personList[i].age + "</td>";
    listHtml += "</tr>";
  }
  $("tbody").html(listHtml);
}

  function insertPerson() {
   axios.post('http://localhost:8888/person/',
   {
     pid: $("input[name='pid']").val(),
     name: $("input[name='name']").val(),
     age: $("input[name='age']").val()
   },
   {
     headers: {
      'Content-Type':'application/json'
     }
   }
  ).then(function() {
     location.href='/html/listPerson.html';
  });

  function getPerson(pid) {
    axios.get('http://localhost:8888/person/'+pid)
      .then(function(response) {
       const person = response.data;
       alert(person);
       $("#pid").text(person.pid);
       $("#name").text(person.name);
       $("#age").text(person.age);
      });
}

function updatePerson() {
  location.href='/html/insertPersonForm.html?isEdit=Y&pid=' + $("#pid").text();
}

function updatePersonProc(pid) {
 axios.post('http://localhost:8888/person/',
   {
     pid: pid,
     name: $("input[name='name']").val(),
     age: $("input[name='age']").val()
   },
   {
     headers: {
      'Content-Type':'application/json'
     }
   }
  ).then(function() {
     location.href='/html/listPerson.html';
  });

}

function deletePerson() {
  axios.delete('http://localhost:8888/person/'+$("#pid").text())
   .then(function(response) {
     location.href='/html/listPerson.html';
    });
   }
}