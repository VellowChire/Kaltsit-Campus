package com.byazt.p380fy;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.byazt.p483kk.C8651a;
import com.byazt.p551nt.C9223cp;
import com.byazt.p670ta.C10095a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p791yk.C10923w;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fy.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 19, 71})
public class C7917dt {

    /* JADX INFO: renamed from: a */
    public static volatile vf f33943a;

    /* JADX INFO: renamed from: t */
    public static volatile vf f33944t;

    /* JADX INFO: renamed from: vf */
    public static Context f33945vf;

    /* JADX INFO: renamed from: vf */
    public static void m35072vf(Context context) {
        f33945vf = context;
    }

    /* JADX INFO: renamed from: vf */
    public static void m35069vf(long j) {
        vf vfVar = new vf("sdk_init", j, 0L, 0, 0, null, null);
        f33943a = vfVar;
        vfVar.m35078vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m35071vf(long j, int i, int i2, JSONObject jSONObject, Map<String, Object> map) {
        vf vfVar = new vf("sdk_init_end", -1L, j, i, i2, jSONObject, map);
        f33944t = vfVar;
        vfVar.m35078vf();
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m35074vf() {
        return !TextUtils.isEmpty(C9223cp.m43490vf());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static String m35066i() {
        return C9223cp.m43490vf();
    }

    /* JADX INFO: renamed from: com.byazt.fy.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 19, 111})
    public static class vf {

        /* JADX INFO: renamed from: dt */
        public final long f33963dt;

        /* JADX INFO: renamed from: fo */
        public Map<String, Object> f33964fo;

        /* JADX INFO: renamed from: i */
        public final int f33966i;

        /* JADX INFO: renamed from: mj */
        public final JSONObject f33967mj;

        /* JADX INFO: renamed from: t */
        public final String f33968t;

        /* JADX INFO: renamed from: vf */
        public final Handler f33969vf;

        /* JADX INFO: renamed from: w */
        public final int f33970w;

        /* JADX INFO: renamed from: y */
        public final long f33971y;

        /* JADX INFO: renamed from: a */
        public volatile boolean f33962a = false;

        /* JADX INFO: renamed from: g */
        public int f33965g = 0;

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ int m35075a(vf vfVar) {
            int i = vfVar.f33965g;
            vfVar.f33965g = i + 1;
            return i;
        }

        public vf(String str, long j, long j2, int i, int i2, JSONObject jSONObject, Map<String, Object> map) {
            this.f33971y = j == -1 ? System.currentTimeMillis() : j;
            this.f33968t = str;
            this.f33963dt = j2;
            this.f33966i = i;
            this.f33970w = i2;
            this.f33967mj = jSONObject;
            this.f33964fo = map;
            this.f33969vf = new Handler(Looper.getMainLooper());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public void m35078vf() {
            this.f33969vf.postDelayed(new Runnable() { // from class: com.byazt.fy.dt.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    vf.m35075a(vf.this);
                    if (vf.this.f33965g >= 5 || C7917dt.m35074vf()) {
                        vf.this.m35079vf(1);
                        return;
                    }
                    C8651a.m40009vf("TMe", "--==-- 重试一次 eventType:" + vf.this.f33968t + ", 重试次数：" + vf.this.f33965g);
                    vf.this.m35078vf();
                }
            }, 500L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0089  */
        /* JADX INFO: renamed from: vf */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public synchronized void m35079vf(int i) {
            byte b;
            try {
                this.f33969vf.removeCallbacksAndMessages(null);
                if (this.f33962a) {
                    return;
                }
                this.f33962a = true;
                if (i == 1) {
                    C8651a.m40009vf("TMe", "--==-- 最终上报：eventType:" + this.f33968t + ", 重试次数：" + this.f33965g + ", did: " + C7917dt.m35066i());
                } else if (i == 2) {
                    C8651a.m40009vf("TMe", "--==-- 最终上报：eventType:" + this.f33968t + ", 从applog回调中上报, did: " + C7917dt.m35066i());
                }
                String str = this.f33968t;
                int iHashCode = str.hashCode();
                if (iHashCode != -834688111) {
                    b = (iHashCode == 270071285 && str.equals("sdk_init")) ? (byte) 0 : (byte) -1;
                } else if (str.equals("sdk_init_end")) {
                    b = 1;
                }
                if (b == 0) {
                    C7917dt.m35064a(this.f33971y);
                } else {
                    if (b == 1) {
                        C7917dt.m35070vf(this.f33963dt, this.f33966i, this.f33970w, this.f33971y, this.f33967mj, this.f33964fo);
                    }
                }
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m35063a() {
        new C10095a(1).m49109vf(new Runnable() { // from class: com.byazt.fy.dt.1
            @Override // java.lang.Runnable
            public void run() {
                C10923w.m53291t();
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public static void m35067t() {
        new C10095a(2).m49109vf(new Runnable() { // from class: com.byazt.fy.dt.2
            @Override // java.lang.Runnable
            public void run() {
                C10923w.m53292vf();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m35064a(final long j) {
        new C10095a(4).m49109vf(new Runnable() { // from class: com.byazt.fy.dt.3
            @Override // java.lang.Runnable
            public void run() {
                C10923w.m53295vf(j);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m35070vf(final long j, final int i, final int i2, final long j2, final JSONObject jSONObject, final Map<String, Object> map) {
        new C10095a(8).m49109vf(new Runnable() { // from class: com.byazt.fy.dt.4
            @Override // java.lang.Runnable
            public void run() {
                C10923w.m53296vf(j, i, i2, j2, jSONObject, (Map<String, Object>) map);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m35073vf(final boolean z) {
        new C10095a(16).m49109vf(new Runnable() { // from class: com.byazt.fy.dt.5
            @Override // java.lang.Runnable
            public void run() {
                C10923w.m53340vf(z);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static void m35068vf(final int i, final int i2, final long j, final boolean z, final boolean z2, final JSONObject jSONObject, final long j2, final JSONObject jSONObject2) {
        new C10095a(32).m49109vf(new Runnable() { // from class: com.byazt.fy.dt.6
            @Override // java.lang.Runnable
            public void run() {
                C10923w.m53294vf(i, i2, j, z, z2, jSONObject, j2, jSONObject2);
            }
        });
    }
}
