/**
 * Name: Tiansheng Fu
 * Course: CS-665 Software Design & Patterns
 * Date: 12/02/2026
 * File Name: DeliveryDriver.java
 * Description: Abstraction for a delivery driver combining observer and driver state.
 */

package edu.bu.met.cs665.driver;

import edu.bu.met.cs665.model.VehicleType;

/** Represents a delivery driver that can be inspected and notified. */
public interface DeliveryDriver extends DeliveryObserver {

  /** Returns the driver's unique identifier. */
  String getDriverId();

  /** Returns the driver's vehicle type. */
  VehicleType getVehicleType();

  /** Indicates whether the driver is currently available for deliveries. */
  boolean isAvailable();
}