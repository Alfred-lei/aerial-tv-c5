package app.orchard.tv.system

import org.junit.Assert.*
import org.junit.Test

class ControlCenterStatsTest {
    @Test fun aggregateExcludesGuestAndCountsIowaitAsIdle() {
        assertEquals(CpuTicks(22, 107), CpuTicks.parse("cpu 10 2 3 100 7 4 2 1 4 1"))
    }
    @Test fun validInterval() { assertEquals(25, CpuTicks(50, 90).percentSince(CpuTicks(40, 60))) }
    @Test fun rejectsPerCoreMalformedOrInvalid() {
        assertNull(CpuTicks.parse("cpu0 1 2 3 4")); assertNull(CpuTicks.parse("cpu 1 2 x 4")); assertNull(CpuTicks.parse("cpu 1 2 3 -4"))
    }
    @Test fun noSampleAndResetAreNotInvented() {
        assertNull(CpuTicks(1, 2).percentSince(null)); assertNull(CpuTicks(1, 2).percentSince(CpuTicks(1, 2))); assertNull(CpuTicks(1, 2).percentSince(CpuTicks(2, 1)))
    }
}