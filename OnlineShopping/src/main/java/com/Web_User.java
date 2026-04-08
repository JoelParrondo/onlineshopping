package com;

import java.util.*;


/**
 * Class Web_User
 */
public class Web_User {

  //
  // Fields
  //

  private String lodin_id;
  private String password;
  
  //
  // Constructors
  //
  public Web_User () { };
  
  //
  // Methods
  //


  //
  // Accessor methods
  //

  /**
   * Set the value of lodin_id
   * @param newVar the new value of lodin_id
   */
  public void setLodin_id (String newVar) {
    lodin_id = newVar;
  }

  /**
   * Get the value of lodin_id
   * @return the value of lodin_id
   */
  public String getLodin_id () {
    return lodin_id;
  }

  /**
   * Set the value of password
   * @param newVar the new value of password
   */
  public void setPassword (String newVar) {
    password = newVar;
  }

  /**
   * Get the value of password
   * @return the value of password
   */
  public String getPassword () {
    return password;
  }

  //
  // Other methods
  //

}
