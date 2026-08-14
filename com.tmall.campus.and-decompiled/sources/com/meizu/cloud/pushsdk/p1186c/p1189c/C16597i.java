package com.meizu.cloud.pushsdk.p1186c.p1189c;

import com.meizu.cloud.pushsdk.p1186c.p1189c.C16591c;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.i */
/* JADX INFO: loaded from: classes5.dex */
public class C16597i {

    /* JADX INFO: renamed from: a */
    public final C16594f f61781a;

    /* JADX INFO: renamed from: b */
    public final String f61782b;

    /* JADX INFO: renamed from: c */
    public final C16591c f61783c;

    /* JADX INFO: renamed from: d */
    public final AbstractC16598j f61784d;

    /* JADX INFO: renamed from: e */
    public final Object f61785e;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.i$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public C16594f f61786a;

        /* JADX INFO: renamed from: b */
        public String f61787b = "GET";

        /* JADX INFO: renamed from: c */
        public C16591c.a f61788c = new C16591c.a();

        /* JADX INFO: renamed from: d */
        public AbstractC16598j f61789d;

        /* JADX INFO: renamed from: e */
        public Object f61790e;

        /* JADX INFO: renamed from: a */
        public a m72650a() {
            return m72655a("GET", (AbstractC16598j) null);
        }

        /* JADX INFO: renamed from: a */
        public a m72651a(C16591c c16591c) {
            this.f61788c = c16591c.m72568c();
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m72652a(C16594f c16594f) {
            if (c16594f == null) {
                throw new IllegalArgumentException("url == null");
            }
            this.f61786a = c16594f;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m72653a(AbstractC16598j abstractC16598j) {
            return m72655a("POST", abstractC16598j);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public a m72654a(String str) {
            StringBuilder sb;
            int i;
            C16594f c16594fM72602c;
            if (str == null) {
                throw new IllegalArgumentException("url == null");
            }
            if (!str.regionMatches(true, 0, "ws:", 0, 3)) {
                if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    sb = new StringBuilder();
                    sb.append("https:");
                    i = 4;
                }
                c16594fM72602c = C16594f.m72602c(str);
                if (c16594fM72602c == null) {
                    return m72652a(c16594fM72602c);
                }
                throw new IllegalArgumentException("unexpected url: " + str);
            }
            sb = new StringBuilder();
            sb.append("http:");
            i = 3;
            sb.append(str.substring(i));
            str = sb.toString();
            c16594fM72602c = C16594f.m72602c(str);
            if (c16594fM72602c == null) {
            }
        }

        /* JADX INFO: renamed from: a */
        public a m72655a(String str, AbstractC16598j abstractC16598j) {
            if (str == null || str.length() == 0) {
                throw new IllegalArgumentException("method == null || method.length() == 0");
            }
            if (abstractC16598j != null && !C16592d.m72575b(str)) {
                throw new IllegalArgumentException("method " + str + " must not have a request body.");
            }
            if (abstractC16598j != null || !C16592d.m72574a(str)) {
                this.f61787b = str;
                this.f61789d = abstractC16598j;
                return this;
            }
            throw new IllegalArgumentException("method " + str + " must have a request body.");
        }

        /* JADX INFO: renamed from: a */
        public a m72656a(String str, String str2) {
            this.f61788c.m72570a(str, str2);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public a m72657b() {
            return m72655a("HEAD", (AbstractC16598j) null);
        }

        /* JADX INFO: renamed from: b */
        public a m72658b(AbstractC16598j abstractC16598j) {
            return m72655a("DELETE", abstractC16598j);
        }

        /* JADX INFO: renamed from: c */
        public a m72659c(AbstractC16598j abstractC16598j) {
            return m72655a("PUT", abstractC16598j);
        }

        /* JADX INFO: renamed from: c */
        public C16597i m72660c() {
            if (this.f61786a != null) {
                return new C16597i(this);
            }
            throw new IllegalStateException("url == null");
        }

        /* JADX INFO: renamed from: d */
        public a m72661d(AbstractC16598j abstractC16598j) {
            return m72655a("PATCH", abstractC16598j);
        }
    }

    public C16597i(a aVar) {
        this.f61781a = aVar.f61786a;
        this.f61782b = aVar.f61787b;
        this.f61783c = aVar.f61788c.m72571a();
        this.f61784d = aVar.f61789d;
        this.f61785e = aVar.f61790e != null ? aVar.f61790e : this;
    }

    /* JADX INFO: renamed from: a */
    public C16594f m72639a() {
        return this.f61781a;
    }

    /* JADX INFO: renamed from: a */
    public String m72640a(String str) {
        return this.f61783c.m72565a(str);
    }

    /* JADX INFO: renamed from: b */
    public String m72641b() {
        return this.f61782b;
    }

    /* JADX INFO: renamed from: c */
    public int m72642c() {
        if ("POST".equals(m72641b())) {
            return 1;
        }
        if ("PUT".equals(m72641b())) {
            return 2;
        }
        if ("DELETE".equals(m72641b())) {
            return 3;
        }
        if ("HEAD".equals(m72641b())) {
            return 4;
        }
        return "PATCH".equals(m72641b()) ? 5 : 0;
    }

    /* JADX INFO: renamed from: d */
    public C16591c m72643d() {
        return this.f61783c;
    }

    /* JADX INFO: renamed from: e */
    public AbstractC16598j m72644e() {
        return this.f61784d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Request{method=");
        sb.append(this.f61782b);
        sb.append(", url=");
        sb.append(this.f61781a);
        sb.append(", tag=");
        Object obj = this.f61785e;
        if (obj == this) {
            obj = null;
        }
        sb.append(obj);
        sb.append(DinamicTokenizer.TokenRBR);
        return sb.toString();
    }
}
