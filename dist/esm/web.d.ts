import { WebPlugin } from '@capacitor/core';
import type { OpenSettingsResult, PermissionPlugin, PermissionStatus, RequestPermissionsOptions } from './definitions';
export declare class PermissionWeb extends WebPlugin implements PermissionPlugin {
    private defaultState;
    private emptyStatus;
    checkPermissions(): Promise<PermissionStatus>;
    requestPermissions(_options?: RequestPermissionsOptions): Promise<PermissionStatus>;
    openSettings(): Promise<OpenSettingsResult>;
}
