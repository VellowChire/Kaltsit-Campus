package com.smartdigimkt.p1300c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import java.util.Objects;

/* JADX INFO: renamed from: com.smartdigimkt.c.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C17563a extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        try {
            intent.getAction();
            int intExtra = intent.getIntExtra("s", -1);
            int intExtra2 = intent.getIntExtra("a", 0);
            String stringExtra = intent.getStringExtra("d");
            Bundle bundleExtra = intent.getBundleExtra("b");
            Objects.toString(bundleExtra);
            switch (intExtra2) {
                case 1:
                    C17570h c17570hM76520a = C17570h.m76520a();
                    if (!c17570hM76520a.f65202l) {
                        c17570hM76520a.f65202l = intExtra == 2;
                    }
                    if (context != null && !c17570hM76520a.f65193c.get()) {
                        c17570hM76520a.f65193c.set(true);
                        c17570hM76520a.f65201k = intExtra;
                        C19202e.m78157a().m78163a(new RunnableC17565c(c17570hM76520a, context), 0L, 7);
                        return;
                    }
                    return;
                case 2:
                    C17570h.m76520a().m76522a(context, intExtra, stringExtra);
                    return;
                case 3:
                    C17570h c17570hM76520a2 = C17570h.m76520a();
                    c17570hM76520a2.getClass();
                    if (TextUtils.isEmpty(stringExtra)) {
                        return;
                    }
                    int i = c17570hM76520a2.f65201k;
                    if (intExtra == i || i == 0) {
                        synchronized (c17570hM76520a2.f65196f) {
                            try {
                                String strM78249b = AbstractC19240d.m78249b(stringExtra);
                                c17570hM76520a2.f65198h = strM78249b;
                                c17570hM76520a2.f65199i.put("cp2", strM78249b);
                                break;
                            } catch (Throwable unused) {
                            }
                            c17570hM76520a2.m76521a(context);
                            break;
                        }
                        return;
                    }
                    return;
                case 4:
                    boolean zEquals = TextUtils.equals(stringExtra, "1");
                    C17570h c17570hM76520a3 = C17570h.m76520a();
                    c17570hM76520a3.f65203m = zEquals;
                    C19202e.m78157a().m78165c(new RunnableC17566d(c17570hM76520a3, zEquals));
                    return;
                case 5:
                case 6:
                case 7:
                    C17570h c17570hM76520a4 = C17570h.m76520a();
                    c17570hM76520a4.getClass();
                    C19202e.m78157a().m78165c(new RunnableC17567e(c17570hM76520a4, intExtra2, bundleExtra));
                    return;
                default:
                    return;
            }
        } catch (Throwable th) {
            Log.getStackTraceString(th);
        }
        Log.getStackTraceString(th);
    }
}
