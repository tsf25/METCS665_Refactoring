/**
 * Name: Tiansheng Fu
 * Course: CS-665 Software Design & Patterns
 * Date: 12/02/2026
 * File Name: VehicleTypeDispatchStrategy.java
 * Description: Dispatches a delivery request only to available drivers with a specific vehicle.
 */

package edu.bu.met.cs665.dispatch;

import edu.bu.met.cs665.driver.DeliveryDriver;
import edu.bu.met.cs665.model.DeliveryRequest;
import edu.bu.met.cs665.model.VehicleType;
import java.util.List;
import java.util.Objects;

/** Strategy that notifies only available drivers matching a required vehicle type. */
public class VehicleTypeDispatchStrategy implements DispatchStrategy {
  private final VehicleType targetVehicleType;

  /** Creates a strategy targeting the specified vehicle type. */
  public VehicleTypeDispatchStrategy(VehicleType targetVehicleType) {
    this.targetVehicleType =
        Objects.requireNonNull(targetVehicleType, "Target vehicle type must not be null.");
  }

  /** Notifies available drivers whose vehicle type matches the target type. */
  @Override
  public void dispatch(DeliveryRequest request, List<DeliveryDriver> drivers) {
    Objects.requireNonNull(request, "Delivery request must not be null.");
    Objects.requireNonNull(drivers, "Drivers list must not be null.");

    for (DeliveryDriver driver : drivers) {
      if (driver.isAvailable() && driver.getVehicleType() == targetVehicleType) {
        driver.notifyDelivery(request);
      }
    }
  }
}