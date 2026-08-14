package com.smartdigimkt.p1330g2;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.view.View;
import com.smartdigimkt.p1316e1.AbstractC17784b;
import com.smartdigimkt.p1396r1.C18586b5;
import com.smartdigimkt.p1396r1.C18594c5;
import com.smartdigimkt.sdk.basead.p1406ui.ShakeNativeBorderThumbView;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.smartdigimkt.g2.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C17965o implements SensorEventListener {

    /* JADX INFO: renamed from: a */
    public long f66491a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17967q f66492b;

    public C17965o(C17967q c17967q) {
        this.f66492b = c17967q;
    }

    @Override // android.hardware.SensorEventListener
    public final void onAccuracyChanged(Sensor sensor, int i) {
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    @Override // android.hardware.SensorEventListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onSensorChanged(SensorEvent sensorEvent) {
        float f;
        float f2;
        float f3;
        AbstractC17784b abstractC17784b;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f66491a > 2000) {
            synchronized (this.f66492b.f66497b) {
                if (sensorEvent != null) {
                    try {
                        float[] fArr = sensorEvent.values;
                        if (fArr == null || fArr.length < 3) {
                            f3 = 0.0f;
                            f = 0.0f;
                            f2 = 0.0f;
                        } else {
                            f = -fArr[0];
                            f2 = -fArr[1];
                            f3 = -fArr[2];
                        }
                    } finally {
                    }
                }
                C17967q c17967q = this.f66492b;
                if (!(c17967q.f66504i == 0.0f && c17967q.f66505j == 0.0f && c17967q.f66506k == 0.0f) && Math.abs(f - r9) + Math.abs(f2 - this.f66492b.f66505j) + Math.abs(f3 - this.f66492b.f66506k) < 0.5d) {
                    return;
                }
                C17967q c17967q2 = this.f66492b;
                c17967q2.f66504i = f;
                c17967q2.f66505j = f2;
                c17967q2.f66506k = f3;
                if (c17967q2.f66499d) {
                    ArrayList<C17966p> arrayList = new ArrayList();
                    for (C18594c5 c18594c5 : c17967q2.f66498c) {
                        arrayList.add(new C17966p(c18594c5.m77555a(), c18594c5));
                    }
                    Collections.sort(arrayList);
                    for (C17966p c17966p : arrayList) {
                        C18586b5 c18586b5 = c17966p.f66494b.f68550a.f69401q;
                        if (c18586b5.f68542a.getParent() == null) {
                            String str = c18586b5.f68542a.f69398n;
                        } else {
                            ShakeNativeBorderThumbView shakeNativeBorderThumbView = c18586b5.f68542a;
                            if (shakeNativeBorderThumbView.f69400p.m78110a((View) shakeNativeBorderThumbView.getParent(), c18586b5.f68542a, 80, 0) && (abstractC17784b = c18586b5.f68542a.f69399o) != null && abstractC17784b.mo76774a(sensorEvent)) {
                                String str2 = this.f66492b.f66496a;
                                c17966p.f66494b.getClass();
                                this.f66492b.f66499d = false;
                                this.f66491a = jCurrentTimeMillis;
                                return;
                            }
                        }
                    }
                }
            }
        }
    }
}
