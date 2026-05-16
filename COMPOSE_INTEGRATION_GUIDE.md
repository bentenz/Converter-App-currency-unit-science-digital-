# Quick Integration Guide - Jetpack Compose Screens

## Overview

This guide shows you how to integrate the new modern Jetpack Compose screens into your existing app.

## Option 1: Replace a Fragment with Compose (Recommended for Quick Start)

### Using ComposeView in XML Fragment Layout

Create a new layout file: `res/layout/fragment_base_units_compose.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.compose.ui.platform.ComposeView
    xmlns:android="http://schemas.android.com/apk/res/android"
    android:id="@+id/compose_view"
    android:layout_width="match_parent"
    android:layout_height="match_parent" />
```

Then create a new Fragment:

```kotlin
// BaseUnitsComposeFragment.kt
package com.yourapp.converter.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.platform.ComposeView
import androidx.fragment.app.Fragment
import com.yourapp.converter.R
import com.yourapp.converter.ui.compose.BaseUnitsComposeScreen

class BaseUnitsComposeFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return ComposeView(requireContext()).apply {
            setContent {
                MaterialTheme {
                    BaseUnitsComposeScreen()
                }
            }
        }
    }
}
```

### Update Navigation Graph

In your `navigation/nav_graph.xml`:

```xml
<fragment
    android:id="@+id/baseUnitsComposeFragment"
    android:name="com.yourapp.converter.ui.fragments.BaseUnitsComposeFragment"
    android:label="Base Units" />
```

### Update Bottom Menu

In your `menu/bottom_menu.xml`:

```xml
<item
    android:id="@+id/baseUnitsComposeFragment"
    android:icon="@drawable/ic_units"
    android:title="Units" />
```

## Option 2: Using ComposeView Programmatically

In your Activity or Fragment:

```kotlin
val composeView = ComposeView(context).apply {
    setContent {
        MaterialTheme {
            CurrencyComposeScreen()
        }
    }
}
parentContainer.addView(composeView)
```

## Full Screen Compose Activity

For a complete Compose-only screen:

```kotlin
// BaseUnitsComposeActivity.kt
package com.yourapp.converter.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.yourapp.converter.ui.compose.BaseUnitsComposeScreen

class BaseUnitsComposeActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                BaseUnitsComposeScreen()
            }
        }
    }
}
```

## Testing the Compose Screens

### Run the app and navigate to the Compose screen

- The UI should display with smooth animations
- All conversions should work in real-time
- Dropdowns should be interactive

### Check for issues:

- ✅ Cards display with proper elevation
- ✅ Gradients appear smooth
- ✅ Text is readable with good contrast
- ✅ Buttons and inputs are responsive
- ✅ Animations are smooth

## Customization Tips

### Change Colors in Compose

Edit the composables and replace color values:

```kotlin
// Before
Color(0xFF5B5FFF)

// After - use your own color
Color(0xFFYourHexCode)
```

### Add More Animations

Import Compose animation libraries:

```kotlin
import androidx.compose.animation.*
import androidx.compose.animation.core.*
```

### Connect to ViewModel

Replace mock data with real ViewModels:

```kotlin
val viewModel: UnitConversionViewModel = viewModel()
val results by viewModel.results.observeAsState()
```

## Troubleshooting

### Issue: ComposeView not showing

**Solution**: Make sure Compose is enabled in build.gradle (already done!)

### Issue: Colors not displaying

**Solution**: Check if Material3 theme is properly applied

### Issue: Buttons not clickable

**Solution**: Ensure the `onClick` handlers are properly connected to ViewModels

## Next Steps

1. **Test both screens** - Verify layout and functionality
2. **Connect real data** - Replace mock data with ViewModels
3. **Add navigation** - Connect Compose screens with Navigation Component
4. **Migrate more screens** - Convert other fragments to Compose gradually
5. **Add animations** - Enhance with page transitions and micro-interactions

## Resources

- Jetpack Compose Documentation: https://developer.android.com/jetpack/compose
- Material 3 for Compose: https://developer.android.com/jetpack/androidx/releases/compose-material3
- Compose Layout Basics: https://developer.android.com/jetpack/compose/layouts/basics

Happy coding! 🚀
