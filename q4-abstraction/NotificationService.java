/*
 * Name: Princess Akua Tetteh
 * Student ID: 22488678
 * Question: 4 - Abstraction
 */

import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    private List<Notification> notifications = new ArrayList<>();

    public void addNotification(Notification notification) {
        notifications.add(notification);
    }

    public double sendAll() {

        double totalCost = 0;

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    public void scheduleAll(String dateTime) {

        for (Notification notification : notifications) {

            if (notification instanceof Schedulable schedulable
                    && notification.isValidRecipient()) {

                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}