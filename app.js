let html5QrCode;

document.addEventListener('DOMContentLoaded', function() {
    html5QrCode = new Html5Qrcode("reader");
    
    document.getElementById('startBtn').addEventListener('click', startScan);
    document.getElementById('stopBtn').addEventListener('click', stopScan);
    document.getElementById('uploadBtn').addEventListener('click', () => {
        document.getElementById('fileInput').click();
    });
    
    document.getElementById('fileInput').addEventListener('change', handleFileUpload);
});

function startScan() {
    const config = { fps: 10, qrbox: 250 };
    
    html5QrCode.start(
        { facingMode: "environment" },
        config,
        onScanSuccess,
        onScanError
    ).catch(err => {
        console.error(err);
        alert("Gagal mengakses kamera: " + err);
    });
}

function stopScan() {
    html5QrCode.stop().then(() => {
        console.log("QR Code scanning stopped.");
    }).catch(err => {
        console.error(err);
    });
}

function onScanSuccess(decodedText, decodedResult) {
    document.getElementById('result').innerHTML = 
        `<strong>Hasil Scan:</strong><br>${decodedText}<br><br>
         <strong>Format:</strong> ${decodedResult.result.format?.formatName || 'Unknown'}`;
    
    // Otomatis stop setelah berhasil scan
    // stopScan();
}

function onScanError(error) {
    // Error handling - biasanya diabaikan untuk scanning berkelanjutan
}

async function handleFileUpload(event) {
    const file = event.target.files[0];
    if (!file) return;
    
    try {
        const decodedText = await html5QrcodeScanner.scanFile(file, true);
        document.getElementById('result').innerHTML = 
            `<strong>Hasil dari File:</strong><br>${decodedText}`;
    } catch (error) {
        document.getElementById('result').innerHTML = 
            `<strong>Error:</strong> ${error.message}`;
    }
    
    // Reset input file
    event.target.value = '';
}
