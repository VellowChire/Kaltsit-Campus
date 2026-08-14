package p007cj.mobile.p013jt.common.utils;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.ubixnow.ooooo.o0O0o;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.utils.C2638f;

/* JADX INFO: renamed from: cj.mobile.jt.common.utils.d1 */
/* JADX INFO: loaded from: classes.dex */
public final class C2307d1 {

    /* JADX INFO: renamed from: a */
    public C2638f f3238a;

    /* JADX INFO: renamed from: b */
    public SensorManager f3239b;

    /* JADX INFO: renamed from: c */
    public Sensor f3240c;

    /* JADX INFO: renamed from: d */
    public float f3241d = 0.0f;

    /* JADX INFO: renamed from: e */
    public float f3242e = 0.0f;

    /* JADX INFO: renamed from: f */
    public float f3243f = 0.0f;

    /* JADX INFO: renamed from: g */
    public long f3244g = 0;

    /* JADX INFO: renamed from: h */
    public boolean f3245h = true;

    /* JADX INFO: renamed from: i */
    public final C2304c1 f3246i = new C2304c1(this);

    public C2307d1() {
        m1469a();
    }

    /* JADX INFO: renamed from: a */
    public final void m1469a() {
        if (this.f3239b == null) {
            this.f3239b = (SensorManager) JuTuiAdSdk.getAppContext().getSystemService(o0O0o.o00OoO0o);
        }
        SensorManager sensorManager = this.f3239b;
        if (sensorManager != null) {
            this.f3240c = sensorManager.getDefaultSensor(10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1471b() {
        this.f3238a = null;
        SensorManager sensorManager = this.f3239b;
        if (sensorManager != null) {
            try {
                sensorManager.unregisterListener(this.f3246i);
                this.f3239b = null;
                C2168a.m1335a("unregister sensor ");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m1470a(C2638f c2638f) {
        Sensor sensor;
        this.f3241d = 0.0f;
        this.f3242e = 0.0f;
        this.f3243f = 0.0f;
        this.f3245h = true;
        m1469a();
        this.f3238a = c2638f;
        SensorManager sensorManager = this.f3239b;
        if (sensorManager != null && (sensor = this.f3240c) != null) {
            try {
                sensorManager.registerListener(this.f3246i, sensor, 50000);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        C2168a.m1335a("register sensor ");
    }
}
