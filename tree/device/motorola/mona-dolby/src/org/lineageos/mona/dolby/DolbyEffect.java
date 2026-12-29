/*
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.mona.dolby;

import android.media.audiofx.AudioEffect;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.UUID;

/**
 * The Dolby effect in the stock vendor image, applied to all sound. The ids and message layout
 * below were checked against the running effect on the phone.
 */
final class DolbyEffect {
    /** Names from audio_effects_config.xml in the vendor image. */
    private static final UUID TYPE = UUID.fromString("fa81de0e-588b-11ed-9b6a-0242ac120002");
    private static final UUID DAP = UUID.fromString("9d4921da-8225-4f29-aefa-39537a04bcaa");

    /** Options kept separately for each profile. */
    static final int HEADPHONE_SURROUND = 101;
    static final int SPEAKER_SURROUND = 102;
    static final int LEVELER = 103;
    static final int TONE = 104;
    static final int DIALOGUE = 105;
    static final int DIALOGUE_LEVEL = 108;
    static final int BASS = 111;
    static final int[] OPTIONS = {HEADPHONE_SURROUND, SPEAKER_SURROUND, LEVELER, TONE, DIALOGUE,
            DIALOGUE_LEVEL, BASS};

    private static final int PARAM_VALUES = 5;
    private static final int PARAM_ON = 0;
    private static final int PARAM_PROFILE = 0xA000000;
    private static final int PARAM_RESET_PROFILE = 0xC000000;
    private static final int PARAM_SET_OPTION = 0x1000000;
    private static final int PARAM_GET_OPTION = 0x1000005;

    private static final int ALL_SOUND = 0;

    private final AudioEffect mEffect;

    /** Throws a RuntimeException if the audio service or the effect is not available. */
    DolbyEffect() {
        mEffect = new AudioEffect(TYPE, DAP, 0 /* priority */, ALL_SOUND);
    }

    void setOn(boolean on) {
        set(PARAM_ON, 1, on ? 1 : 0);
        check(mEffect.setEnabled(on));
    }

    void setProfile(int profile) {
        set(PARAM_PROFILE, 1, profile);
    }

    void resetProfile(int profile) {
        set(PARAM_RESET_PROFILE, 1, profile);
    }

    void setOption(int profile, int option, int value) {
        set(PARAM_SET_OPTION, 2, profile, option, value);
    }

    int getOption(int profile, int option) {
        byte[] out = new byte[3 * Integer.BYTES];
        // Returns the number of bytes read, or a negative error.
        int status = mEffect.getParameter((option << 16) + (profile << 8) + PARAM_GET_OPTION, out);
        if (status < 0) check(status);
        return ByteBuffer.wrap(out).order(ByteOrder.LITTLE_ENDIAN).getInt();
    }

    void release() {
        mEffect.release();
    }

    private void set(int... message) {
        ByteBuffer buffer = ByteBuffer.allocate(message.length * Integer.BYTES)
                .order(ByteOrder.LITTLE_ENDIAN);
        for (int value : message) buffer.putInt(value);
        check(mEffect.setParameter(PARAM_VALUES, buffer.array()));
    }

    private static void check(int status) {
        if (status != AudioEffect.SUCCESS) {
            throw new IllegalStateException("Dolby effect error " + status);
        }
    }
}
