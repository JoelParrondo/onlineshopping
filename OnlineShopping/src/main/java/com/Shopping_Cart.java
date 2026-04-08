package com;

import java.util.*;


/**
 * Class Shopping_Cart
 */
public class Shopping_Cart {

  //
  // Fields
  //

  private Date created;

  public Vector ordered, uniqueVector = new Vector();
  
  //
  // Constructors
  //
  public Shopping_Cart () { };
  
  //
  // Methods
  //


  //
  // Accessor methods
  //

  /**
   * Set the value of created
   * @param newVar the new value of created
   */
  public void setCreated (Date newVar) {
    created = newVar;
  }

  /**
   * Get the value of created
   * @return the value of created
   */
  public Date getCreated () {
    return created;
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
