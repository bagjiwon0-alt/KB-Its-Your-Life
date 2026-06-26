package org.scoula.weather.controller;

import lombok.extern.log4j.Log4j2;
import org.scoula.weather.dto.WeatherDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Controller
@Log4j2
@RequestMapping("/weather")
@PropertySource({"classpath:/application.properties"})
public class WeatherController {

    @Value("${weather.url}")
    private String URL;

    @Value("${weather.api_key}")
    private String API_KEY;

    @Value("${weather.icon_url}")
    private String ICON_URL;

    @GetMapping({"", "/{city}"})    // Get방식으로 /weather 혹은 /weather/london 이런거 들어왔을때 여기 실행
    public String weather(@PathVariable(value= "city",required = false)String city, Model model){
        // @PathVariable(~~) :
        city = city == null ? "seoul" : city;

        RestTemplate restTemplate = new RestTemplate();
        String url = UriComponentsBuilder.fromHttpUrl(URL)  // URL: http://api.openweathermap.org/data/2.5/weather
                .queryParam("q", city)
                .queryParam("units", "metric")
                .queryParam("APPID", API_KEY)
                .queryParam("lang", "kr")
                .toUriString();

        // get + url 요청해서 dto에 넣어라
        WeatherDTO weather = restTemplate.getForObject(url,WeatherDTO.class);
        // jsp에 전달할 데이터는 Model객체 만들어서 addAttribute로 값 넣어줘서 넘김
        // 브라우저가 요청할때마다 서버는 request, response 객체를 매번 만듬
        // -> jsp를 실행ㅎ시켜서 응답때까지 서버에 있다가 사라짐
        //      ->컨트롤러가 forward하면서 jsp를 부르는데,
        //        이때 tomcat이 생성한 request객체와 response객체를 함께 전달
        // model속성으로 지정하면 request객체에 속성으로 붙어서 jsp까지 전달됨.
        String iconUrl = ICON_URL.formatted(weather.getWeather().get(0).getIcon());


        System.out.println("변환된 dto내용" + weather);
        model.addAttribute("city", city);
        model.addAttribute("weather",weather);
        model.addAttribute("iconUrl",iconUrl);



        return "weather/today";     // /WEB-INF/views/weather/today.jsp
    }



}

