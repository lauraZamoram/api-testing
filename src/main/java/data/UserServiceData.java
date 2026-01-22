package data;


import utils.TestDataReader;

import static utils.TestDataReader.*;

public interface UserServiceData {
    public static String UTF_8 = "; charset=utf-8";
    public static String NULL_POINTER_EXCEPTION_MESSAGE = "Null pointer exception: ";
    public static String ASSERTION_ERROR_EXCEPTION_MESSAGE = "Assertion error: ";
    public static Long TIME_FOR_MULTIPLE_REQUESTS = Long.valueOf(TestDataReader.getTestData("testdata.time.multiple-requests"));
    public static Long TIME_FOR_SINGLE_REQUEST = Long.valueOf(getTestData("testdata.time.single-request"));



}
