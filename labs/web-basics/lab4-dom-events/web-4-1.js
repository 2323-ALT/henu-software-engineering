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
