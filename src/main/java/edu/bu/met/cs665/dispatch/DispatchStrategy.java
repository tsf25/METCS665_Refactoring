/**
 * Name: Tiansheng Fu
 * Course: CS-665 Software Design & Patterns
 * Date: 12/02/2026
 * File Name: DispatchStrategy.java
 * Description: Strategy interface for dispatching delivery requests to drivers.
 * Strategy pattern: https://refactoring.guru/design-patterns/strategy
 */

package edu.bu.met.cs665.dispatch;

import edu.bu.met.cs665.driver.DeliveryDriver;
import edu.bu.met.cs665.model.DeliveryRequest;
import java.util.List;

/** Defines a strategy for selecting and notifying drivers about a delivery request. */
public interface DispatchStrategy {

  /** Dispatches a delivery request to qualifying drivers. */
  void dispatch(DeliveryRequest request, List<DeliveryDriver> drivers);
}