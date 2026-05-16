package com.yourapp.converter.utils

object UnitConversionHelper {
    // Length conversions (to meters)
    fun convertLength(value: Double, from: String, to: String): Double {
        val toMeter = when (from) {
            "Meter" -> value
            "Kilometer" -> value * 1000
            "Centimeter" -> value / 100
            "Millimeter" -> value / 1000
            "Mile" -> value * 1609.34
            "Yard" -> value * 0.9144
            "Foot" -> value * 0.3048
            "Inch" -> value * 0.0254
            else -> value
        }

        return when (to) {
            "Meter" -> toMeter
            "Kilometer" -> toMeter / 1000
            "Centimeter" -> toMeter * 100
            "Millimeter" -> toMeter * 1000
            "Mile" -> toMeter / 1609.34
            "Yard" -> toMeter / 0.9144
            "Foot" -> toMeter / 0.3048
            "Inch" -> toMeter / 0.0254
            else -> toMeter
        }
    }

    // Weight conversions (to kg)
    fun convertWeight(value: Double, from: String, to: String): Double {
        val toKg = when (from) {
            "Kilogram" -> value
            "Gram" -> value / 1000
            "Milligram" -> value / 1_000_000
            "Pound" -> value * 0.453592
            "Ounce" -> value * 0.0283495
            "Ton" -> value * 1000
            else -> value
        }

        return when (to) {
            "Kilogram" -> toKg
            "Gram" -> toKg * 1000
            "Milligram" -> toKg * 1_000_000
            "Pound" -> toKg / 0.453592
            "Ounce" -> toKg / 0.0283495
            "Ton" -> toKg / 1000
            else -> toKg
        }
    }

    // Temperature (special case - not linear)
    fun convertTemperature(value: Double, from: String, to: String): Double {
        val celsius = when (from) {
            "Celsius" -> value
            "Fahrenheit" -> (value - 32) * 5 / 9
            "Kelvin" -> value - 273.15
            else -> value
        }

        return when (to) {
            "Celsius" -> celsius
            "Fahrenheit" -> (celsius * 9 / 5) + 32
            "Kelvin" -> celsius + 273.15
            else -> celsius
        }
    }

    // Area conversions (to square meters)
    fun convertArea(value: Double, from: String, to: String): Double {
        val toSqMeter = when (from) {
            "Square Meter" -> value
            "Square Kilometer" -> value * 1_000_000
            "Square Centimeter" -> value / 10000
            "Square Mile" -> value * 2.58999e6
            "Square Yard" -> value * 0.836127
            "Square Foot" -> value * 0.092903
            "Hectare" -> value * 10000
            "Acre" -> value * 4046.86
            else -> value
        }

        return when (to) {
            "Square Meter" -> toSqMeter
            "Square Kilometer" -> toSqMeter / 1_000_000
            "Square Centimeter" -> toSqMeter * 10000
            "Square Mile" -> toSqMeter / 2.58999e6
            "Square Yard" -> toSqMeter / 0.836127
            "Square Foot" -> toSqMeter / 0.092903
            "Hectare" -> toSqMeter / 10000
            "Acre" -> toSqMeter / 4046.86
            else -> toSqMeter
        }
    }

    // Pressure conversions (to Pascal)
    fun convertPressure(value: Double, from: String, to: String): Double {
        val toPascal = when (from) {
            "Pascal" -> value
            "Kilopascal" -> value * 1000
            "Bar" -> value * 100000
            "Atmosphere" -> value * 101325
            "PSI" -> value * 6894.76
            "mmHg" -> value * 133.322
            else -> value
        }

        return when (to) {
            "Pascal" -> toPascal
            "Kilopascal" -> toPascal / 1000
            "Bar" -> toPascal / 100000
            "Atmosphere" -> toPascal / 101325
            "PSI" -> toPascal / 6894.76
            "mmHg" -> toPascal / 133.322
            else -> toPascal
        }
    }

    // Energy conversions (to Joules)
    fun convertEnergy(value: Double, from: String, to: String): Double {
        val toJoules = when (from) {
            "Joule" -> value
            "Kilojoule" -> value * 1000
            "Calorie" -> value * 4.184
            "Kilocalorie" -> value * 4184
            "Watt-hour" -> value * 3600
            "Kilowatt-hour" -> value * 3.6e6
            "Electron Volt" -> value * 1.602e-19
            else -> value
        }

        return when (to) {
            "Joule" -> toJoules
            "Kilojoule" -> toJoules / 1000
            "Calorie" -> toJoules / 4.184
            "Kilocalorie" -> toJoules / 4184
            "Watt-hour" -> toJoules / 3600
            "Kilowatt-hour" -> toJoules / 3.6e6
            "Electron Volt" -> toJoules / 1.602e-19
            else -> toJoules
        }
    }

