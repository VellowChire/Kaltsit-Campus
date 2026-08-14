package com.byazt.p559ob;

import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.byazt.ob.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 103, 73})
public class C9272i {

    /* JADX INFO: renamed from: a */
    public final float[] f41178a;

    /* JADX INFO: renamed from: t */
    public final int[] f41179t;

    /* JADX INFO: renamed from: vf */
    public final String f41180vf;

    public C9272i(String str, JSONArray jSONArray, JSONArray jSONArray2) {
        this.f41180vf = str;
        this.f41178a = new float[jSONArray.length()];
        this.f41179t = new int[jSONArray2.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f41178a[i] = (float) jSONArray.optDouble(i);
        }
        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
            this.f41179t[i2] = jSONArray2.optInt(i2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m43811vf(float f) {
        int[] iArr;
        int i;
        float[] fArr = this.f41178a;
        int i2 = -1;
        if (fArr == null || fArr.length == 0 || (iArr = this.f41179t) == null || iArr.length == 0) {
            return -1;
        }
        int length = fArr.length;
        int i3 = 0;
        while (i3 < length) {
            float[] fArr2 = this.f41178a;
            float f2 = fArr2[i3];
            if (f > f2 && (i = i3 + 1) < length && f <= fArr2[i]) {
                int[] iArr2 = this.f41179t;
                return i3 < iArr2.length ? iArr2[i3] : i2;
            }
            if (i3 == length - 1 && f > f2) {
                i2 = this.f41179t[i3];
            }
            i3++;
        }
        return i2;
    }
}
