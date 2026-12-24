function getGreeting() {
    const hour = new Date().getHours();
    
    if (hour < 6) {
        return "凌晨好";
    } else if (hour < 9) {
        return "早上好";
    } else if (hour < 12) {
        return "上午好";
    } else if (hour < 14) {
        return "中午好";
    } else if (hour < 17) {
        return "下午好";
    } else if (hour < 19) {
        return "傍晚好";
    } else if (hour < 22) {
        return "晚上好";
    } else {
        return "夜里好";
    }
}

function updateGreeting() {
    const greetingElement = document.getElementById('greeting');
    const timeElement = document.getElementById('currentTime');
    
    greetingElement.textContent = getGreeting();
    
    const now = new Date();
    const timeStr = now.toLocaleString('zh-CN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit',
        hour: '2-digit',
        minute: '2-digit',
        second: '2-digit',
        hour12: false
    });
    timeElement.textContent = timeStr;
}

const students = [
    { id: '2023001', name: '张三', age: 18, major: '计算机科学' },
    { id: '2023002', name: '李四', age: 19, major: '软件工程' },
    { id: '2023003', name: '王五', age: 18, major: '网络工程' },
    { id: '2023004', name: '赵六', age: 20, major: '人工智能' },
    { id: '2023005', name: '钱七', age: 19, major: '信息安全' }
];

function renderTable() {
    const tableBody = document.getElementById('tableBody');
    tableBody.innerHTML = '';
    
    students.forEach((student, index) => {
        const row = document.createElement('tr');
        row.innerHTML = `
            <td>${student.id}</td>
            <td>${student.name}</td>
            <td>${student.age}</td>
            <td>${student.major}</td>
            <td><a href="#" class="delete-btn" data-index="${index}">删除</a></td>
        `;
        tableBody.appendChild(row);
    });
}

function deleteRow(event) {
    const target = event.target;
    if (target.classList.contains('delete-btn')) {
        event.preventDefault();
        const index = parseInt(target.dataset.index);
        students.splice(index, 1);
        renderTable();
    }
}

function updateClock() {
    const clockElement = document.getElementById('digitalClock');
    const now = new Date();
    
    const hours = String(now.getHours()).padStart(2, '0');
    const minutes = String(now.getMinutes()).padStart(2, '0');
    const seconds = String(now.getSeconds()).padStart(2, '0');
    
    clockElement.textContent = `${hours}:${minutes}:${seconds}`;
}

let clockInterval;
let isClockRunning = true;

function toggleClock() {
    const button = document.getElementById('toggleClock');
    
    if (isClockRunning) {
        clearInterval(clockInterval);
        button.textContent = '开始';
    } else {
        clockInterval = setInterval(updateClock, 1000);
        button.textContent = '停止';
    }
    
    isClockRunning = !isClockRunning;
}

document.addEventListener('DOMContentLoaded', () => {
    updateGreeting();
    renderTable();
    
    document.getElementById('tableBody').addEventListener('click', deleteRow);
    
    clockInterval = setInterval(updateClock, 1000);
    updateClock();
    
    document.getElementById('toggleClock').addEventListener('click', toggleClock);
});