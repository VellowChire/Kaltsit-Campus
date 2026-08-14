package com.kwad.components.core.webview.tachikoma.p1046e;

import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14173f;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.e.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14165b {
    private final Set<Integer> auZ = new HashSet();
    private final ConcurrentHashMap<Integer, Set<InterfaceC14173f>> ava = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.e.b$a */
    public static class a {
        private static final C14165b avb = new C14165b();
    }

    /* JADX INFO: renamed from: zE */
    public static C14165b m65245zE() {
        return a.avb;
    }

    /* JADX INFO: renamed from: cm */
    public final boolean m65248cm(int i) {
        if (this.auZ.contains(Integer.valueOf(i))) {
            return false;
        }
        this.auZ.add(Integer.valueOf(i));
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m65246a(int i, InterfaceC14173f interfaceC14173f) {
        Set<InterfaceC14173f> set = this.ava.get(Integer.valueOf(i));
        if (set != null) {
            set.add(interfaceC14173f);
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(interfaceC14173f);
        this.ava.put(Integer.valueOf(i), hashSet);
    }

    /* JADX INFO: renamed from: a */
    private void m65243a(int i, String str, String str2) {
        Set<InterfaceC14173f> set;
        this.auZ.remove(Integer.valueOf(i));
        if (this.ava.isEmpty() || this.ava.get(Integer.valueOf(i)) == null || (set = this.ava.get(Integer.valueOf(i))) == null || set.isEmpty()) {
            return;
        }
        this.ava.remove(Integer.valueOf(i));
        Iterator<InterfaceC14173f> it = set.iterator();
        while (it.hasNext()) {
            it.next().mo65262zo();
        }
    }

    /* JADX INFO: renamed from: cn */
    private void m65244cn(int i) {
        Set<InterfaceC14173f> set;
        this.auZ.remove(Integer.valueOf(i));
        if (this.ava.isEmpty() || this.ava.get(Integer.valueOf(i)) == null || (set = this.ava.get(Integer.valueOf(i))) == null || set.isEmpty()) {
            return;
        }
        Iterator<InterfaceC14173f> it = set.iterator();
        while (it.hasNext()) {
            it.next().mo65263zp();
        }
        this.ava.remove(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: b */
    public final void m65247b(int i, String str, String str2) {
        m65243a(i, str, str2);
    }

    /* JADX INFO: renamed from: co */
    public final void m65249co(int i) {
        m65244cn(i);
    }
}
