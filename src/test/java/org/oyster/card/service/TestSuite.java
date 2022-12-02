package org.oyster.card.service;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        JourneyTest.class,
        BusTest.class,
        CardTest.class,
        OysterServiceTest.class,
        StationsTest.class,
        TubeTest.class
})
public class TestSuite {
}
