package com.ejb.entities;

import com.ejb.entities.Courses;
import com.ejb.entities.Students;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2025-07-21T13:25:01")
@StaticMetamodel(Applications.class)
public class Applications_ { 

    public static volatile SingularAttribute<Applications, Students> studentId;
    public static volatile SingularAttribute<Applications, Integer> id;
    public static volatile SingularAttribute<Applications, Courses> courseId;
    public static volatile SingularAttribute<Applications, Date> applicationDate;
    public static volatile SingularAttribute<Applications, String> status;

}