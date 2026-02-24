package com.ejb.entities;

import com.ejb.entities.Applications;
import java.util.Date;
import javax.annotation.Generated;
import javax.persistence.metamodel.ListAttribute;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="EclipseLink-2.5.2.v20140319-rNA", date="2025-07-21T13:25:01")
@StaticMetamodel(Courses.class)
public class Courses_ { 

    public static volatile SingularAttribute<Courses, String> duration;
    public static volatile SingularAttribute<Courses, String> courseName;
    public static volatile ListAttribute<Courses, Applications> applicationsList;
    public static volatile SingularAttribute<Courses, String> courseCode;
    public static volatile SingularAttribute<Courses, Integer> courseId;
    public static volatile SingularAttribute<Courses, Date> startDate;

}