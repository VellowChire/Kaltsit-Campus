package com.kwad.framework.filedownloader.download;

import com.kwad.framework.filedownloader.p1063a.C14256c;
import com.kwad.framework.filedownloader.p1063a.InterfaceC14255b;
import com.kwad.framework.filedownloader.p1064b.InterfaceC14261a;
import com.kwad.framework.filedownloader.p1066d.C14272c;
import com.kwad.framework.filedownloader.p1067e.InterfaceC14283a;
import com.kwad.framework.filedownloader.p1068f.C14291c;
import com.kwad.framework.filedownloader.p1068f.C14292d;
import com.kwad.framework.filedownloader.p1068f.C14294f;
import com.kwad.framework.filedownloader.services.C14321c;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.download.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14277b {
    private C14321c aAZ;
    private C14291c.a aBa;
    private C14291c.b aBb;
    private C14291c.e aBc;
    private volatile InterfaceC14261a aBd;
    private C14291c.d aBe;

    /* JADX INFO: renamed from: com.kwad.framework.filedownloader.download.b$a */
    public static final class a {
        private static final C14277b aBf = new C14277b();
    }

    /* JADX INFO: renamed from: Ca */
    public static C14277b m65780Ca() {
        return a.aBf;
    }

    /* JADX INFO: renamed from: a */
    public final void m65791a(C14321c.b bVar) {
        synchronized (this) {
            this.aAZ = new C14321c(bVar);
            this.aBb = null;
            this.aBc = null;
            this.aBd = null;
            this.aBe = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m65793b(C14321c.b bVar) {
        synchronized (this) {
            this.aAZ = new C14321c(bVar);
        }
    }

    /* JADX INFO: renamed from: ca */
    public final InterfaceC14255b m65794ca(String str) {
        try {
            return m65782Cg().mo65610bX(str);
        } catch (Throwable unused) {
            C14256c.b bVar = new C14256c.b();
            this.aBb = bVar;
            return bVar.mo65610bX(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC14283a m65792b(File file) {
        return m65783Ch().mo65849c(file);
    }

    /* JADX INFO: renamed from: Cb */
    public final C14291c.d m65786Cb() {
        C14291c.d dVar = this.aBe;
        if (dVar != null) {
            return dVar;
        }
        synchronized (this) {
            try {
                if (this.aBe == null) {
                    this.aBe = m65784Ci().m66039Dh();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.aBe;
    }

    /* JADX INFO: renamed from: Cc */
    public final synchronized InterfaceC14261a m65787Cc() {
        if (this.aBd != null) {
            return this.aBd;
        }
        this.aBd = m65784Ci().m66035Dd();
        m65785a(this.aBd.mo65623BR());
        return this.aBd;
    }

    /* JADX INFO: renamed from: Cd */
    public final int m65788Cd() {
        return m65784Ci().m66034Cd();
    }

    /* JADX INFO: renamed from: Ce */
    public final boolean m65789Ce() {
        m65783Ch();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final int m65790a(int i, String str, String str2, long j) {
        return m65781Cf().mo65602ab(j);
    }

    /* JADX INFO: renamed from: Cf */
    private C14291c.a m65781Cf() {
        C14291c.a aVar = this.aBa;
        if (aVar != null) {
            return aVar;
        }
        synchronized (this) {
            try {
                if (this.aBa == null) {
                    this.aBa = m65784Ci().m66038Dg();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.aBa;
    }

    /* JADX INFO: renamed from: Cg */
    private C14291c.b m65782Cg() {
        C14291c.b bVar = this.aBb;
        if (bVar != null) {
            return bVar;
        }
        synchronized (this) {
            try {
                if (this.aBb == null) {
                    this.aBb = m65784Ci().m66037Df();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.aBb;
    }

    /* JADX INFO: renamed from: Ch */
    private C14291c.e m65783Ch() {
        C14291c.e eVar = this.aBc;
        if (eVar != null) {
            return eVar;
        }
        synchronized (this) {
            try {
                if (this.aBc == null) {
                    this.aBc = m65784Ci().m66036De();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.aBc;
    }

    /* JADX INFO: renamed from: Ci */
    private C14321c m65784Ci() {
        C14321c c14321c = this.aAZ;
        if (c14321c != null) {
            return c14321c;
        }
        synchronized (this) {
            try {
                if (this.aAZ == null) {
                    this.aAZ = new C14321c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.aAZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x017e  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m65785a(InterfaceC14261a.a aVar) throws Throwable {
        long j;
        String targetFilePath;
        String str = "refreshed data count: %d , delete data count: %d, reset id count: %d. consume %d";
        Iterator<C14272c> it = aVar.iterator();
        C14291c.d dVarM65786Cb = m65780Ca().m65786Cb();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        while (it.hasNext()) {
            try {
                try {
                    C14272c next = it.next();
                    String str2 = str;
                    if (next.m65717AH() != 3) {
                        try {
                            if (next.m65717AH() == 2 || next.m65717AH() == -1 || (next.m65717AH() == 1 && next.m65720CX() > 0)) {
                                next.m65732d((byte) -2);
                            }
                            targetFilePath = next.getTargetFilePath();
                        } catch (Throwable th) {
                            th = th;
                            j = jCurrentTimeMillis;
                            str = str2;
                            C14294f.m65904ba(C14291c.m65867Dx());
                            aVar.mo65641BS();
                            if (C14292d.aDr) {
                            }
                            throw th;
                        }
                        try {
                            if (targetFilePath == null) {
                                j = jCurrentTimeMillis;
                            } else {
                                File file = new File(targetFilePath);
                                if (next.m65717AH() == -2) {
                                    j = jCurrentTimeMillis;
                                    if (C14294f.m65899a(next.getId(), next, next.getPath(), null)) {
                                        File file2 = new File(next.m65722Cp());
                                        if (!file2.exists() && file.exists()) {
                                            boolean zRenameTo = file.renameTo(file2);
                                            if (C14292d.aDr) {
                                                C14292d.m65880c(InterfaceC14261a.class, "resume from the old no-temp-file architecture [%B], [%s]->[%s]", Boolean.valueOf(zRenameTo), file.getPath(), file2.getPath());
                                            }
                                        }
                                    }
                                } else {
                                    j = jCurrentTimeMillis;
                                }
                                if (next.m65717AH() != 1 || next.m65720CX() > 0) {
                                    if (C14294f.m65903b(next.getId(), next) && !file.exists()) {
                                        int id = next.getId();
                                        int iMo65873f = dVarM65786Cb.mo65873f(next.getUrl(), next.getPath(), next.m65716AB());
                                        if (iMo65873f != id) {
                                            if (C14292d.aDr) {
                                                C14292d.m65880c(InterfaceC14261a.class, "the id is changed on restoring from db: old[%d] -> new[%d]", Integer.valueOf(id), Integer.valueOf(iMo65873f));
                                            }
                                            next.setId(iMo65873f);
                                            aVar.mo65642a(id, next);
                                            j4++;
                                        }
                                        aVar.mo65643c(next);
                                        j2++;
                                    }
                                    str = str2;
                                    jCurrentTimeMillis = j;
                                }
                            }
                            it.remove();
                            j3++;
                            str = str2;
                            jCurrentTimeMillis = j;
                        } catch (Throwable th2) {
                            th = th2;
                            str = str2;
                            C14294f.m65904ba(C14291c.m65867Dx());
                            aVar.mo65641BS();
                            if (C14292d.aDr) {
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    j = jCurrentTimeMillis;
                }
            } catch (Throwable th4) {
                th = th4;
            }
            C14294f.m65904ba(C14291c.m65867Dx());
            aVar.mo65641BS();
            if (C14292d.aDr) {
                C14292d.m65880c(InterfaceC14261a.class, str, Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(System.currentTimeMillis() - j));
            }
            throw th;
        }
        String str3 = str;
        long j5 = jCurrentTimeMillis;
        C14294f.m65904ba(C14291c.m65867Dx());
        aVar.mo65641BS();
        if (C14292d.aDr) {
            C14292d.m65880c(InterfaceC14261a.class, str3, Long.valueOf(j2), Long.valueOf(j3), Long.valueOf(j4), Long.valueOf(System.currentTimeMillis() - j5));
        }
    }
}
