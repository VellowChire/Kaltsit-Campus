package com.beizi.fusion;

import java.util.Set;

/* JADX INFO: renamed from: com.beizi.fusion.lg */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6367lg extends AbstractC6283ig {

    /* JADX INFO: renamed from: a */
    private final C6257hh f24990a = new C6257hh(false);

    /* JADX INFO: renamed from: a */
    public void m22756a(String str, AbstractC6283ig abstractC6283ig) {
        C6257hh c6257hh = this.f24990a;
        if (abstractC6283ig == null) {
            abstractC6283ig = C6339kg.f24868a;
        }
        c6257hh.put(str, abstractC6283ig);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C6367lg) && ((C6367lg) obj).f24990a.equals(this.f24990a);
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    public Set m22759h() {
        return this.f24990a.entrySet();
    }

    public int hashCode() {
        return this.f24990a.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public AbstractC6283ig m22755a(String str) {
        return (AbstractC6283ig) this.f24990a.remove(str);
    }

    /* JADX INFO: renamed from: a */
    public void m22758a(String str, String str2) {
        m22756a(str, str2 == null ? C6339kg.f24868a : new C6467og(str2));
    }

    /* JADX INFO: renamed from: a */
    public void m22757a(String str, Number number) {
        m22756a(str, number == null ? C6339kg.f24868a : new C6467og(number));
    }
}
