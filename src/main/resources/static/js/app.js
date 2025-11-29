// ===== Particle Animation =====
function createParticles() {
    const container = document.getElementById('particles');
    if (!container) return;

    for (let i = 0; i < 20; i++) {
        const particle = document.createElement('div');
        particle.className = 'particle';
        particle.style.left = Math.random() * 100 + '%';
        particle.style.top = Math.random() * 100 + '%';
        particle.style.animationDelay = Math.random() * 20 + 's';
        particle.style.animationDuration = (15 + Math.random() * 10) + 's';
        container.appendChild(particle);
    }
}

// ===== Confetti Animation =====
function createConfetti() {
    const colors = ['#58CC02', '#1CB0F6', '#FFC800', '#FF6B6B', '#CE82FF'];
    for (let i = 0; i < 50; i++) {
        setTimeout(() => {
            const confetti = document.createElement('div');
            confetti.className = 'confetti';
            confetti.style.left = Math.random() * 100 + 'vw';
            confetti.style.background = colors[Math.floor(Math.random() * colors.length)];
            confetti.style.width = (5 + Math.random() * 10) + 'px';
            confetti.style.height = confetti.style.width;
            confetti.style.borderRadius = Math.random() > 0.5 ? '50%' : '0';
            document.body.appendChild(confetti);

            setTimeout(() => confetti.remove(), 3000);
        }, i * 50);
    }
}

// ===== Interactive Card Selection =====
function selectOption(el) {
    document.querySelectorAll('.interactive-card').forEach(card => {
        card.classList.remove('selected');
    });
    el.classList.add('selected');
}

// ===== Lesson State Management =====
let lessonState = {
    currentStep: 0,
    totalSteps: 6,
    xp: 0
};

function initLesson() {
    const overlay = document.getElementById('lessonOverlay');
    if (!overlay) return;

    // Reset state
    lessonState.currentStep = 0;
    lessonState.xp = 0;
    updateLessonUI();
}

function updateLessonUI() {
    const totalSteps = lessonState.totalSteps;
    const currentStep = lessonState.currentStep;

    // Update progress bar
    const progressFill = document.getElementById('progressFill');
    if (progressFill) {
        const progress = ((currentStep + 1) / totalSteps) * 100;
        progressFill.style.width = progress + '%';
    }

    // Update progress text
    const progressText = document.getElementById('progressText');
    if (progressText) {
        progressText.textContent = `Step ${currentStep + 1} of ${totalSteps}`;
    }

    // Update XP counter
    const xpCounter = document.getElementById('xpCounter');
    if (xpCounter) {
        xpCounter.textContent = lessonState.xp + ' XP';
    }

    // Update step dots
    document.querySelectorAll('.step-dot').forEach((dot, i) => {
        dot.classList.toggle('completed', i < currentStep);
        dot.classList.toggle('current', i === currentStep);
    });

    // Update steps visibility
    document.querySelectorAll('.lesson-step').forEach((step, i) => {
        step.classList.toggle('active', i === currentStep);
    });

    // Update buttons
    const btnPrev = document.getElementById('btnPrev');
    if (btnPrev) {
        btnPrev.classList.toggle('hidden', currentStep === 0);
    }

    const btnNextText = document.getElementById('btnNextText');
    if (btnNextText) {
        const isLast = currentStep === totalSteps - 1;
        btnNextText.textContent = isLast ?
            (document.documentElement.lang === 'ko' ? '완료' : 'Complete') :
            (document.documentElement.lang === 'ko' ? '다음' : 'Next');
    }
}

function nextStep() {
    if (lessonState.currentStep < lessonState.totalSteps - 1) {
        lessonState.xp += 10;
        lessonState.currentStep++;
        updateLessonUI();
    } else {
        showCelebration();
    }
}

function prevStep() {
    if (lessonState.currentStep > 0) {
        lessonState.currentStep--;
        updateLessonUI();
    }
}

function goToStep(step) {
    if (step <= lessonState.currentStep) {
        lessonState.currentStep = step;
        updateLessonUI();
    }
}

function showCelebration() {
    lessonState.xp += 20;
    const overlay = document.getElementById('celebrationOverlay');
    if (overlay) {
        overlay.classList.add('active');
        createConfetti();
    }
}

function closeCelebration() {
    const overlay = document.getElementById('celebrationOverlay');
    if (overlay) {
        overlay.classList.remove('active');
    }
}

// ===== API Testing with HTMX =====
function formatApiResponse(data, version) {
    const userCount = Array.isArray(data) ? data.length : 0;
    const formatted = JSON.stringify(data, null, 2)
        .replace(/"([^"]+)":/g, '<span class="code-property">"$1"</span>:')
        .replace(/: "([^"]+)"/g, ': <span class="code-string">"$1"</span>')
        .replace(/: (\d+)/g, ': <span style="color: var(--amber);">$1</span>');

    return `<span class="code-comment">// ${version.toUpperCase()} Response - ${userCount} users</span>\n${formatted}`;
}

// Handle API button clicks
document.addEventListener('click', function(e) {
    if (e.target.classList.contains('api-btn')) {
        document.querySelectorAll('.api-btn').forEach(btn => {
            btn.classList.remove('active');
        });
        e.target.classList.add('active');
    }
});

// Handle HTMX response for API testing
document.addEventListener('htmx:afterRequest', function(evt) {
    if (evt.detail.target && evt.detail.target.id === 'apiResponse') {
        const version = evt.detail.elt.dataset.version || 'v1';
        try {
            const data = JSON.parse(evt.detail.xhr.responseText);
            evt.detail.target.innerHTML = formatApiResponse(data, version);
        } catch (e) {
            // Response is already HTML from server
        }
    }
});

// ===== Initialize =====
document.addEventListener('DOMContentLoaded', function() {
    createParticles();

    // Initialize lesson if on lesson page
    if (document.getElementById('lessonOverlay')) {
        initLesson();
    }
});

// Re-initialize particles after HTMX swap (for SPA-like navigation)
document.addEventListener('htmx:afterSwap', function(evt) {
    if (evt.detail.target.id === 'main-content') {
        createParticles();
    }
});
