package com.smartdigimkt.p1438y0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import com.smartdigimkt.p1365m1.C18227u;
import com.smartdigimkt.sdk.basead.mraid.MraidWebView;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: renamed from: com.smartdigimkt.y0.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C19216c extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    public final WeakReference f70803a;

    public C19216c(C19217d c19217d) {
        this.f70803a = new WeakReference(c19217d);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        C19217d c19217d;
        C18227u c18227u;
        if ("android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction())) {
            if (intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) != 3 || (c19217d = (C19217d) this.f70803a.get()) == null || (c18227u = c19217d.f70807d) == null) {
                return;
            }
            AudioManager audioManager = c19217d.f70805b;
            int streamMaxVolume = audioManager != null ? audioManager.getStreamMaxVolume(3) : -1;
            AudioManager audioManager2 = c19217d.f70805b;
            double streamVolume = (((double) (audioManager2 != null ? audioManager2.getStreamVolume(3) : -1)) * 100.0d) / ((double) streamMaxVolume);
            if (streamVolume >= 0.0d) {
                String str = MraidWebView.TAG;
                try {
                    MraidWebView mraidWebView = c18227u.f67668a;
                    Locale locale = Locale.US;
                    String str2 = "javascript:window.mraidbridge.audioVolumeChange(" + streamVolume + ");";
                    if (mraidWebView != null) {
                        try {
                            mraidWebView.loadUrl(str2);
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                } catch (Exception e) {
                    String str3 = MraidWebView.TAG;
                    e.getMessage();
                }
            }
        }
    }
}
