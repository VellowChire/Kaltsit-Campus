package com.byazt.p505ln;

import android.os.Handler;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ln.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 236, 88})
public class C8811fo {

    /* JADX INFO: renamed from: a */
    public static volatile Handler f39073a;

    /* JADX INFO: renamed from: t */
    public static volatile Handler f39074t;

    /* JADX INFO: renamed from: vf */
    public static volatile Handler f39075vf;

    /* JADX INFO: renamed from: vf */
    public static Handler m41000vf() {
        if (f39073a == null) {
            f39073a = ((InterfaceC9804fj) C9619dt.getService("thread_service")).getIOHandler();
        }
        return f39073a;
    }

    /* JADX INFO: renamed from: a */
    public static Handler m40998a() {
        if (f39075vf == null) {
            f39075vf = ((InterfaceC9804fj) C9619dt.getService("thread_service")).getMainHandler();
        }
        return f39075vf;
    }

    /* JADX INFO: renamed from: t */
    public static Handler m40999t() {
        if (f39074t == null) {
            f39074t = ((InterfaceC9804fj) C9619dt.getService("thread_service")).getCsjMainHandler();
        }
        return f39074t;
    }
}
