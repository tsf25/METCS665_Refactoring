/**
 * Name: Tiansheng Fu
 * Course: CS-665 Software Design & Patterns
 * Date: 12/02/2026
 * File Name: DeliveryNotificationService.java
 * Description: Coordinates delivery request notifications using a dispatch strategy.
 */

package edu.bu.met.cs665.service;

import edu.bu.met.cs665.dispatch.BroadcastAvailableStrategy;
import edu.bu.met.cs665.dispatch.DispatchStrategy;
import edu.bu.met.cs665.model.DeliveryRequest;
import java.util.Objects;

/** Sends delivery requests to registered drivers using a configurable strategy. */
public class DeliveryNotificationService {
  private final DriverRegistry driverRegistry;
  private DispatchStrategy dispatchStrategy;

  /** Creates a notification service using the default broadcast-to-all strategy. */
  public DeliveryNotificationService(DriverRegistry driverRegistry) {
    this(driverRegistry, new BroadcastAvailableStrategy());
  }

  /** Creates a notification service with a specific driver registry and strategy. */
  public DeliveryNotificationService(DriverRegistry driverRegistry,
      DispatchStrategy dispatchStrategy) {
    this.driverRegistry =
        Objects.requireNonNull(driverRegistry, "Driver registry must not be null.");
    this.dispatchStrategy =
        Objects.requireNonNull(dispatchStrategy, "Dispatch strategy must not be null.");
  }

  /** Updates the dispatch strategy at runtime. */
  public void setDispatchStrategy(DispatchStrategy dispatchStrategy) {
    this.dispatchStrategy =
        Objects.requireNonNull(dispatchStrategy, "Dispatch strategy must not be null.");
  }

  /** Broadcasts a delivery request using the active dispatch strategy. */
  public void broadcastDeliveryRequest(DeliveryRequest request) {
    if (request == null) {
      throw new IllegalArgumentException("Request must not be null.");
    }
    dispatchStrategy.dispatch(request, driverRegistry.getDrivers());
  }
}