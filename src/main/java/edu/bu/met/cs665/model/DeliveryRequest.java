/**
 * Name: Tiansheng Fu
 * Course: CS-665 Software Design & Patterns
 * Date: 12/02/2026
 * File Name: DeliveryRequest.java
 * Description: Represents an immutable product delivery request.
 */

package edu.bu.met.cs665.model;

/** Stores the validated details of an immutable delivery request. */
public final class DeliveryRequest {
  private final String requestId;
  private final String deliveryAddress;
  private final String productDescription;

  /** Creates a delivery request after validating its required fields. */
  public DeliveryRequest(String requestId, String deliveryAddress,
      String productDescription) {
    this.requestId = requireNonBlank(requestId, "Request ID");
    this.deliveryAddress = requireNonBlank(deliveryAddress, "Delivery address");
    this.productDescription = requireNonBlank(productDescription, "Product description");
  }

  /** Validates that a required string value is neither null nor blank. */
  private static String requireNonBlank(String value, String fieldName) {
    if (value == null || value.trim().isEmpty()) {
      throw new IllegalArgumentException(fieldName + " must not be blank.");
    }
    return value;
  }

  /** Returns the request identifier. */
  public String getRequestId() {
    return requestId;
  }

  /** Returns the delivery address. */
  public String getDeliveryAddress() {
    return deliveryAddress;
  }

  /** Returns the product description. */
  public String getProductDescription() {
    return productDescription;
  }
}