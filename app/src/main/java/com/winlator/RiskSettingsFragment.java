package com.winlator;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.PreferenceFragmentCompat;

/**
 * Experimental, opt-in controls for the Winlator 845 Edition.
 *
 * The preferences are feature flags only until a matching runtime integration
 * is implemented and validated. They intentionally do not change thermal
 * policy, CPU/GPU clocks, voltage, kernel settings, or Android safety limits.
 */
public final class RiskSettingsFragment extends PreferenceFragmentCompat {
    @Override
    public void onCreatePreferences(@Nullable Bundle savedInstanceState, @Nullable String rootKey) {
        setPreferencesFromResource(R.xml.risk_preferences, rootKey);
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getActivity() != null) {
            getActivity().setTitle(R.string.risk_settings);
        }
    }
}
