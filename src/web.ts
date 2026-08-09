import { WebPlugin } from '@capacitor/core';
import type {
  OpenSettingsResult,
  PermissionPlugin,
  PermissionState,
  PermissionStatus,
  RequestPermissionsOptions,
} from './definitions';

export class PermissionWeb extends WebPlugin implements PermissionPlugin {
  private defaultState: PermissionState = 'prompt';

  private emptyStatus(): PermissionStatus {
    return {
      camera: this.defaultState,
      microphone: this.defaultState,
      storage: this.defaultState,
      photos: this.defaultState,
      videos: this.defaultState,
      audio: this.defaultState,
      notifications: this.defaultState,
    };
  }

  async checkPermissions(): Promise<PermissionStatus> {
    return this.emptyStatus();
  }

  async requestPermissions(_options?: RequestPermissionsOptions): Promise<PermissionStatus> {
    return this.emptyStatus();
  }

  async openSettings(): Promise<OpenSettingsResult> {
    return { opened: false };
  }
}
