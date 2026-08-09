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

export interface PermissionPlugin {
  checkPermissions(): Promise<PermissionStatus>;
  requestPermissions(options?: RequestPermissionsOptions): Promise<PermissionStatus>;
  openSettings(): Promise<OpenSettingsResult>;
}
