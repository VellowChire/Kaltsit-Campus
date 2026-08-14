package com.kwad.sdk.core.p1117g;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import androidx.annotation.Nullable;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.utils.C15585bk;
import java.util.Arrays;

/* JADX INFO: renamed from: com.kwad.sdk.core.g.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15043c {

    @Nullable
    private InterfaceC15041a aXY;

    @Nullable
    private a aXZ;
    private AdMatrixInfo.RotateInfo rotateInfo;
    private volatile boolean aXN = true;
    private long aXO = 0;
    private double aXP = 9.999999717180685E-10d;
    private double[] aXQ = {0.0d, 0.0d, 0.0d};
    private double[] aXR = {0.0d, 0.0d, 0.0d};
    boolean aXS = false;
    boolean aXT = false;
    boolean aXU = false;
    boolean aXV = false;
    boolean aXW = false;
    boolean aXX = false;
    private final C15585bk.b aYa = new C15585bk.b() { // from class: com.kwad.sdk.core.g.c.1
        @Override // com.kwad.sdk.utils.C15585bk.b
        public final void onFailed() {
            if (C15043c.this.aXY != null) {
                C15043c.this.aXY.mo59571ck();
            }
        }
    };

    public C15043c(AdMatrixInfo.RotateInfo rotateInfo) {
        this.rotateInfo = rotateInfo;
    }

    /* JADX INFO: renamed from: a */
    public final void m68491a(AdMatrixInfo.RotateInfo rotateInfo) {
        this.rotateInfo = rotateInfo;
    }

    /* JADX INFO: renamed from: cb */
    public final void m68493cb(Context context) {
        try {
            if (this.rotateInfo.enable && context != null) {
                m68475NI();
                this.aXN = true;
                if (this.aXZ == null) {
                    this.aXZ = new a(this, (byte) 0);
                }
                C15585bk.m71157Wo().m71168a(2, 2, this.aXZ, this.aYa);
            }
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m68492b(AdMatrixInfo.RotateInfo rotateInfo) {
        this.rotateInfo = rotateInfo;
    }

    /* JADX INFO: renamed from: a */
    public final void m68490a(@Nullable InterfaceC15041a interfaceC15041a) {
        this.aXY = interfaceC15041a;
    }

    /* JADX INFO: renamed from: cc */
    public final synchronized void m68494cc(Context context) {
        if (context != null) {
            if (this.aXZ != null) {
                C15585bk.m71157Wo().m71169a(this.aXZ);
                this.aXZ = null;
            }
        }
    }

    /* JADX INFO: renamed from: NI */
    private void m68475NI() {
        Arrays.fill(this.aXQ, 0.0d);
        Arrays.fill(this.aXR, 0.0d);
        this.aXO = 0L;
    }

    /* JADX INFO: renamed from: NJ */
    public final synchronized void m68489NJ() {
        m68475NI();
        this.aXN = true;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.g.c$a */
    public class a implements SensorEventListener {
        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        private a() {
        }

        public /* synthetic */ a(C15043c c15043c, byte b) {
            this();
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            if (C15043c.this.aXO != 0) {
                double d = (sensorEvent.timestamp - C15043c.this.aXO) * C15043c.this.aXP;
                double[] dArr = C15043c.this.aXR;
                dArr[0] = dArr[0] + Math.toDegrees(((double) f) * d);
                double[] dArr2 = C15043c.this.aXR;
                dArr2[1] = dArr2[1] + Math.toDegrees(((double) f2) * d);
                double[] dArr3 = C15043c.this.aXR;
                dArr3[2] = dArr3[2] + Math.toDegrees(((double) f3) * d);
                C15043c.this.m68476NK();
                C15043c.this.m68477NL();
            }
            C15043c.this.aXO = sensorEvent.timestamp;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: NK */
    public void m68476NK() {
        if (this.aXN) {
            if (Math.abs(this.aXR[0]) > Math.abs(this.aXQ[0])) {
                this.aXQ[0] = this.aXR[0];
            }
            if (Math.abs(this.aXR[1]) > Math.abs(this.aXQ[1])) {
                this.aXQ[1] = this.aXR[1];
            }
            if (Math.abs(this.aXR[2]) > Math.abs(this.aXQ[2])) {
                this.aXQ[2] = this.aXR[2];
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: NL */
    public void m68477NL() {
        AdMatrixInfo.RotateInfo rotateInfo;
        if (this.aXN && (rotateInfo = this.rotateInfo) != null) {
            try {
            } catch (Exception e) {
                C14994c.printStackTraceOnly(e);
            }
            boolean zM68485c = rotateInfo.bidirectionalSwitch ? m68485c(rotateInfo) : true;
            if (this.aXY != null) {
                if (!m68482a(0, r2.rotateDegree, this.rotateInfo.f59642x.direction)) {
                    if (!m68482a(1, r2.rotateDegree, this.rotateInfo.f59643y.direction)) {
                        if (!m68482a(2, r1.rotateDegree, this.rotateInfo.f59644z.direction)) {
                            return;
                        }
                    }
                }
                if (zM68485c) {
                    this.aXN = false;
                    this.aXY.mo59572t(m68478NM());
                }
            }
        }
    }

    /* JADX INFO: renamed from: NM */
    private String m68478NM() {
        return "{\"x\": " + this.aXQ[0] + ",\"y\":" + this.aXQ[1] + ",\"z\":" + this.aXQ[2] + C3781i.f5608d;
    }

    /* JADX INFO: renamed from: a */
    private boolean m68482a(int i, double d, int i2) {
        if (d <= 0.0d || Math.abs(this.aXR[i]) < d) {
            return false;
        }
        double d2 = this.aXR[i];
        return (d2 <= 0.0d || i2 != 1) && (d2 >= 0.0d || i2 != 2);
    }

    /* JADX INFO: renamed from: c */
    private boolean m68485c(AdMatrixInfo.RotateInfo rotateInfo) {
        double d = this.aXR[0];
        if (d > 0.0d && !this.aXS) {
            this.aXS = m68482a(0, rotateInfo.f59642x.rotateDegree, this.rotateInfo.f59642x.direction);
        } else if (d < 0.0d && !this.aXV) {
            this.aXV = m68482a(0, rotateInfo.f59642x.rotateDegree, this.rotateInfo.f59642x.direction);
        }
        double d2 = this.aXR[1];
        if (d2 > 0.0d && !this.aXT) {
            this.aXT = m68482a(1, rotateInfo.f59643y.rotateDegree, this.rotateInfo.f59643y.direction);
        } else if (d2 < 0.0d && !this.aXW) {
            this.aXW = m68482a(1, rotateInfo.f59643y.rotateDegree, this.rotateInfo.f59643y.direction);
        }
        double d3 = this.aXR[2];
        if (d3 > 0.0d && !this.aXU) {
            this.aXU = m68482a(2, rotateInfo.f59644z.rotateDegree, this.rotateInfo.f59644z.direction);
        } else if (d3 < 0.0d && !this.aXX) {
            this.aXX = m68482a(2, rotateInfo.f59644z.rotateDegree, this.rotateInfo.f59644z.direction);
        }
        boolean z = (this.aXS && this.aXV) || (this.aXT && this.aXW) || (this.aXU && this.aXX);
        if (z) {
            m68479NN();
        }
        return z;
    }

    /* JADX INFO: renamed from: NN */
    private void m68479NN() {
        this.aXS = false;
        this.aXT = false;
        this.aXU = false;
        this.aXV = false;
        this.aXW = false;
        this.aXX = false;
    }
}
