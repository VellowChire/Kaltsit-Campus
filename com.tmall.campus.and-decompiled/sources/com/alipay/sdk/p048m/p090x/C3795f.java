package com.alipay.sdk.p048m.p090x;

import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: renamed from: com.alipay.sdk.m.x.f */
/* JADX INFO: loaded from: classes2.dex */
public class C3795f {

    /* JADX INFO: renamed from: a */
    public Stack<C3794e> f5742a = new Stack<>();

    /* JADX INFO: renamed from: a */
    public void m3133a(C3794e c3794e) {
        this.f5742a.push(c3794e);
    }

    /* JADX INFO: renamed from: b */
    public boolean m3134b() {
        return this.f5742a.isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public C3794e m3135c() {
        return this.f5742a.pop();
    }

    /* JADX INFO: renamed from: a */
    public void m3132a() {
        if (m3134b()) {
            return;
        }
        Iterator<C3794e> it = this.f5742a.iterator();
        while (it.hasNext()) {
            it.next().m3126a();
        }
        this.f5742a.clear();
    }
}
