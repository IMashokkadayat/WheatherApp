A simple Spring Boot application that fetches real-time weather data from OpenWeatherMap using their REST API.
It demonstrates how to use Spring annotations (@RestController, @RequestMapping, @Autowired, @JsonProperty) and externalized configuration to build a clean, maintainable service.

✨ Features
Fetches real-time weather data from OpenWeatherMap.

Uses externalized API key and base URL via application.properties.

Supports dynamic queries for:

City name

Country

Coordinates (longitude & latitude)

Temperature (Celsius)

Humidity

Pressure

More variables available from OpenWeatherMap’s JSON response.

Clean separation of layers:

Controller → handles HTTP requests.

Service → business logic & API calls.

Response DTOs → maps JSON fields using @JsonProperty.

🛠️ Tech Stack
Java 17+

Spring Boot

RestTemplate for API calls

Jackson for JSON mapping

Lombok (optional) to reduce boilerplate

⚙️ Configuration
Add your OpenWeatherMap API key and base URL in src/main/resources/application.properties:

properties
server.port=9091

openweather.api.url=https://api.openweathermap.org/data/2.5/weather
openweather.api.key=YOUR_API_KEY
🚀 How to Run
Clone the repository:

bash
git clone https://github.com/IMashokkadayat/WheatherApp.git
cd WheatherApp
Add your API key in application.properties.

Build and run:

bash
mvn spring-boot:run
Test in Postman or browser:

Code
GET http://localhost:9091/weather/temperature?city=Delhi
📡 Example Response
Plain text:

Code
Current temperature in Delhi is 28.50 °C
Or extend to JSON:

json
{
  "city": "Delhi",
  "country": "IN",
  "temperature": 28.5,
  "humidity": 74,
  "longitude": 77.23,
  "latitude": 28.61
}
