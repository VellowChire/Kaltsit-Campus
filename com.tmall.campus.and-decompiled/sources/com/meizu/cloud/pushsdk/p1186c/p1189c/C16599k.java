package com.meizu.cloud.pushsdk.p1186c.p1189c;

import com.meizu.cloud.pushsdk.p1186c.p1189c.C16591c;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.k */
/* JADX INFO: loaded from: classes5.dex */
public class C16599k {

    /* JADX INFO: renamed from: a */
    public final C16597i f61797a;

    /* JADX INFO: renamed from: b */
    public final int f61798b;

    /* JADX INFO: renamed from: c */
    public final String f61799c;

    /* JADX INFO: renamed from: d */
    public final C16591c f61800d;

    /* JADX INFO: renamed from: e */
    public final AbstractC16600l f61801e;

    /* JADX INFO: renamed from: f */
    public final C16599k f61802f;

    /* JADX INFO: renamed from: g */
    public final C16599k f61803g;

    /* JADX INFO: renamed from: h */
    public final C16599k f61804h;

    /* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.k$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public C16597i f61805a;

        /* JADX INFO: renamed from: c */
        public String f61807c;

        /* JADX INFO: renamed from: e */
        public AbstractC16600l f61809e;

        /* JADX INFO: renamed from: f */
        public C16599k f61810f;

        /* JADX INFO: renamed from: g */
        public C16599k f61811g;

        /* JADX INFO: renamed from: h */
        public C16599k f61812h;

        /* JADX INFO: renamed from: b */
        public int f61806b = -1;

        /* JADX INFO: renamed from: d */
        public C16591c.a f61808d = new C16591c.a();

        /* JADX INFO: renamed from: a */
        public a m72676a(int i) {
            this.f61806b = i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m72677a(C16591c c16591c) {
            this.f61808d = c16591c.m72568c();
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m72678a(C16597i c16597i) {
            this.f61805a = c16597i;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m72679a(AbstractC16600l abstractC16600l) {
            this.f61809e = abstractC16600l;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public a m72680a(String str) {
            this.f61807c = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public C16599k m72681a() {
            if (this.f61805a == null) {
                throw new IllegalStateException("request == null");
            }
            if (this.f61806b >= 0) {
                return new C16599k(this);
            }
            throw new IllegalStateException("code < 0: " + this.f61806b);
        }
    }

    public C16599k(a aVar) {
        this.f61797a = aVar.f61805a;
        this.f61798b = aVar.f61806b;
        this.f61799c = aVar.f61807c;
        this.f61800d = aVar.f61808d.m72571a();
        this.f61801e = aVar.f61809e;
        this.f61802f = aVar.f61810f;
        this.f61803g = aVar.f61811g;
        this.f61804h = aVar.f61812h;
    }

    /* JADX INFO: renamed from: a */
    public int m72666a() {
        return this.f61798b;
    }

    /* JADX INFO: renamed from: b */
    public AbstractC16600l m72667b() {
        return this.f61801e;
    }

    public String toString() {
        return "Response{protocol=, code=" + this.f61798b + ", message=" + this.f61799c + ", url=" + this.f61797a.m72639a() + DinamicTokenizer.TokenRBR;
    }
}
