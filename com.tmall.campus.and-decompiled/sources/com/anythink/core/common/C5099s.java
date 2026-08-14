package com.anythink.core.common;

import android.text.TextUtils;
import com.anythink.core.api.AdError;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p119f.C4580e;
import com.anythink.core.common.p119f.C4589n;
import com.anythink.core.common.p121h.C4633be;
import com.anythink.core.common.p157m.C4918v;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p202v.C5200n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.s */
/* JADX INFO: loaded from: classes2.dex */
public class C5099s {

    /* JADX INFO: renamed from: a */
    public static final String f17002a = "s";

    /* JADX INFO: renamed from: b */
    private static volatile C5099s f17003b;

    /* JADX INFO: renamed from: c */
    private Map<String, C4633be> f17004c;

    /* JADX INFO: renamed from: d */
    private List<C4633be> f17005d;

    /* JADX INFO: renamed from: f */
    private final int f17007f = 5;

    /* JADX INFO: renamed from: g */
    private final int f17008g = 500;

    /* JADX INFO: renamed from: e */
    private List<String> f17006e = Collections.synchronizedList(new ArrayList(8));

    /* JADX INFO: renamed from: a */
    private static boolean m13597a(int i) {
        boolean z;
        switch (i) {
            case -1003:
            case -1002:
            case -1001:
            case -1000:
                z = true;
                break;
            default:
                z = false;
                break;
        }
        if (z || ((i < -99 || i >= 200) && i < 400)) {
            return z;
        }
        return true;
    }

    private C5099s() {
    }

    /* JADX INFO: renamed from: a */
    public static C5099s m13591a() {
        if (f17003b == null) {
            synchronized (C5099s.class) {
                try {
                    if (f17003b == null) {
                        f17003b = new C5099s();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17003b;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m13593a(int i, String str, String str2, long j) {
        C4633be c4633be = new C4633be();
        c4633be.f12695b = i;
        c4633be.f12697d = str;
        c4633be.f12696c = str2;
        c4633be.f12699f = j;
        m13595a(c4633be, false);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m13595a(final C4633be c4633be, final boolean z) {
        if (System.currentTimeMillis() > c4633be.f12699f) {
            this.f17006e.remove(c4633be.f12694a);
            if (z) {
                m13594a(c4633be);
            }
            return;
        }
        if (this.f17006e.contains(c4633be.f12694a)) {
            return;
        }
        this.f17006e.add(c4633be.f12694a);
        if (z) {
            int i = c4633be.f12700g + 1;
            c4633be.f12700g = i;
            if (i >= 5) {
                m13594a(c4633be);
            } else {
                m13598b(c4633be);
            }
        } else {
            int i2 = c4633be.f12700g + 1;
            c4633be.f12700g = i2;
            if (i2 >= 5) {
                this.f17006e.remove(c4633be.f12694a);
                return;
            }
        }
        new C4918v(c4633be).mo7194a(0, new InterfaceC4915s() { // from class: com.anythink.core.common.s.1
            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadStart(int i3) {
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadFinish(int i3, Object obj) {
                synchronized (C5099s.this) {
                    try {
                        C5099s.this.f17006e.remove(c4633be.f12694a);
                        if (z) {
                            C5099s.this.m13594a(c4633be);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadError(int i3, String str, AdError adError) {
                synchronized (C5099s.this) {
                    try {
                        C5099s.this.f17006e.remove(c4633be.f12694a);
                        if (!z) {
                            C5099s.this.m13598b(c4633be);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadCanceled(int i3) {
                synchronized (C5099s.this) {
                    C5099s.this.f17006e.remove(c4633be.f12694a);
                }
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m13601b() {
        try {
            m13600c();
            List listSynchronizedList = this.f17005d != null ? Collections.synchronizedList(new ArrayList(this.f17005d)) : null;
            if (listSynchronizedList != null && listSynchronizedList.size() > 0) {
                Iterator it = listSynchronizedList.iterator();
                while (it.hasNext()) {
                    m13595a((C4633be) it.next(), true);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    private synchronized void m13600c() {
        try {
            try {
                if (this.f17004c == null && this.f17005d == null) {
                    C4589n.a aVarM8573a = C4589n.m8569a(C4580e.m8507a(C4569s.m8182b().m8317g())).m8573a();
                    this.f17004c = aVarM8573a.f12136b;
                    this.f17005d = aVarM8573a.f12135a;
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (this.f17004c == null) {
                this.f17004c = new ConcurrentHashMap();
            }
            if (this.f17005d == null) {
                this.f17005d = Collections.synchronizedList(new ArrayList());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m13594a(C4633be c4633be) {
        try {
            Map<String, C4633be> map = this.f17004c;
            if (map != null) {
                map.remove(c4633be.f12694a);
            }
            List<C4633be> list = this.f17005d;
            if (list != null) {
                list.remove(c4633be);
            }
            C4589n.m8569a(C4580e.m8507a(C4569s.m8182b().m8317g())).m8574b(c4633be);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public synchronized void m13598b(C4633be c4633be) {
        try {
            if (TextUtils.isEmpty(c4633be.f12694a) && this.f17004c != null && this.f17005d != null) {
                c4633be.f12698e = System.currentTimeMillis();
                String strM14597a = C5200n.m14597a(c4633be.f12697d + c4633be.f12698e);
                c4633be.f12694a = strM14597a;
                this.f17004c.put(strM14597a, c4633be);
                this.f17005d.add(c4633be);
            }
            C4589n.m8569a(C4580e.m8507a(C4569s.m8182b().m8317g())).m8572a(c4633be);
            List<C4633be> list = this.f17005d;
            if (list != null && list.size() > 500) {
                C4633be c4633be2 = this.f17005d.get(0);
                this.f17006e.remove(c4633be.f12694a);
                m13594a(c4633be2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
