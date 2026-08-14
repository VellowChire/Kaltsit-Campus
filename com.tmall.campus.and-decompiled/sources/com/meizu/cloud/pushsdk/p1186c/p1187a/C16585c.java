package com.meizu.cloud.pushsdk.p1186c.p1187a;

import com.meizu.cloud.pushsdk.p1186c.p1188b.C16588a;
import com.meizu.cloud.pushsdk.p1186c.p1189c.C16599k;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.a.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16585c<T> {

    /* JADX INFO: renamed from: a */
    public final T f61704a;

    /* JADX INFO: renamed from: b */
    public final C16588a f61705b;

    /* JADX INFO: renamed from: c */
    public C16599k f61706c;

    public C16585c(C16588a c16588a) {
        this.f61704a = null;
        this.f61705b = c16588a;
    }

    public C16585c(T t) {
        this.f61704a = t;
        this.f61705b = null;
    }

    /* JADX INFO: renamed from: a */
    public static <T> C16585c<T> m72541a(C16588a c16588a) {
        return new C16585c<>(c16588a);
    }

    /* JADX INFO: renamed from: a */
    public static <T> C16585c<T> m72542a(T t) {
        return new C16585c<>(t);
    }

    /* JADX INFO: renamed from: a */
    public T m72543a() {
        return this.f61704a;
    }

    /* JADX INFO: renamed from: a */
    public void m72544a(C16599k c16599k) {
        this.f61706c = c16599k;
    }

    /* JADX INFO: renamed from: b */
    public boolean m72545b() {
        return this.f61705b == null;
    }

    /* JADX INFO: renamed from: c */
    public C16588a m72546c() {
        return this.f61705b;
    }
}
