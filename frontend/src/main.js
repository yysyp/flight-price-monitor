import './styles/main.css';

// Initialize slide data map
window.slideDataMap = new Map();

// Import all slides dynamically
const slideModules = import.meta.glob('./slides/slide-*.js', { eager: true });

// Get current page from URL
const urlParams = new URLSearchParams(window.location.search);
let currentPage = parseInt(urlParams.get('page')) || 1;

// Render current slide
function renderSlide(pageNum) {
    const app = document.getElementById('app');
    const slideContent = window.slideDataMap.get(pageNum);
    
    if (slideContent) {
        app.innerHTML = slideContent;
        updateURL(pageNum);
    } else {
        app.innerHTML = '<div class="flex items-center justify-center h-screen bg-gray-900 text-white text-2xl">页面不存在</div>';
    }
}

// Update URL without reload
function updateURL(pageNum) {
    const url = new URL(window.location);
    url.searchParams.set('page', pageNum);
    window.history.replaceState({}, '', url);
}

// Keyboard navigation
document.addEventListener('keydown', (e) => {
    if (e.key === 'ArrowRight' || e.key === ' ') {
        e.preventDefault();
        const nextPage = currentPage + 1;
        if (nextPage <= window.slideDataMap.size) {
            currentPage = nextPage;
            renderSlide(currentPage);
        }
    } else if (e.key === 'ArrowLeft') {
        e.preventDefault();
        const prevPage = currentPage - 1;
        if (prevPage >= 1) {
            currentPage = prevPage;
            renderSlide(currentPage);
        }
    }
});

// Initial render
renderSlide(currentPage);

// Listen for URL changes
window.addEventListener('popstate', () => {
    const urlParams = new URLSearchParams(window.location.search);
    currentPage = parseInt(urlParams.get('page')) || 1;
    renderSlide(currentPage);
});

console.log(`Loaded ${window.slideDataMap.size} slides`);
