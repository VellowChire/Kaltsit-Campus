package com.smartdigimkt.p1443z;

import android.text.TextUtils;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1404s3.C18864a;
import com.smartdigimkt.p1404s3.C18865b;
import com.smartdigimkt.p1404s3.C18866c;
import com.smartdigimkt.p1404s3.C18867d;

/* JADX INFO: renamed from: com.smartdigimkt.z.x */
/* JADX INFO: loaded from: classes6.dex */
public final class C19288x {

    /* JADX INFO: renamed from: a */
    public final String f71100a;

    /* JADX INFO: renamed from: b */
    public final AbstractC18075d f71101b;

    /* JADX INFO: renamed from: c */
    public final C18865b f71102c;

    /* JADX INFO: renamed from: d */
    public final long f71103d;

    /* JADX INFO: renamed from: e */
    public C18864a f71104e;

    /* JADX INFO: renamed from: f */
    public long f71105f = 0;

    public C19288x(AbstractC18074c abstractC18074c, AbstractC18075d abstractC18075d, C18016a c18016a) {
        C18865b c18865b;
        String str = abstractC18074c.f66777i;
        this.f71100a = str;
        this.f71101b = abstractC18075d;
        abstractC18074c.mo76847e();
        if (abstractC18074c instanceof AbstractC18079h) {
        }
        C18867d c18867dM77611a = C18867d.m77611a();
        synchronized (c18867dM77611a) {
            c18865b = (C18865b) c18867dM77611a.f68892a.get(str);
            if (c18865b == null) {
                c18865b = new C18865b(str);
                c18867dM77611a.f68892a.put(str, c18865b);
            }
        }
        this.f71102c = c18865b;
        this.f71103d = 0L;
        if (TextUtils.equals(String.valueOf(abstractC18075d.f66871a), "4") && abstractC18075d.f66817H0 != 1 && abstractC18075d.f66852T > 0) {
            this.f71103d = abstractC18075d.f66904l;
        }
        c18865b.m77603a(new C18866c(abstractC18075d.f66852T, abstractC18075d.f66858V, abstractC18075d.f66861W, this.f71103d));
        c18865b.m77604a(new C19286v(this, abstractC18074c, c18016a));
        c18865b.f68877f = new C19287w(this, abstractC18074c);
    }
}
