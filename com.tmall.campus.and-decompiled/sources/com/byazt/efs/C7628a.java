package com.byazt.efs;

import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import com.byazt.p349el.AbstractC7647vf;
import com.byazt.p349el.C7646t;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.efs.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_RTT, 63})
public class C7628a extends AbstractC7647vf {

    /* JADX INFO: renamed from: vf */
    public Window f32482vf;

    /* JADX INFO: renamed from: a */
    public final String f32479a = "xgc_prop_bright";

    /* JADX INFO: renamed from: t */
    public final float f32481t = 255.0f;

    /* JADX INFO: renamed from: dt */
    public final int f32480dt = -1;

    public C7628a(Window window) {
        this.f32482vf = window;
        if (C7646t.m33134vf().m33143i() == -2.0f) {
            C7646t.m33134vf().m33146vf(m33032i() / 255.0f);
        }
    }

    /* JADX INFO: renamed from: i */
    public int m33032i() {
        return Settings.System.getInt(C9390c.getContext().getContentResolver(), "screen_brightness", 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m33035vf(double d) {
        m33028a(d);
    }

    /* JADX INFO: renamed from: vf */
    public float m33034vf(Window window) {
        return window.getAttributes().screenBrightness;
    }

    @Override // com.byazt.p349el.AbstractC7647vf
    /* JADX INFO: renamed from: dt */
    public JSONObject mo33031dt() {
        return C9390c.m44357a().m52428yb();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001c A[PHI: r7
  0x001c: PHI (r7v3 double) = (r7v1 double), (r7v2 double) binds: [B:8:0x001a, B:11:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.byazt.p349el.AbstractC7647vf
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo33036vf(int i) {
        double dM33138a;
        JSONObject jSONObjectMo33031dt = mo33031dt();
        if (jSONObjectMo33031dt == null) {
            return false;
        }
        C7646t.m33134vf();
        if (i == 1) {
            dM33138a = jSONObjectMo33031dt.optDouble("value", 0.0d);
            double d = 1.0d;
            if (dM33138a >= 1.0d) {
                dM33138a = d;
            } else {
                d = -1.0d;
                if (dM33138a <= -1.0d) {
                }
            }
        } else {
            if (i != 2) {
                return false;
            }
            dM33138a = C7646t.m33134vf().m33138a();
            if (dM33138a == -2.0d) {
                return false;
            }
        }
        if (dM33138a == 0.0d) {
            return false;
        }
        if (m33034vf(this.f32482vf) == -1.0f) {
            m33035vf(((double) (m33032i() / 255.0f)) + dM33138a);
        }
        return true;
    }

    @Override // com.byazt.p349el.AbstractC7647vf
    /* JADX INFO: renamed from: a */
    public void mo33029a(int i) {
        m33028a(-1.0d);
    }

    /* JADX INFO: renamed from: a */
    private void m33028a(double d) {
        WindowManager.LayoutParams attributes = this.f32482vf.getAttributes();
        if (attributes != null) {
            if (d != -1.0d) {
                d = Math.max(0.0d, Math.min(d, 1.0d));
                if (d == 0.0d) {
                    d = -1.0d;
                }
            }
            attributes.screenBrightness = (float) d;
            this.f32482vf.setAttributes(attributes);
        }
    }

    @Override // com.byazt.p349el.AbstractC7647vf
    /* JADX INFO: renamed from: a */
    public boolean mo33030a() {
        return C7646t.m33134vf().m33144t();
    }

    @Override // com.byazt.p349el.AbstractC7647vf
    /* JADX INFO: renamed from: t */
    public boolean mo33033t() {
        if (this.f32482vf == null) {
            return true;
        }
        double dM33143i = C7646t.m33134vf().m33143i();
        return dM33143i >= 0.95d || dM33143i <= 0.05d;
    }
}
