import pika
import json
import time
import uuid
from datetime import datetime

# CONFIG -----------------------------------------------------
RABBIT_HOST = "localhost"
QUEUE_NAME = "device_measurements_queue"

# Folosim un device_id fix
DEVICE_ID = str(uuid.uuid4())
INTERVAL_SECONDS = 20  # pune 600 pt 10 minute reale
# ------------------------------------------------------------

def send_measurement(channel):
    timestamp = datetime.now().strftime("%Y-%m-%dT%H:%M:%S")

    measurement = {
        "timestamp": timestamp,
        "deviceId": DEVICE_ID,
        "measurementValue": round(1 + 3 * time.time() % 1, 2)
    }

    message = json.dumps(measurement)
    channel.basic_publish(exchange="", routing_key=QUEUE_NAME, body=message.encode())

    print(f"[SENT] {message}")

def main():
    print("Connecting to RabbitMQ...")
    
    connection = pika.BlockingConnection(pika.ConnectionParameters(host=RABBIT_HOST))
    channel = connection.channel()
    channel.queue_declare(queue=QUEUE_NAME, durable=True)

    print(f"Simulator started.\nDevice ID: {DEVICE_ID}\nSending every {INTERVAL_SECONDS} seconds...\n")

    try:
        while True:
            send_measurement(channel)
            time.sleep(INTERVAL_SECONDS)
    except KeyboardInterrupt:
        print("\nSimulator stopped.")
    finally:
        connection.close()

if __name__ == "__main__":
    main()
