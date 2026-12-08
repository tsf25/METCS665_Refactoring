/**
 * Name: Tiansheng Fu
 * Course: CS-665 Software Design & Patterns
 * Date: 12/02/2026
 * File Name: DriverRegistry.java
 * Description: Interface for managing registered delivery drivers.
 */

package edu.bu.met.cs665.service;

import edu.bu.met.cs665.driver.DeliveryDriver;
import java.util.List;

/** Defines operations for registering, removing, and retrieving delivery drivers. */
public interface DriverRegistry {

  /** Registers a driver if not already registered. */
  void registerDriver(DeliveryDriver driver);

  /** Removes a registered driver. */
  void removeDriver(DeliveryDriver driver);

  /** Returns an unmodifiable list of currently registered drivers. */
  List<DeliveryDriver> getDrivers();
}