package com.anythink.core.common.res.p184a;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p202v.C5163a;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.res.C5094d;
import com.anythink.core.common.res.C5095e;
import com.anythink.core.common.res.p184a.C5088b;
import java.io.File;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.res.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5087a {

    /* JADX INFO: renamed from: b */
    private static final String f16879b = "H5TemplateLoader";

    /* JADX INFO: renamed from: c */
    private static volatile C5087a f16880c;

    /* JADX INFO: renamed from: a */
    Context f16881a;

    /* JADX INFO: renamed from: d */
    private final ConcurrentHashMap<String, List<a>> f16882d = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: e */
    private final ConcurrentHashMap<String, Long> f16883e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.anythink.core.common.res.a.a$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m13496a();

        /* JADX INFO: renamed from: b */
        void m13497b();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.res.a.a$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public static final int f16896a = 1;

        /* JADX INFO: renamed from: b */
        public static final int f16897b = 2;

        /* JADX INFO: renamed from: c */
        public static final int f16898c = 3;

        /* JADX INFO: renamed from: d */
        public static final int f16899d = 4;

        /* JADX INFO: renamed from: e */
        public static final int f16900e = 5;

        /* JADX INFO: renamed from: f */
        public static final int f16901f = 6;

        /* JADX INFO: renamed from: g */
        public static final int f16902g = 7;
    }

    private C5087a(Context context) {
        if (context != null) {
            this.f16881a = context.getApplicationContext();
        } else {
            this.f16881a = C4569s.m8182b().m8317g();
        }
    }

    /* JADX INFO: renamed from: a */
    private static C5087a m13484a(Context context) {
        if (f16880c == null) {
            synchronized (C5087a.class) {
                try {
                    if (f16880c == null) {
                        f16880c = new C5087a(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f16880c;
    }

    /* JADX INFO: renamed from: a */
    private void m13492a(final String str, final String str2) {
        LinkedList<a> linkedList;
        synchronized (this.f16882d) {
            File file = new File(C5094d.m13569a(this.f16881a).m13583b(5, C5200n.m14597a(str)));
            if (file.exists()) {
                file.delete();
            }
            try {
                linkedList = (LinkedList) this.f16882d.remove(str);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (linkedList != null) {
                Long l = this.f16883e.get(str);
                long jCurrentTimeMillis = l != null ? System.currentTimeMillis() - l.longValue() : 0L;
                for (final a aVar : linkedList) {
                    if (aVar != null) {
                        final long j = jCurrentTimeMillis;
                        C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.res.a.a.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                TextUtils.isEmpty(str2);
                            }
                        });
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13490a(final String str, final int i, final String str2) {
        synchronized (this.f16882d) {
            try {
                String strM14597a = C5200n.m14597a(str);
                File file = new File(C5094d.m13569a(this.f16881a).m13583b(5, strM14597a));
                if (file.exists()) {
                    file.delete();
                }
                File file2 = new File(C5094d.m13569a(this.f16881a).m13583b(6, strM14597a));
                if (file2.exists()) {
                    file2.delete();
                }
                LinkedList<a> linkedList = (LinkedList) this.f16882d.remove(str);
                if (linkedList != null) {
                    for (final a aVar : linkedList) {
                        if (aVar != null) {
                            C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.res.a.a.2
                                @Override // java.lang.Runnable
                                public final void run() {
                                }
                            });
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13491a(String str, a aVar) {
        if (aVar != null && !TextUtils.isEmpty(str) && str.endsWith(".zip") && TextUtils.isEmpty(C5094d.m13569a(C4569s.m8182b().m8317g()).m13580a(str))) {
            synchronized (this.f16882d) {
                try {
                    if (!this.f16883e.contains(str)) {
                        this.f16883e.put(str, Long.valueOf(System.currentTimeMillis()));
                    }
                    if (!this.f16882d.containsKey(str)) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(aVar);
                        this.f16882d.put(str, linkedList);
                        String strM14597a = C5200n.m14597a(str);
                        C5094d c5094dM13569a = C5094d.m13569a(C4569s.m8182b().m8317g());
                        if (!TextUtils.isEmpty(strM14597a) && new File(c5094dM13569a.m13583b(5, strM14597a)).exists()) {
                            m13489a(str);
                        } else {
                            C5095e c5095e = new C5095e(5, str);
                            C5088b c5088b = new C5088b(c5095e);
                            c5088b.f16904b = new AnonymousClass3(c5095e);
                            c5088b.m13589d();
                        }
                        return;
                    }
                    LinkedList linkedList2 = (LinkedList) this.f16882d.get(str);
                    if (linkedList2 != null && !linkedList2.contains(aVar)) {
                        linkedList2.add(aVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.res.a.a$3, reason: invalid class name */
    public class AnonymousClass3 implements C5088b.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5095e f16894a;

        public AnonymousClass3(C5095e c5095e) {
            this.f16894a = c5095e;
        }

        @Override // com.anythink.core.common.res.p184a.C5088b.a
        /* JADX INFO: renamed from: a */
        public final void mo13494a() {
            C5087a.this.m13489a(this.f16894a.f16987h);
        }

        @Override // com.anythink.core.common.res.p184a.C5088b.a
        /* JADX INFO: renamed from: a */
        public final void mo13495a(C5095e c5095e, String str) {
            C5087a.this.m13490a(c5095e.f16987h, 1, str);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13488a(C5095e c5095e) {
        C5088b c5088b = new C5088b(c5095e);
        c5088b.f16904b = new AnonymousClass3(c5095e);
        c5088b.m13589d();
    }

    /* JADX INFO: renamed from: b */
    private void m13493b(String str) {
        String strM13580a = C5094d.m13569a(this.f16881a).m13580a(str);
        if (!TextUtils.isEmpty(strM13580a)) {
            m13492a(str, strM13580a);
        } else {
            m13490a(str, 3, "h5temp html file not exist");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13485a() {
        try {
            ConcurrentHashMap<String, List<a>> concurrentHashMap = this.f16882d;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m13489a(String str) {
        String strM14597a = C5200n.m14597a(str);
        String strM13583b = C5094d.m13569a(this.f16881a).m13583b(5, strM14597a);
        String strM13583b2 = C5094d.m13569a(this.f16881a).m13583b(6, strM14597a);
        File file = new File(strM13583b2);
        if (file.exists()) {
            file.delete();
        }
        new C5163a();
        if (C5163a.m14243a(strM13583b, strM13583b2) == 0) {
            m13493b(str);
        } else {
            m13490a(str, 2, "H5temp url unzip fail");
        }
    }
}
