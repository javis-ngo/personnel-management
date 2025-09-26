// Dashboard specific JavaScript

document.addEventListener('DOMContentLoaded', function() {
    initializeCharts();
    initializeRealTimeUpdates();
    initializeInteractiveElements();
});

// Initialize all charts
function initializeCharts() {
    initializeApplicationTrendsChart();
    initializeDepartmentChart();
}

// Application Trends Chart
function initializeApplicationTrendsChart() {
    const ctx = document.getElementById('applicationTrendsChart');
    if (!ctx) return;
    
    new Chart(ctx, {
        type: 'line',
        data: {
            labels: ['T1', 'T2', 'T3', 'T4', 'T5', 'T6', 'T7', 'T8', 'T9', 'T10', 'T11', 'T12'],
            datasets: [{
                label: 'Ứng viên mới',
                data: [12, 19, 3, 5, 2, 3, 15, 8, 12, 6, 9, 11],
                borderColor: 'rgb(78, 115, 223)',
                backgroundColor: 'rgba(78, 115, 223, 0.1)',
                tension: 0.4,
                fill: true
            }, {
                label: 'Ứng viên đã phỏng vấn',
                data: [8, 15, 2, 4, 1, 2, 12, 6, 10, 4, 7, 9],
                borderColor: 'rgb(28, 200, 138)',
                backgroundColor: 'rgba(28, 200, 138, 0.1)',
                tension: 0.4,
                fill: true
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            plugins: {
                legend: {
                    display: true,
                    position: 'top',
                },
                tooltip: {
                    mode: 'index',
                    intersect: false,
                }
            },
            scales: {
                x: {
                    display: true,
                    title: {
                        display: true,
                        text: 'Tháng'
                    }
                },
                y: {
                    display: true,
                    title: {
                        display: true,
                        text: 'Số lượng'
                    },
                    beginAtZero: true
                }
            },
            interaction: {
                mode: 'nearest',
                axis: 'x',
                intersect: false
            }
        }
    });
}

// Department Distribution Chart
function initializeDepartmentChart() {
    const ctx = document.getElementById('departmentChart');
    if (!ctx) return;
    
    new Chart(ctx, {
        type: 'doughnut',
        data: {
            labels: ['IT', 'HR', 'Marketing', 'Sales', 'Finance'],
            datasets: [{
                data: [35, 25, 20, 15, 5],
                backgroundColor: [
                    'rgb(78, 115, 223)',
                    'rgb(28, 200, 138)',
                    'rgb(54, 185, 204)',
                    'rgb(246, 194, 62)',
                    'rgb(231, 74, 59)'
                ],
                borderWidth: 2,
                borderColor: '#fff'
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            plugins: {
                legend: {
                    display: false
                },
                tooltip: {
                    callbacks: {
                        label: function(context) {
                            const label = context.label || '';
                            const value = context.parsed;
                            const total = context.dataset.data.reduce((a, b) => a + b, 0);
                            const percentage = ((value / total) * 100).toFixed(1);
                            return `${label}: ${value} (${percentage}%)`;
                        }
                    }
                }
            },
            cutout: '60%'
        }
    });
}

// Real-time updates simulation
function initializeRealTimeUpdates() {
    // Simulate real-time data updates every 30 seconds
    setInterval(updateStatistics, 30000);
    
    // Simulate new activity notifications
    setInterval(addNewActivity, 60000);
}

// Update statistics cards
function updateStatistics() {
    const cards = document.querySelectorAll('.card .h5');
    cards.forEach(card => {
        const currentValue = parseInt(card.textContent.replace(/,/g, ''));
        const change = Math.floor(Math.random() * 10) - 5; // Random change between -5 and +5
        const newValue = Math.max(0, currentValue + change);
        
        // Animate the change
        animateNumberChange(card, currentValue, newValue);
    });
}

// Animate number change
function animateNumberChange(element, start, end) {
    const duration = 1000;
    const startTime = performance.now();
    
    function updateNumber(currentTime) {
        const elapsed = currentTime - startTime;
        const progress = Math.min(elapsed / duration, 1);
        
        const current = Math.floor(start + (end - start) * progress);
        element.textContent = Utils.formatNumber(current);
        
        if (progress < 1) {
            requestAnimationFrame(updateNumber);
        }
    }
    
    requestAnimationFrame(updateNumber);
}

// Add new activity to timeline
function addNewActivity() {
    const timeline = document.querySelector('.timeline');
    if (!timeline) return;
    
    const activities = [
        {
            title: 'Ứng viên mới',
            text: 'Có ứng viên mới ứng tuyển',
            type: 'primary'
        },
        {
            title: 'Phỏng vấn hoàn thành',
            text: 'Một cuộc phỏng vấn vừa kết thúc',
            type: 'success'
        },
        {
            title: 'Vị trí mới',
            text: 'Đăng tuyển vị trí mới',
            type: 'info'
        }
    ];
    
    const randomActivity = activities[Math.floor(Math.random() * activities.length)];
    
    const activityElement = document.createElement('div');
    activityElement.className = 'timeline-item fade-in-up';
    activityElement.innerHTML = `
        <div class="timeline-marker bg-${randomActivity.type}"></div>
        <div class="timeline-content">
            <h6 class="timeline-title">${randomActivity.title}</h6>
            <p class="timeline-text">${randomActivity.text}</p>
            <small class="text-muted">Vừa xong</small>
        </div>
    `;
    
    timeline.insertBefore(activityElement, timeline.firstChild);
    
    // Remove old activities if more than 5
    const activitiesList = timeline.querySelectorAll('.timeline-item');
    if (activitiesList.length > 5) {
        activitiesList[activitiesList.length - 1].remove();
    }
}

// Initialize interactive elements
function initializeInteractiveElements() {
    // Add click handlers for statistics cards
    const statCards = document.querySelectorAll('.card.border-left-primary, .card.border-left-success, .card.border-left-info, .card.border-left-warning');
    statCards.forEach(card => {
        card.style.cursor = 'pointer';
        card.addEventListener('click', function() {
            // Add click animation
            this.style.transform = 'scale(0.95)';
            setTimeout(() => {
                this.style.transform = 'scale(1)';
            }, 150);
            
            // Show detailed information (placeholder)
            Utils.showToast('Tính năng chi tiết đang được phát triển', 'info');
        });
    });
    
    // Add hover effects to hot positions
    const hotPositions = document.querySelectorAll('.list-group-item');
    hotPositions.forEach(item => {
        item.addEventListener('mouseenter', function() {
            this.style.backgroundColor = '#f8f9fc';
            this.style.borderLeft = '3px solid #4e73df';
        });
        
        item.addEventListener('mouseleave', function() {
            this.style.backgroundColor = '';
            this.style.borderLeft = '';
        });
    });
    
    // Initialize dropdown filters
    const dropdownItems = document.querySelectorAll('.dropdown-item');
    dropdownItems.forEach(item => {
        item.addEventListener('click', function(e) {
            e.preventDefault();
            const text = this.textContent.trim();
            Utils.showToast(`Đã chọn: ${text}`, 'success');
        });
    });
}

// Export functions for global use
window.Dashboard = {
    updateStatistics,
    addNewActivity,
    initializeCharts
};
