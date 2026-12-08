/**
 * Name: Tiansheng Fu
 * Course: CS-665 Software Design & Patterns
 * Date: 12/02/2026
 * File Name: Shop.java
 * Description: Manages driver registrations for a retail shop.
 */

package edu.bu.met.cs665.service;

import edu.bu.met.cs665.driver.DeliveryDriver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/** Maintains the collection of registered delivery drivers for a shop. */
public class Shop implements DriverRegistry {
  private final List<DeliveryDriver> drivers = new ArrayList<>();

  /** Registers a driver without creating duplicate entries. */
  @Override
  public void registerDriver(DeliveryDriver driver) {
    Objects.requireNonNull(driver, "Driver must not be null.");
    if (!drivers.contains(driver)) {
      drivers.add(driver);
    }
  }

  /** Removes a registered driver. */
  @Override
  public void removeDriver(DeliveryDriver driver) {
    drivers.remove(driver);
  }

  /** Returns an unmodifiable view of registered drivers. */
  @Override
  public List<DeliveryDriver> getDrivers() {
    return Collections.unmodifiableList(drivers);
  }
}