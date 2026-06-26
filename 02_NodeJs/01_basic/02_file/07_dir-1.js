const fs = require('fs');

if (fs.existsSync('./test')) {
  console.log('폴더가 존재합니다.');
} else {
  fs.mkdirSync('./test');
  console.log('폴더를 만들었습니다.');
}
