package observer;

import models.Ride;

public interface NotificationObserver {
    void update(String event, Ride ride);
}