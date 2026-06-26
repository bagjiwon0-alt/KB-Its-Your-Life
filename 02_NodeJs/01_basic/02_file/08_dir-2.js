const fs = require('fs');

if (fs.existsSync('./test2/test3/test4')) {
  console.log('디렉토리가존재합니다.');
} else {
  fs.mkdir('./test2/test3/test4', { recursive: true }, (err) => {
    if (err) {
      return console.error(err);
    }

    console.log('디렉토리를 만들었습니다.');
  });
}
