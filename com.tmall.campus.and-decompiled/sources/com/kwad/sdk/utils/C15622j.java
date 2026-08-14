package com.kwad.sdk.utils;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;

/* JADX INFO: renamed from: com.kwad.sdk.utils.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C15622j {
    private AudioManager aZy;
    private AudioManager.OnAudioFocusChangeListener bov = new AudioManager.OnAudioFocusChangeListener() { // from class: com.kwad.sdk.utils.j.1
        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public final void onAudioFocusChange(final int i) {
            if (C15622j.this.f59722kF == null) {
                return;
            }
            C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.sdk.utils.j.1.1
                @Override // java.lang.Runnable
                public final void run() {
                    if (i < 0) {
                        C15622j.this.f59722kF.onAudioBeOccupied();
                    } else {
                        C15622j.this.f59722kF.onAudioBeReleased();
                    }
                }
            });
        }
    };

    /* JADX INFO: renamed from: kF */
    private a f59722kF;

    /* JADX INFO: renamed from: com.kwad.sdk.utils.j$a */
    public interface a {
        void onAudioBeOccupied();

        void onAudioBeReleased();
    }

    public C15622j(Context context) {
        this.aZy = (AudioManager) context.getSystemService("audio");
    }

    /* JADX INFO: renamed from: Ut */
    public final boolean m71379Ut() {
        AudioManager audioManager;
        try {
            if (this.bov != null && (audioManager = this.aZy) != null) {
                if (1 == audioManager.requestAudioFocus(m71377Uu())) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @TargetApi(26)
    /* JADX INFO: renamed from: Uu */
    private AudioFocusRequest m71377Uu() {
        return new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setLegacyStreamType(3).setUsage(1).setContentType(2).build()).setAcceptsDelayedFocusGain(false).setOnAudioFocusChangeListener(this.bov).build();
    }

    /* JADX INFO: renamed from: c */
    public final void m71380c(a aVar) {
        this.f59722kF = aVar;
    }
}
