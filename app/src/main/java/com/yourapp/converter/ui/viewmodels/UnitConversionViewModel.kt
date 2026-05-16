package com.yourapp.converter.ui.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.yourapp.converter.utils.UnitConversionHelper

class UnitConversionViewModel : ViewModel() {
    private val _results = MutableLiveData<List<UnitConversionHelper.ConversionResult>>(emptyList())
    val results: LiveData<List<UnitConversionHelper.ConversionResult>> = _results

    fun convertUnits(value: Double, selectedUnit: String, category: String, allUnits: List<String>) {
        if (value <= 0) {
            _results.value = emptyList()
            return
        }

        val resultList = allUnits.map { unit ->
            val convertedValue = when (category) {
                "Length" -> UnitConversionHelper.convertLength(value, selectedUnit, unit)
                "Weight" -> UnitConversionHelper.convertWeight(value, selectedUnit, unit)
                "Temperature" -> UnitConversionHelper.convertTemperature(value, selectedUnit, unit)
                "Area" -> UnitConversionHelper.convertArea(value, selectedUnit, unit)
                "Pressure" -> UnitConversionHelper.convertPressure(value, selectedUnit, unit)
                "Energy" -> UnitConversionHelper.convertEnergy(value, selectedUnit, unit)
                "Speed" -> UnitConversionHelper.convertSpeed(value, selectedUnit, unit)
                "Force" -> UnitConversionHelper.convertForce(value, selectedUnit, unit)
                "Digital Storage" -> UnitConversionHelper.convertDigital(value, selectedUnit, unit)
                else -> value
            }

            UnitConversionHelper.ConversionResult(
                unit = unit,
                symbol = UnitConversionHelper.getUnitSymbol(unit),
                value = convertedValue
            )
        }
        _results.value = resultList
    }
}
