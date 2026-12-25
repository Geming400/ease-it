package fr.geming400.easeit;

import fr.geming400.easeit.client.Utils;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class UtilsTests {
    @Test
    void withFixedAlphaTest() {
        Assertions.assertEquals(0xFFFFFFFF, Utils.withFixedAlpha(255, 0xFFFFFFFF));
        Assertions.assertEquals(0x05FFFFFF, Utils.withFixedAlpha(0x05, 0xFFFFFFFF));
        Assertions.assertEquals(0x05FFFFFF, Utils.withFixedAlpha(0x04, 0xFFFFFFFF));
        Assertions.assertEquals(0x05FFFFFF, Utils.withFixedAlpha(0x03, 0xFFFFFFFF));
        Assertions.assertEquals(0x05FFFFFF, Utils.withFixedAlpha(0x02, 0xFFFFFFFF));
        Assertions.assertEquals(0x05FFFFFF, Utils.withFixedAlpha(0x01, 0xFFFFFFFF));
        Assertions.assertEquals(0x00FFFFFF, Utils.withFixedAlpha(0x00, 0xFFFFFFFF));
    }
}
