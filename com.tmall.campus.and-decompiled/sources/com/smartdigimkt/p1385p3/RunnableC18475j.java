package com.smartdigimkt.p1385p3;

import android.graphics.Bitmap;
import com.smartdigimkt.p1398r3.C18801b;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.smartdigimkt.p3.j */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18475j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18480o f68296a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f68297b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f68298c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC18477l f68299d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C18478m f68300e;

    public RunnableC18475j(C18478m c18478m, C18480o c18480o, int i, int i2, InterfaceC18477l interfaceC18477l) {
        this.f68300e = c18478m;
        this.f68296a = c18480o;
        this.f68297b = i;
        this.f68298c = i2;
        this.f68299d = interfaceC18477l;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmapM77458a = this.f68300e.m77458a(this.f68296a, this.f68297b, this.f68298c);
        if (bitmapM77458a != null && !bitmapM77458a.isRecycled()) {
            this.f68300e.m77461a(this.f68296a.f68316b, bitmapM77458a, this.f68297b, this.f68298c);
            if (this.f68299d != null) {
                LinkedList linkedList = new LinkedList();
                linkedList.add(this.f68299d);
                this.f68300e.f68310e.put(this.f68296a.f68316b, linkedList);
            }
            C18478m.m77457a(this.f68300e, this.f68296a.f68316b, bitmapM77458a);
            return;
        }
        C18478m c18478m = this.f68300e;
        C18480o c18480o = this.f68296a;
        int i = this.f68297b;
        int i2 = this.f68298c;
        InterfaceC18477l interfaceC18477l = this.f68299d;
        synchronized (c18478m.f68310e) {
            try {
                if (c18478m.f68310e.containsKey(c18480o.f68316b)) {
                    LinkedList linkedList2 = (LinkedList) c18478m.f68310e.get(c18480o.f68316b);
                    if (linkedList2 != null && interfaceC18477l != null && !linkedList2.contains(interfaceC18477l)) {
                        linkedList2.add(interfaceC18477l);
                    }
                } else {
                    if (interfaceC18477l != null) {
                        LinkedList linkedList3 = new LinkedList();
                        linkedList3.add(interfaceC18477l);
                        c18478m.f68310e.put(c18480o.f68316b, linkedList3);
                    }
                    C18801b c18801b = new C18801b(c18480o);
                    c18801b.f68809e = new C18476k(c18478m, i, i2, c18480o);
                    c18801b.m77576b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
