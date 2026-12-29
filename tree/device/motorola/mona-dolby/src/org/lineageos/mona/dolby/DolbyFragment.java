/*
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.mona.dolby;

import android.os.Bundle;
import android.widget.Toast;

import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.SeekBarPreference;
import androidx.preference.TwoStatePreference;

import com.android.settingslib.widget.SettingsBasePreferenceFragment;

public class DolbyFragment extends SettingsBasePreferenceFragment {
    private DolbyController mDolby;

    @Override
    public void onCreatePreferences(Bundle savedInstanceState, String rootKey) {
        mDolby = DolbyController.get(requireContext());
        setPreferencesFromResource(R.xml.dolby_settings, rootKey);

        findPreference("enabled").setOnPreferenceChangeListener((preference, value) -> {
            mDolby.setEnabled((Boolean) value);
            if ((Boolean) value && !mDolby.isRunning()) {
                Toast.makeText(requireContext(), R.string.dolby_unavailable, Toast.LENGTH_SHORT)
                        .show();
            }
            refreshLater();
            return true;
        });

        ListPreference profile = findPreference("profile");
        profile.setSummaryProvider(ListPreference.SimpleSummaryProvider.getInstance());
        profile.setOnPreferenceChangeListener((preference, value) -> {
            mDolby.setProfile(Integer.parseInt((String) value));
            refreshLater();
            return true;
        });

        setUpSwitch("dialogue", DolbyEffect.DIALOGUE);
        setUpSwitch("leveler", DolbyEffect.LEVELER);
        setUpSwitch("bass", DolbyEffect.BASS);
        setUpSwitch("speaker_surround", DolbyEffect.SPEAKER_SURROUND);
        setUpSwitch("headphone_surround", DolbyEffect.HEADPHONE_SURROUND);

        SeekBarPreference level = findPreference("dialogue_level");
        level.setMin(1);
        level.setShowSeekBarValue(true);
        level.setOnPreferenceChangeListener((preference, value) -> {
            mDolby.setOption(DolbyEffect.DIALOGUE_LEVEL, (Integer) value);
            return true;
        });

        ListPreference tone = findPreference("tone");
        tone.setSummaryProvider(ListPreference.SimpleSummaryProvider.getInstance());
        tone.setOnPreferenceChangeListener((preference, value) -> {
            mDolby.setOption(DolbyEffect.TONE, Integer.parseInt((String) value));
            return true;
        });

        findPreference("reset").setOnPreferenceClickListener(preference -> {
            mDolby.resetProfile();
            Toast.makeText(requireContext(), R.string.reset_done, Toast.LENGTH_SHORT).show();
            refreshLater();
            return true;
        });
    }

    @Override
    public void onResume() {
        super.onResume();
        refresh();
    }

    private void setUpSwitch(String key, int option) {
        findPreference(key).setOnPreferenceChangeListener((preference, value) -> {
            mDolby.setOption(option, (Boolean) value ? 1 : 0);
            refreshLater();
            return true;
        });
    }

    /** Dolby's service reports a change slightly after it is made. */
    private void refreshLater() {
        getListView().postDelayed(() -> {
            if (isResumed()) refresh();
        }, 250);
    }

    private void refresh() {
        boolean running = mDolby.isEnabled() && mDolby.isRunning();
        ((TwoStatePreference) findPreference("enabled")).setChecked(mDolby.isEnabled());
        ((ListPreference) findPreference("profile")).setValue(
                String.valueOf(mDolby.getProfile()));
        findPreference("profile").setEnabled(running);
        findPreference("options").setEnabled(running);

        showSwitch("dialogue", DolbyEffect.DIALOGUE);
        showSwitch("leveler", DolbyEffect.LEVELER);
        showSwitch("bass", DolbyEffect.BASS);
        showSwitch("speaker_surround", DolbyEffect.SPEAKER_SURROUND);
        showSwitch("headphone_surround", DolbyEffect.HEADPHONE_SURROUND);

        Preference level = findPreference("dialogue_level");
        ((SeekBarPreference) level).setValue(mDolby.getOption(DolbyEffect.DIALOGUE_LEVEL));
        level.setEnabled(mDolby.getOption(DolbyEffect.DIALOGUE) != 0);
        ((ListPreference) findPreference("tone")).setValue(
                String.valueOf(mDolby.getOption(DolbyEffect.TONE)));
    }

    private void showSwitch(String key, int option) {
        ((TwoStatePreference) findPreference(key)).setChecked(mDolby.getOption(option) != 0);
    }
}
