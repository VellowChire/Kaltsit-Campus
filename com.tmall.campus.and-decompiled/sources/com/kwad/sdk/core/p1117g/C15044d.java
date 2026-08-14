package com.kwad.sdk.core.p1117g;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import androidx.annotation.Nullable;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.DevelopMangerComponents;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15585bk;
import java.util.Random;

/* JADX INFO: renamed from: com.kwad.sdk.core.g.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15044d {
    private static float aYd = 9.81f;
    private static double aYe = 0.05d;
    private float aYc;

    @Nullable
    private InterfaceC15042b aYf;

    @Nullable
    private a aYg;
    private boolean enable;
    private boolean bidirectionalSwitch = false;
    private volatile boolean aXN = true;
    private final C15585bk.b aYa = new C15585bk.b() { // from class: com.kwad.sdk.core.g.d.1
        @Override // com.kwad.sdk.utils.C15585bk.b
        public final void onFailed() {
            if (C15044d.this.aYf != null) {
                C15044d.this.aYf.mo59570cj();
            }
        }
    };

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m68498a(C15044d c15044d, boolean z) {
        c15044d.aXN = false;
        return false;
    }

    public C15044d(boolean z, float f) {
        this.enable = false;
        this.enable = z;
        if (f <= 0.0f) {
            this.aYc = 5.0f;
        } else {
            this.aYc = f;
        }
    }

    /* JADX INFO: renamed from: cb */
    public final void m68505cb(Context context) {
        if (this.enable) {
            if (context == null) {
                C14994c.m68247d("ShakeDetector", "startDetect context is null");
                return;
            }
            this.aXN = true;
            if (this.aYg == null) {
                this.aYg = new a();
            }
            C15585bk.m71157Wo().m71168a(1, 2, this.aYg, this.aYa);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m68507m(float f) {
        this.aYc = f;
    }

    /* JADX INFO: renamed from: bG */
    public final void m68504bG(boolean z) {
        this.bidirectionalSwitch = z;
    }

    /* JADX INFO: renamed from: NJ */
    public final synchronized void m68502NJ() {
        this.aXN = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m68503a(@Nullable InterfaceC15042b interfaceC15042b) {
        this.aYf = interfaceC15042b;
    }

    /* JADX INFO: renamed from: cc */
    public final synchronized void m68506cc(Context context) {
        if (context != null) {
            if (this.aYg != null) {
                C15585bk.m71157Wo().m71169a(this.aYg);
                this.aYg = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.g.d$a */
    public class a implements SensorEventListener {
        private Random aUi;
        private boolean aYj;
        private final float[] aYi = {0.0f, 0.0f, 9.8f};
        private final float[] aYk = {0.0f, 0.0f, 0.0f};
        boolean aXS = false;
        boolean aXT = false;
        boolean aXU = false;
        boolean aYl = false;
        boolean aYm = false;
        boolean aYn = false;
        private int aYo = 0;

        @Override // android.hardware.SensorEventListener
        public final void onAccuracyChanged(Sensor sensor, int i) {
        }

        public a() {
            this.aYj = false;
            if (((DevelopMangerComponents) C14513d.m67002f(DevelopMangerComponents.class)) != null) {
                this.aYj = false;
            }
        }

        /* JADX INFO: renamed from: NQ */
        private void m68509NQ() {
            if (this.aUi == null) {
                this.aUi = new Random();
            }
            if (this.aUi.nextInt(100) == 1) {
                m68510a(this.aYi);
            }
        }

        @Override // android.hardware.SensorEventListener
        public final void onSensorChanged(SensorEvent sensorEvent) {
            m68510a(sensorEvent.values);
            if (this.aYj) {
                m68509NQ();
            }
        }

        /* JADX INFO: renamed from: a */
        private void m68510a(float[] fArr) {
            m68512c(fArr);
            float f = fArr[0];
            boolean zM68513d = true;
            float f2 = fArr[1];
            float f3 = fArr[2];
            double dAbs = Math.abs(Math.sqrt((f * f) + (f2 * f2) + (f3 * f3)));
            if (m68511b(fArr)) {
                dAbs = Math.abs(dAbs - ((double) C15044d.aYd));
            }
            if (C15044d.this.bidirectionalSwitch) {
                dAbs = Math.max(Math.max(Math.abs(f), Math.abs(f2)), Math.abs(f3));
                zM68513d = m68513d(fArr);
            }
            if (!C15044d.this.aXN || !zM68513d || dAbs < C15044d.this.aYc || C15044d.this.aYf == null) {
                return;
            }
            C15044d.m68498a(C15044d.this, false);
            C15044d.this.aYf.mo59569a(dAbs);
        }

        /* JADX INFO: renamed from: b */
        private static boolean m68511b(float[] fArr) {
            float f = fArr[0];
            float f2 = fArr[1];
            float f3 = fArr[2];
            return Math.abs(Math.abs(Math.sqrt((double) (((f * f) + (f2 * f2)) + (f3 * f3)))) - ((double) C15044d.aYd)) <= C15044d.aYe;
        }

        /* JADX INFO: renamed from: c */
        private void m68512c(float[] fArr) {
            float[] fArr2 = this.aYk;
            float f = fArr2[0];
            float f2 = (f == 0.0f && fArr2[1] == 0.0f && fArr2[2] == 0.0f) ? 1.0f : 0.6f;
            float f3 = 1.0f - f2;
            fArr[0] = (fArr[0] * f2) + (f * f3);
            fArr[1] = (fArr[1] * f2) + (fArr2[1] * f3);
            fArr[2] = (f2 * fArr[2]) + (f3 * fArr2[2]);
            System.arraycopy(fArr, 0, fArr2, 0, 3);
        }

        /* JADX INFO: renamed from: d */
        private boolean m68513d(float[] fArr) {
            float f = fArr[0];
            if (f > 0.0f && !this.aXS) {
                this.aXS = m68514n(f);
            } else if (f < 0.0f && !this.aYl) {
                this.aYl = m68514n(f);
            }
            float f2 = fArr[1];
            if (f2 > 0.0f && !this.aXT) {
                this.aXT = m68514n(f2);
            } else if (f2 < 0.0f && !this.aYm) {
                this.aYm = m68514n(f2);
            }
            float f3 = fArr[2];
            if (f3 > 0.0f && !this.aXU) {
                this.aXU = m68514n(f3);
            } else if (f3 < 0.0f && !this.aYn) {
                this.aYn = m68514n(f3);
            }
            boolean z = this.aXS && this.aYl;
            boolean z2 = this.aXT && this.aYm;
            boolean z3 = this.aXU && this.aYn;
            if (z || z2 || z3) {
                this.aYo++;
                m68508NN();
            }
            if (this.aYo <= 2) {
                return false;
            }
            this.aYo = 0;
            return true;
        }

        /* JADX INFO: renamed from: n */
        private boolean m68514n(float f) {
            return Math.abs(f) >= C15044d.this.aYc && ((double) Math.abs(f - C15044d.aYd)) >= C15044d.aYe;
        }

        /* JADX INFO: renamed from: NN */
        private void m68508NN() {
            this.aXS = false;
            this.aXT = false;
            this.aXU = false;
            this.aYl = false;
            this.aYm = false;
            this.aYn = false;
        }
    }
}
