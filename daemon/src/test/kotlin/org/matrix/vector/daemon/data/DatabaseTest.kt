```kotlin
package org.matrix.vector.daemon.data

import android.content.Context
import org.junit.Assert
import org.junit.Test
import java.io.File

class DatabaseTest {

    @Test
    fun `test database creation`() {
        val context: Context = FakeContext()
        val database = Database(context)
        val db = database.writableDatabase
        Assert.assertNotNull(db)
        db.close()
    }

    @Test
    fun `test database version`() {
        val context: Context = FakeContext()
        val database = Database(context)
        val db = database.writableDatabase
        Assert.assertEquals(4, db.version)
        db.close()
    }

    @Test
    fun `test database tables creation`() {
        val context: Context = FakeContext()
        val database = Database(context)
        val db = database.writableDatabase
        val cursor = db.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null)
        val tables = mutableListOf<String>()
        while (cursor.moveToNext()) {
            tables.add(cursor.getString(0))
        }
        cursor.close()
        Assert.assertTrue(tables.contains("modules"))
        Assert.assertTrue(tables.contains("scope"))
        Assert.assertTrue(tables.contains("configs"))
        db.close()
    }

    @Test
    fun `test database onDowngrade`() {
        val context: Context = FakeContext()
        val database = Database(context)
        val db = database.writableDatabase
        database.onDowngrade(db, 101, 4)
        val cursor = db.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null)
        val tables = mutableListOf<String>()
        while (cursor.moveToNext()) {
            tables.add(cursor.getString(0))
        }
        cursor.close()
        Assert.assertTrue(tables.contains("modules"))
        Assert.assertTrue(tables.contains("scope"))
        Assert.assertTrue(tables.contains("configs"))
        db.close()
    }

    @Test
    fun `test database onUpgrade`() {
        val context: Context = FakeContext()
        val database = Database(context)
        val db = database.writableDatabase
        database.onUpgrade(db, 3, 4)
        val cursor = db.rawQuery("SELECT name FROM sqlite_master WHERE type='table'", null)
        val tables = mutableListOf<String>()
        while (cursor.moveToNext()) {
            tables.add(cursor.getString(0))
        }
        cursor.close()
        Assert.assertTrue(tables.contains("modules"))
        Assert.assertTrue(tables.contains("scope"))
        Assert.assertTrue(tables.contains("configs"))
        db.close()
    }
}
```