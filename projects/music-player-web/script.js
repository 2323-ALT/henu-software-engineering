// 页面加载完成后执行
window.addEventListener('DOMContentLoaded', function() {
    // 禁用移动端双击缩放
    let lastTouchEnd = 0;
    document.addEventListener('touchstart', function(e) {
        if (e.touches.length > 1) {
            e.preventDefault();
        }
    });
    document.addEventListener('touchend', function(e) {
        const now = Date.now();
        if (now - lastTouchEnd < 300) {
            e.preventDefault();
        }
        lastTouchEnd = now;
    }, { passive: false });

    // 优化移动端滚动性能
    if ('scrollRestoration' in history) {
        history.scrollRestoration = 'manual';
    }
    // 音乐控制
    const audio = document.getElementById('audio');
    const playPauseBtn = document.getElementById('play-pause');
    const progressBar = document.getElementById('progress-bar');
    const progressContainer = document.getElementById('progress-container');
    const progressHandle = document.getElementById('progress-handle');
    const timeDisplay = document.getElementById('time-display');
    const lyrics = document.getElementById('lyrics');
    const lyricLines = lyrics.querySelectorAll('.lyric-line');
    const volumeBtn = document.getElementById('volume-btn');
    const volumeSlider = document.getElementById('volume-slider');
    const fullscreenLyricsBtn = document.getElementById('fullscreen-lyrics');
    const prevBgBtn = document.getElementById('prev-bg');
    const nextBgBtn = document.getElementById('next-bg');
    const bgPreview = document.getElementById('bg-preview');
    const loadingIndicator = document.getElementById('loading-indicator');

    // 背景图片轮播
    const slides = document.querySelectorAll('.slide');
    let currentSlide = 0;
    const slideInterval = 8000; // 8秒切换一次
    let slideTimer;

    // 初始化背景图片轮播
    function initSlideshow() {
        slides[currentSlide].classList.add('active');
        updateBgPreview();
        slideTimer = setInterval(nextSlide, slideInterval);
    }

    // 切换到下一张背景图片
    function nextSlide() {
        // 淡出当前图片
        slides[currentSlide].style.opacity = '0';
        slides[currentSlide].style.transform = 'scale(1.1)';

        // 计算下一张图片索引
        currentSlide = (currentSlide + 1) % slides.length;

        // 淡入下一张图片
        slides[currentSlide].style.opacity = '1';
        slides[currentSlide].style.transform = 'scale(1.05)';
        slides[currentSlide].classList.add('active');

        // 移除上一张图片的active类
        const prevSlide = (currentSlide - 1 + slides.length) % slides.length;
        slides[prevSlide].classList.remove('active');

        // 更新背景预览
        updateBgPreview();
    }

    // 切换到上一张背景图片
    function prevSlide() {
        // 淡出当前图片
        slides[currentSlide].style.opacity = '0';
        slides[currentSlide].style.transform = 'scale(1.1)';

        // 计算上一张图片索引
        currentSlide = (currentSlide - 1 + slides.length) % slides.length;

        // 淡入上一张图片
        slides[currentSlide].style.opacity = '1';
        slides[currentSlide].style.transform = 'scale(1.05)';
        slides[currentSlide].classList.add('active');

        // 移除下一张图片的active类
        const nextSlide = (currentSlide + 1) % slides.length;
        slides[nextSlide].classList.remove('active');

        // 更新背景预览
        updateBgPreview();

        // 重置轮播计时器
        clearInterval(slideTimer);
        slideTimer = setInterval(nextSlide, slideInterval);
    }

    // 更新背景预览
    function updateBgPreview() {
        const currentSlideStyle = slides[currentSlide].style.backgroundImage;
        bgPreview.style.backgroundImage = currentSlideStyle;
    }

    // 播放/暂停控制
    playPauseBtn.addEventListener('click', function() {
        if (audio.paused) {
            audio.play();
            playPauseBtn.innerHTML = '<svg width="24" height="24" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg"><path d="M6 19H4V5H6V19Z" fill="currentColor"/><path d="M14 19H12V5H14V19Z" fill="currentColor"/></svg>';
            playPauseBtn.classList.add('playing');
        } else {
            audio.pause();
            playPauseBtn.innerHTML = '<svg width="24" height="24" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg"><path d="M8 5V19L19 12L8 5Z" fill="currentColor"/></svg>';
            playPauseBtn.classList.remove('playing');
        }
    });

    // 更新进度条和时间显示
    audio.addEventListener('timeupdate', function() {
        const progress = (audio.currentTime / audio.duration) * 100;
        progressBar.style.width = `${progress}%`;
        progressHandle.style.right = `${100 - progress}%`;
        
        // 更新时间显示
        const currentTime = formatTime(audio.currentTime);
        const duration = formatTime(audio.duration);
        timeDisplay.textContent = `${currentTime} / ${duration}`;

        // 同步歌词显示
        syncLyrics();
    });

    // 格式化时间
    function formatTime(time) {
        const minutes = Math.floor(time / 60);
        const seconds = Math.floor(time % 60);
        return `${minutes}:${seconds.toString().padStart(2, '0')}`;
    }

    // 同步歌词显示
    let lastLineIndex = -1;
    function syncLyrics() {
        // 这里简化处理，实际项目中可以根据歌词时间戳进行精确同步
        const currentTime = audio.currentTime;
        let currentLineIndex = Math.floor(currentTime / 3); // 每3秒切换一行歌词
        currentLineIndex = Math.min(currentLineIndex, lyricLines.length - 1);

        // 只有当歌词行索引变化时才更新样式和滚动
        if (currentLineIndex !== lastLineIndex) {
            // 重置所有歌词行的样式
            lyricLines.forEach((line, index) => {
                if (index === currentLineIndex) {
                    // 当前歌词行：动态浮现效果
                    line.style.opacity = '1';
                    line.style.transform = 'translateY(0) scale(1.15)';
                    line.style.color = '#ff6b6b';
                    line.style.textShadow = '0 2px 15px rgba(255, 107, 107, 0.8)';
                    line.style.transition = 'all 0.5s ease';
                    // 添加呼吸光效
                    line.style.animation = 'breathingEffect 3s ease-in-out infinite';
                } else if (index < currentLineIndex) {
                    // 已唱过的歌词：淡出效果
                    line.style.opacity = '0.4';
                    line.style.transform = 'translateY(-20px) scale(0.9)';
                    line.style.color = 'rgba(255, 255, 255, 0.6)';
                    line.style.textShadow = '0 1px 5px rgba(0, 0, 0, 0.3)';
                    line.style.transition = 'all 0.3s ease';
                    line.style.animation = 'none';
                } else {
                    // 未唱的歌词：隐藏效果
                    line.style.opacity = '0.1';
                    line.style.transform = 'translateY(20px) scale(0.9)';
                    line.style.color = 'rgba(255, 255, 255, 0.2)';
                    line.style.textShadow = 'none';
                    line.style.transition = 'all 0.3s ease';
                    line.style.animation = 'none';
                }
            });

            // 滚动到当前歌词行
            if (lyricLines[currentLineIndex]) {
                lyricLines[currentLineIndex].scrollIntoView({ behavior: 'smooth', block: 'center' });
            }

            lastLineIndex = currentLineIndex;
        }
    }

    // 进度条拖拽功能
    let isDragging = false;

    // 鼠标事件
    progressContainer.addEventListener('mousedown', function(e) {
        isDragging = true;
        updateProgress(e);
    });

    document.addEventListener('mousemove', function(e) {
        if (isDragging) {
            updateProgress(e);
        }
    });

    document.addEventListener('mouseup', function() {
        isDragging = false;
    });

    // 触摸事件（移动端）
    progressContainer.addEventListener('touchstart', function(e) {
        isDragging = true;
        updateProgress(e.touches[0]);
    });

    document.addEventListener('touchmove', function(e) {
        if (isDragging) {
            e.preventDefault();
            updateProgress(e.touches[0]);
        }
    });

    document.addEventListener('touchend', function() {
        isDragging = false;
    });

    function updateProgress(e) {
        const rect = progressContainer.getBoundingClientRect();
        const clickX = e.clientX - rect.left;
        const width = rect.width;
        const duration = audio.duration;
        const seekTime = (clickX / width) * duration;
        audio.currentTime = seekTime;
    }

    // 音量控制
    volumeSlider.addEventListener('input', function() {
        audio.volume = this.value;
        updateVolumeIcon();
    });

    volumeBtn.addEventListener('click', function() {
        if (audio.volume > 0) {
            audio.muted = !audio.muted;
        } else {
            audio.muted = false;
            audio.volume = 0.5;
            volumeSlider.value = 0.5;
        }
        updateVolumeIcon();
    });

    function updateVolumeIcon() {
        if (audio.muted || audio.volume === 0) {
            volumeBtn.innerHTML = '<svg width="20" height="20" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg"><path d="M12 4L9.91 6.09L12 8.18V4Z" fill="currentColor"/><path d="M4 9V15H9L12 18V6L9 9H4Z" fill="currentColor"/></svg>';
        } else if (audio.volume < 0.5) {
            volumeBtn.innerHTML = '<svg width="20" height="20" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg"><path d="M14 3.23V5.29C16.89 6.15 19 8.83 19 12C19 15.17 16.89 17.84 14 18.7V20.77C18 19.86 21 16.28 21 12C21 7.72 18 4.14 14 3.23Z" fill="currentColor"/><path d="M12 4L9.91 6.09L12 8.18V4Z" fill="currentColor"/><path d="M4 9V15H9L12 18V6L9 9H4Z" fill="currentColor"/></svg>';
        } else {
            volumeBtn.innerHTML = '<svg width="20" height="20" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg"><path d="M14 3.23V5.29C16.89 6.15 19 8.83 19 12C19 15.17 16.89 17.84 14 18.7V20.77C18 19.86 21 16.28 21 12C21 7.72 18 4.14 14 3.23Z" fill="currentColor"/><path d="M12 4L9.91 6.09L12 8.18V4Z" fill="currentColor"/><path d="M4 9V15H9L12 18V6L9 9H4Z" fill="currentColor"/></svg>';
        }
    }

    // 背景图片切换
    prevBgBtn.addEventListener('click', function() {
        showLoading();
        setTimeout(() => {
            prevSlide();
            hideLoading();
        }, 500);
    });

    nextBgBtn.addEventListener('click', function() {
        showLoading();
        setTimeout(() => {
            nextSlide();
            hideLoading();
        }, 500);
    });

    // 全屏歌词模式
    fullscreenLyricsBtn.addEventListener('click', function() {
        const fullscreenLyrics = document.createElement('div');
        fullscreenLyrics.className = 'lyrics-fullscreen active';
        fullscreenLyrics.innerHTML = `
            <button class="close-fullscreen">
                <svg width="24" height="24" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg">
                    <path d="M18 6L6 18M6 6L18 18" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round"/>
                </svg>
            </button>
            <div class="lyrics-fullscreen-content">
                ${lyrics.innerHTML}
            </div>
        `;
        document.body.appendChild(fullscreenLyrics);

        // 关闭全屏歌词
        const closeBtn = fullscreenLyrics.querySelector('.close-fullscreen');
        closeBtn.addEventListener('click', function() {
            fullscreenLyrics.classList.remove('active');
            setTimeout(() => {
                document.body.removeChild(fullscreenLyrics);
            }, 500);
        });

        // 同步全屏歌词
        const fullscreenLyricLines = fullscreenLyrics.querySelectorAll('.lyric-line');
        let fullscreenLastLineIndex = -1;
        function syncFullscreenLyrics() {
            const currentTime = audio.currentTime;
            let currentLineIndex = Math.floor(currentTime / 3);
            currentLineIndex = Math.min(currentLineIndex, fullscreenLyricLines.length - 1);

            // 只有当歌词行索引变化时才更新样式和滚动
            if (currentLineIndex !== fullscreenLastLineIndex) {
                fullscreenLyricLines.forEach((line, index) => {
                    if (index === currentLineIndex) {
                        line.style.opacity = '1';
                        line.style.transform = 'translateY(0) scale(1.15)';
                        line.style.color = '#ff6b6b';
                        line.style.textShadow = '0 2px 15px rgba(255, 107, 107, 0.8)';
                        line.style.transition = 'all 0.5s ease';
                        line.style.animation = 'breathingEffect 3s ease-in-out infinite';
                    } else if (index < currentLineIndex) {
                        line.style.opacity = '0.4';
                        line.style.transform = 'translateY(-20px) scale(0.9)';
                        line.style.color = 'rgba(255, 255, 255, 0.6)';
                        line.style.textShadow = '0 1px 5px rgba(0, 0, 0, 0.3)';
                        line.style.transition = 'all 0.3s ease';
                        line.style.animation = 'none';
                    } else {
                        line.style.opacity = '0.1';
                        line.style.transform = 'translateY(20px) scale(0.9)';
                        line.style.color = 'rgba(255, 255, 255, 0.2)';
                        line.style.textShadow = 'none';
                        line.style.transition = 'all 0.3s ease';
                        line.style.animation = 'none';
                    }
                });

                if (fullscreenLyricLines[currentLineIndex]) {
                    fullscreenLyricLines[currentLineIndex].scrollIntoView({ behavior: 'smooth', block: 'center' });
                }

                fullscreenLastLineIndex = currentLineIndex;
            }
        }

        // 监听时间更新
        const updateInterval = setInterval(syncFullscreenLyrics, 100);

        // 清理
        closeBtn.addEventListener('click', function() {
            clearInterval(updateInterval);
        });
    });

    // 歌词点击跳转
    lyricLines.forEach((line, index) => {
        line.addEventListener('click', function() {
            const seekTime = index * 3;
            audio.currentTime = seekTime;
        });
    });

    // 加载指示器
    function showLoading() {
        loadingIndicator.classList.add('active');
    }

    function hideLoading() {
        loadingIndicator.classList.remove('active');
    }

    // 添加呼吸光效动画
    const style = document.createElement('style');
    style.textContent = `
        @keyframes breathingEffect {
            0%, 100% {
                text-shadow: 0 2px 15px rgba(255, 107, 107, 0.6);
                transform: translateY(0) scale(1.15);
            }
            50% {
                text-shadow: 0 4px 25px rgba(255, 107, 107, 0.9);
                transform: translateY(-2px) scale(1.18);
            }
        }
    `;
    document.head.appendChild(style);

    // 初始化
    initSlideshow();
    updateVolumeIcon();

    // 尝试自动播放音乐
    audio.play().then(() => {
        // 自动播放成功
        playPauseBtn.innerHTML = '<svg width="24" height="24" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg"><path d="M6 19H4V5H6V19Z" fill="currentColor"/><path d="M14 19H12V5H14V19Z" fill="currentColor"/></svg>';
        playPauseBtn.classList.add('playing');
    }).catch(error => {
        console.log('自动播放被阻止，需要用户交互后才能播放');
        // 显示提示信息，让用户点击播放
        const playHint = document.createElement('div');
        playHint.textContent = '点击播放按钮开始音乐';
        playHint.style.position = 'fixed';
        playHint.style.bottom = '30px';
        playHint.style.left = '50%';
        playHint.style.transform = 'translateX(-50%)';
        playHint.style.background = 'rgba(0, 0, 0, 0.8)';
        playHint.style.color = 'white';
        playHint.style.padding = '15px 25px';
        playHint.style.borderRadius = '25px';
        playHint.style.zIndex = '1000';
        playHint.style.fontSize = '1.1rem';
        playHint.style.backdropFilter = 'blur(10px)';
        playHint.style.border = '1px solid rgba(255, 255, 255, 0.2)';
        playHint.style.boxShadow = '0 8px 25px rgba(0, 0, 0, 0.3)';
        document.body.appendChild(playHint);

        // 点击页面任意位置播放音乐
        document.body.addEventListener('click', function playOnClick() {
            audio.play().then(() => {
                playPauseBtn.innerHTML = '<svg width="24" height="24" viewBox="0 0 24 24" fill="none" xmlns="http://www.w3.org/2000/svg"><path d="M6 19H4V5H6V19Z" fill="currentColor"/><path d="M14 19H12V5H14V19Z" fill="currentColor"/></svg>';
                playPauseBtn.classList.add('playing');
                document.body.removeChild(playHint);
                document.body.removeEventListener('click', playOnClick);
            });
        });
    });

    // 添加页面加载动画
    window.addEventListener('load', function() {
        showLoading();
        setTimeout(() => {
            document.body.style.opacity = '0';
            document.body.style.transition = 'opacity 1s ease-in-out';
            setTimeout(() => {
                document.body.style.opacity = '1';
                hideLoading();
            }, 100);
        }, 500);
    });

    // 添加鼠标跟随效果
    let mouseMoveTimer;
    document.addEventListener('mousemove', function(e) {
        // 优化鼠标移动事件，减少触发频率
        clearTimeout(mouseMoveTimer);
        mouseMoveTimer = setTimeout(() => {
            const lightBeams = document.querySelectorAll('.light-beam');
            lightBeams.forEach((beam, index) => {
                const speed = 0.01 * (index + 1);
                const x = e.clientX * speed;
                const y = e.clientY * speed;
                beam.style.transform = `translate(${x}px, ${y}px) scale(0.8)`;
            });
        }, 50);
    });
});