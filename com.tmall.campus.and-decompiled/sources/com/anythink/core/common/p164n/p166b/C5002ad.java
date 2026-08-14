package com.anythink.core.common.p164n.p166b;

import com.anythink.core.common.p164n.p166b.C5029u;
import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.anythink.core.common.p164n.p166b.p167a.p170c.C4961f;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.net.URL;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.ad */
/* JADX INFO: loaded from: classes2.dex */
public final class C5002ad {

    /* JADX INFO: renamed from: a */
    final C5030v f16126a;

    /* JADX INFO: renamed from: b */
    final String f16127b;

    /* JADX INFO: renamed from: c */
    final C5029u f16128c;

    /* JADX INFO: renamed from: d */
    final AbstractC5003ae f16129d;

    /* JADX INFO: renamed from: e */
    final Map<Class<?>, Object> f16130e;

    /* JADX INFO: renamed from: f */
    private volatile C5012d f16131f;

    public C5002ad(a aVar) {
        this.f16126a = aVar.f16132a;
        this.f16127b = aVar.f16133b;
        this.f16128c = aVar.f16134c.m12832a();
        this.f16129d = aVar.f16135d;
        this.f16130e = C4955c.m12080a(aVar.f16136e);
    }

    /* JADX INFO: renamed from: a */
    public final C5030v m12518a() {
        return this.f16126a;
    }

    /* JADX INFO: renamed from: b */
    public final String m12520b() {
        return this.f16127b;
    }

    /* JADX INFO: renamed from: c */
    public final C5029u m12522c() {
        return this.f16128c;
    }

    /* JADX INFO: renamed from: a */
    public final String m12519a(String str) {
        return this.f16128c.m12820a(str);
    }

    /* JADX INFO: renamed from: b */
    public final List<String> m12521b(String str) {
        return this.f16128c.m12823b(str);
    }

    /* JADX INFO: renamed from: d */
    public final AbstractC5003ae m12523d() {
        return this.f16129d;
    }

    /* JADX INFO: renamed from: a */
    private <T> T m12516a(Class<? extends T> cls) {
        return cls.cast(this.f16130e.get(cls));
    }

    /* JADX INFO: renamed from: e */
    public final a m12524e() {
        return new a(this);
    }

