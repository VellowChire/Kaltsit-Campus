package com.smartdigimkt.p1392q3;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1385p3.C18479n;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import com.smartdigimkt.p1443z.C19277m;
import com.smartdigimkt.p1448z4.AbstractC19306a;
import java.io.File;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.q3.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C18503h {

    /* JADX INFO: renamed from: d */
    public static volatile C18503h f68365d;

    /* JADX INFO: renamed from: a */
    public final Context f68366a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f68367b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    public final ConcurrentHashMap f68368c = new ConcurrentHashMap();

    public C18503h(Context context) {
        if (context != null) {
            this.f68366a = context.getApplicationContext();
        } else {
            this.f68366a = C19229g.m78213f().m78225d();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77495a(int i, String str, String str2) {
        synchronized (this.f68367b) {
            try {
                String strM78314b = AbstractC19245i.m78314b(str);
                File file = new File(C18479n.m77464a().m77471b(5, strM78314b));
                if (file.exists()) {
                    file.delete();
                }
                File file2 = new File(C18479n.m77464a().m77471b(6, strM78314b));
                if (file2.exists()) {
                    file2.delete();
                }
                LinkedList<C19277m> linkedList = (LinkedList) this.f68367b.remove(str);
                if (linkedList != null) {
                    for (C19277m c19277m : linkedList) {
                        if (c19277m != null) {
                            C19202e.m78157a().m78162a(new RunnableC18501f(c19277m, str, i, str2));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77497a(String str, C19277m c19277m) {
        if (TextUtils.isEmpty(str)) {
            c19277m.m78373a(1, str, "No url info.");
            return;
        }
        if (!str.endsWith(".zip")) {
            c19277m.m78373a(1, str, "Not zip file url");
            return;
        }
        String strM77472b = C18479n.m77464a().m77472b(str);
        if (!TextUtils.isEmpty(strM77472b)) {
            c19277m.m78374a(0L, str, strM77472b);
            return;
        }
        String strM77494a = C18499d.m77493a().m77494a(this.f68366a);
        if (!TextUtils.isEmpty(strM77494a)) {
            String strM77472b2 = C18479n.m77464a().m77472b(strM77494a);
            if (!TextUtils.isEmpty(strM77472b2)) {
                c19277m.m78374a(0L, strM77494a, strM77472b2);
                c19277m = null;
            }
        }
        synchronized (this.f68367b) {
            try {
                if (!this.f68368c.contains(str)) {
                    this.f68368c.put(str, Long.valueOf(System.currentTimeMillis()));
                }
                if (!this.f68367b.containsKey(str)) {
                    LinkedList linkedList = new LinkedList();
                    if (c19277m != null) {
                        linkedList.add(c19277m);
                    }
                    this.f68367b.put(str, linkedList);
                    String strM78314b = AbstractC19245i.m78314b(str);
                    C18479n c18479nM77464a = C18479n.m77464a();
                    c18479nM77464a.getClass();
                    if (!TextUtils.isEmpty(strM78314b) && new File(c18479nM77464a.m77471b(5, strM78314b)).exists()) {
                        m77496a(str);
                    } else {
                        C18480o c18480o = new C18480o(5, str);
                        C18505j c18505j = new C18505j(c18480o);
                        c18505j.f68370e = new C18502g(this, c18480o);
                        c18505j.m77576b();
                    }
                    return;
                }
                LinkedList linkedList2 = (LinkedList) this.f68367b.get(str);
                if (linkedList2 != null && c19277m != null && !linkedList2.contains(c19277m)) {
                    linkedList2.add(c19277m);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77496a(String str) {
        LinkedList<C19277m> linkedList;
        String strM78314b = AbstractC19245i.m78314b(str);
        String strM77471b = C18479n.m77464a().m77471b(5, strM78314b);
        String strM77471b2 = C18479n.m77464a().m77471b(6, strM78314b);
        File file = new File(strM77471b2);
        if (file.exists()) {
            file.delete();
        }
        if (AbstractC19306a.m78410a(strM77471b, strM77471b2) == 0) {
            String strM77472b = C18479n.m77464a().m77472b(str);
            if (!TextUtils.isEmpty(strM77472b)) {
                synchronized (this.f68367b) {
                    File file2 = new File(C18479n.m77464a().m77471b(5, AbstractC19245i.m78314b(str)));
                    if (file2.exists()) {
                        file2.delete();
                    }
                    try {
                        linkedList = (LinkedList) this.f68367b.remove(str);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (linkedList != null) {
                        Long l = (Long) this.f68368c.get(str);
                        long jCurrentTimeMillis = l != null ? System.currentTimeMillis() - l.longValue() : 0L;
                        for (C19277m c19277m : linkedList) {
                            if (c19277m != null) {
                                C19202e.m78157a().m78162a(new RunnableC18500e(strM77472b, c19277m, str, jCurrentTimeMillis));
                            }
                        }
                    }
                }
                return;
            }
            m77495a(3, str, "h5temp html file not exist");
            return;
        }
        m77495a(2, str, "H5temp url unzip fail");
    }
}
