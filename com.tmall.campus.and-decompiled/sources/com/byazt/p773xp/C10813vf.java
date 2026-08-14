package com.byazt.p773xp;

import com.byazt.p378fv.C7898l;
import com.byazt.p389gj.C7981t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p506lp.C8846w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.xp.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 473, 16})
public class C10813vf {

    /* JADX INFO: renamed from: a */
    public static AtomicBoolean f49291a = new AtomicBoolean(true);

    /* JADX INFO: renamed from: vf */
    public static volatile C10813vf f49292vf;

    private C10813vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10813vf m52863vf() {
        if (f49292vf == null) {
            synchronized (C10813vf.class) {
                try {
                    if (f49292vf == null) {
                        f49292vf = new C10813vf();
                    }
                } finally {
                }
            }
        }
        return f49292vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m52865vf(boolean z) {
        C8826qa.m41136vf("NetClientAdapter", "set useOkHttp:".concat(String.valueOf(z)));
        f49291a.set(z);
    }

    /* JADX INFO: renamed from: a */
    public boolean m52864a() {
        AtomicBoolean atomicBoolean = f49291a;
        if (atomicBoolean == null) {
            return true;
        }
        return atomicBoolean.get();
    }

    /* JADX INFO: renamed from: vf */
    public static C7898l m52862vf(C7898l.vf vfVar) {
        return new C7981t(vfVar);
    }

    /* JADX INFO: renamed from: a */
    public static C7898l m52861a(C7898l.vf vfVar) {
        return new C8846w(vfVar);
    }
}
