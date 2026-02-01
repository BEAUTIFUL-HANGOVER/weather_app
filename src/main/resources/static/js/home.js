'use strict';

const url = 'http://57.183.6.66:8080/';
const cityCode = document.getElementById('cityCode');
const searchBut = document.getElementById('searchBut');
const title = document.getElementById('title');
const today = document.getElementById('today');
const tomorrow = document.getElementById('tomorrow');
const description = document.getElementById('description');
const cities = {
    sapporo: {name: '札幌', code: '011000'},
    tokyo: {name: '東京', code: '130010'},
    yokohama: {name: '横浜', code: '140010'},
    nagoya: {name: '名古屋', code: '230010'},
    osaka: {name: '大阪', code: '270000'},
    fukuoka: {name: '福岡', code: '400010'},
    naha: {name: '那覇', code: '471010'}
};

for(const [key, {name, code}] of Object.entries(cities)) {
    const option = document.createElement('option');
    option.value = code;
    option.textContent = name;
    cityCode.appendChild(option);
}

searchBut.addEventListener('click', ()=>{
    fetch(url + 'getWeatherInfo', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            code: cityCode.value
        })
    })
    .then(response => response.json())
    .then(weatherInfo => {

        title.textContent = weatherInfo.title;

        today.textContent =
            weatherInfo.today
            + '(' + weatherInfo.todayDate + ')'
            + ' → ' + weatherInfo.todayTelop;

        tomorrow.textContent =
            weatherInfo.tomorrow
            + ' → ' + weatherInfo.tomorrowTelop;

        description.textContent = weatherInfo.description;

    })
    .catch(error => {
        console.error('API Error:', error);
    });
});
