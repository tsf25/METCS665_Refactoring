/**
 * Name: Tiansheng Fu
 * Course: CS-665 Software Design & Patterns
 * Date: 12/02/2026
 * File Name: Driver.java
 * Description: Concrete implementation of a delivery driver.
 */

package edu.bu.met.cs665.driver;

import edu.bu.met.cs665.model.DeliveryRequest;
import edu.bu.met.cs665.model.VehicleType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Represents a freelance driver receiving delivery notifications. */
public class Driver implements DeliveryDriver {
  private final String driverId;
  private final VehicleType vehicleType;
  private boolean available = true;
  private final List<DeliveryRequest> receivedRequests = new ArrayList<>();

  /** Creates a driver with a valid identifier and vehicle type. */
  public Driver(String driverId, VehicleType vehicleType) {
    if (driverId == null || driverId.trim().isEmpty()) {
      throw new IllegalArgumentException("Driver ID must not be blank.");
    }
    this.driverId = driverId;
    this.vehicleType = Objects.requireNonNull(vehicleType, "Vehicle type must not be null.");
  }

  /** Returns the driver's identifier. */
  @Override
  public String getDriverId() {
    return driverId;
  }

  /** Returns the driver's vehicle type. */
  @Override
  public VehicleType getVehicleType() {
    return vehicleType;
  }

  /** Indicates whether the driver can receive delivery requests. */
  @Override
  public boolean isAvailable() {
    return available;
  }

  /** Updates availability so dispatch strategies can filter drivers. */
  public void setAvailable(boolean available) {
    this.available = available;
  }

  /** Records a delivery request when the driver is notified. */
  @Override
  public void notifyDelivery(DeliveryRequest request) {
    Objects.requireNonNull(request, "Delivery request must not be null.");
    receivedRequests.add(request);
  }

  /** Returns an unmodifiable view of received delivery requests. */
  public List<DeliveryRequest> getReceivedRequests() {
    return Collections.unmodifiableList(receivedRequests);
  }
}