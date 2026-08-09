import { registerPlugin } from '@capacitor/core';
const Permission = registerPlugin('Permission', {
    web: () => import('./web').then(m => new m.PermissionWeb()),
});
export * from './definitions';
export { Permission };
//# sourceMappingURL=index.js.map