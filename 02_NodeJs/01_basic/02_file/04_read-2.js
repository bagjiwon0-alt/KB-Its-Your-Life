// // 동기함수로 처리

// const fs = require('fs');

// const data = fs.readFileSync('./example.txt', 'utf-8');
// console.log(data);

// 비동기함수로 처리

const fs = require('fs');

const data = fs.readFile('./example.txt', 'utf-8', (err, data) => {
  if (err) {
    console.error(err);
  }
  console.log(data);
});
