```kotlin
package org.matrix.vector.daemon

import org.junit.Test
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse
import org.junit.Before
import org.junit.After
import org.matrix.vector.daemon.data.FileSystem
import org.matrix.vector.daemon.CliRequest
import org.matrix.vector.daemon.CliResponse
import org.matrix.vector.daemon.VectorIPC

class CliRequestTest {

    @Before
    fun setup() {
        // Setup any necessary state or mocks before each test
    }

    @After
    fun tearDown() {
        // Clean up any state or mocks after each test
    }

    @Test
    fun testCliRequestSerialization() {
        val request = CliRequest("command", "action", listOf("target1", "target2"), mapOf("option1" to "value1", "option2" to 123))
        val json = VectorIPC.gson.toJson(request)
        val deserializedRequest = VectorIPC.gson.fromJson(json, CliRequest::class.java)
        assertEquals(request.command, deserializedRequest.command)
        assertEquals(request.action, deserializedRequest.action)
        assertEquals(request.targets, deserializedRequest.targets)
        assertEquals(request.options, deserializedRequest.options)
    }

    @Test
    fun testCliResponseSerialization() {
        val response = CliResponse(true, "data", null, true)
        val json = VectorIPC.gson.toJson(response)
        val deserializedResponse = VectorIPC.gson.fromJson(json, CliResponse::class.java)
        assertEquals(response.success, deserializedResponse.success)
        assertEquals(response.data, deserializedResponse.data)
        assertEquals(response.error, deserializedResponse.error)
        assertEquals(response.isFdAttached, deserializedResponse.isFdAttached)
    }

    @Test
    fun testVectorIpcTransmit() {
        val request = CliRequest("command", "action", listOf("target1", "target2"), mapOf("option1" to "value1", "option2" to 123))
        val response = VectorIPC.transmit(request)
        assertTrue(response.success)
        assertNotNull(response.data)
        assertNull(response.error)
        assertFalse(response.isFdAttached)
    }
}
```