    // Speed conversions (to m/s)
    fun convertSpeed(value: Double, from: String, to: String): Double {
        val toMsec = when (from) {
            "Meter per second" -> value
            "Kilometer per hour" -> value / 3.6
            "Mile per hour" -> value * 0.44704
            "Foot per second" -> value * 0.3048
            "Knot" -> value * 0.51444
            else -> value
        }

        return when (to) {
            "Meter per second" -> toMsec
            "Kilometer per hour" -> toMsec * 3.6
            "Mile per hour" -> toMsec / 0.44704
            "Foot per second" -> toMsec / 0.3048
            "Knot" -> toMsec / 0.51444
            else -> toMsec
        }
    }

    // Force conversions (to Newton)
    fun convertForce(value: Double, from: String, to: String): Double {
        val toNewton = when (from) {
            "Newton" -> value
            "Kilonewton" -> value * 1000
            "Pound-force" -> value * 4.44822
            "Dyne" -> value / 100000
            else -> value
        }

        return when (to) {
            "Newton" -> toNewton
            "Kilonewton" -> toNewton / 1000
            "Pound-force" -> toNewton / 4.44822
            "Dyne" -> toNewton * 100000
            else -> toNewton
        }
    }

    // Digital storage conversions (to Bytes)
    fun convertDigital(value: Double, from: String, to: String): Double {
        val toBytes = when (from) {
            "Byte" -> value
            "Kilobyte" -> value * 1024
            "Megabyte" -> value * 1024 * 1024
            "Gigabyte" -> value * 1024 * 1024 * 1024
            "Terabyte" -> value * 1024L * 1024 * 1024 * 1024
            "Petabyte" -> value * 1024L * 1024 * 1024 * 1024 * 1024
            "Bit" -> value / 8
            "Kilobit" -> value * 1024 / 8
            "Megabit" -> value * 1024 * 1024 / 8
            "Gigabit" -> value * 1024 * 1024 * 1024 / 8
            else -> value
        }

        return when (to) {
            "Byte" -> toBytes
            "Kilobyte" -> toBytes / 1024
            "Megabyte" -> toBytes / (1024 * 1024)
            "Gigabyte" -> toBytes / (1024 * 1024 * 1024)
            "Terabyte" -> toBytes / (1024L * 1024 * 1024 * 1024)
            "Petabyte" -> toBytes / (1024L * 1024 * 1024 * 1024 * 1024)
            "Bit" -> toBytes * 8
            "Kilobit" -> toBytes * 8 / 1024
            "Megabit" -> toBytes * 8 / (1024 * 1024)
            "Gigabit" -> toBytes * 8 / (1024 * 1024 * 1024)
            else -> toBytes
        }
    }

    data class ConversionResult(
        val unit: String,
        val symbol: String,
        val value: Double
    )

    fun getUnitSymbol(unit: String): String = when (unit) {
        "Meter" -> "m"
        "Kilometer" -> "km"
        "Centimeter" -> "cm"
        "Millimeter" -> "mm"
        "Mile" -> "mi"
        "Yard" -> "yd"
        "Foot" -> "ft"
        "Inch" -> "in"
        "Kilogram" -> "kg"
        "Gram" -> "g"
        "Milligram" -> "mg"
        "Pound" -> "lb"
        "Ounce" -> "oz"
        "Ton" -> "t"
        "Celsius" -> "°C"
        "Fahrenheit" -> "°F"
        "Kelvin" -> "K"
        "Square Meter" -> "m²"
        "Square Kilometer" -> "km²"
        "Square Centimeter" -> "cm²"
        "Square Mile" -> "mi²"
        "Square Yard" -> "yd²"
        "Square Foot" -> "ft²"
        "Hectare" -> "ha"
        "Acre" -> "ac"
        "Pascal" -> "Pa"
        "Kilopascal" -> "kPa"
        "Bar" -> "bar"
        "Atmosphere" -> "atm"
        "PSI" -> "psi"
        "mmHg" -> "mmHg"
        "Joule" -> "J"
        "Kilojoule" -> "kJ"
        "Calorie" -> "cal"
        "Kilocalorie" -> "kcal"
        "Watt-hour" -> "Wh"
        "Kilowatt-hour" -> "kWh"
        "Electron Volt" -> "eV"
        "Meter per second" -> "m/s"
        "Kilometer per hour" -> "km/h"
        "Mile per hour" -> "mph"
        "Foot per second" -> "ft/s"
        "Knot" -> "kt"
        "Newton" -> "N"
        "Kilonewton" -> "kN"
        "Pound-force" -> "lbf"
        "Dyne" -> "dyn"
        "Byte" -> "B"
        "Kilobyte" -> "KB"
        "Megabyte" -> "MB"
        "Gigabyte" -> "GB"
        "Terabyte" -> "TB"
        "Petabyte" -> "PB"
        "Bit" -> "bit"
        "Kilobit" -> "kbit"
        "Megabit" -> "Mbit"
        "Gigabit" -> "Gbit"
        else -> unit
    }
}
