package com.yourapp.converter.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Database
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "exchange_rates")
data class ExchangeRateEntity(
    @PrimaryKey val base: String,
    val rates: String, // JSON string
    val timestamp: Long
)

@Dao
interface ExchangeRateDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOrUpdate(rate: ExchangeRateEntity)

    @Query("SELECT * FROM exchange_rates WHERE base = :base")
    suspend fun getRateByBase(base: String): ExchangeRateEntity?

    @Query("SELECT * FROM exchange_rates WHERE base = :base")
    fun getRateByBaseFlow(base: String): Flow<ExchangeRateEntity?>
}

@Database(entities = [ExchangeRateEntity::class], version = 2)
abstract class ConverterDatabase : RoomDatabase() {
    abstract fun exchangeRateDao(): ExchangeRateDao
}
