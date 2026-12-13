package quanlyktx;

import junit.framework.Test;
import junit.framework.TestSuite;
import junit.textui.TestRunner;

public class AllTests {
    public static Test suite() {
        TestSuite suite = new TestSuite("QuanLyKTX Test Suite");
        suite.addTestSuite(DinhDangTest.class);
        suite.addTestSuite(DatabaseSmokeTest.class);
        return suite;
    }

    public static void main(String[] args) {
        junit.framework.TestResult result = TestRunner.run(suite());
        System.exit(result.wasSuccessful() ? 0 : 1);
    }
}
