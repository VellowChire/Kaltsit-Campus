package p007cj.mobile.p013jt.common.utils;

import android.app.Activity;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import java.util.Iterator;
import p007cj.mobile.p013jt.common.lifecycle.C2167f;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.p014ui.JuTuiWebActivity;
import p007cj.mobile.p013jt.core.utils.C2638f;
import p007cj.mobile.p013jt.core.utils.C2640h;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.c1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2304c1 implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2307d1 f3228a;

    public C2304c1(C2307d1 c2307d1) {
        this.f3228a = c2307d1;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    @Override // android.hardware.SensorEventListener
    public final void onSensorChanged(SensorEvent sensorEvent) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f3228a.f3238a != null) {
            float[] fArr = sensorEvent.values;
            boolean z = false;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            double dSqrt = Math.sqrt((f3 * f3) + (f2 * f2) + (f * f));
            C2307d1 c2307d1 = this.f3228a;
            if (c2307d1.f3245h) {
                c2307d1.f3241d = f;
                c2307d1.f3242e = f2;
                c2307d1.f3243f = f3;
                c2307d1.f3245h = false;
                c2307d1.f3244g = jCurrentTimeMillis;
                C2638f c2638f = c2307d1.f3238a;
                if (c2638f.f4201b != null && f == C2640h.f4203e && f2 == C2640h.f4204f && f3 == C2640h.f4205g) {
                    C2168a.m1335a("phone unclear pre sensitive");
                    C2343q0.m1543a(c2638f.f4201b.f3684a, 13);
                    return;
                }
                return;
            }
            if (jCurrentTimeMillis - c2307d1.f3244g < 50) {
                return;
            }
            if (c2307d1.f3241d == f && c2307d1.f3242e == f2 && c2307d1.f3243f == f3) {
                return;
            }
            c2307d1.f3241d = f;
            c2307d1.f3242e = f2;
            c2307d1.f3243f = f3;
            c2307d1.f3244g = jCurrentTimeMillis;
            C2638f c2638f2 = c2307d1.f3238a;
            C2640h c2640h = c2638f2.f4202c;
            if (dSqrt >= c2640h.f4207b) {
                c2640h.f4207b = 2.147483647E9d;
                C2307d1 c2307d12 = c2640h.f4206a;
                if (c2307d12 != null) {
                    c2307d12.m1471b();
                }
                Iterator it = C2167f.m1329a().f3054h.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (((Activity) it.next()) instanceof JuTuiWebActivity) {
                        z = true;
                        break;
                    }
                }
                C2168a.m1335a("shake in landing page ? " + z);
                if (c2638f2.f4200a == null || z) {
                    return;
                }
                C2168a.m1335a("shake onAdvertClick");
                C2640h.f4203e = f;
                C2640h.f4204f = f2;
                C2640h.f4205g = f3;
                c2638f2.f4200a.mo1639a(f, f2, f3);
            }
        }
    }
}
