package com.spotineil.core.data.panel

import com.spotineil.core.common.PanelConfig
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertThrows
import org.junit.Before
import org.junit.Test

/** A failed read of the account backup must never look like "no backup": that wiped libraries. */
class AccountBackupTest {

    private val server = MockWebServer()
    private lateinit var client: PanelClient

    @Before
    fun setUp() {
        server.start()
        client = PanelClient(
            OkHttpClient(),
            PanelConfig(baseUrl = server.url("/").toString(), apiKey = "k"),
            Json { ignoreUnknownKeys = true },
        )
    }

    @After
    fun tearDown() = server.shutdown()

    @Test
    fun `server error throws instead of returning no backup`() {
        server.enqueue(MockResponse().setResponseCode(500))
        assertThrows(java.io.IOException::class.java) { client.accountBackup("d1") }
    }

    @Test
    fun `missing backup is null`() {
        server.enqueue(MockResponse().setResponseCode(404))
        assertNull(client.accountBackup("d1"))
        server.enqueue(MockResponse().setBody("""{"json":null}"""))
        assertNull(client.accountBackup("d1"))
    }

    @Test
    fun `an incomplete or denied backup must never be treated as an empty library`() {
        for (body in listOf("", "not json", "{}", """{"json":false}""", """{"json":""}""", """{"banned":true,"json":null}""")) {
            server.enqueue(MockResponse().setBody(body))
            assertThrows(java.io.IOException::class.java) { client.accountBackup("d1") }
        }
    }

    @Test
    fun `a rejected upload reports failure`() {
        server.enqueue(MockResponse().setBody("""{"saved":false}"""))
        assertEquals(false, client.saveBackup("d1", "{}", "1.29.0"))
    }

    @Test
    fun `saved backup is returned`() {
        server.enqueue(MockResponse().setBody("""{"json":"{\"liked\":[]}"}"""))
        assertEquals("""{"liked":[]}""", client.accountBackup("d1"))
    }
}
