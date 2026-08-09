import { registerPlugin } from '@capacitor/core';
import type { PermissionPlugin } from './definitions';

const Permission = registerPlugin<PermissionPlugin>('Permission', {
  web: () => import('./web').then(m => new m.PermissionWeb()),
});

export * from './definitions';
export { Permission };
