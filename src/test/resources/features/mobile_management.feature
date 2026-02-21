Feature: Restful API

  @TC01
  Scenario Outline: Verify Apple MacBook Pro 16 with Intel Core i9 can be created
    Given User have the details for a new object
    When User send a request to create the object with "<TestData>" data
    Then the response code should be 200
    And the object should be created with the correct name and id

    Examples:
      | TestData |
      | TC01     |

  @TC02
  Scenario Outline: Verify Samsung Galaxy S23 can be retrieved by id
    Given User have created an object using "<TestData>" data
    When User send a request to get the object by id
    Then the response code should be 200
    And the object name and id should match the created object

    Examples:
      | TestData |
      | TC02     |

  @TC03
  Scenario Outline: Verify all objects are returned in the list
    When User send a request to get all objects
    Then the response code should be 200
    And the response should return a list of objects

    Examples:
      | TestData |
      | TC03     |

  @TC04
  Scenario Outline: Verify Dell XPS 15 details can be updated
    Given User have created an object using "<TestData>" data
    When User send a request to update the object with "<TestData>_update" data
    Then the response code should be 200
    And the object should be updated with the new name

    Examples:
      | TestData |
      | TC04     |

  @TC05
  Scenario Outline: Verify Test Item can be deleted successfully
    Given User have created an object using "<TestData>" data
    When User send a request to delete the object
    Then the response code should be 200
    And the object should be deleted successfully

    Examples:
      | TestData |
      | TC05     |

  @TC06
  Scenario Outline: Verify error is returned for an object that does not exist
    When User send a request to get an object with invalid id from "<TestData>" data
    Then the response code should be 404

    Examples:
      | TestData |
      | TC06     |