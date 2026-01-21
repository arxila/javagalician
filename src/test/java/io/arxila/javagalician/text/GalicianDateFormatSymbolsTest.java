/*
 * =========================================================================
 *
 *   Copyright (c) 2009-2025 Arxila OSS (https://arxila.io)
 *
 *   Licensed under the Apache License, Version 2.0 (the "License");
 *   you may not use this file except in compliance with the License.
 *   You may obtain a copy of the License at
 *
 *       http://www.apache.org/licenses/LICENSE-2.0
 *
 *   Unless required by applicable law or agreed to in writing, software
 *   distributed under the License is distributed on an "AS IS" BASIS,
 *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or
 *   implied. See the License for the specific language governing
 *   permissions and limitations under the License.
 *
 * =========================================================================
 */
package io.arxila.javagalician.text;

import io.arxila.javagalician.constants.Locales;
import io.arxila.javagalician.util.spi.GalicianTimeZoneNameProvider;
import java.util.Calendar;
import java.util.TimeZone;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class GalicianDateFormatSymbolsTest {

    private GalicianDateFormatSymbols dateFormatSymbols = new GalicianDateFormatSymbols();


    @Test
    public void testWeekdays() throws Exception {
        assertEquals("luns", this.dateFormatSymbols.getWeekdays()[Calendar.MONDAY]);
        assertEquals("xoves", this.dateFormatSymbols.getWeekdays()[Calendar.THURSDAY]);
        assertEquals("venres", this.dateFormatSymbols.getWeekdays()[Calendar.FRIDAY]);
    }


    @Test
    public void testTimeZoneNames() throws Exception {
        final TimeZone timeZone1 = TimeZone.getTimeZone("CEST");
        System.out.println(timeZone1.getDisplayName(Locales.GALICIAN_ES));
        System.out.println(timeZone1.getDisplayName(Locales.CASTILIAN));
        final GalicianTimeZoneNameProvider prov = new GalicianTimeZoneNameProvider();
        System.out.println("-"+prov.getDisplayName("CEST", false, TimeZone.LONG, Locales.GALICIAN_ES) + "-");
    }

}
