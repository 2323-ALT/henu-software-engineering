
请将相关的HTML、CSS和JS代码和设置后的截图粘贴在”实验步骤及实验结果”，要求效果图包括完整的网页地址栏。
1.根据系统时间显示问候语功能
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>根据时间显示问候语</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: 'Microsoft YaHei', Arial, sans-serif;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }
        .container {
            background: white;
            border-radius: 20px;
            padding: 50px 80px;
            box-shadow: 0 20px 50px rgba(0,0,0,0.2);
            text-align: center;
        }
        h1 {
            color: #333;
            margin-bottom: 30px;
            font-size: 1.8em;
            padding-bottom: 15px;
            border-bottom: 2px solid #667eea;
        }
        .greeting-box {
            padding: 40px;
            background: linear-gradient(135deg, #ffecd2 0%, #fcb69f 100%);
            border-radius: 15px;
        }
        #greeting {
            font-size: 4em;
            font-weight: bold;
            color: #e63946;
            margin-bottom: 15px;
            text-shadow: 3px 3px 6px rgba(0,0,0,0.15);
        }
        #currentTime {
            font-size: 1.8em;
            color: #555;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>根据系统时间显示问候语</h1>
        <div class="greeting-box">
            <div id="greeting"></div>
            <div id="currentTime"></div>
        </div>
    </div>

    <script>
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

        document.addEventListener('DOMContentLoaded', updateGreeting);
    </script>
</body>
</html>
 









2. 动态生成表格
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>动态生成表格</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: 'Microsoft YaHei', Arial, sans-serif;
            background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
            min-height: 100vh;
            padding: 30px 20px;
        }
        .container {
            max-width: 800px;
            margin: 0 auto;
            background: white;
            border-radius: 20px;
            padding: 30px;
            box-shadow: 0 20px 50px rgba(0,0,0,0.2);
        }
        h1 {
            color: #333;
            margin-bottom: 25px;
            font-size: 1.8em;
            padding-bottom: 15px;
            border-bottom: 2px solid #11998e;
            text-align: center;
        }
        table {
            width: 100%;
            border-collapse: collapse;
        }
        th, td {
            padding: 15px;
            text-align: center;
            border-bottom: 1px solid #ddd;
        }
        th {
            background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
            color: white;
            font-weight: bold;
            font-size: 1.1em;
        }
        tbody tr:hover {
            background-color: #f0fff5;
            transform: scale(1.01);
            transition: transform 0.2s;
        }
        .delete-btn {
            color: #e63946;
            text-decoration: none;
            font-weight: bold;
            padding: 8px 15px;
            border-radius: 8px;
            transition: all 0.3s;
            background: #ffebee;
        }
        .delete-btn:hover {
            background: #ffcdd2;
            transform: scale(1.1);
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>学生信息表</h1>
        <table>
            <thead>
                <tr>
                    <th>学号</th>
                    <th>姓名</th>
                    <th>年龄</th>
                    <th>专业</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody id="tableBody"></tbody>
        </table>
    </div>

    <script>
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

        document.addEventListener('DOMContentLoaded', () => {
            renderTable();
            document.getElementById('tableBody').addEventListener('click', deleteRow);
        });
    </script>
</body>
</html>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>动态生成表格</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: 'Microsoft YaHei', Arial, sans-serif;
            background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
            min-height: 100vh;
            padding: 30px 20px;
        }
        .container {
            max-width: 800px;
            margin: 0 auto;
            background: white;
            border-radius: 20px;
            padding: 30px;
            box-shadow: 0 20px 50px rgba(0,0,0,0.2);
        }
        h1 {
            color: #333;
            margin-bottom: 25px;
            font-size: 1.8em;
            padding-bottom: 15px;
            border-bottom: 2px solid #11998e;
            text-align: center;
        }
        table {
            width: 100%;
            border-collapse: collapse;
        }
        th, td {
            padding: 15px;
            text-align: center;
            border-bottom: 1px solid #ddd;
        }
        th {
            background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);
            color: white;
            font-weight: bold;
            font-size: 1.1em;
        }
        tbody tr:hover {
            background-color: #f0fff5;
            transform: scale(1.01);
            transition: transform 0.2s;
        }
        .delete-btn {
            color: #e63946;
            text-decoration: none;
            font-weight: bold;
            padding: 8px 15px;
            border-radius: 8px;
            transition: all 0.3s;
            background: #ffebee;
        }
        .delete-btn:hover {
            background: #ffcdd2;
            transform: scale(1.1);
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>学生信息表</h1>
        <table>
            <thead>
                <tr>
                    <th>学号</th>
                    <th>姓名</th>
                    <th>年龄</th>
                    <th>专业</th>
                    <th>操作</th>
                </tr>
            </thead>
            <tbody id="tableBody"></tbody>
        </table>
    </div>

    <script>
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

        document.addEventListener('DOMContentLoaded', () => {
            renderTable();
            document.getElementById('tableBody').addEventListener('click', deleteRow);
        });
    </script>
</body>
</html>
 









3.电子时钟自动走动效果

<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>电子时钟</title>
    <style>
        * {
            margin: 0;
            padding: 0;
            box-sizing: border-box;
        }
        body {
            font-family: 'Microsoft YaHei', Arial, sans-serif;
            background: linear-gradient(135deg, #a8edea 0%, #fed6e3 100%);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 20px;
        }
        .container {
            background: white;
            border-radius: 20px;
            padding: 50px 80px;
            box-shadow: 0 20px 50px rgba(0,0,0,0.2);
            text-align: center;
        }
        h1 {
            color: #333;
            margin-bottom: 30px;
            font-size: 1.8em;
            padding-bottom: 15px;
            border-bottom: 2px solid #a8edea;
        }
        .clock-box {
            padding: 40px;
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            border-radius: 15px;
            margin-bottom: 30px;
        }
        #digitalClock {
            font-family: 'Courier New', monospace;
            font-size: 5em;
            font-weight: bold;
            color: white;
            text-shadow: 4px 4px 8px rgba(0,0,0,0.3);
            letter-spacing: 8px;
        }
        #toggleClock {
            padding: 15px 40px;
            font-size: 1.3em;
            background: linear-gradient(135deg, #a8edea 0%, #fed6e3 100%);
            border: none;
            border-radius: 30px;
            cursor: pointer;
            transition: all 0.3s;
            font-weight: bold;
            color: #333;
        }
        #toggleClock:hover {
            transform: scale(1.08);
            box-shadow: 0 8px 25px rgba(0,0,0,0.2);
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>电子时钟</h1>
        <div class="clock-box">
            <div id="digitalClock"></div>
        </div>
        <button id="toggleClock">停止</button>
    </div>

    <script>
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
            clockInterval = setInterval(updateClock, 1000);
            updateClock();
            document.getElementById('toggleClock').addEventListener('click', toggleClock);
        });
    </script>
</body>
</html>



 














