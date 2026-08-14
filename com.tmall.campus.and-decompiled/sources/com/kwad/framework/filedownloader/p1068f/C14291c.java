package com.kwad.framework.filedownloader.p1068f;

import android.annotation.SuppressLint;
import android.content.Context;
import com.kwad.framework.filedownloader.InterfaceC14333y;
import com.kwad.framework.filedownloader.exception.PathConflictException;
import com.kwad.framework.filedownloader.message.C14309e;
import com.kwad.framework.filedownloader.message.C14310f;
import com.kwad.framework.filedownloader.p1063a.InterfaceC14255b;
import com.kwad.framework.filedownloader.p1064b.InterfaceC14261a;
import com.kwad.framework.filedownloader.p1066d.C14272c;
import com.kwad.framework.filedownloader.p1067e.InterfaceC14283a;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.f.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14291c {

    @SuppressLint({"StaticFieldLeak"})
    private static Context aDq;

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.f.c$a */
    public interface a {
        /* JADX INFO: renamed from: ab */
        int mo65602ab(long j);
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.f.c$b */
    public interface b {
        /* JADX INFO: renamed from: bX */
        InterfaceC14255b mo65610bX(String str);
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.f.c$c */
    public interface c {
        /* JADX INFO: renamed from: Dy */
        InterfaceC14261a m65872Dy();
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.f.c$d */
    public interface d {
        /* JADX INFO: renamed from: f */
        int mo65873f(String str, String str2, boolean z);

        /* JADX INFO: renamed from: g */
        int mo65874g(String str, String str2, boolean z);
    }

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.f.c$e */
    public interface e {
        /* JADX INFO: renamed from: c */
        InterfaceC14283a mo65849c(File file);
    }

    /* JADX INFO: renamed from: aY */
    public static void m65871aY(Context context) {
        aDq = context;
    }

    /* JADX INFO: renamed from: Dx */
    public static Context m65867Dx() {
        return aDq;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65870a(int i, String str, boolean z, boolean z2) {
        if (!z && str != null) {
            File file = new File(str);
            if (file.exists()) {
                C14309e.m65976CR().m65978s(C14310f.m65983a(i, file, z2));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65869a(int i, C14272c c14272c, InterfaceC14333y interfaceC14333y, boolean z) {
        if (!interfaceC14333y.mo66053a(c14272c)) {
            return false;
        }
        C14309e.m65976CR().m65978s(C14310f.m65981a(i, c14272c.m65720CX(), c14272c.getTotal(), z));
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m65868a(int i, long j, String str, String str2, InterfaceC14333y interfaceC14333y) {
        int iMo66061p;
        if (str2 == null || str == null || (iMo66061p = interfaceC14333y.mo66061p(str, i)) == 0) {
            return false;
        }
        C14309e.m65976CR().m65978s(C14310f.m65982a(i, j, new PathConflictException(iMo66061p, str, str2)));
        return true;
    }
}
