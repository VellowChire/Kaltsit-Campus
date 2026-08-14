package com.byazt.p309cr;

import com.byazt.p649se.AbstractC9899h;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.cr.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1223, 16})
public final class C7416vf {

    /* JADX INFO: renamed from: vf */
    public static final Map<Integer, WeakReference<AbstractC9899h>> f31198vf = new HashMap();

    /* JADX INFO: renamed from: vf */
    public static void m31228vf(Integer num, AbstractC9899h abstractC9899h) {
        f31198vf.put(num, new WeakReference<>(abstractC9899h));
    }

    /* JADX INFO: renamed from: vf */
    public static AbstractC9899h m31227vf(Integer num) {
        WeakReference<AbstractC9899h> weakReference = f31198vf.get(num);
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }
}
