import cv2
from pyzbar.pyzbar import decode
import argparse
import os

def scan_from_webcam():
    """Scan QR code dari webcam"""
    cap = cv2.VideoCapture(0)
    
    print("Tekan 'q' untuk keluar, 's' untuk screenshot")
    
    while True:
        ret, frame = cap.read()
        if not ret:
            break
            
        # Decode QR code
        decoded_objects = decode(frame)
        
        # Tampilkan hasil
        for obj in decoded_objects:
            data = obj.data.decode('utf-8')
            print(f"QR Code ditemukan: {data}")
            
            # Gambar bounding box
            points = obj.polygon
            if len(points) > 4:
                hull = cv2.convexHull(np.array([point for point in points], dtype=np.float32))
                cv2.polylines(frame, [hull], True, (0, 255, 0), 3)
            else:
                cv2.polylines(frame, [np.array(points, dtype=np.int32)], True, (0, 255, 0), 3)
            
            # Tampilkan teks
            cv2.putText(frame, data, (50, 50), cv2.FONT_HERSHEY_SIMPLEX, 1, (0, 0, 255), 2)
        
        # Tampilkan video
        cv2.imshow('QR Code Scanner', frame)
        
        key = cv2.waitKey(1) & 0xFF
        if key == ord('q'):
            break
        elif key == ord('s'):
            cv2.imwrite('screenshot.png', frame)
            print("Screenshot disimpan sebagai screenshot.png")
    
    cap.release()
    cv2.destroyAllWindows()

def scan_from_image(image_path):
    """Scan QR code dari file gambar"""
    if not os.path.exists(image_path):
        print(f"File tidak ditemukan: {image_path}")
        return
    
    image = cv2.imread(image_path)
    decoded_objects = decode(image)
    
    if decoded_objects:
        for obj in decoded_objects:
            data = obj.data.decode('utf-8')
            print(f"QR Code ditemukan: {data}")
            print(f"Type: {obj.type}")
            
            # Tampilkan gambar dengan bounding box
            points = obj.polygon
            if len(points) > 4:
                hull = cv2.convexHull(np.array([point for point in points], dtype=np.float32))
                cv2.polylines(image, [hull], True, (0, 255, 0), 3)
            else:
                cv2.polylines(image, [np.array(points, dtype=np.int32)], True, (0, 255, 0), 3)
            
            cv2.imshow('QR Code Result', image)
            cv2.waitKey(0)
            cv2.destroyAllWindows()
    else:
        print("Tidak ada QR code ditemukan")

if __name__ == "__main__":
    parser = argparse.ArgumentParser(description='QR Code Reader')
    parser.add_argument('--mode', choices=['webcam', 'image'], default='webcam',
                       help='Mode scanning: webcam atau image')
    parser.add_argument('--image', type=str, help='Path ke file gambar')
    
    args = parser.parse_args()
    
    if args.mode == 'webcam':
        scan_from_webcam()
    elif args.mode == 'image' and args.image:
        scan_from_image(args.image)
    else:
        print("Mode tidak valid atau file gambar tidak disediakan")
