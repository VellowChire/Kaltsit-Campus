package com.beizi.fusion;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.beizi.fusion.hg */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6256hg extends AbstractC6283ig implements Iterable {

    /* JADX INFO: renamed from: a */
    private final ArrayList f24410a = new ArrayList();

    /* JADX INFO: renamed from: a */
    public void m21826a(Number number) {
        this.f24410a.add(number == null ? C6339kg.f24868a : new C6467og(number));
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C6256hg) && ((C6256hg) obj).f24410a.equals(this.f24410a);
        }
        return true;
    }

    public int hashCode() {
        return this.f24410a.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return this.f24410a.iterator();
    }

    /* JADX INFO: renamed from: a */
    public void m21827a(String str) {
        this.f24410a.add(str == null ? C6339kg.f24868a : new C6467og(str));
    }

    /* JADX INFO: renamed from: a */
    public void m21825a(AbstractC6283ig abstractC6283ig) {
        if (abstractC6283ig == null) {
            abstractC6283ig = C6339kg.f24868a;
        }
        this.f24410a.add(abstractC6283ig);
    }
}
