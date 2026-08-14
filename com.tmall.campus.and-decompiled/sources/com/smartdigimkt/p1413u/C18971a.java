package com.smartdigimkt.p1413u;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;

/* JADX INFO: renamed from: com.smartdigimkt.u.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18971a {

    /* JADX INFO: renamed from: a */
    public AudioManager f70063a;

    /* JADX INFO: renamed from: b */
    public AudioFocusRequest f70064b;

    /* JADX INFO: renamed from: a */
    public final void m77888a(Context context) {
        this.f70063a = (AudioManager) context.getSystemService("audio");
        this.f70064b = new AudioFocusRequest.Builder(2).setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build()).setAcceptsDelayedFocusGain(false).build();
    }

    /* JADX INFO: renamed from: b */
    public final void m77889b() {
        try {
            this.f70063a.requestAudioFocus(this.f70064b);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77887a() {
        try {
            this.f70063a.abandonAudioFocusRequest(this.f70064b);
        } catch (Exception unused) {
        }
    }
}
