package com.ejb.entities;

import com.ejb.entities.Applications;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2025-07-21T13:25:01")
@StaticMetamodel(Students.class)
public class Students_ { 

    public static volatile SingularAttribute<Students, String> password;
    public static volatile ListAttribute<Students, Applications> applicationsList;
    public static volatile SingularAttribute<Students, String> address;
    public static volatile SingularAttribute<Students, String> city;
    public static volatile SingularAttribute<Students, String> phone;
    public static volatile SingularAttribute<Students, String> name;
    public static volatile SingularAttribute<Students, Integer> id;
    public static volatile SingularAttribute<Students, String> state;
    public static volatile SingularAttribute<Students, Boolean> isAdmin;
    public static volatile SingularAttribute<Students, String> email;
    public static volatile SingularAttribute<Students, String> username;

}