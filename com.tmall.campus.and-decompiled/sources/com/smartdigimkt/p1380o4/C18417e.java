package com.smartdigimkt.p1380o4;

import com.smartdigimkt.p1386p4.AbstractC18484d;
import com.smartdigimkt.p1386p4.C18481a;
import com.smartdigimkt.p1386p4.C18482b;
import com.smartdigimkt.p1386p4.C18483c;
import com.smartdigimkt.p1435x3.C19202e;

/* JADX INFO: renamed from: com.smartdigimkt.o4.e */
/* JADX INFO: loaded from: classes6.dex */
public final class C18417e {

    /* JADX INFO: renamed from: c */
    public static C18417e f68118c;

    /* JADX INFO: renamed from: d */
    public static final Object f68119d = new Object();

    /* JADX INFO: renamed from: a */
    public volatile C18481a f68120a;

    /* JADX INFO: renamed from: b */
    public volatile C18482b f68121b;

    /* JADX INFO: renamed from: a */
    public final void m77403a(AbstractC18416d abstractC18416d, InterfaceC18415c interfaceC18415c) {
        AbstractC18484d abstractC18484d;
        if (abstractC18416d == null) {
            return;
        }
        int iMo77395a = abstractC18416d.mo77395a();
        synchronized (f68119d) {
            try {
                if (iMo77395a == 6) {
                    if (this.f68121b == null) {
                        this.f68121b = new C18482b();
                    }
                    abstractC18484d = this.f68121b;
                } else {
                    if (this.f68120a == null) {
                        this.f68120a = new C18481a();
                    }
                    abstractC18484d = this.f68120a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (abstractC18484d == null) {
            if (interfaceC18415c != null) {
                interfaceC18415c.mo77400a((Throwable) new Exception("socketUploadData is null."));
            }
        } else {
            C18483c c18483c = new C18483c(abstractC18484d, abstractC18416d, interfaceC18415c);
            if (abstractC18416d.mo77395a() == 6) {
                C19202e.m78157a().m78161a(c18483c, 2);
            } else {
                C19202e.m78157a().m78161a(c18483c, 3);
            }
        }
    }
}
