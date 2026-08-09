'use strict';

var core = require('@capacitor/core');

const Permission = core.registerPlugin('Permission', {
    web: () => Promise.resolve().then(function () { return web; }).then(m => new m.PermissionWeb()),
});

class PermissionWeb extends core.WebPlugin {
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

var web = /*#__PURE__*/Object.freeze({
    __proto__: null,
    PermissionWeb: PermissionWeb
});

exports.Permission = Permission;
//# sourceMappingURL=plugin.cjs.js.map
