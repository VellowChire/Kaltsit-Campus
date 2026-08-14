package com.byazt.rfk;

import com.byazt.nrl.C9210a;
import com.byazt.nrl.C9211dt;
import com.byazt.nrl.C9212i;
import com.byazt.nrl.C9213mj;
import com.byazt.nrl.C9214t;
import com.byazt.nrl.C9215vf;
import com.byazt.nrl.C9216w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.rfk.i */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 89, 73})
public class C9742i {

    /* JADX INFO: renamed from: vf */
    public static final Map<Integer, AbstractC9741dt<?, ?>> f43817vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public static AbstractC9741dt<?, ?> m46974vf(int i) {
        Map<Integer, AbstractC9741dt<?, ?>> map = f43817vf;
        AbstractC9741dt<?, ?> c9210a = map.get(Integer.valueOf(i));
        if (c9210a != null) {
            return c9210a;
        }
        switch (i) {
            case 0:
                c9210a = new C9210a();
                break;
            case 1:
                c9210a = new C9214t();
                break;
            case 2:
                c9210a = new C9211dt();
                break;
            case 3:
                c9210a = new C9215vf();
                break;
            case 4:
                c9210a = new C9216w();
                break;
            case 5:
                c9210a = new C9212i();
                break;
            case 6:
                c9210a = new C9213mj();
                break;
        }
        if (c9210a != null) {
            map.put(Integer.valueOf(i), c9210a);
        }
        return c9210a;
    }
}
