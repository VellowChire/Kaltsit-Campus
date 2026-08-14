package com.smartdigimkt.p1385p3;

import java.io.FileOutputStream;

/* JADX INFO: renamed from: com.smartdigimkt.p3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C18468c {

    /* JADX INFO: renamed from: a */
    public final C18469d f68263a;

    /* JADX INFO: renamed from: b */
    public boolean f68264b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C18471f f68265c;

    public C18468c(C18471f c18471f, C18469d c18469d) {
        this.f68265c = c18471f;
        this.f68263a = c18469d;
    }

    /* JADX INFO: renamed from: a */
    public final void m77436a() {
        if (!this.f68264b) {
            C18471f.m77442a(this.f68265c, this, true);
        } else {
            C18471f.m77442a(this.f68265c, this, false);
            this.f68265c.m77452d(this.f68263a.f68266a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C18467b m77437b() {
        C18467b c18467b;
        synchronized (this.f68265c) {
            try {
                if (this.f68263a.f68269d != this) {
                    throw new IllegalStateException();
                }
                c18467b = new C18467b(this, new FileOutputStream(this.f68263a.m77439b(0)));
            } catch (Throwable th) {
                throw th;
            }
        }
        return c18467b;
    }
}