    /* JADX INFO: renamed from: f */
    public final C5012d m12525f() {
        C5012d c5012d = this.f16131f;
        if (c5012d != null) {
            return c5012d;
        }
        C5012d c5012dM12651a = C5012d.m12651a(this.f16128c);
        this.f16131f = c5012dM12651a;
        return c5012dM12651a;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m12526g() {
        return this.f16126a.m12874c();
    }

    public final String toString() {
        return "Request{method=" + this.f16127b + ", url=" + this.f16126a + ", tags=" + this.f16130e + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.ad$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        C5030v f16132a;

        /* JADX INFO: renamed from: b */
        String f16133b;

        /* JADX INFO: renamed from: c */
        C5029u.a f16134c;

        /* JADX INFO: renamed from: d */
        AbstractC5003ae f16135d;

        /* JADX INFO: renamed from: e */
        Map<Class<?>, Object> f16136e;

        public a() {
            this.f16136e = Collections.emptyMap();
            this.f16133b = "GET";
            this.f16134c = new C5029u.a();
        }

        public a(C5002ad c5002ad) {
            Map<Class<?>, Object> linkedHashMap;
            this.f16136e = Collections.emptyMap();
            this.f16132a = c5002ad.f16126a;
            this.f16133b = c5002ad.f16127b;
            this.f16135d = c5002ad.f16129d;
            if (c5002ad.f16130e.isEmpty()) {
                linkedHashMap = Collections.emptyMap();
            } else {
                linkedHashMap = new LinkedHashMap<>(c5002ad.f16130e);
            }
            this.f16136e = linkedHashMap;
            this.f16134c = c5002ad.f16128c.m12821b();
        }

        /* JADX INFO: renamed from: a */
        public final a m12540a(C5030v c5030v) {
            if (c5030v == null) {
                throw new NullPointerException("url == null");
            }
            this.f16132a = c5030v;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12541a(String str) {
            if (str == null) {
                throw new NullPointerException("url == null");
            }
            if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                str = "http:" + str.substring(3);
            } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                str = "https:" + str.substring(4);
            }
            return m12540a(C5030v.m12855d(str));
        }

        /* JADX INFO: renamed from: a */
        private a m12531a(URL url) {
            if (url == null) {
                throw new NullPointerException("url == null");
            }
            return m12540a(C5030v.m12855d(url.toString()));
        }

        /* JADX INFO: renamed from: a */
        public final a m12543a(String str, String str2) {
            this.f16134c.m12837d(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m12533b(String str, String str2) {
            this.f16134c.m12831a(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final a m12544b(String str) {
            this.f16134c.m12833b(str);
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m12539a(C5029u c5029u) {
            this.f16134c = c5029u.m12821b();
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m12528a(C5012d c5012d) {
            String string = c5012d.toString();
            return string.isEmpty() ? m12544b("Cache-Control") : m12543a("Cache-Control", string);
        }

        /* JADX INFO: renamed from: a */
        public final a m12538a() {
            return m12542a("GET", (AbstractC5003ae) null);
        }

        /* JADX INFO: renamed from: c */
        private a m12534c() {
            return m12542a("HEAD", (AbstractC5003ae) null);
        }

        /* JADX INFO: renamed from: a */
        private a m12527a(AbstractC5003ae abstractC5003ae) {
            return m12542a("POST", abstractC5003ae);
        }

        /* JADX INFO: renamed from: b */
        private a m12532b(AbstractC5003ae abstractC5003ae) {
            return m12542a("DELETE", abstractC5003ae);
        }

        /* JADX INFO: renamed from: d */
        private a m12536d() {
            return m12542a("DELETE", C4955c.f15669e);
        }

        /* JADX INFO: renamed from: c */
        private a m12535c(AbstractC5003ae abstractC5003ae) {
            return m12542a("PUT", abstractC5003ae);
        }

        /* JADX INFO: renamed from: d */
        private a m12537d(AbstractC5003ae abstractC5003ae) {
            return m12542a("PATCH", abstractC5003ae);
        }

        /* JADX INFO: renamed from: a */
        public final a m12542a(String str, AbstractC5003ae abstractC5003ae) {
            if (str == null) {
                throw new NullPointerException("method == null");
            }
            if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            }
            if (abstractC5003ae != null && !C4961f.m12142c(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            }
            if (abstractC5003ae == null && C4961f.m12141b(str)) {
                throw new IllegalArgumentException("method " + str + " must have a request body.");
            }
            this.f16133b = str;
            this.f16135d = abstractC5003ae;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private <T> a m12529a(Class<? super T> cls, T t) {
            if (t == null) {
                this.f16136e.remove(cls);
            } else {
                if (this.f16136e.isEmpty()) {
                    this.f16136e = new LinkedHashMap();
                }
                this.f16136e.put(cls, cls.cast(t));
            }
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final C5002ad m12545b() {
            if (this.f16132a == null) {
                throw new IllegalStateException("url == null");
            }
            return new C5002ad(this);
        }

        /* JADX INFO: renamed from: a */
        private a m12530a(Object obj) {
            if (obj == null) {
                this.f16136e.remove(Object.class);
            } else {
                if (this.f16136e.isEmpty()) {
                    this.f16136e = new LinkedHashMap();
                }
                this.f16136e.put(Object.class, Object.class.cast(obj));
            }
            return this;
        }
    }

    /* JADX INFO: renamed from: h */
    private Object m12517h() {
        return Object.class.cast(this.f16130e.get(Object.class));
    }
}
