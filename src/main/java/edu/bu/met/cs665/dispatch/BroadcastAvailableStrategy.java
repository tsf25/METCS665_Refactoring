/**
 * Name: Tiansheng Fu
 * Course: CS-665 Software Design & Patterns
 * Date: 12/02/2026
 * File Name: BroadcastAvailableStrategy.java
 * Description: Dispatches a delivery request to all available drivers.
 */

package edu.bu.met.cs665.dispatch;

import edu.bu.met.cs665.driver.DeliveryDriver;
import edu.bu.met.cs665.model.DeliveryRequest;
import java.util.List;
import java.util.Objects;

/** Default strategy that notifies every available registered driver. */
public class BroadcastAvailableStrategy implements DispatchStrategy {

  /** Notifies all drivers in the list who are currently available. */
  @Override
  public void dispatch(DeliveryRequest request, List<DeliveryDriver> drivers) {
    Objects.requireNonNull(request, "Delivery request must not be null.");
    Objects.requireNonNull(drivers, "Drivers list must not be null.");

    for (DeliveryDriver driver : drivers) {
      if (driver.isAvailable()) {
        driver.notifyDelivery(request);
      }
    }
  }
}