package unit;

import models.Ride;
import models.RideState;
import strategies.FixedPricing;
import strategies.SurgePricing;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RideTest {

    // تست 1: ایجاد سفر با وضعیت درخواست
    @Test
    public void testRideInitialState() {
        Ride ride = new Ride();
        ride.requestRide();
        assertEquals("REQUESTED", ride.getState().toString());
    }

    // تست 2: تغییر وضعیت سفر به پذیرش
    @Test
    public void testRideAcceptState() {
        Ride ride = new Ride();
        ride.requestRide();
        ride.acceptRide();
        assertEquals("ACCEPTED", ride.getState().toString());
    }

    // تست 3: محاسبه قیمت با استراتژی ثابت
    @Test
    public void testCalculateFareWithFixedPricing() {
        Ride ride = new Ride();
        ride.setPricingStrategy(new FixedPricing());
        ride.setDistance(10.0);
        double fare = ride.calculateFare();
        assertEquals(50.0, fare, 0.01); // فرضاً 5 تومان به ازای هر کیلومتر
    }

    // تست 4: محاسبه قیمت با استراتژی شلوغی
    @Test
    public void testCalculateFareWithSurgePricing() {
        Ride ride = new Ride();
        ride.setPricingStrategy(new SurgePricing());
        ride.setDistance(10.0);
        double fare = ride.calculateFare();
        assertEquals(75.0, fare, 0.01); // فرضاً 7.5 تومان به ازای هر کیلومتر
    }

    // تست 5: لغو سفر
    @Test
    public void testCancelRide() {
        Ride ride = new Ride();
        ride.requestRide();
        ride.cancelRide();
        assertEquals("CANCELLED", ride.getState().toString());
    }

    // تست 6: شروع سفر
    @Test
    public void testStartRide() {
        Ride ride = new Ride();
        ride.requestRide();
        ride.acceptRide();
        ride.startRide();
        assertEquals("STARTED", ride.getState().toString());
    }

    // تست 7: تکمیل سفر
    @Test
    public void testCompleteRide() {
        Ride ride = new Ride();
        ride.requestRide();
        ride.acceptRide();
        ride.startRide();
        ride.completeRide();
        assertEquals("COMPLETED", ride.getState().toString());
    }

    // تست 8: خطا در پذیرش سفر بدون درخواست
    @Test
    public void testAcceptRideWithoutRequest_ThrowsException() {
        Ride ride = new Ride();
        assertThrows(IllegalStateException.class, () -> {
            ride.acceptRide();
        });
    }
}