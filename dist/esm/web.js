import { WebPlugin } from '@capacitor/core';
export class PermissionWeb extends WebPlugin {
    constructor() {
        super(...arguments);
        this.defaultState = 'prompt';
    }
    emptyStatus() {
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
    async checkPermissions() {
        return this.emptyStatus();
    }
    async requestPermissions(_options) {
        return this.emptyStatus();
    }
    async openSettings() {
        return { opened: false };
    }
}
//# sourceMappingURL=web.js.map