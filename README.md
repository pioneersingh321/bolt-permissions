# @bolt/permission Capacitor Plugin

![Capacitor Permission Plugin Banner](assets/banner.png)

A feature-rich, Play-Store compliant Capacitor plugin for managing dynamic runtime permissions on Android and Web applications.

## 🚀 Features

* **Complete Runtime Permission Flow**: Easily check and request standard permissions.
* **Play Store Safe by Default**: Includes common essential permissions in the plugin manifest (`camera`, `microphone`, storage/media, `notifications`) to keep your app Play Store compliant without unintentional policy flags.
* **Opt-In High-Risk Permissions**: Supports sensitive permissions (`location`, `contacts`, `phone`, `sms`, `calendar`, `bluetooth`, etc.) on demand.
* **Automatic Android 13+ Storage Mapping**: Automatically handles API 33 (`TIRAMISU`) media permission changes vs legacy external storage.
* **Direct App Settings Navigation**: Redirect users directly to system settings (`openSettings()`) when permissions are permanently denied.

---

## 💻 Supported Platforms

* **Android** (Native Kotlin implementation)
* **Web** (Fallback stub plugin)

---

## 📦 Installation

```bash
# Install Capacitor 9 release (v2.0.0) directly from GitHub
npm install https://github.com/pioneersingh321/bolt-permissions.git#v2.0.0

# Or track the Capacitor 9 branch
npm install https://github.com/pioneersingh321/bolt-permissions.git#capacitor-9

# For Capacitor 8, install from main (v1.0.0)
npm install https://github.com/pioneersingh321/bolt-permissions.git

# Or install locally from your app directory
npm install ../permission

# Sync native project
npx cap sync
```

---

## 📋 Permission Aliases

### Standard Aliases (Play-Store Safe Defaults)
These permission aliases are available by default:

| Alias | Android Permission(s) | Notes |
| :--- | :--- | :--- |
| `camera` | `android.permission.CAMERA` | Camera access |
| `microphone` | `android.permission.RECORD_AUDIO` | Audio recording |
| `storage` | `READ_EXTERNAL_STORAGE` / `WRITE_EXTERNAL_STORAGE` (Android 12-) <br> `READ_MEDIA_*` (Android 13+) | Dynamic SDK version handling |
| `photos` | `android.permission.READ_MEDIA_IMAGES` | Media photos access |
| `videos` | `android.permission.READ_MEDIA_VIDEO` | Media videos access |
| `audio` | `android.permission.READ_MEDIA_AUDIO` | Media audio access |
| `notifications` | `android.permission.POST_NOTIFICATIONS` | Push / Local notifications |

### High-Risk Permission Aliases (Opt-In)
These sensitive aliases require manual declaration in your host app's `AndroidManifest.xml`:

| Alias | Android Permission(s) |
| :--- | :--- |
| `location` | `ACCESS_FINE_LOCATION`, `ACCESS_COARSE_LOCATION` |
| `backgroundLocation` | `ACCESS_BACKGROUND_LOCATION` |
| `contacts` | `READ_CONTACTS`, `WRITE_CONTACTS` |
| `calendar` | `READ_CALENDAR`, `WRITE_CALENDAR` |
| `phone` | `READ_PHONE_STATE`, `CALL_PHONE` |
| `sms` | `SEND_SMS`, `READ_SMS`, `RECEIVE_SMS` |
| `bluetooth` | `BLUETOOTH_SCAN`, `BLUETOOTH_CONNECT`, `BLUETOOTH_ADVERTISE` |
| `nearbyWifi` | `NEARBY_WIFI_DEVICES` |
| `activityRecognition` | `ACTIVITY_RECOGNITION` |
| `sensors` | `BODY_SENSORS` |

---

## 📖 Usage Examples

### 1. Basic Import
```typescript
import { Permission } from '@bolt/permission';
```

### 2. Check Permission States
```typescript
const status = await Permission.checkPermissions();
console.log('Camera permission state:', status.camera);
console.log('Microphone permission state:', status.microphone);
```

### 3. Request Standard Permissions
```typescript
const status = await Permission.requestPermissions({
  permissions: ['camera', 'microphone'],
});

if (status.camera === 'granted') {
  // Proceed with camera functionality
}
```

### 4. Request High-Risk Permissions (Opt-In)
To request high-risk permissions, first declare them in your host app's `android/app/src/main/AndroidManifest.xml`:

```xml
<!-- Example: adding Location and Contacts in app's AndroidManifest.xml -->
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.READ_CONTACTS" />
```

Then request them using `highRiskPermissions`:

```typescript
const status = await Permission.requestPermissions({
  permissions: ['camera'],
  highRiskPermissions: ['location', 'contacts'],
});
```

### 5. Redirect User to App Settings
When permissions are permanently denied, direct users to system settings to toggle permissions manually:

```typescript
const { opened } = await Permission.openSettings();
if (opened) {
  console.log('Opened app settings screen');
}
```

---

## 🛠 API Reference

### `checkPermissions()`
```typescript
checkPermissions(): Promise<PermissionStatus>
```
Checks current permission states for all default public permission aliases.

### `requestPermissions(options?)`
```typescript
requestPermissions(options?: RequestPermissionsOptions): Promise<PermissionStatus>
```
Requests runtime permissions from the user.

### `openSettings()`
```typescript
openSettings(): Promise<OpenSettingsResult>
```
Opens the native app settings page on Android.

---

## 📐 Data Types & Interfaces

```typescript
export type PermissionState = 'prompt' | 'prompt-with-rationale' | 'granted' | 'denied';

export type PermissionAlias =
  | 'camera'
  | 'microphone'
  | 'storage'
  | 'photos'
  | 'videos'
  | 'audio'
  | 'notifications';

export type HighRiskPermissionAlias =
  | 'contacts'
  | 'location'
  | 'backgroundLocation'
  | 'calendar'
  | 'phone'
  | 'sms'
  | 'bluetooth'
  | 'nearbyWifi'
  | 'activityRecognition'
  | 'sensors';

export interface PermissionStatus {
  camera: PermissionState;
  microphone: PermissionState;
  storage: PermissionState;
  photos: PermissionState;
  videos: PermissionState;
  audio: PermissionState;
  notifications: PermissionState;
}

export interface RequestPermissionsOptions {
  permissions?: PermissionAlias[];
  highRiskPermissions?: HighRiskPermissionAlias[];
}

export interface OpenSettingsResult {
  opened: boolean;
}
```

---

## 📄 License

MIT © Bolt
