package com.byazt.p435ih;

import android.content.Context;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: renamed from: com.byazt.ih.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 602, 63})
public final class C8322a {
    /* JADX INFO: renamed from: vf */
    public static float[] m38192vf(Context context, float f, int i) {
        float fMin;
        float fMax;
        float[] fArr = new float[2];
        float fM54235dt = C11112ab.m54235dt(context, C11112ab.m54292y(context));
        float fM54235dt2 = C11112ab.m54235dt(context, C11112ab.m54241g(context));
        if (i == 2) {
            fMin = Math.max(fM54235dt, fM54235dt2);
            fMax = Math.min(fM54235dt, fM54235dt2);
        } else {
            fMin = Math.min(fM54235dt, fM54235dt2);
            fMax = Math.max(fM54235dt, fM54235dt2);
        }
        int iM54235dt = C11112ab.m54235dt(context, C11112ab.m54239fo(context));
        if (C11112ab.m54230a() || f != 100.0f) {
            if (i != 2) {
                fMax -= iM54235dt;
            } else {
                if ("SM-A207F".equals(((InterfaceC9811ju) C9619dt.getService("device_info_new")).getDeviceModel())) {
                    iM54235dt *= 2;
                }
                fMin -= iM54235dt;
            }
        }
        fArr[0] = fMin;
        fArr[1] = fMax;
        return fArr;
    }

    /* JADX INFO: renamed from: vf */
    public static int[] m38193vf(Context context, float f, float f2, int i) {
        int iMax;
        float[] fArrM38192vf = m38192vf(context, f, i);
        float f3 = fArrM38192vf[0];
        float f4 = fArrM38192vf[1];
        int[] iArr = new int[4];
        int iMin = (int) (Math.min(f3, f4) * f2);
        if (i != 2) {
            float f5 = iMin;
            iMax = (int) Math.max((f4 - (((f3 - f5) - f5) / f)) / 2.0f, 0.0f);
        } else {
            float f6 = iMin;
            iMin = (int) Math.max((f3 - (((f4 - f6) - f6) * f)) / 2.0f, 0.0f);
            iMax = iMin;
        }
        iArr[0] = iMin;
        iArr[1] = iMax;
        iArr[2] = iMin;
        iArr[3] = iMax;
        return iArr;
    }
}
