/**
 * JobPlus - 管理后台JavaScript
 */

document.addEventListener('DOMContentLoaded', function() {
    // 侧边栏菜单激活状态
    const currentPath = window.location.pathname;
    const menuItems = document.querySelectorAll('.sidebar-nav li');

    menuItems.forEach(function(item) {
        const link = item.querySelector('a');
        if (link && link.getAttribute('href') === currentPath) {
            item.classList.add('active');
        } else {
            item.classList.remove('active');
        }
    });

    // 统计数字动画
    const statNumbers = document.querySelectorAll('.stat-number');
    statNumbers.forEach(function(el) {
        const target = parseInt(el.textContent) || 0;
        if (target > 0) {
            animateNumber(el, 0, target, 1000);
        }
    });

    // 数字动画函数
    function animateNumber(element, start, end, duration) {
        const range = end - start;
        const increment = end > start ? 1 : -1;
        const stepTime = Math.abs(Math.floor(duration / range));
        let current = start;

        const timer = setInterval(function() {
            current += increment * Math.ceil(range / 20);
            if ((increment > 0 && current >= end) || (increment < 0 && current <= end)) {
                current = end;
                clearInterval(timer);
            }
            element.textContent = current.toLocaleString();
        }, stepTime);
    }

    // 表格行选择
    const tableRows = document.querySelectorAll('table tbody tr');
    tableRows.forEach(function(row) {
        row.addEventListener('click', function(e) {
            if (e.target.type !== 'checkbox') {
                const checkbox = this.querySelector('input[type="checkbox"]');
                if (checkbox) {
                    checkbox.checked = !checkbox.checked;
                }
            }
        });
    });

    // 全选/取消全选
    const selectAllCheckbox = document.getElementById('selectAll');
    if (selectAllCheckbox) {
        selectAllCheckbox.addEventListener('change', function() {
            const checkboxes = document.querySelectorAll('table tbody input[type="checkbox"]');
            checkboxes.forEach(function(checkbox) {
                checkbox.checked = selectAllCheckbox.checked;
            });
        });
    }

    // 批量操作
    const batchActions = document.querySelectorAll('.batch-action');
    batchActions.forEach(function(action) {
        action.addEventListener('click', function(e) {
            e.preventDefault();
            const selectedItems = document.querySelectorAll('table tbody input[type="checkbox"]:checked');
            if (selectedItems.length === 0) {
                alert('请先选择要操作的项目');
                return;
            }

            const actionType = this.dataset.action;
            if (confirm('确定要执行此批量操作吗？')) {
                // 执行批量操作
                console.log('Batch action:', actionType, 'Items:', selectedItems.length);
            }
        });
    });

    // 搜索功能
    const searchInput = document.querySelector('.search-box input');
    if (searchInput) {
        searchInput.addEventListener('input', debounce(function() {
            const searchTerm = this.value.toLowerCase();
            const rows = document.querySelectorAll('table tbody tr');

            rows.forEach(function(row) {
                const text = row.textContent.toLowerCase();
                row.style.display = text.includes(searchTerm) ? '' : 'none';
            });
        }, 300));
    }

    // 防抖函数
    function debounce(func, wait) {
        let timeout;
        return function executedFunction(...args) {
            const later = () => {
                clearTimeout(timeout);
                func.apply(this, args);
            };
            clearTimeout(timeout);
            timeout = setTimeout(later, wait);
        };
    }

    console.log('Admin panel initialized successfully!');
});
