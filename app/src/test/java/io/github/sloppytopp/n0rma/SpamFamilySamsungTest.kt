package io.github.sloppytopp.n0rma

import io.github.sloppytopp.n0rma.detect.BleClassifier
import io.github.sloppytopp.n0rma.detect.Kind
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class SpamFamilySamsungTest {
    @Test fun samsungEasyPairingIsASpamFamily() {
        assertEquals(
            "Samsung pairing pop-up",
            BleClassifier.spamFamily(mapOf(0x0075 to byteArrayOf(0x42, 0x09)), emptyMap()),
        )
    }

    @Test fun ordinarySamsungDataIsNot() {
        assertNull(BleClassifier.spamFamily(mapOf(0x0075 to byteArrayOf(0x01, 0x00)), emptyMap()))
        assertNull(BleClassifier.spamFamily(mapOf(0x0075 to byteArrayOf()), emptyMap()))
    }

    @Test fun classifyReturnsSpamKindForSamsung() {
        assertEquals(
            Kind.SPAM,
            BleClassifier.classify(mapOf(0x0075 to byteArrayOf(0x42, 0x09)), emptyMap(), emptyList()).kind,
        )
    }
}
