// // 동기함수로 작성
// const fs = require('fs');

// const data = fs.readFileSync('./example.txt', 'utf8');
// fs.writeFileSync('./text-1.txt', data);

// 비동기 함수로 작성

const fs = require('fs');

const data = fs.readFile('./example.txt', 'utf8', (err, data) => {
  if (err) {
    console.log(err);
  }
  fs.writeFile('./text-2.txt', data, (err) => {
    if (err) {
      console.log(err);
    }
    console.log('text-2.txt is saved!');
  });
});
