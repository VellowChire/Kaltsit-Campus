package com.anythink.core.common.p157m.p162d;

import com.anythink.core.common.p157m.p162d.AbstractC4898f;
import com.anythink.core.common.p157m.p162d.p163a.AbstractC4893d;
import com.anythink.core.common.p157m.p162d.p163a.C4890a;
import com.anythink.core.common.p157m.p162d.p163a.C4891b;
import com.anythink.core.common.p157m.p162d.p163a.C4892c;

/* JADX INFO: renamed from: com.anythink.core.common.m.d.g */
/* JADX INFO: loaded from: classes2.dex */
public class C4899g {

    /* JADX INFO: renamed from: b */
    private static C4899g f15081b;

    /* JADX INFO: renamed from: c */
    private static final Object f15082c = new Object();

    /* JADX INFO: renamed from: a */
    private final String f15083a = getClass().getSimpleName();

    /* JADX INFO: renamed from: d */
    private volatile AbstractC4893d f15084d;

    /* JADX INFO: renamed from: e */
    private volatile AbstractC4893d f15085e;

    /* JADX INFO: renamed from: f */
    private volatile AbstractC4893d f15086f;

    private C4899g() {
    }

    /* JADX INFO: renamed from: a */
    public static C4899g m11764a() {
        if (f15081b == null) {
            synchronized (C4899g.class) {
                try {
                    if (f15081b == null) {
                        f15081b = new C4899g();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f15081b;
    }

    /* JADX INFO: renamed from: a */
    public final void m11765a(AbstractC4898f abstractC4898f, AbstractC4898f.a aVar) {
        AbstractC4893d abstractC4893d;
        int iMo11732a = abstractC4898f.mo11732a();
        synchronized (f15082c) {
            try {
                if (iMo11732a == 9) {
                    if (this.f15086f == null) {
                        this.f15086f = new C4892c();
                    }
                    abstractC4893d = this.f15086f;
                } else if (iMo11732a == 6) {
                    if (this.f15085e == null) {
                        this.f15085e = new C4891b();
                    }
                    abstractC4893d = this.f15085e;
                } else {
                    if (this.f15084d == null) {
                        this.f15084d = new C4890a();
                    }
                    abstractC4893d = this.f15084d;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (abstractC4893d != null) {
            abstractC4893d.m11748b(abstractC4898f, aVar);
        } else if (aVar != null) {
            aVar.mo11756a((Throwable) new Exception("socketUploadData is null."));
        }
    }
}
