# Dato Perturbador Feature

## Overview
This feature adds a new screen to the Navigation app that demonstrates web API functionality with a Neubrutalism design style. The entire application has been updated to use a consistent Neubrutalism design language throughout all screens.

## Features
- **Perturbing Data API**: Fetches random disturbing facts from `http://monsterballgo.com/api/datoperturbador`
- **Cat Images API**: Displays random cat images from `https://cataas.com/cat?height=512&width=512`
- **Neubrutalism Design**: Bold colors, sharp edges, and high contrast design elements
- **Navigation Integration**: Seamlessly integrated with the existing Navigation Component

## Design Elements
- **Colors**: Bright green (#00FF00), magenta (#FF00FF), cyan (#00FFFF)
- **Typography**: Bold, sans-serif fonts
- **Shadows**: Sharp, offset shadows for depth
- **Borders**: Thick black borders on all elements
- **Layout**: Clean, geometric layouts with no rounded corners

## Technical Implementation
- **Retrofit**: For API calls
- **Glide**: For image loading and caching
- **Coroutines**: For asynchronous operations
- **ViewBinding**: For type-safe view access
- **Navigation Component**: For screen navigation

## Files Added/Modified
- `PerturbingDataFragment.kt` - Main fragment implementation
- `fragment_perturbing_data.xml` - Layout with Neubrutalism styling
- `ApiService.kt` - Retrofit service interface
- `ApiClient.kt` - API client configuration
- `PerturbingDataResponse.kt` - Data class for API response
- `network_security_config.xml` - Network security configuration for HTTP cleartext traffic
- Updated navigation graph and main menu
- **Complete Neubrutalism redesign of all layouts:**
  - `fragment_main_menu.xml` - Main menu with Neubrutalism styling
  - `fragment_jaime_profile.xml` - Jaime's profile with Neubrutalism styling
  - `fragment_eric_profile.xml` - Eric's profile with Neubrutalism styling
  - `activity_main.xml` - Main activity with Neubrutalism background
- **Neubrutalism drawable resources:**
  - `neubrutalism_button_background.xml` - Primary button style
  - `neubrutalism_secondary_button_background.xml` - Secondary button style
  - `neubrutalism_purple_button_background.xml` - Purple button style
  - `neubrutalism_card_background.xml` - Card container style
  - `neubrutalism_image_frame.xml` - Image frame style
- Added Neubrutalism colors and updated AndroidManifest.xml

## Usage
1. Launch the app
2. Tap the "Dato Perturbador" button on the main menu
3. View the random cat image and disturbing fact
4. Use "Actualizar" to refresh with new content
5. Use "← Volver" to return to the main menu
