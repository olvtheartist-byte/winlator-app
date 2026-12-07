package com.winlator;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;

import java.util.Locale;

/**
 * Opt-in experimental controls and a read-only device capability report.
 * Box64 DynaCache is connected to the guest launcher; other experimental
 * switches remain informational until their runtime integrations are tested.
 * Android thermal management and platform safety limits are untouched.
 */
public final class RiskSettingsFragment extends PreferenceFragmentCompat {
    @Override
    public void onCreatePreferences(@Nullable Bundle savedInstanceState, @Nullable String rootKey) {
        setPreferencesFromResource(R.xml.risk_preferences, rootKey);
        Preference deviceProfile = findPreference("risk_device_profile");
        if (deviceProfile != null) {
            deviceProfile.setSummary(buildDeviceSummary(requireContext()));
        }
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getActivity() != null) {
            getActivity().setTitle(R.string.risk_settings);
        }
    }

    private static String buildDeviceSummary(Context context) {
        ActivityManager manager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (manager != null) manager.getMemoryInfo(memoryInfo);

        StringBuilder summary = new StringBuilder();
        summary.append("Modelo: ").append(Build.MANUFACTURER).append(' ').append(Build.MODEL);
        summary.append("\nPlataforma: ").append(Build.HARDWARE);
        summary.append("\nAndroid: ").append(Build.VERSION.RELEASE)
            .append(" (API ").append(Build.VERSION.SDK_INT).append(')');
        summary.append("\nNúcleos visíveis: ").append(Runtime.getRuntime().availableProcessors());
        if (memoryInfo.totalMem > 0) {
            summary.append("\nRAM física: ").append(String.format(Locale.getDefault(), "%.1f GB",
                memoryInfo.totalMem / (1024.0 * 1024.0 * 1024.0)));
        }
        summary.append("\nABI: ");
        String[] abis = Build.SUPPORTED_ABIS;
        if (abis != null && abis.length > 0) {
            for (int i = 0; i < abis.length; i++) {
                if (i > 0) summary.append(", ");
                summary.append(abis[i]);
            }
        } else {
            summary.append(Build.CPU_ABI);
        }
        return summary.toString();
    }
}
