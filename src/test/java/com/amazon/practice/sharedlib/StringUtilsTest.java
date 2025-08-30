package com.amazon.practice.sharedlib;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringUtilsTest {
    @Test
    void testShoutWithNormalString() {
        assertEquals("HELLO!", StringUtils.shout("hello"));
    }

    @Test
    void testShoutWithNull() {
        assertEquals("", StringUtils.shout(null));
    }

    @Test
    void testShoutWithEmptyString() {
        assertEquals("!", StringUtils.shout(""));
    }
}
