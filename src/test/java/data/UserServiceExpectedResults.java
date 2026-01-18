package data;

import static utils.TestDataReader.*;

public interface UserServiceExpectedResults {
    public static final int USER_ID_FOR_STATUSCODE_TEST = Integer.parseInt(getTestData("testdata.users.id.one"));
    public static final int USER_ID_FOR_HEADER_TEST = Integer.parseInt(getTestData("testdata.users.id.two")) ;
    public static final int OK_STATUSCODE = Integer.parseInt(getTestData("testdata.statuscode.ok"));
    public static String CONTENT_TYPE_HEADER = getTestData("testdata.headers.content-type");
    public static int NUMBER_OF_USERS = Integer.parseInt(getTestData("testdata.users.total"));
}
