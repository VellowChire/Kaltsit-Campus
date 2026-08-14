package com.smartdigimkt.p1297b3;

import android.database.Cursor;
import com.anythink.core.common.p119f.C4583h;
import com.anythink.core.common.p119f.C4584i;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17984h;
import com.smartdigimkt.p1331g3.C17985i;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.smartdigimkt.b3.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C17544k {

    /* JADX INFO: renamed from: d */
    public static volatile C17544k f65123d;

    /* JADX INFO: renamed from: a */
    public final String f65124a = C17544k.class.getName();

    /* JADX INFO: renamed from: b */
    public final C17985i f65125b;

    /* JADX INFO: renamed from: c */
    public final C17984h f65126c;

    public C17544k() {
        if (C19229g.m78213f().m78225d() != null) {
            C17980d c17980dM76955a = C17980d.m76955a(C19229g.m78213f().m78225d());
            if (C17985i.f66541b == null) {
                synchronized (C17985i.class) {
                    try {
                        if (C17985i.f66541b == null) {
                            C17985i.f66541b = new C17985i(c17980dM76955a);
                        }
                    } finally {
                    }
                }
            }
            this.f65125b = C17985i.f66541b;
            this.f65126c = C17984h.m76970a(C17980d.m76955a(C19229g.m78213f().m78225d()));
        }
    }

    /* JADX INFO: renamed from: a */
    public static C17544k m76508a() {
        if (f65123d == null) {
            synchronized (C17544k.class) {
                try {
                    if (f65123d == null) {
                        f65123d = new C17544k();
                    }
                } finally {
                }
            }
        }
        return f65123d;
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList m76510b(int i) {
        ArrayList arrayList;
        C17985i c17985i = this.f65125b;
        synchronized (c17985i) {
            arrayList = new ArrayList();
            if (i > 0) {
                Cursor cursorQuery = null;
                try {
                    try {
                        cursorQuery = c17985i.m76953a().query(C4584i.a.f12086a, null, "show_count > show_limit", null, null, null, "last_update_time DESC", i + "");
                        ArrayList arrayListM76974a = c17985i.m76974a(cursorQuery);
                        arrayListM76974a.size();
                        cursorQuery.close();
                        arrayList.addAll(arrayListM76974a);
                    } catch (Throwable th) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th;
                    }
                } catch (Exception unused) {
                    if (cursorQuery != null) {
                    }
                    return arrayList;
                } catch (OutOfMemoryError unused2) {
                    System.gc();
                    if (cursorQuery != null) {
                    }
                    return arrayList;
                } catch (Throwable unused3) {
                    if (cursorQuery != null) {
                    }
                    return arrayList;
                }
                cursorQuery.close();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m76509a(int i) {
        ArrayList arrayList;
        C17984h c17984h = this.f65126c;
        synchronized (c17984h) {
            arrayList = new ArrayList();
            if (i > 0) {
                Cursor cursorQuery = null;
                try {
                    try {
                        cursorQuery = c17984h.m76953a().query(C4583h.a.f12077a, null, null, null, null, null, "last_update_time DESC", i + "");
                        ArrayList arrayListM76971a = c17984h.m76971a(cursorQuery);
                        cursorQuery.close();
                        arrayListM76971a.size();
                        arrayList.addAll(arrayListM76971a);
                    } catch (Throwable th) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        throw th;
                    }
                } catch (Exception unused) {
                    if (cursorQuery != null) {
                    }
                    return arrayList;
                } catch (OutOfMemoryError unused2) {
                    System.gc();
                    if (cursorQuery != null) {
                    }
                    return arrayList;
                } catch (Throwable unused3) {
                    if (cursorQuery != null) {
                    }
                    return arrayList;
                }
                cursorQuery.close();
            }
        }
        return arrayList;
    }
}
