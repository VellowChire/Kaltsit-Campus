package com.byazt.p777xt;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p777xt.C10829a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.xt.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 313, 88})
public class C10831fo {
    /* JADX INFO: renamed from: vf */
    public static float m52932vf(float f) {
        return (float) Math.ceil((f * 16.0f) / 16.0f);
    }

    /* JADX INFO: renamed from: vf */
    public static List<C10829a.vf> m52933vf(float f, List<C10829a.vf> list) {
        ArrayList<C10829a.vf> arrayList = new ArrayList();
        Iterator<C10829a.vf> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((C10829a.vf) it.next().clone());
        }
        boolean z = true;
        int i = 0;
        int i2 = 0;
        for (C10829a.vf vfVar : arrayList) {
            if (vfVar.f49346a) {
                i = (int) (i + vfVar.f49348vf);
            } else {
                i2 = (int) (i2 + vfVar.f49348vf);
                z = false;
            }
        }
        if (z && f > i) {
            return arrayList;
        }
        float f2 = i;
        float f3 = f < f2 ? f / f2 : 1.0f;
        float f4 = f > f2 ? (f - f2) / i2 : 0.0f;
        if (f4 > 1.0f) {
            ArrayList arrayList2 = new ArrayList();
            boolean z2 = false;
            for (C10829a.vf vfVar2 : arrayList) {
                if (!vfVar2.f49346a) {
                    float f5 = vfVar2.f49347t;
                    if (f5 != 0.0f && vfVar2.f49348vf * f4 > f5) {
                        vfVar2.f49348vf = f5;
                        vfVar2.f49346a = true;
                        z2 = true;
                    }
                }
                arrayList2.add(vfVar2);
            }
            if (z2) {
                return m52933vf(f, arrayList2);
            }
        }
        int i3 = 0;
        for (C10829a.vf vfVar3 : arrayList) {
            if (vfVar3.f49346a) {
                vfVar3.f49348vf = m52932vf(vfVar3.f49348vf * f3);
            } else {
                vfVar3.f49348vf = m52932vf(vfVar3.f49348vf * f4);
            }
            i3 = (int) (i3 + vfVar3.f49348vf);
        }
        float f6 = i3;
        if (f6 < f) {
            float f7 = f - f6;
            for (int size = 0; size < arrayList.size() && f7 > 0.0f; size = (size + 1) % arrayList.size()) {
                C10829a.vf vfVar4 = (C10829a.vf) arrayList.get(size);
                if ((f < f2 && vfVar4.f49346a) || (f > f2 && !vfVar4.f49346a)) {
                    vfVar4.f49348vf += 0.0625f;
                    f7 -= 0.0625f;
                }
            }
        }
        return arrayList;
    }
}
