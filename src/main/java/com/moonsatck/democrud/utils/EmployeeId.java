package com.moonsatck.democrud.utils;

import java.util.UUID;

public class EmployeeId {

    public static String generateId()
    {
        return UUID.randomUUID().toString().replaceAll("-","").substring(0,10);
    }

}
