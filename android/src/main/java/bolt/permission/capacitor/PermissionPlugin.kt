package bolt.permission.capacitor

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import com.getcapacitor.JSObject
import com.getcapacitor.PermissionState
import com.getcapacitor.Plugin
import com.getcapacitor.PluginCall
import com.getcapacitor.PluginMethod
import com.getcapacitor.annotation.CapacitorPlugin
import com.getcapacitor.annotation.Permission
import com.getcapacitor.annotation.PermissionCallback

@CapacitorPlugin(
    name = "Permission",
    permissions = [
        Permission(alias = "camera", strings = [Manifest.permission.CAMERA]),
        Permission(alias = "microphone", strings = [Manifest.permission.RECORD_AUDIO]),
        Permission(
            alias = "storageLegacy",
            strings = [
                Manifest.permission.READ_EXTERNAL_STORAGE,
                Manifest.permission.WRITE_EXTERNAL_STORAGE
            ]
        ),
        Permission(
            alias = "storageMedia",
            strings = [
                Manifest.permission.READ_MEDIA_IMAGES,
                Manifest.permission.READ_MEDIA_VIDEO,
                Manifest.permission.READ_MEDIA_AUDIO
            ]
        ),
        Permission(alias = "photos", strings = [Manifest.permission.READ_MEDIA_IMAGES]),
        Permission(alias = "videos", strings = [Manifest.permission.READ_MEDIA_VIDEO]),
        Permission(alias = "audio", strings = [Manifest.permission.READ_MEDIA_AUDIO]),
        Permission(alias = "notifications", strings = [Manifest.permission.POST_NOTIFICATIONS]),
        Permission(alias = "contacts", strings = [Manifest.permission.READ_CONTACTS, Manifest.permission.WRITE_CONTACTS]),
        Permission(alias = "location", strings = [Manifest.permission.ACCESS_COARSE_LOCATION, Manifest.permission.ACCESS_FINE_LOCATION]),
        Permission(alias = "backgroundLocation", strings = [Manifest.permission.ACCESS_BACKGROUND_LOCATION]),
        Permission(alias = "calendar", strings = [Manifest.permission.READ_CALENDAR, Manifest.permission.WRITE_CALENDAR]),
        Permission(alias = "phone", strings = [Manifest.permission.READ_PHONE_STATE, Manifest.permission.CALL_PHONE]),
        Permission(alias = "sms", strings = [Manifest.permission.SEND_SMS, Manifest.permission.READ_SMS, Manifest.permission.RECEIVE_SMS]),
        Permission(
            alias = "bluetooth",
            strings = [
                Manifest.permission.BLUETOOTH_SCAN,
                Manifest.permission.BLUETOOTH_CONNECT,
                Manifest.permission.BLUETOOTH_ADVERTISE
            ]
        ),
        Permission(alias = "nearbyWifi", strings = [Manifest.permission.NEARBY_WIFI_DEVICES]),
        Permission(alias = "activityRecognition", strings = [Manifest.permission.ACTIVITY_RECOGNITION]),
        Permission(alias = "sensors", strings = [Manifest.permission.BODY_SENSORS])
    ]
)
class PermissionPlugin : Plugin() {

    private val publicAliases = listOf(
        "camera",
        "microphone",
        "storage",
        "photos",
        "videos",
        "audio",
        "notifications"
    )

    private fun currentStorageAlias(): String {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) "storageMedia" else "storageLegacy"
    }

    private fun toJsState(state: PermissionState): String {
        return when (state) {
            PermissionState.GRANTED -> "granted"
            PermissionState.DENIED -> "denied"
            PermissionState.PROMPT_WITH_RATIONALE -> "prompt-with-rationale"
            else -> "prompt"
        }
    }

    private fun buildPermissionsResult(): JSObject {
        val result = JSObject()
        for (alias in publicAliases) {
            val targetAlias = if (alias == "storage") currentStorageAlias() else alias
            result.put(alias, toJsState(getPermissionState(targetAlias)))
        }
        return result
    }

    private fun requestedAliases(call: PluginCall): Array<String> {
        val requested = call.getArray("permissions")
        if (requested == null || requested.length() == 0) {
            return publicAliases.map { if (it == "storage") currentStorageAlias() else it }.toTypedArray()
        }

        val aliases = linkedSetOf<String>()
        for (index in 0 until requested.length()) {
            val value = requested.optString(index, "")
            if (value.isBlank()) continue

            if (value == "storage") {
                aliases.add(currentStorageAlias())
            } else {
                aliases.add(value)
            }
        }
        return aliases.toTypedArray()
    }

    @PluginMethod
    override fun checkPermissions(call: PluginCall) {
        call.resolve(buildPermissionsResult())
    }

    @PluginMethod
    override fun requestPermissions(call: PluginCall) {
        val aliases = requestedAliases(call).toMutableSet()
        val highRisk = call.getArray("highRiskPermissions")
        if (highRisk != null && highRisk.length() > 0) {
            for (index in 0 until highRisk.length()) {
                val alias = highRisk.optString(index, "")
                if (alias.isNotBlank()) {
                    aliases.add(alias)
                }
            }
        }

        val requested = aliases.toTypedArray()
        if (requested.isEmpty()) {
            call.resolve(buildPermissionsResult())
            return
        }
        requestPermissionForAliases(requested, call, "permissionsCallback")
    }

    @PermissionCallback
    private fun permissionsCallback(call: PluginCall) {
        call.resolve(buildPermissionsResult())
    }

    @PluginMethod
    fun openSettings(call: PluginCall) {
        val activity = activity
        if (activity == null) {
            call.reject("No active activity")
            return
        }

        try {
            val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
                data = Uri.fromParts("package", activity.packageName, null)
                addCategory(Intent.CATEGORY_DEFAULT)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            activity.startActivity(intent)

            val result = JSObject()
            result.put("opened", true)
            call.resolve(result)
        } catch (error: Exception) {
            call.reject("Unable to open app settings", error)
        }
    }

    @PluginMethod
    fun echo(call: PluginCall) {
        val value = call.getString("value")
        val result = JSObject()
        result.put("value", value)
        call.resolve(result)
    }
}
