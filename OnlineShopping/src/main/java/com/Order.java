package com;

import java.util.*;


/**
 * Class Order
 */
public class Order {

  //
  // Fields
  //

  private String number;
  private Date ordered;
  private Date shipped;
  private Address ship_to;
  private undef status;
  private Real total;

  public Payment m_ordered, unique;

  public Vector ordered, uniqueVector = new Vector();
  
  //
  // Constructors
  //
  public Order () { };
  
  //
  // Methods
  //


  //
  // Accessor methods
  //

  /**
   * Set the value of number
   * @param newVar the new value of number
   */
  public void setNumber (String newVar) {
    number = newVar;
  }

  /**
   * Get the value of number
   * @return the value of number
   */
  public String getNumber () {
    return number;
  }

  /**
   * Set the value of ordered
   * @param newVar the new value of ordered
   */
  public void setOrdered (Date newVar) {
    ordered = newVar;
  }

  /**
   * Get the value of ordered
   * @return the value of ordered
   */
  public Date getOrdered () {
    return ordered;
  }

  /**
   * Set the value of shipped
   * @param newVar the new value of shipped
   */
  public void setShipped (Date newVar) {
    shipped = newVar;
  }

  /**
   * Get the value of shipped
   * @return the value of shipped
   */
  public Date getShipped () {
    return shipped;
  }

  /**
   * Set the value of ship_to
   * @param newVar the new value of ship_to
   */
  public void setShip_to (Address newVar) {
    ship_to = newVar;
  }

  /**
   * Get the value of ship_to
   * @return the value of ship_to
   */
  public Address getShip_to () {
    return ship_to;
  }

  /**
   * Set the value of status
   * @param newVar the new value of status
   */
  public void setStatus (undef newVar) {
    status = newVar;
  }

  /**
   * Get the value of status
   * @return the value of status
   */
  public undef getStatus () {
    return status;
  }

  /**
   * Set the value of total
   * @param newVar the new value of total
   */
  public void setTotal (Real newVar) {
    total = newVar;
  }

  /**
   * Get the value of total
   * @return the value of total
   */
  public Real getTotal () {
    return total;
  }

  /**
   * Set the value of m_ordered, unique
   * @param newVar the new value of m_ordered, unique
   */
  public void setOrdered, unique (Payment newVar) {
    m_ordered, unique = newVar;
  }

  /**
   * Get the value of m_ordered, unique
   * @return the value of m_ordered, unique
   */
  public Payment getOrdered, unique () {
    return m_ordered, unique;
  }

  /**
   * Add a Ordered, unique object to the ordered, uniqueVector List
   */
  public void addOrdered, unique (LineItem new_object) {
    ordered, uniqueVector.add(new_object);
  }

  /**
   * Remove a Ordered, unique object from ordered, uniqueVector List
   */
  public void removeOrdered, unique (LineItem new_object)
  {
    ordered, uniqueVector.remove(new_object);
  }

  /**
   * Get the List of Ordered, unique objects held by ordered, uniqueVector
   * @return List of Ordered, unique objects held by ordered, uniqueVector
   */
  public List getOrdered, uniqueList () {
    return (List) ordered, uniqueVector;
  }


  //
  // Other methods
  //

}
