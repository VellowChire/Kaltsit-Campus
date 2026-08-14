package com.byazt.p302ci;

import com.byazt.p297cd.C7333vf;
import com.byazt.p448iu.C8431dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p764xe.AbstractC10688vf;
import com.byazt.p764xe.C10681i;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ci.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1097, 15})
public class C7357t extends AbstractC7352h<C8431dt, C8431dt> {
    @Override // com.byazt.p302ci.AbstractC7352h, com.byazt.p302ci.InterfaceC7354ju
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ boolean mo31022a() {
        return super.mo31022a();
    }

    @Override // com.byazt.p302ci.AbstractC7352h, com.byazt.p302ci.InterfaceC7354ju
    /* JADX INFO: renamed from: t */
    public /* bridge */ /* synthetic */ List mo31023t() {
        return super.mo31023t();
    }

    @Override // com.byazt.p302ci.AbstractC7352h
    public /* bridge */ /* synthetic */ String toString() {
        return super.toString();
    }

    public C7357t(List<C7333vf<C8431dt>> list) {
        super(m31038vf(list));
    }

    /* JADX INFO: renamed from: vf */
    private static List<C7333vf<C8431dt>> m31038vf(List<C7333vf<C8431dt>> list) {
        for (int i = 0; i < list.size(); i++) {
            list.set(i, m31037vf(list.get(i)));
        }
        return list;
    }

    /* JADX INFO: renamed from: vf */
    private static C7333vf<C8431dt> m31037vf(C7333vf<C8431dt> c7333vf) {
        C8431dt c8431dt = c7333vf.f31002vf;
        C8431dt c8431dt2 = c7333vf.f30990a;
        if (c8431dt == null || c8431dt2 == null || c8431dt.m38529vf().length == c8431dt2.m38529vf().length) {
            return c7333vf;
        }
        float[] fArrM31039vf = m31039vf(c8431dt.m38529vf(), c8431dt2.m38529vf());
        return c7333vf.m30957vf(c8431dt.m38527vf(fArrM31039vf), c8431dt2.m38527vf(fArrM31039vf));
    }

    /* JADX INFO: renamed from: vf */
    public static float[] m31039vf(float[] fArr, float[] fArr2) {
        int length = fArr.length + fArr2.length;
        float[] fArr3 = new float[length];
        System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
        System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
        Arrays.sort(fArr3);
        float f = Float.NaN;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            float f2 = fArr3[i2];
            if (f2 != f) {
                fArr3[i] = f2;
                i++;
                f = fArr3[i2];
            }
        }
        return Arrays.copyOfRange(fArr3, 0, i);
    }

    @Override // com.byazt.p302ci.InterfaceC7354ju
    /* JADX INFO: renamed from: vf */
    public AbstractC10688vf<C8431dt, C8431dt> mo31024vf() {
        return new C10681i(this.f31037vf);
    }
}
