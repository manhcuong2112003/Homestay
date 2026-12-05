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

    // Smart Email Link: Mobile -> native mailto: (Gmail/Apple Mail app), Desktop -> Gmail Web Compose
    const smartEmailLinks = document.querySelectorAll('.js-smart-email');
    if (smartEmailLinks.length > 0) {
        const isMobile = /Android|iPhone|iPad|iPod|IEMobile|Opera Mini/i.test(navigator.userAgent)
            || (navigator.platform === 'MacIntel' && navigator.maxTouchPoints > 1);
        if (!isMobile) {
            const gmailComposeUrl = 'https://mail.google.com/mail/?view=cm&fs=1&to=buisang.14032003@gmail.com&su='
                + encodeURIComponent('Liên hệ hỗ trợ - SANG Homestay');
            smartEmailLinks.forEach(link => {
                link.setAttribute('href', gmailComposeUrl);
                link.setAttribute('target', '_blank');
                link.setAttribute('rel', 'noopener noreferrer');
            });
        }
    }
});
