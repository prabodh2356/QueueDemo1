class Queue {
    int maxSize;
    String[] QueueArray;
    int front;
    int rear;
    int count;

    Queue(int size) {
        maxSize = size;
        QueueArray = new String[maxSize];
        front = 0;
        rear = -1;
        count = 0;
    }

    public void enQueue(String value) {
        if (count == maxSize) {
            System.out.println("Queue is full");
        } else {
            rear = (rear + 1) % maxSize;
            QueueArray[rear] = value;
            count++;
            System.out.println("Event added: " + value);
        }
    }

    public void deQueue() {
        if (count == 0) {
            System.out.println("Queue is empty");
        } else {
            System.out.println(QueueArray[front] + " is served");
            front = (front + 1) % maxSize;
            count--;
        }
    }

    public void display() {
        if (count == 0) {
            System.out.println("No events pending");
        } else {
            System.out.println("Final Event List is as follows:");
            int temp = front;
            for (int i = 0; i < count; i++) {
                System.out.println(QueueArray[temp]);
                temp = (temp + 1) % maxSize;
            }
        }
    }

    public void cancel(String value) {
        if (count == 0) {
            System.out.println("No event to be cancelled");
            return;
        }

        int temp = front;
        boolean found = false;

        for (int j = 0; j < count; j++) {
            if (QueueArray[temp].equals(value)) {
                System.out.println("Event canceled: " + QueueArray[temp]);

                // Shift elements left
                for (int k = temp; k != rear; k = (k + 1) % maxSize) {
                    QueueArray[k] = QueueArray[(k + 1) % maxSize];
                }

                rear = (rear - 1 + maxSize) % maxSize;
                count--;
                found = true;
                break;
            }
            temp = (temp + 1) % maxSize;
        }

        if (!found) {
            System.out.println("Event '" + value + "' not found in the queue.");
        }
    }
}

class QueueDemo1 {
    public static void main(String[] args) {
        Queue Queue1 = new Queue(5);

        Queue1.enQueue("Annual Day");
        Queue1.enQueue("Induction");
        Queue1.enQueue("Result");
        Queue1.enQueue("Artclub");
        Queue1.enQueue("SportsDay");

        Queue1.deQueue();   // Removes "Annual Day"
        Queue1.display();
    }
}


