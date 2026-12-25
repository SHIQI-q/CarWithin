package com.example.carwithin

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * 力刻 戈壁250（MotoFUN / EasyConn 5G TFT）。
 * 车机通过 WiFi P2P `EASYCONN_5G-<后缀>` 与手机通信，媒体协商 1024×496，
 * 协议流程复用本田 TFT 的 EasyConn RV 通道。
 */
class LikemotoGobi250Test {
    @Test
    fun presetUsesEasyConnTftProfile() {
        val model = InstrumentModel.LIKEMOTO
        val profile = model.profile!!
        assertEquals(800, profile.width())
        assertEquals(480, profile.height())
        assertEquals(25, profile.fps())
        assertEquals(4000000, profile.bitrate())
        assertEquals(StreamProfile.Transport.LIKEMOTO_TCP, profile.transport())
        assertTrue(profile.easyConn())
        assertTrue(profile.hondaTft())
        assertTrue(profile.likemoto())
        assertEquals("net.easyconn.carman.motofun", profile.pxcPackage("com.example.carwithin"))
        assertTrue(model.usesNamedAp)
        assertEquals("192.168.49.1", model.apGateway)
        assertTrue(model.supportsPeer)
    }

    @Test
    fun matchesOnlyEasyConn5gPeers() {
        assertTrue(InstrumentModel.LIKEMOTO.matches("EASYCONN_5G-A1B2C3"))
        assertTrue(InstrumentModel.LIKEMOTO.matches("easyconn_5g-a1b2c3"))
        assertFalse(InstrumentModel.LIKEMOTO.matches("DIRECT-go-EASYCONN_5G-A1B2C3"))
        assertFalse(InstrumentModel.LIKEMOTO.matches("EASYCONN_5G-"))
        assertFalse(InstrumentModel.LIKEMOTO.matches("NWG150-C885B9"))
        assertFalse(InstrumentModel.LIKEMOTO.matches(null))
    }
}