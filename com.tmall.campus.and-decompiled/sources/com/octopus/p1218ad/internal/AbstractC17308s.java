package com.octopus.p1218ad.internal;

import com.octopus.p1218ad.internal.p1260c.C17238f;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.octopus.ad.internal.s */
/* JADX INFO: compiled from: RequestManager.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17308s implements InterfaceC17286e {

    /* JADX INFO: renamed from: a */
    private long f64280a = -1;

    /* JADX INFO: renamed from: b */
    private ArrayList<String> f64281b = new ArrayList<>();

    /* JADX INFO: renamed from: c */
    public abstract void mo74782c();

    /* JADX INFO: renamed from: e */
    public void m75609e() {
        this.f64280a = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: f */
    public void m75610f() {
        if (this.f64281b.isEmpty()) {
            return;
        }
        StringBuilder sb = new StringBuilder("Mediation Classes: \n");
        for (int size = this.f64281b.size(); size > 0; size--) {
            sb.append(String.format("%d: %s\n", Integer.valueOf(size), this.f64281b.get(size - 1)));
        }
        C17238f.m75100c(C17238f.f63733b, sb.toString());
        this.f64281b.clear();
    }
}
