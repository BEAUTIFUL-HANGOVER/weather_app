'use strict';

const cityCode = document.getElementById('cityCode');
const title = document.getElementById('title');
const today = document.getElementById('today');
const tomorrow = document.getElementById('tomorrow');
const description = document.getElementById('description');
const registerBut = document.getElementById('registerBut');
const logs = document.getElementById('logs');
const listDate = [];
let weatherInfoValues = {};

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

//API
const getInfo = () => {
    fetch('/api/weather/getInfo', {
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
            weatherInfoValues = weatherInfo;
            weatherInfoValues.city = cityCode.value;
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
}

const selectWeatherLogs = () => {
    fetch('/api/weather/selectLogs', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({
            code: cityCode.value
        })
    }).then(
        response => response.json()
    ).then(
        weatherLogs => {
            for (const log of weatherLogs) {
                setWeatherLog(log);
            }
        }
    ).catch(error => {
        console.error('API Error:', error);
    })
}

const insertWeatherLogs = () => {
    if (title.textContent === '') {
        alert('検索を実行してください');
        return;
    }
    const isExist = listDate.some(date => date === weatherInfoValues.todayDate);
    if (isExist) {
        alert('既に登録されています');
        return;
    }
    fetch('/api/weather/insert', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify({
            city: cityCode.value,
            title: weatherInfoValues.title,
            todayDate: weatherInfoValues.todayDate,
            today: weatherInfoValues.today,
            todayTelop: weatherInfoValues.todayTelop,
            tomorrow: weatherInfoValues.tomorrow,
            tomorrowTelop: weatherInfoValues.tomorrowTelop,
            description:weatherInfoValues.description
        })
    }).then(() => {
        init();
        getInfo();
        selectWeatherLogs();
        alert('データを登録しました');
    }).catch(error => {
        console.error('API Error:', error);
    })
}

const deleteWeatherLog = (id) => {
    fetch(`/api/weather/deleteWeatherLog/${id}`, { method: 'DELETE'})
        .then(() => {
            init();
            getInfo();
            selectWeatherLogs();
        })
        .catch(error => {
        console.error('API Error:', error);
    });
}

//function
const init = () => {
    listDate.length = 0;
    logs.replaceChildren();
}

const setWeatherLog = (weatherLog) => {
    const tr = document.createElement('tr');
    const tdTitle = document.createElement('td');
    const tdToday = document.createElement('td');
    const tdTomorrow = document.createElement('td');
    const tdDescription = document.createElement('td');
    const delBut = document.createElement('button');

    tdTitle.textContent = weatherLog.title;
    tdToday.textContent = '今日の天気'
        + '(' + weatherLog.todayDate + ')'
        + ' → ' + weatherLog.todayTelop;
    tdTomorrow.textContent = '明日の天気'
        + ' → ' + weatherLog.tomorrowTelop;
    tdDescription.textContent = weatherLog.description;
    tr.appendChild(tdTitle);
    tr.appendChild(tdToday);
    tr.appendChild(tdTomorrow);
    tr.appendChild(tdDescription);

    delBut.textContent = '削除';
    delBut.addEventListener('click', () => {
        deleteWeatherLog(weatherLog.id);
    })
    tr.appendChild(delBut);

    logs.appendChild(tr);
    listDate.push(weatherLog.todayDate);
}

(function () {
    init();
    getInfo();
    selectWeatherLogs();
})();

//EventListener
cityCode.addEventListener('change', (e) => {
    e.value;
    init();
    getInfo();
    selectWeatherLogs();
})

registerBut.addEventListener('click', () =>{
    insertWeatherLogs();

})