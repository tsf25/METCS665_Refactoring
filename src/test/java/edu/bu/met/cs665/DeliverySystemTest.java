/**
 * Name: Tiansheng Fu
 * Course: CS-665 Software Design & Patterns
 * Date: 12/02/2026
 * File Name: DeliverySystemTest.java
 * Description: Unit tests for the refactored delivery notification system.
 * JUnit 4 Assert methods: https://junit.org/junit4/javadoc/4.13/org/junit/Assert.html
 */

package edu.bu.met.cs665;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import edu.bu.met.cs665.dispatch.VehicleTypeDispatchStrategy;
import edu.bu.met.cs665.driver.Driver;
import edu.bu.met.cs665.model.DeliveryRequest;
import edu.bu.met.cs665.model.VehicleType;
import edu.bu.met.cs665.service.DeliveryNotificationService;
import edu.bu.met.cs665.service.Shop;
import org.junit.Test;

/** Verifies driver registration, observer notifications, and dispatch strategies. */
public class DeliverySystemTest {

  @Test
  public void testBroadcastNotifiesFiveDrivers() {
    Shop shop = new Shop();
    Driver[] drivers = {
        new Driver("VAN-1", VehicleType.VAN),
        new Driver("TAXI-1", VehicleType.TAXI),
        new Driver("SCOOTER-1", VehicleType.SCOOTER),
        new Driver("VAN-2", VehicleType.VAN),
        new Driver("SCOOTER-2", VehicleType.SCOOTER)
    };

    for (Driver driver : drivers) {
      shop.registerDriver(driver);
    }

    DeliveryRequest request = newRequest("REQ-001");
    broadcast(shop, request);

    for (Driver driver : drivers) {
      assertEquals(1, driver.getReceivedRequests().size());
      assertSame(request, driver.getReceivedRequests().get(0));
    }
  }

  @Test
  public void testUnavailableDriverIsNotNotified() {
    Shop shop = new Shop();
    Driver driver = new Driver("D1", VehicleType.TAXI);
    driver.setAvailable(false);
    shop.registerDriver(driver);
    broadcast(shop, newRequest("REQ-002"));

    assertTrue(driver.getReceivedRequests().isEmpty());
  }

  @Test
  public void testDuplicateRegistration() {
    Shop shop = new Shop();
    Driver driver = new Driver("D1", VehicleType.VAN);
    shop.registerDriver(driver);
    shop.registerDriver(driver);
    broadcast(shop, newRequest("REQ-003"));

    assertEquals(1, shop.getDrivers().size());
    assertEquals(1, driver.getReceivedRequests().size());
  }

  @Test
  public void testRemovedDriverIsNotNotified() {
    Shop shop = new Shop();
    Driver driver = new Driver("D1", VehicleType.SCOOTER);
    shop.registerDriver(driver);
    shop.removeDriver(driver);
    broadcast(shop, newRequest("REQ-004"));

    assertTrue(driver.getReceivedRequests().isEmpty());
  }

  @Test
  public void testDriverReceivesMultipleRequests() {
    Shop shop = new Shop();
    Driver driver = new Driver("SCOOTER-1", VehicleType.SCOOTER);
    shop.registerDriver(driver);
    DeliveryRequest first = newRequest("REQ-005");
    DeliveryRequest second = newRequest("REQ-006");
    broadcast(shop, first);
    broadcast(shop, second);

    assertEquals(2, driver.getReceivedRequests().size());
    assertSame(first, driver.getReceivedRequests().get(0));
    assertSame(second, driver.getReceivedRequests().get(1));
  }

  @Test
  public void testVehicleTypeDispatchStrategyOnlyNotifiesMatchingDrivers() {
    Shop shop = new Shop();
    Driver vanDriver = new Driver("VAN-1", VehicleType.VAN);
    Driver taxiDriver = new Driver("TAXI-1", VehicleType.TAXI);
    Driver unavailableVan = new Driver("VAN-2", VehicleType.VAN);
    unavailableVan.setAvailable(false);

    shop.registerDriver(vanDriver);
    shop.registerDriver(taxiDriver);
    shop.registerDriver(unavailableVan);

    DeliveryNotificationService service =
        new DeliveryNotificationService(shop, new VehicleTypeDispatchStrategy(VehicleType.VAN));
    DeliveryRequest request = newRequest("REQ-007");
    service.broadcastDeliveryRequest(request);

    assertEquals(1, vanDriver.getReceivedRequests().size());
    assertSame(request, vanDriver.getReceivedRequests().get(0));
    assertTrue(taxiDriver.getReceivedRequests().isEmpty());
    assertTrue(unavailableVan.getReceivedRequests().isEmpty());
  }

  @Test
  public void testSwitchDispatchStrategyAtRuntime() {
    Shop shop = new Shop();
    Driver scooterDriver = new Driver("SCOOTER-1", VehicleType.SCOOTER);
    Driver vanDriver = new Driver("VAN-1", VehicleType.VAN);
    shop.registerDriver(scooterDriver);
    shop.registerDriver(vanDriver);

    DeliveryNotificationService service = new DeliveryNotificationService(shop);
    service.broadcastDeliveryRequest(newRequest("REQ-008"));

    service.setDispatchStrategy(new VehicleTypeDispatchStrategy(VehicleType.SCOOTER));
    service.broadcastDeliveryRequest(newRequest("REQ-009"));

    assertEquals(2, scooterDriver.getReceivedRequests().size());
    assertEquals(1, vanDriver.getReceivedRequests().size());
  }

  /** Creates a delivery request for testing. */
  private DeliveryRequest newRequest(String id) {
    return new DeliveryRequest(id, "100 Main Street", "Package");
  }

  /** Broadcasts a request using the default notification service. */
  private void broadcast(Shop shop, DeliveryRequest request) {
    new DeliveryNotificationService(shop).broadcastDeliveryRequest(request);
  }
}