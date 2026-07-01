# Boundary Test Cases

This document contains boundary value test cases for the User
Authentication & Authorization module.

  -----------------------------------------------------------------------------------------------
  BC ID    Field      Boundary Condition  Test Data                   Expected Result  Priority
  -------- ---------- ------------------- --------------------------- ---------------- ----------
  BC-001   Name       Below minimum       Ravi                        Rejected (**HTTP High
                      length (4                                       400 Bad          
                      characters)                                     Request**)       

  BC-002   Name       Minimum valid       Bharg                       Accepted (**HTTP High
                      length (5                                       201 Created**)   
                      characters)                                                      

  BC-003   Name       Maximum valid       ABCDEFGHIJKLMNOPQRSTUVWX    Accepted (**HTTP High
                      length (24                                      201 Created**)   
                      characters)                                                      

  BC-004   Name       Above maximum       ABCDEFGHIJKLMNOPQRSTUVWXY   Rejected (**HTTP High
                      length (25                                      400 Bad          
                      characters)                                     Request**)       

  BC-005   Email      Valid email format  bhargav@test.com            Accepted (**HTTP High
                                                                      201 Created**)   

  BC-006   Email      Missing '@' symbol  bhargavtest.com             Rejected (**HTTP High
                                                                      400 Bad          
                                                                      Request**)       

  BC-007   Email      Duplicate email     bhargav@test.com (already   Rejected (**HTTP High
                                          registered)                 409 Conflict**)  

  BC-008   Email      Leading and         `bhargav@test.com`          Spaces are       Medium
                      trailing spaces                                 trimmed before   
                                                                      validation.      

  BC-009   Password   Below minimum       Pass123                     Rejected (**HTTP High
                      length                                          400 Bad          
                                                                      Request**)       

  BC-010   Password   Minimum valid       Passw0rd1234                Accepted (**HTTP High
                      length (12                                      201 Created**)   
                      characters)                                                      

  BC-011   Password   Letters only        passwordonly                Rejected (**HTTP Medium
                                                                      400 Bad          
                                                                      Request**)       

  BC-012   Password   Numbers only        123456789012                Rejected (**HTTP Medium
                                                                      400 Bad          
                                                                      Request**)       

  BC-013   Confirm    Matches Password    Passw0rd1234                Accepted         High
           Password                                                                    

  BC-014   Confirm    Does not match      Passw0rd9999                Rejected (**HTTP High
           Password   Password                                        400 Bad          
                                                                      Request**)       

  BC-015   Login      10th failed attempt Attempt 10                  Request is       High
           Attempts   within one hour                                 processed        
                                                                      normally.        

  BC-016   Login      11th failed attempt Attempt 11                  Rejected (**HTTP High
           Attempts   within one hour                                 429 Too Many     
                                                                      Requests**)      
  -----------------------------------------------------------------------------------------------

## Summary

This boundary test suite verifies:

-   Name length limits (minimum and maximum)
-   Email format, uniqueness, and whitespace handling
-   Password length and composition rules
-   Confirm Password matching
-   Login rate-limiting threshold
