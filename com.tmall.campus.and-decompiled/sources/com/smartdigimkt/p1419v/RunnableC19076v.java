package com.smartdigimkt.p1419v;

import android.content.Context;
import android.widget.Toast;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: renamed from: com.smartdigimkt.v.v */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19076v implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Context contextM78225d = C19229g.m78213f().m78225d();
        if (contextM78225d != null) {
            Context applicationContext = contextM78225d.getApplicationContext();
            try {
                Toast.makeText(applicationContext.getApplicationContext(), AbstractC19247k.m78322a(applicationContext, "myoffer_click_no_response", "string"), 0).show();
            } catch (Throwable unused) {
            }
        }
    }
}
