package com.octopus.p1218ad.internal;

import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.octopus.ad.internal.k */
/* JADX INFO: compiled from: DataManager.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17300k {

    /* JADX INFO: renamed from: a */
    private static C17300k f64171a;

    /* JADX INFO: renamed from: b */
    private final ArrayList<a> f64172b = new ArrayList<>();

    /* JADX INFO: renamed from: com.octopus.ad.internal.k$a */
    /* JADX INFO: compiled from: DataManager.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo74909a(String str);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C17300k m75534a() {
        try {
            if (f64171a == null) {
                f64171a = new C17300k();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f64171a;
    }

    /* JADX INFO: renamed from: a */
    public void m75535a(a aVar) {
        this.f64172b.add(aVar);
    }

    /* JADX INFO: renamed from: b */
    public void m75537b(a aVar) {
        if (aVar == null) {
            return;
        }
        try {
            Iterator<a> it = this.f64172b.iterator();
            while (it.hasNext()) {
                if (it.next() == aVar) {
                    it.remove();
                }
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m75536a(String str) {
        try {
            Iterator<a> it = this.f64172b.iterator();
            while (it.hasNext()) {
                it.next().mo74909a(str);
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }
}
