package com.smartdigimkt.p1321f;

import android.content.Context;
import com.smartdigimkt.dlopt.api.ATApkDialogClickListener;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1435x3.C19202e;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.f.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C17820b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ATApkDialogClickListener f65940a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Context f65941b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17824f f65942c;

    public C17820b(C17824f c17824f, ATApkDialogClickListener aTApkDialogClickListener, Context context) {
        this.f65942c = c17824f;
        this.f65940a = aTApkDialogClickListener;
        this.f65941b = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m76795a(ArrayList arrayList) {
        C17892r c17892r;
        if (arrayList.size() == 0) {
            C17824f c17824f = this.f65942c;
            ATApkDialogClickListener aTApkDialogClickListener = this.f65940a;
            c17824f.getClass();
            C19202e.m78157a().m78162a(new RunnableC17823e(aTApkDialogClickListener, 0));
            return;
        }
        int i = 0;
        while (true) {
            try {
                if (i >= arrayList.size()) {
                    c17892r = null;
                    break;
                }
                c17892r = (C17892r) arrayList.get(i);
                if (!this.f65942c.f65952c.contains(c17892r.f66152o)) {
                    break;
                } else {
                    i++;
                }
            } catch (Throwable th) {
                th.getMessage();
                return;
            }
        }
        if (c17892r == null) {
            this.f65942c.f65952c.clear();
            c17892r = (C17892r) arrayList.get(0);
        }
        this.f65942c.f65952c.add(c17892r.f66152o);
        C19202e.m78157a().m78162a(new RunnableC17819a(this, c17892r));
    }
}
