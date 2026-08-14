package com.kwad.sdk.core.report;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.kwad.sdk.core.report.g */
/* JADX INFO: loaded from: classes5.dex */
public class C15109g extends AbstractC15104b<C15116n, C15108f> {
    private static volatile boolean aVk = false;
    private static volatile C15109g aVl;
    private static InterfaceC15120r<C15116n, C15108f> aVm;

    private C15109g() {
    }

    /* JADX INFO: renamed from: MZ */
    private static C15109g m68716MZ() {
        if (aVl == null) {
            synchronized (C15109g.class) {
                try {
                    if (aVl == null) {
                        aVl = new C15109g();
                    }
                } finally {
                }
            }
        }
        aVl.checkInit();
        return aVl;
    }

    /* JADX INFO: renamed from: a */
    public static void m68717a(@NonNull C15116n c15116n) {
        m68718a(c15116n, false);
    }

    /* JADX INFO: renamed from: a */
    public static void m68718a(@NonNull C15116n c15116n, boolean z) {
        m68716MZ().m68721b(c15116n, z);
    }

    /* JADX INFO: renamed from: b */
    private void m68721b(final C15116n c15116n, boolean z) {
        if (c15116n == null || !aVk) {
            return;
        }
        if (z || m68719an(c15116n.actionType)) {
            aVl.m68697b(new InterfaceC15113k<C15116n>() { // from class: com.kwad.sdk.core.report.g.1
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.core.report.InterfaceC15113k
                /* JADX INFO: renamed from: Na, reason: merged with bridge method [inline-methods] */
                public C15116n mo68703MV() {
                    return c15116n.m68729Nc();
                }
            });
        } else {
            aVl.m68693a(new InterfaceC15113k<C15116n>() { // from class: com.kwad.sdk.core.report.g.2
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.core.report.InterfaceC15113k
                /* JADX INFO: renamed from: Na, reason: merged with bridge method [inline-methods] */
                public C15116n mo68703MV() {
                    return c15116n.m68729Nc();
                }
            });
        }
    }

    /* JADX INFO: renamed from: an */
    private static boolean m68719an(long j) {
        InterfaceC15121s interfaceC15121s = (InterfaceC15121s) ServiceProvider.get(InterfaceC15121s.class);
        return interfaceC15121s != null && interfaceC15121s.mo68739an(j);
    }

    private synchronized void checkInit() {
        try {
            if (aVk) {
                return;
            }
            InterfaceC15528f interfaceC15528f = (InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class);
            if (interfaceC15528f == null) {
                return;
            }
            InterfaceC15530h interfaceC15530h = (InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class);
            if (interfaceC15530h == null) {
                return;
            }
            Context context = interfaceC15528f.getContext();
            if (context == null) {
                return;
            }
            int iMo70162bf = interfaceC15530h.mo70162bf(context);
            m68698j(context, iMo70162bf);
            C15122t.init(context);
            C15122t.m68740Ni();
            C14994c.m68247d("BatchReporter", "cache type = " + iMo70162bf);
            if (iMo70162bf == 2) {
                m68694a(C15119q.m68732bY(context));
            }
            aVk = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.report.AbstractC15104b
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C15108f mo68691a(C15116n c15116n) {
        InterfaceC15120r<C15116n, C15108f> interfaceC15120r = aVm;
        if (interfaceC15120r != null) {
            return (C15108f) interfaceC15120r.m68735Ng();
        }
        return (C15108f) super.mo68691a(c15116n);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.sdk.core.report.AbstractC15104b
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public C15108f mo68688G(List<C15116n> list) {
        InterfaceC15120r<C15116n, C15108f> interfaceC15120r = aVm;
        if (interfaceC15120r != null) {
            return (C15108f) interfaceC15120r.m68736Nh();
        }
        String strM68715J = m68715J(list);
        if (!TextUtils.isEmpty(strM68715J)) {
            return new C15108f(strM68715J);
        }
        return new C15108f(list);
    }

    /* JADX INFO: renamed from: J */
    private static String m68715J(List<C15116n> list) {
        if (list.get(0) != null && !TextUtils.isEmpty(list.get(0).aWA)) {
            StringBuilder sb = new StringBuilder(",\"actionList\":[");
            Iterator<C15116n> it = list.iterator();
            while (it.hasNext()) {
                sb.append(it.next().aWA);
                sb.append(DinamicTokenizer.TokenCMA);
            }
            int length = sb.length();
            sb.replace(length - 1, length, "]");
            return sb.toString();
        }
        return "";
    }

    @Override // com.kwad.sdk.core.report.AbstractC15104b
    /* JADX INFO: renamed from: a */
    public final Runnable mo68692a(Context context, InterfaceC15114l<C15116n> interfaceC15114l, AtomicInteger atomicInteger) {
        Runnable runnableM68734Nf;
        InterfaceC15120r<C15116n, C15108f> interfaceC15120r = aVm;
        return (interfaceC15120r == null || (runnableM68734Nf = interfaceC15120r.m68734Nf()) == null) ? super.mo68692a(context, interfaceC15114l, atomicInteger) : runnableM68734Nf;
    }
}
