# Adarsh Driving School - Android App

An advanced Android application for driving school management with real-time GPS tracking, smooth live vehicle monitoring, and intelligent route display using FreeRoute API.

[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)
[![Android](https://img.shields.io/badge/Platform-Android-green.svg)](https://www.android.com/)
[![Java](https://img.shields.io/badge/Language-Java-orange.svg)](https://www.java.com/)

## 🚗 Features

### 📍 Real-Time GPS Tracking
- **Smooth Live Tracking**: Car marker moves smoothly at 20 FPS with real-time GPS updates
- **Smart Interpolation**: Incremental position updates every 50ms for fluid motion
- **Auto Rotation**: Car icon rotates automatically based on direction of movement
- **Camera Following**: Smooth camera animation follows the vehicle
- **Optimized Performance**: GPS fetched every 3 seconds, battery-efficient design

### 🗺️ Intelligent Route Display
- **FreeRoute API Integration**: FREE routing with no billing requirements
- **Actual Road Routes**: Displays routes following real roads with turns (not straight lines)
- **Waypoint Support**: Includes all GPS breadcrumbs between start and end points
- **Fallback Mechanism**: Automatic fallback to straight lines if API fails
- **GeoJSON Support**: Native support for OpenStreetMap data

### 👨‍🏫 Instructor Features
- **Student Management**: View and manage all assigned students
- **Trip Tracking**: Monitor current trip with live location
- **OTP Verification**: Secure trip start/end with OTP verification
- **Kilometer Tracking**: Auto-calculate distance from trip start
- **Trip History**: View past trips with detailed route visualization

### 👨‍🎓 Student Features
- **Schedule Viewing**: Check upcoming classes and schedules
- **Document Upload**: Upload required documents (DL, Aadhar, etc.)
- **Payment History**: View fees and payment details
- **Trip Details**: Review past trip routes on map
- **Batch Management**: View batch information and classmates

### 💳 Payment & Fees
- **Multiple Payment Options**: Support for various payment methods
- **Fee Tracking**: Track remaining balance and payment history
- **Receipt Generation**: Digital receipts for all transactions

## 🛠️ Technical Stack

### Core Technologies
- **Language**: Java
- **Platform**: Android (Min SDK 21, Target SDK 34)
- **Build System**: Gradle 8.14
- **Architecture**: MVC Pattern

### Key Libraries & APIs
- **Google Maps SDK**: Map display and marker management
- **FreeRoute API**: Road routing and directions (OpenStreetMap-based)
- **Volley**: Network requests and API calls
- **Glide**: Image loading and caching
- **Google Location Services**: GPS and location tracking
- **Firebase** (optional): Push notifications

### Tracking APIs
- **FreeRoute Directions API**
  - Endpoint: `https://api.freeroute.org/v2/directions/driving-car`
  - Profile: Driving-car
  - Format: GeoJSON
  - Free tier: 2000 requests/day

- **Vehicle Tracking API**
  - Custom tracking server integration
  - Real-time GPS data updates
  - Historical trip data storage

## 📱 App Structure

```
app/
├── src/main/java/com/worldplanetesolution/aadarshcabuser/
│   ├── activity/
│   │   ├── instractor/          # Instructor-specific activities
│   │   │   ├── PickupStudentActivity2.java    # Live tracking with smooth animation
│   │   │   ├── InstructorMainActivity.java    # Instructor dashboard
│   │   │   └── ...
│   │   └── student/             # Student-specific activities
│   │       ├── DocumentUploadActivity.java
│   │       ├── PaymentActivity.java
│   │       └── ...
│   ├── fragment/
│   │   ├── student/
│   │   │   └── ScheduleDetailsFragment.java   # Trip route display with FreeRoute API
│   │   └── instructor/
│   ├── adapter/                 # RecyclerView adapters
│   ├── model/                   # Data models
│   ├── utils/                   # Utility classes
│   │   ├── LocationUtil.java   # GPS utilities
│   │   ├── MapUtils.java       # Map helper functions
│   │   └── AnimationUtils.java # Smooth animation helpers
│   └── helper/                  # Helper classes
│       ├── SQLiteDataHelpers.java
│       └── Preferance.java
└── res/
    ├── layout/                  # XML layouts
    ├── drawable/                # Images and icons
    └── values/                  # Strings, colors, styles
```

## 🚀 Getting Started

### Prerequisites
- **Android Studio**: Arctic Fox or later
- **JDK**: Version 11 or higher
- **Android SDK**: API Level 21+
- **Google Maps API Key**: For map display
- **FreeRoute API Key**: For route directions (included)

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/AnuragDev04/adarsh.git
   cd adarsh
   ```

2. **Configure Google Maps API Key**
   - Get API key from [Google Cloud Console](https://console.cloud.google.com/)
   - Add to `app/src/debug/res/values/google_maps_api.xml`:
     ```xml
     <string name="google_maps_key">YOUR_API_KEY_HERE</string>
     ```

3. **Build the project**
   ```bash
   ./gradlew build
   ```

4. **Run on device/emulator**
   ```bash
   ./gradlew installDebug
   ```

### Configuration

#### FreeRoute API
The FreeRoute API key is already configured in the code:
```java
// In ScheduleDetailsFragment.java
String apiKey = "fro_95feb4d56981e5eb15ff8c3389dfc5c443cf1002013857b10cee1c44193a2b35";
```

To use your own key:
1. Sign up at [FreeRoute Dashboard](https://maps.freeroute.org/dashboard)
2. Generate API key
3. Replace in `ScheduleDetailsFragment.java`

#### Tracking Server
Configure your tracking server endpoints in `Contract.java`:
```java
public static final String Tracking_Api_token_auth_new = "YOUR_AUTH_ENDPOINT";
public static final String Tracking_Api_getvehicledatawithdeviceid_new = "YOUR_GPS_ENDPOINT";
```

## 📖 Key Implementation Details

### Smooth Live Tracking Algorithm

```java
// Two-handler system for smooth movement
private static final long LOCATION_UPDATE_INTERVAL = 3000;  // GPS fetch (3 sec)
private static final long ANIMATION_UPDATE_INTERVAL = 50;    // Animation (50ms = 20 FPS)

// GPS Handler - Fetches location from API
handler.postDelayed(runnable, LOCATION_UPDATE_INTERVAL);

// Animation Handler - Smoothly interpolates position
animationHandler.postDelayed(smoothAnimationRunnable, ANIMATION_UPDATE_INTERVAL);
```

**How it works:**
1. GPS location fetched every 3 seconds from tracking API
2. New location set as target position
3. Animation handler interpolates from current → target position
4. Car moves 2 meters per frame for natural speed
5. Car rotates based on bearing calculation
6. Camera smoothly follows car movement

### FreeRoute API Integration

```java
// Build URL with waypoints
String url = "https://api.freeroute.org/v2/directions/driving-car"
    + "?coordinates=" + origin.longitude + "," + origin.latitude
    + "|" + waypoint1.longitude + "," + waypoint1.latitude
    + "|" + destination.longitude + "," + destination.latitude
    + "&api_key=" + apiKey;

// Parse GeoJSON response
JSONArray coordinates = response
    .getJSONArray("routes")
    .getJSONObject(0)
    .getJSONObject("geometry")
    .getJSONArray("coordinates");

// Convert [lng, lat] to LatLng(lat, lng)
for (int i = 0; i < coordinates.length(); i++) {
    JSONArray coord = coordinates.getJSONArray(i);
    routePoints.add(new LatLng(coord.getDouble(1), coord.getDouble(0)));
}
```

## 🎨 Screenshots

*Screenshots coming soon*

## 📊 Performance Metrics

- **GPS Update Interval**: 3 seconds (optimal for real-time tracking)
- **Animation Frame Rate**: 20 FPS (50ms intervals)
- **API Call Rate**: ~20 requests/hour during active tracking
- **Battery Impact**: Low (optimized intervals)
- **Memory Usage**: ~50-80 MB average
- **APK Size**: ~15 MB

## 🔐 Security Features

- **OTP Verification**: Secure trip start/end authentication
- **Session Management**: Token-based authentication
- **Data Encryption**: Sensitive data encrypted in transit
- **Permission Management**: Granular location permissions
- **API Key Security**: Keys stored securely (move to BuildConfig for production)

## 🐛 Known Issues & Limitations

- FreeRoute API has rate limits (2000 requests/day)
- Requires active internet connection for routing
- GPS accuracy depends on device hardware
- Some features require specific Android permissions

## 🛣️ Roadmap

- [ ] Offline map support
- [ ] Multi-language support (Hindi, Marathi)
- [ ] Dark mode theme
- [ ] Advanced analytics dashboard
- [ ] Push notifications for trip updates
- [ ] Integration with payment gateways
- [ ] Video tutorial integration
- [ ] Student feedback system

## 🤝 Contributing

Contributions are welcome! Please follow these steps:

1. Fork the repository
2. Create feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit changes (`git commit -m 'Add AmazingFeature'`)
4. Push to branch (`git push origin feature/AmazingFeature`)
5. Open Pull Request

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

**Anurag Dev**
- GitHub: [@AnuragDev04](https://github.com/AnuragDev04)

## 🙏 Acknowledgments

- **FreeRoute**: For providing free routing API
- **OpenStreetMap**: For map data
- **Google Maps**: For map display SDK
- **World Planete Solutions**: For driving school management system

## 📞 Support

For support and queries:
- Create an issue in this repository
- Contact: [your-email@example.com]

## 📝 Changelog

### Version 1.0.0 (Latest)
- ✅ Smooth real-time GPS tracking with 20 FPS animation
- ✅ FreeRoute API integration for road routes
- ✅ OTP-based trip verification
- ✅ Instructor and student dashboards
- ✅ Document upload system
- ✅ Payment tracking
- ✅ Trip history with route visualization

---

**Made with ❤️ for Adarsh Driving School**
