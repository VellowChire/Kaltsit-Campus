package com.byazt.p399gv;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.gv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 35, 16})
public class C8073vf {

    /* JADX INFO: renamed from: a */
    public AudioFocusRequest f34840a;

    /* JADX INFO: renamed from: dt */
    public AudioManager.OnAudioFocusChangeListener f34841dt;

    /* JADX INFO: renamed from: i */
    public boolean f34842i;

    /* JADX INFO: renamed from: t */
    public AudioManager f34843t;

    /* JADX INFO: renamed from: vf */
    public AudioAttributes f34844vf;

    public C8073vf() {
        this.f34842i = false;
        boolean zM52226bp = C9390c.m44357a().m52226bp();
        this.f34842i = zM52226bp;
        if (zM52226bp) {
            this.f34841dt = new AudioManager.OnAudioFocusChangeListener() { // from class: com.byazt.gv.vf.1
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public void onAudioFocusChange(int i) {
                }
            };
            this.f34843t = (AudioManager) C9390c.getContext().getSystemService("audio");
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m36186vf() {
        if (!this.f34842i) {
            return -1;
        }
        this.f34844vf = new AudioAttributes.Builder().setUsage(1).setContentType(2).build();
        AudioFocusRequest audioFocusRequestBuild = new AudioFocusRequest.Builder(2).setWillPauseWhenDucked(true).setAcceptsDelayedFocusGain(true).setOnAudioFocusChangeListener(this.f34841dt).setAudioAttributes(this.f34844vf).build();
        this.f34840a = audioFocusRequestBuild;
        AudioManager audioManager = this.f34843t;
        if (audioManager != null) {
            return audioManager.requestAudioFocus(audioFocusRequestBuild);
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public void m36185a() {
        AudioManager audioManager;
        if (this.f34842i && (audioManager = this.f34843t) != null) {
            audioManager.abandonAudioFocusRequest(this.f34840a);
        }
    }
}
