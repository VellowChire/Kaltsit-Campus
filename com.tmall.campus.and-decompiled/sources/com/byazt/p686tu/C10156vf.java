package com.byazt.p686tu;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.tu.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1140, 16})
public class C10156vf {

    /* JADX INFO: renamed from: a */
    public final AudioManager f45905a;

    /* JADX INFO: renamed from: vf */
    public int f45909vf = -1;

    /* JADX INFO: renamed from: t */
    public int f45908t = -1;

    /* JADX INFO: renamed from: dt */
    public int f45906dt = -1;

    /* JADX INFO: renamed from: i */
    public final int f45907i = 15;

    /* JADX INFO: renamed from: w */
    public final int f45910w = 0;

    public C10156vf(Context context) {
        this.f45905a = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    /* JADX INFO: renamed from: vf */
    public int m49512vf() {
        try {
            int i = this.f45906dt;
            if (i != -1) {
                return i;
            }
            if (Build.VERSION.SDK_INT >= 28) {
                AudioManager audioManager = this.f45905a;
                this.f45906dt = audioManager != null ? audioManager.getStreamMinVolume(3) : 0;
            } else {
                this.f45906dt = 0;
            }
            return this.f45906dt;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public int m49509a() {
        try {
            int i = this.f45908t;
            if (i != -1) {
                return i;
            }
            AudioManager audioManager = this.f45905a;
            int streamMaxVolume = audioManager != null ? audioManager.getStreamMaxVolume(3) : 15;
            this.f45908t = streamMaxVolume;
            return streamMaxVolume;
        } catch (Throwable unused) {
            return 15;
        }
    }

    /* JADX INFO: renamed from: t */
    public int m49511t() {
        try {
            AudioManager audioManager = this.f45905a;
            if (audioManager != null) {
                return audioManager.getStreamVolume(3);
            }
            return -1;
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: i */
    private boolean m49507i() {
        for (AudioDeviceInfo audioDeviceInfo : this.f45905a.getDevices(3)) {
            int type = audioDeviceInfo.getType();
            if (type == 3 || type == 4 || type == 8 || type == 7) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: dt */
    public boolean m49510dt() {
        if (Build.VERSION.SDK_INT < 31) {
            return m49508w();
        }
        return m49507i();
    }

    /* JADX INFO: renamed from: w */
    private boolean m49508w() {
        return this.f45905a.isWiredHeadsetOn() && this.f45905a.isBluetoothA2dpOn();
    }

    /* JADX INFO: renamed from: vf */
    public int m49513vf(int i) {
        AudioManager audioManager = this.f45905a;
        if (audioManager == null) {
            return -1;
        }
        audioManager.setStreamVolume(3, i, 0);
        m49511t();
        return i;
    }
}
