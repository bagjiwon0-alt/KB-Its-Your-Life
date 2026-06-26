async function getData() {
  // getData라는 비동기 함수 선언(Promise: 나중에 실행할게.)
  // async를 함수 앞에 붙이면 이 함수는 Promise를 반환하고 함수 내에서 await 사용가능
  const response = await fetch('https://jsonplaceholder.typicode.com/posts/1');

  // fetch() : 서버에 비동기 요청을 보내는 함수
  // await: 서버에서 응답이 올때까지 기다린다

  //   console.log(response);

  const data = await response.json();
  // .json(): 응답데이터 JSON -> JS 객체로 변환
  // 변환할때도 시간 걸리니까 await 사용.
  //   console.log(data);

  // 응답받은 데이터로 화면 만들기
  const td = document.querySelectorAll('#tbody1 > tr > td');
  console.log(td);
  td[0].innerHTML = data.userId; // 변수명(객체명).key값 : value 얻어오기
  //   console.log(td[0]);
  td[1].innerHTML = data.id;
  td[2].innerHTML = data.title;
}
