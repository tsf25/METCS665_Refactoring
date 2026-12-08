/**
 * Name: Tiansheng Fu
 * Course: CS-665 Software Design & Patterns
 * Date: 12/02/2026
 * File Name: DeliveryObserver.java
 * Description: Defines the delivery notification observer interface.
 * Observer pattern: https://refactoring.guru/design-patterns/observer/java/example
 */

package edu.bu.met.cs665.driver;

import edu.bu.met.cs665.model.DeliveryRequest;

/** Defines the notification behavior for delivery observers. */
public interface DeliveryObserver {

  /** Notifies the observer about a delivery request. */
  void notifyDelivery(DeliveryRequest request);
}