// ==================== ALBUM FILTERING ====================
function filterAlbumsByArtist() {
    const artistId = document.getElementById('idArtis')?.value;
    const albumSelect = document.getElementById('idAlbum');
    const albumHidden = document.getElementById('idAlbumHidden');

    if (!albumSelect) return;

    if (!artistId) {
        albumSelect.disabled = true;
        albumSelect.value = '';
        if (albumHidden) albumHidden.value = '';
        albumSelect.querySelectorAll('option[data-artis]')
            .forEach(opt => opt.style.display = 'none');
        return;
    }

    // Show albums for selected artist
    const visibleOptions = [];
    albumSelect.querySelectorAll('option[data-artis]').forEach(opt => {
        const isMatch = opt.dataset.artis === artistId;
        opt.style.display = isMatch ? 'block' : 'none';
        if (isMatch) visibleOptions.push(opt);
    });

    albumSelect.disabled = false;
    albumSelect.value = '';
    if (albumHidden) albumHidden.value = '';

    if (visibleOptions.length === 0) {
        alert("This artist doesn't have any albums yet");
    }
}

// Sync album select with hidden input
function syncAlbumValue() {
    const albumSelect = document.getElementById('idAlbum');
    const albumHidden = document.getElementById('idAlbumHidden');
    if (albumSelect && albumHidden) {
        albumHidden.value = albumSelect.value;
    }
}

// ==================== IMAGE UPLOAD ====================
function setupImageUpload(inputId, previewId, noTextId, dropAreaId) {
    const input = document.getElementById(inputId);
    const preview = document.getElementById(previewId);
    const noText = document.getElementById(noTextId);
    const dropArea = document.getElementById(dropAreaId);

    if (!input || !preview || !noText || !dropArea) return;

    const showPreview = (file) => {
        if (!file) return;

        if (file.size > 5 * 1024 * 1024) {
            alert('File size must be less than 5MB');
            input.value = '';
            return;
        }

        const reader = new FileReader();
        reader.onload = (e) => {
            preview.src = e.target.result;
            preview.classList.add('active');
            noText.style.display = 'none';
        };
        reader.readAsDataURL(file);
    };

    // File input change
    input.addEventListener('change', () => showPreview(input.files[0]));

    // Drag and drop
    ['dragover', 'dragleave', 'drop'].forEach(eventName => {
        dropArea.addEventListener(eventName, (e) => {
            e.preventDefault();
            dropArea.style.borderColor = eventName === 'dragover' ? '#1DB954' : '#4F5862';

            if (eventName === 'drop') {
                const file = e.dataTransfer.files[0];
                if (file?.type.startsWith('image/')) {
                    input.files = e.dataTransfer.files;
                    showPreview(file);
                }
            }
        });
    });
}

// ==================== DUPLICATE CHECK ====================
async function checkDuplicate(endpoint, inputId, resultsId, listId, itemName) {
    const input = document.getElementById(inputId);
    const results = document.getElementById(resultsId);
    const list = document.getElementById(listId);

    if (!input || !results || !list) return;

    const value = input.value.trim();
    if (!value) {
        alert(`Please enter ${itemName} name first`);
        return;
    }

    results.classList.add('active');
    list.innerHTML = '<li class="check-results-item">Searching...</li>';

    try {
        const response = await fetch(`${endpoint}?name=${encodeURIComponent(value)}`);
        if (!response.ok) throw new Error(`HTTP ${response.status}`);

        const data = await response.json();

        if (!data || data.length === 0) {
            list.innerHTML = `<li class="no-results">✓ No similar ${itemName}s found</li>`;
        } else {
            list.innerHTML = data.map(item => {
                const title = item.judulLagu || item.judulAlbum;
                const artist = item.namaArtis || 'Unknown Artist';
                return `<li class="check-results-item">${title} - ${artist}</li>`;
            }).join('');
        }
    } catch (error) {
        console.error(`Error checking ${itemName}:`, error);
        list.innerHTML = `<li class="no-results" style="color: #ff6b6b;">⚠ Error checking ${itemName}s</li>`;
    }
}

function checkSong() {
    checkDuplicate('/song/check', 'judulLagu', 'checkResults', 'checkResultsList', 'song');
}


// ==================== INITIALIZATION ====================
document.addEventListener('DOMContentLoaded', () => {
    // Setup image uploads
    setupImageUpload('gambarLaguInput', 'previewImageSong', 'noImageTextSong', 'dropAreaSong');
    setupImageUpload('judulGambarInput', 'previewImageAlbum', 'noImageTextAlbum', 'dropAreaAlbum');
    setupImageUpload('gambarArtisInput', 'previewImageArtist', 'noImageTextArtist', 'dropAreaArtist');

    // Sync album dropdown with hidden input
    const albumSelect = document.getElementById('idAlbum');
    if (albumSelect) {
        albumSelect.addEventListener('change', syncAlbumValue);
    }
});