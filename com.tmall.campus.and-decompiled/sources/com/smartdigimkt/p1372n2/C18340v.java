package com.smartdigimkt.p1372n2;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import com.smartdigimkt.p1288a1.C17466a;
import com.smartdigimkt.p1310d2.C17670g1;
import com.smartdigimkt.p1310d2.InterfaceC17673h1;
import com.smartdigimkt.p1330g2.C17954e0;
import com.smartdigimkt.p1330g2.C17956f0;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.TwistG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.n2.v */
/* JADX INFO: loaded from: classes6.dex */
public final class C18340v implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    public final float f67981a;

    /* JADX INFO: renamed from: b */
    public final float f67982b;

    /* JADX INFO: renamed from: c */
    public final float f67983c;

    /* JADX INFO: renamed from: d */
    public float f67984d = 0.0f;

    /* JADX INFO: renamed from: e */
    public float f67985e = 0.0f;

    /* JADX INFO: renamed from: f */
    public float f67986f = 0.0f;

    /* JADX INFO: renamed from: g */
    public long f67987g = 0;

    /* JADX INFO: renamed from: h */
    public long f67988h = 0;

    /* JADX INFO: renamed from: i */
    public long f67989i = 0;

    /* JADX INFO: renamed from: j */
    public boolean f67990j = false;

    /* JADX INFO: renamed from: k */
    public final C17670g1 f67991k;

    public C18340v(float f, float f2, float f3, C17670g1 c17670g1) {
        this.f67981a = f;
        this.f67982b = f2;
        this.f67983c = f3;
        this.f67991k = c17670g1;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014a A[Catch: all -> 0x0161, TryCatch #0 {all -> 0x0161, blocks: (B:3:0x0002, B:6:0x0008, B:8:0x000f, B:10:0x0015, B:13:0x001a, B:15:0x0022, B:17:0x0032, B:19:0x0039, B:21:0x0048, B:24:0x004e, B:27:0x0079, B:30:0x0082, B:33:0x008b, B:35:0x00ae, B:39:0x00b8, B:41:0x00bc, B:42:0x00c2, B:44:0x00c8, B:46:0x00ce, B:50:0x00d8, B:55:0x00e2, B:57:0x00e8, B:62:0x00f2, B:64:0x00f8, B:70:0x0105, B:72:0x010b, B:76:0x0125, B:82:0x0139, B:84:0x014a, B:86:0x0152, B:87:0x0155, B:89:0x0159, B:79:0x012c, B:75:0x011d), top: B:92:0x0002 }] */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSensorChanged(SensorEvent sensorEvent) {
        long jCurrentTimeMillis;
        InterfaceC17673h1 interfaceC17673h1;
        if (sensorEvent != null) {
            try {
                Sensor sensor = sensorEvent.sensor;
                if (sensor == null) {
                    return;
                }
                if (sensor.getType() != 4) {
                    sensorEvent.sensor.getType();
                    return;
                }
                if (this.f67990j) {
                    return;
                }
                if (this.f67987g == 0) {
                    this.f67987g = sensorEvent.timestamp;
                    this.f67988h = System.currentTimeMillis();
                    if (this.f67989i <= 0) {
                        this.f67989i = System.currentTimeMillis();
                        return;
                    }
                    return;
                }
                float f = (r4 - r0) * 1.0E-9f;
                this.f67987g = sensorEvent.timestamp;
                float[] fArr = sensorEvent.values;
                if (fArr != null && fArr.length >= 3) {
                    float f2 = fArr[0];
                    float f3 = fArr[1];
                    float f4 = fArr[2];
                    float degrees = ((float) Math.toDegrees(f2)) * f;
                    float degrees2 = ((float) Math.toDegrees(f3)) * f;
                    float degrees3 = ((float) Math.toDegrees(f4)) * f;
                    if (Math.abs(degrees) < 0.01f) {
                        degrees = 0.0f;
                    }
                    if (Math.abs(degrees2) < 0.01f) {
                        degrees2 = 0.0f;
                    }
                    if (Math.abs(degrees3) < 0.01f) {
                        degrees3 = 0.0f;
                    }
                    this.f67984d += Math.abs(degrees);
                    this.f67985e += Math.abs(degrees2);
                    float fAbs = this.f67986f + Math.abs(degrees3);
                    this.f67986f = fAbs;
                    if (this.f67984d <= 5.0f && this.f67985e <= 5.0f && fAbs <= 5.0f && !this.f67990j) {
                        this.f67989i = System.currentTimeMillis();
                    }
                    float f5 = this.f67981a;
                    if (f5 <= 0.0f && this.f67982b <= 0.0f && this.f67983c <= 0.0f) {
                        return;
                    }
                    boolean z = f5 <= 0.0f || this.f67984d >= f5;
                    float f6 = this.f67982b;
                    boolean z2 = f6 <= 0.0f || this.f67985e >= f6;
                    float f7 = this.f67983c;
                    boolean z3 = f7 <= 0.0f || this.f67986f >= f7;
                    if (!z || !z2 || !z3) {
                        return;
                    }
                    this.f67990j = true;
                    if (this.f67991k == null) {
                        return;
                    }
                    C17466a c17466aM76471a = C17466a.m76471a();
                    float f8 = this.f67984d;
                    float f9 = this.f67985e;
                    float f10 = this.f67986f;
                    long jCurrentTimeMillis2 = this.f67988h <= 0 ? 0L : System.currentTimeMillis() - this.f67988h;
                    if (this.f67989i > 0) {
                        jCurrentTimeMillis = System.currentTimeMillis() - this.f67989i;
                        if (jCurrentTimeMillis < 0) {
                        }
                        c17466aM76471a.m76472a(f8, f9, f10, jCurrentTimeMillis2, jCurrentTimeMillis);
                        TwistG2CV2View twistG2CV2View = this.f67991k.f65516a;
                        int i = TwistG2CV2View.f69765s;
                        twistG2CV2View.getClass();
                        interfaceC17673h1 = twistG2CV2View.f69775q;
                        if (interfaceC17673h1 == null) {
                            C17956f0 c17956f0 = ((C17954e0) interfaceC17673h1).f66462a;
                            TwistG2CV2View twistG2CV2View2 = c17956f0.f66471i;
                            if (twistG2CV2View2 != null) {
                                twistG2CV2View2.getTwistSensorEventListener();
                            }
                            InterfaceC17953e interfaceC17953e = c17956f0.f66470h;
                            if (interfaceC17953e != null) {
                                interfaceC17953e.mo76567a(19, 50);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    jCurrentTimeMillis = 10;
                    c17466aM76471a.m76472a(f8, f9, f10, jCurrentTimeMillis2, jCurrentTimeMillis);
                    TwistG2CV2View twistG2CV2View3 = this.f67991k.f65516a;
                    int i2 = TwistG2CV2View.f69765s;
                    twistG2CV2View3.getClass();
                    interfaceC17673h1 = twistG2CV2View3.f69775q;
                    if (interfaceC17673h1 == null) {
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
