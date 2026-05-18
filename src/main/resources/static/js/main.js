/**
 * JobPlus - 主JavaScript文件
 */

document.addEventListener('DOMContentLoaded', function() {
    // 自动隐藏提示消息
    const alerts = document.querySelectorAll('.alert');
    alerts.forEach(function(alert) {
        setTimeout(function() {
            alert.style.opacity = '0';
            alert.style.transition = 'opacity 0.5s';
            setTimeout(function() {
                alert.style.display = 'none';
            }, 500);
        }, 5000);
    });

    // 确认删除
    const deleteForms = document.querySelectorAll('form[onsubmit*="confirm"]');
    deleteForms.forEach(function(form) {
        form.addEventListener('submit', function(e) {
            if (!confirm('确定要执行此操作吗？')) {
                e.preventDefault();
            }
        });
    });

    // 移动端菜单切换
    const menuToggle = document.querySelector('.menu-toggle');
    const navMenu = document.querySelector('.nav-menu');

    if (menuToggle && navMenu) {
        menuToggle.addEventListener('click', function() {
            navMenu.classList.toggle('active');
        });
    }

    // 表单验证
    const forms = document.querySelectorAll('form');
    forms.forEach(function(form) {
        form.addEventListener('submit', function(e) {
            const requiredFields = form.querySelectorAll('[required]');
            let isValid = true;

            requiredFields.forEach(function(field) {
                if (!field.value.trim()) {
                    isValid = false;
                    field.classList.add('error');
                } else {
                    field.classList.remove('error');
                }
            });

            if (!isValid) {
                e.preventDefault();
                alert('请填写所有必填项');
            }
        });
    });

    // 薪资范围自动计算
    const minSalaryInput = document.getElementById('minSalary');
    const maxSalaryInput = document.getElementById('maxSalary');
    const salaryRangeInput = document.getElementById('salaryRange');

    if (minSalaryInput && maxSalaryInput && salaryRangeInput) {
        function updateSalaryRange() {
            const min = parseInt(minSalaryInput.value) || 0;
            const max = parseInt(maxSalaryInput.value) || 0;

            if (min > 0 && max > 0) {
                salaryRangeInput.value = Math.round(min / 1000) + 'K-' + Math.round(max / 1000) + 'K';
            }
        }

        minSalaryInput.addEventListener('blur', updateSalaryRange);
        maxSalaryInput.addEventListener('blur', updateSalaryRange);
    }

    // 搜索框焦点效果
    const searchInputs = document.querySelectorAll('.search-input');
    searchInputs.forEach(function(input) {
        input.addEventListener('focus', function() {
            this.parentElement.classList.add('focused');
        });
        input.addEventListener('blur', function() {
            this.parentElement.classList.remove('focused');
        });
    });

    // 标签选择效果
    const tags = document.querySelectorAll('.tag');
    tags.forEach(function(tag) {
        tag.addEventListener('click', function() {
            this.classList.toggle('selected');
        });
    });

    console.log('JobPlus initialized successfully!');
});

// 工具函数
const JobPlus = {
    // 格式化日期
    formatDate: function(date) {
        const d = new Date(date);
        return d.getFullYear() + '-' +
               String(d.getMonth() + 1).padStart(2, '0') + '-' +
               String(d.getDate()).padStart(2, '0');
    },

    // 格式化薪资
    formatSalary: function(min, max) {
        if (min && max) {
            return Math.round(min / 1000) + 'K-' + Math.round(max / 1000) + 'K';
        }
        return '薪资面议';
    },

    // 防抖函数
    debounce: function(func, wait) {
        let timeout;
        return function executedFunction(...args) {
            const later = () => {
                clearTimeout(timeout);
                func(...args);
            };
            clearTimeout(timeout);
            timeout = setTimeout(later, wait);
        };
    },

    // 显示提示
    showToast: function(message, type = 'success') {
        const toast = document.createElement('div');
        toast.className = 'toast toast-' + type;
        toast.textContent = message;
        document.body.appendChild(toast);

        setTimeout(function() {
            toast.classList.add('show');
        }, 100);

        setTimeout(function() {
            toast.classList.remove('show');
            setTimeout(function() {
                document.body.removeChild(toast);
            }, 300);
        }, 3000);
    }
};
