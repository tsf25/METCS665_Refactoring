/**
 * Name: Tiansheng Fu
 * Course: CS-665 Software Design & Patterns
 * Date: 12/02/2026
 * File Name: Main.java
 * Description: Demonstrates the refactored delivery notification system.
 */

package edu.bu.met.cs665;

import edu.bu.met.cs665.driver.Driver;
import edu.bu.met.cs665.model.DeliveryRequest;
import edu.bu.met.cs665.model.VehicleType;
import edu.bu.met.cs665.service.DeliveryNotificationService;
import edu.bu.met.cs665.service.Shop;

/** Entry point demonstrating a delivery notification broadcast. */
public class Main {

  /** Demonstrates one delivery request sent to one available driver. */
  public static void main(String[] args) {
    Shop shop = new Shop();
    Driver driver = new Driver("D1", VehicleType.VAN);
    shop.registerDriver(driver);

    DeliveryRequest request =
        new DeliveryRequest("REQ-001", "100 Main Street", "Customer package");

    DeliveryNotificationService service = new DeliveryNotificationService(shop);
    service.broadcastDeliveryRequest(request);

    System.out.println("Notifications received: "
        + driver.getReceivedRequests().size());
  }
}