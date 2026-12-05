/**
 * SANG Homestay - AI Chat Assistant Client Script
 */
document.addEventListener('DOMContentLoaded', () => {
    const toggleBtn = document.getElementById('aiWidgetToggle');
    const chatWindow = document.getElementById('aiChatWindow');
    const closeBtn = document.getElementById('aiChatCloseBtn');
    const sendBtn = document.getElementById('aiChatSendBtn');
    const chatInput = document.getElementById('aiChatInput');
    const chatBody = document.getElementById('aiChatBody');
    const quickPrompts = document.querySelectorAll('.quick-prompt');
    const scrollTopBtn = document.getElementById('scrollTopBtn');

    // Smooth Scroll To Top
    if (scrollTopBtn) {
        scrollTopBtn.addEventListener('click', () => {
            window.scrollTo({ top: 0, behavior: 'smooth' });
        });
    }

    if (!toggleBtn || !chatWindow) return;

    // Toggle Chat Window Visibility
    toggleBtn.addEventListener('click', () => {
        chatWindow.classList.toggle('d-none');
        if (!chatWindow.classList.contains('d-none')) {
            chatInput.focus();
        }
    });

    if (closeBtn) {
        closeBtn.addEventListener('click', () => {
            chatWindow.classList.add('d-none');
        });
    }

    // Quick Prompt Buttons
    quickPrompts.forEach(btn => {
        btn.addEventListener('click', () => {
            const promptText = btn.getAttribute('data-prompt');
            if (promptText) {
                chatInput.value = promptText;
                sendMessage();
            }
        });
    });

    // Send Message Event
    if (sendBtn) sendBtn.addEventListener('click', sendMessage);
    if (chatInput) {
        chatInput.addEventListener('keypress', (e) => {
            if (e.key === 'Enter') sendMessage();
        });
    }

    function appendMessage(text, isUser = false) {
        const bubble = document.createElement('div');
        bubble.className = `chat-bubble ${isUser ? 'chat-bubble-user' : 'chat-bubble-ai'}`;
        
        // Basic formatting for Markdown bold/line breaks
        let formattedText = text
            .replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>')
            .replace(/\n/g, '<br/>');

        bubble.innerHTML = formattedText;
        chatBody.appendChild(bubble);
        chatBody.scrollTop = chatBody.scrollHeight;
    }

    function sendMessage() {
        const text = chatInput.value.trim();
        if (!text) return;

        appendMessage(text, true);
        chatInput.value = '';

        // Typing indicator
        const typingBubble = document.createElement('div');
        typingBubble.className = 'chat-bubble chat-bubble-ai text-muted fst-italic';
        typingBubble.id = 'aiTypingIndicator';
        typingBubble.innerHTML = '<i class="bi bi-three-dots"></i> AI đang suy nghĩ...';
        chatBody.appendChild(typingBubble);
        chatBody.scrollTop = chatBody.scrollHeight;

        // Call backend API
        fetch('/api/chat', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: JSON.stringify({ prompt: text })
        })
        .then(res => {
            if (!res.ok) throw new Error('API Server error');
            return res.json();
        })
        .then(data => {
            const typing = document.getElementById('aiTypingIndicator');
            if (typing) typing.remove();
            appendMessage(data.response || 'Cảm ơn bạn! SANG AI đã nhận được thông tin.', false);
        })
        .catch(err => {
            console.error('Chat AI Error:', err);
            const typing = document.getElementById('aiTypingIndicator');
            if (typing) typing.remove();
            appendMessage('Hệ thống AI đang phản hồi tự động: Đà Lạt và Phú Quốc hiện có nhiều ưu đãi homestay biệt lập rất đẹp! Bạn có thể xem thêm tại mục Homestay.', false);
        });
    }

    // In-App Contact Admin Email Modal Handler
    const contactForm = document.getElementById('contactAdminForm');
    const contactAlert = document.getElementById('contactFormAlert');
    const contactSubmitBtn = document.getElementById('contactSubmitBtn');
    const copyAdminEmailBtn = document.getElementById('copyAdminEmailBtn');

    if (copyAdminEmailBtn) {
        copyAdminEmailBtn.addEventListener('click', () => {
            const emailText = document.getElementById('adminEmailText')?.textContent?.trim() || 'buisang.14032003@gmail.com';
            const markCopied = () => {
                copyAdminEmailBtn.innerHTML = '<i class="bi bi-check-lg text-success"></i>';
                setTimeout(() => {
                    copyAdminEmailBtn.innerHTML = '<i class="bi bi-clipboard"></i>';
                }, 1800);
            };
            if (navigator.clipboard && window.isSecureContext) {
                navigator.clipboard.writeText(emailText).then(markCopied).catch(() => {});
            } else {
                const tmp = document.createElement('textarea');
                tmp.value = emailText;
                tmp.style.position = 'fixed';
                tmp.style.opacity = '0';
                document.body.appendChild(tmp);
                tmp.select();
                try {
                    document.execCommand('copy');
                    markCopied();
                } catch (_) {}
                document.body.removeChild(tmp);
            }
        });
    }

    if (contactForm) {
        contactForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            if (contactAlert) {
                contactAlert.className = 'alert d-none small py-2 px-3 mb-3';
                contactAlert.textContent = '';
            }

            const payload = {
                name: document.getElementById('contactName')?.value?.trim() || '',
                phone: document.getElementById('contactPhone')?.value?.trim() || '',
                email: document.getElementById('contactEmail')?.value?.trim() || '',
                subject: document.getElementById('contactSubject')?.value?.trim() || '',
                message: document.getElementById('contactMessage')?.value?.trim() || ''
            };

            const originalBtnHtml = contactSubmitBtn.innerHTML;
            contactSubmitBtn.disabled = true;
            contactSubmitBtn.innerHTML = '<span class="spinner-border spinner-border-sm me-1"></span> Đang gửi...';

            try {
                const res = await fetch('/api/contact/send', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(payload)
                });
                const data = await res.json();
                if (res.ok && data.success) {
                    contactAlert.className = 'alert alert-success small py-2 px-3 mb-3';
                    contactAlert.innerHTML = '<i class="bi bi-check-circle-fill me-1"></i> ' + (data.message || 'Gửi email thành công!');
                    contactForm.reset();
                } else {
                    contactAlert.className = 'alert alert-danger small py-2 px-3 mb-3';
                    contactAlert.innerHTML = '<i class="bi bi-exclamation-triangle-fill me-1"></i> ' + (data.message || 'Không thể gửi email.');
                }
            } catch (err) {
                contactAlert.className = 'alert alert-danger small py-2 px-3 mb-3';
                contactAlert.innerHTML = '<i class="bi bi-exclamation-triangle-fill me-1"></i> Lỗi kết nối máy chủ. Vui lòng thử lại.';
            } finally {
                contactSubmitBtn.disabled = false;
                contactSubmitBtn.innerHTML = originalBtnHtml;
            }
        });
    }
});
