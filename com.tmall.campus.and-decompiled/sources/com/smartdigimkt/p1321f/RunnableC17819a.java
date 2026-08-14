package com.smartdigimkt.p1321f;

import android.content.Context;
import com.smartdigimkt.dlopt.api.ATApkDialogClickListener;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1327g.EnumC17875c;
import com.smartdigimkt.p1435x3.C19202e;

/* JADX INFO: renamed from: com.smartdigimkt.f.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17819a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17892r f65938a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17820b f65939b;

    public RunnableC17819a(C17820b c17820b, C17892r c17892r) {
        this.f65939b = c17820b;
        this.f65938a = c17892r;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f65938a.f66156s == EnumC17875c.FINISH) {
            if (((C17839u) this.f65939b.f65942c.f65950a).m76809a(this.f65938a.f66152o)) {
                C17820b c17820b = this.f65939b;
                C17824f c17824f = c17820b.f65942c;
                Context context = c17820b.f65941b;
                C17892r c17892r = this.f65938a;
                Object[] objArr = {c17892r.f66140c};
                c17824f.getClass();
                String strM76796a = C17824f.m76796a(context, "btn_install_tip", objArr);
                C17820b c17820b2 = this.f65939b;
                c17820b2.f65942c.getClass();
                C17824f.m76797a(c17824f, context, c17892r, strM76796a, C17824f.m76796a(c17820b2.f65941b, "btn_install", new Object[0]), 1, this.f65939b.f65940a);
                C17820b c17820b3 = this.f65939b;
                C17824f c17824f2 = c17820b3.f65942c;
                ATApkDialogClickListener aTApkDialogClickListener = c17820b3.f65940a;
                c17824f2.getClass();
                C19202e.m78157a().m78162a(new RunnableC17823e(aTApkDialogClickListener, 1));
                return;
            }
        }
        if (this.f65938a.f66156s == EnumC17875c.INSTALLED) {
            C17820b c17820b4 = this.f65939b;
            C17824f c17824f3 = c17820b4.f65942c;
            Context context2 = c17820b4.f65941b;
            C17892r c17892r2 = this.f65938a;
            Object[] objArr2 = {c17892r2.f66140c};
            c17824f3.getClass();
            String strM76796a2 = C17824f.m76796a(context2, "btn_open_tip", objArr2);
            C17820b c17820b5 = this.f65939b;
            c17820b5.f65942c.getClass();
            C17824f.m76797a(c17824f3, context2, c17892r2, strM76796a2, C17824f.m76796a(c17820b5.f65941b, "btn_open", new Object[0]), 2, this.f65939b.f65940a);
            C17820b c17820b6 = this.f65939b;
            C17824f c17824f4 = c17820b6.f65942c;
            ATApkDialogClickListener aTApkDialogClickListener2 = c17820b6.f65940a;
            c17824f4.getClass();
            C19202e.m78157a().m78162a(new RunnableC17823e(aTApkDialogClickListener2, 2));
        }
    }
}
