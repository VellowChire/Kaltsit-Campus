package com.kwad.framework.filedownloader;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.framework.filedownloader.InterfaceC14253a;
import com.kwad.framework.filedownloader.download.C14277b;
import com.kwad.framework.filedownloader.p1068f.C14291c;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import com.kwad.framework.filedownloader.services.C14321c;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.r */
/* JADX INFO: loaded from: classes5.dex */
public class C14317r {
    private static final Object aAj = new Object();
    private static final Object aAl = new Object();
    private InterfaceC14331w aAk;
    private volatile InterfaceC14330v aAm;

    /* JADX INFO: renamed from: aX */
    public static void m66018aX(Context context) {
        C14291c.m65871aY(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: a */
    public static void m66016a(Context context, C14321c.b bVar) {
        if (C14292d.aDr) {
            C14292d.m65880c(C14317r.class, "init Downloader with params: %s %s", context, bVar);
        }
        if (context == null) {
            throw new IllegalArgumentException("the provided context must not be null!");
        }
        C14291c.m65871aY(context.getApplicationContext());
        C14277b.m65780Ca().m65791a(bVar);
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.r$a */
    public static final class a {
        private static final C14317r aAn = new C14317r();
    }

    /* JADX INFO: renamed from: BG */
    public static C14317r m66014BG() {
        return a.aAn;
    }

    /* JADX INFO: renamed from: bV */
    public static InterfaceC14253a m66019bV(String str) {
        return new C14266c(str);
    }

    /* JADX INFO: renamed from: cy */
    private int m66020cy(int i) {
        List<InterfaceC14253a.a> listM65928ct = C14296h.m65921Bn().m65928ct(i);
        if (listM65928ct.isEmpty()) {
            C14292d.m65881d(this, "request pause but not exist %d", Integer.valueOf(i));
            return 0;
        }
        Iterator<InterfaceC14253a.a> it = listM65928ct.iterator();
        while (it.hasNext()) {
            it.next().mo65591AP().pause();
        }
        return listM65928ct.size();
    }

    /* JADX INFO: renamed from: v */
    public final boolean m66024v(int i, String str) {
        m66020cy(i);
        if (!C14313n.m65991By().mo65997cx(i)) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        File file = new File(C14294f.m65909cm(str));
        if (file.exists()) {
            file.delete();
        }
        File file2 = new File(str);
        if (file2.exists()) {
            file2.delete();
        }
        return true;
    }

    /* JADX INFO: renamed from: BH */
    public final void m66021BH() {
        if (m66015BI()) {
            return;
        }
        C14313n.m65991By().mo65994aW(C14291c.m65867Dx());
    }

    /* JADX INFO: renamed from: BI */
    public static boolean m66015BI() {
        return C14313n.m65991By().isConnected();
    }

    /* JADX INFO: renamed from: a */
    private static void m66017a(AbstractC14282e abstractC14282e) {
        C14288f.m65855Bl().m65852a("event.service.connect.changed", abstractC14282e);
    }

    /* JADX INFO: renamed from: BJ */
    public final InterfaceC14331w m66022BJ() {
        if (this.aAk == null) {
            synchronized (aAj) {
                try {
                    if (this.aAk == null) {
                        this.aAk = new C14259ab();
                    }
                } finally {
                }
            }
        }
        return this.aAk;
    }

    /* JADX INFO: renamed from: BK */
    public final InterfaceC14330v m66023BK() {
        if (this.aAm == null) {
            synchronized (aAl) {
                try {
                    if (this.aAm == null) {
                        this.aAm = new C14334z();
                        m66017a((AbstractC14282e) this.aAm);
                    }
                } finally {
                }
            }
        }
        return this.aAm;
    }
}
