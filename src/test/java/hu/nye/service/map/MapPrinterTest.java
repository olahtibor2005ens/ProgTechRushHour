package hu.nye.service.map;

import hu.nye.TestMaps;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MapPrinterTest {
    @Test
    void testMapPrinterCreatesGUICorrectly() {
        String[] lines = MapPrinter.printMap(TestMaps.defaultMap().getMap()).split("\n");

        assertEquals("\t    a  b  c  d  e  f  g  h ", lines[0]);
        assertEquals("     ⍁  ⍁  ⍁  ⍁  ⍁  ⍁  ⍁  ⍁  ⍁  ⍁ ", lines[1]);
        assertEquals("1.\t ⍁  .  .  .  .  .  V  .  V  ⍁ ", lines[2]);
        assertEquals(11, lines.length);
    }
}
