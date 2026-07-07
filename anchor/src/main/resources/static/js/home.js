// DasborPage class - Main controller for the dashboard
class DasborPage {
    constructor() {
        console.log('DasborPage constructor called');
        this.currentSlide = 0;
        this.slideInterval = null;
        this.slides = document.querySelectorAll('.slide');
        this.indicators = document.querySelectorAll('.slide-indicators button');
        this.chart = null;
        
        this.init();
    }
    
    init() {
        console.log('Initializing DasborPage');
        this.setupSlideshow();
        this.setupEventListeners();
        
        // Get chart data from HTML data attribute
        this.chartData = this.getChartDataFromPage();
        console.log('Chart data loaded:', this.chartData);
        
        // Initialize Chart.js if data is available
        console.log('Chart.js available:', typeof Chart !== 'undefined');
        
        if (this.chartData && this.chartData.length > 0 && typeof Chart !== 'undefined') {
            console.log('Rendering chart...');
            this.renderChart();
        } else {
            console.warn('Chart.js not loaded or no data available');
        }
    }
    
    // Get chart data from HTML data attribute
    getChartDataFromPage() {
        const pageDataElement = document.getElementById('page-data');
        if (!pageDataElement) {
            console.error('Page data element not found');
            return [];
        }
        
        const chartDataJson = pageDataElement.getAttribute('data-chart-data');
        if (!chartDataJson) {
            console.error('Chart data not found in page data');
            return [];
        }
        
        try {
            return JSON.parse(chartDataJson);
        } catch (error) {
            console.error('Error parsing chart data JSON:', error);
            return [];
        }
    }
    
    setupSlideshow() {
        if (this.slides.length === 0) {
            console.warn('No slides found');
            return;
        }
        
        console.log('Setting up slideshow with', this.slides.length, 'slides');
        // Start auto-slide
        this.startAutoSlide();
        
        // Setup keyboard navigation
        document.addEventListener('keydown', (e) => {
            if (e.key === 'ArrowLeft') this.prevSlide();
            if (e.key === 'ArrowRight') this.nextSlide();
        });
    }
    
    startAutoSlide() {
        this.slideInterval = setInterval(() => {
            this.nextSlide();
        }, 5000);
    }
    
    stopAutoSlide() {
        if (this.slideInterval) {
            clearInterval(this.slideInterval);
            this.slideInterval = null;
        }
    }
    
    goToSlide(index) {
        if (index < 0 || index >= this.slides.length) return;
        
        // Update current slide
        this.slides[this.currentSlide].classList.remove('active');
        this.indicators[this.currentSlide].classList.remove('active');
        
        this.currentSlide = index;
        
        this.slides[this.currentSlide].classList.add('active');
        this.indicators[this.currentSlide].classList.add('active');
        
        // Restart auto-slide timer
        this.restartAutoSlide();
    }
    
    nextSlide() {
        const nextIndex = (this.currentSlide + 1) % this.slides.length;
        this.goToSlide(nextIndex);
    }
    
    prevSlide() {
        const prevIndex = (this.currentSlide - 1 + this.slides.length) % this.slides.length;
        this.goToSlide(prevIndex);
    }
    
    restartAutoSlide() {
        this.stopAutoSlide();
        this.startAutoSlide();
    }

    renderChart() {
        const canvas = document.getElementById('topSongsChart');
        const ctx = canvas.getContext('2d');

        if (this.chart) {
            this.chart.destroy();
        }

        // ambil dari LaguDTO
        const labels = this.chartData.map(item => item.judulLagu);
        const data = this.chartData.map(item => item.jumlahKoleksi);

        const gradient = ctx.createLinearGradient(0, 0, 0, 400);
        gradient.addColorStop(0, '#C8A255');
        gradient.addColorStop(1, '#8F7A52');

        this.chart = new Chart(ctx, {
            type: 'bar',
            data: {
                labels: labels,
                datasets: [{
                    label: 'Jumlah Koleksi',
                    data: data,
                    backgroundColor: gradient,
                    borderColor: '#C8A255',
                    borderWidth: 1,
                    borderRadius: 8,
                    borderSkipped: false,
                }]
            },
            options: {
                responsive: true,
                maintainAspectRatio: false,
                plugins: {
                    legend: { display: true },
                    tooltip: {
                        callbacks: {
                            label: function(context) {
                                return `Koleksi: ${context.raw}`;
                            }
                        }
                    }
                },
                scales: {
                    y: {
                        beginAtZero: true,
                        ticks: {
                            callback: (v) => v
                        }
                    }
                }
            }
        });
    }


    setupEventListeners() {
        // Pause slideshow on hover
        const slideshow = document.querySelector('.hero-slideshow');
        if (slideshow) {
            slideshow.addEventListener('mouseenter', () => this.stopAutoSlide());
            slideshow.addEventListener('mouseleave', () => this.startAutoSlide());
        }
        
        // Handle window resize for chart
        window.addEventListener('resize', () => {
            if (this.chart) {
                this.chart.resize();
            }
        });
    }
    
    destroy() {
        this.stopAutoSlide();
        if (this.chart) {
            this.chart.destroy();
        }
    }
}

// Navigation functions - If navigation is handled by backend, these might just be placeholders
// or can redirect to URLs that will be handled by Spring controllers
function navigateToSong(songId) {
    console.log('Navigate to song:', songId);
    // The backend will handle this through Thymeleaf href or form submission
    // For now, we'll redirect to a URL that Spring will handle
    window.location.href = '/song/' + songId;
}

function navigateToArtist(artistId) {
    console.log('Navigate to artist:', artistId);
    window.location.href = '/artist/' + artistId;
}

function navigateToAlbum(albumId) {
    console.log('Navigate to album:', albumId);
    window.location.href = '/album/' + albumId;
}

// Global slide control functions for HTML onclick handlers
function prevSlide() {
    if (window.dasborPage) window.dasborPage.prevSlide();
}

function nextSlide() {
    if (window.dasborPage) window.dasborPage.nextSlide();
}

function goToSlide(index) {
    if (window.dasborPage) window.dasborPage.goToSlide(index);
}

// Expose functions to global scope for HTML onclick handlers
window.navigateToSong = navigateToSong;
window.navigateToArtist = navigateToArtist;
window.navigateToAlbum = navigateToAlbum;
window.prevSlide = prevSlide;
window.nextSlide = nextSlide;
window.goToSlide = goToSlide;

// Initialize when DOM is loaded
document.addEventListener('DOMContentLoaded', () => {
    console.log('DOM loaded, initializing DasborPage');
    window.dasborPage = new DasborPage();
});

// Clean up when page is unloaded
window.addEventListener('beforeunload', () => {
    if (window.dasborPage) {
        window.dasborPage.destroy();
    }
});