package com.octopus.p1218ad.internal;

import android.content.Context;
import com.octopus.p1218ad.internal.C17324y;
import com.octopus.p1218ad.internal.p1259b.C17231g;
import com.octopus.p1218ad.internal.p1260c.AbstractC17236d;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.octopus.ad.internal.n */
/* JADX INFO: compiled from: ImpressionTracker.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17303n {

    /* JADX INFO: renamed from: a */
    private String f64184a;

    /* JADX INFO: renamed from: b */
    private String f64185b;

    /* JADX INFO: renamed from: c */
    private String f64186c;

    /* JADX INFO: renamed from: d */
    private long f64187d;

    /* JADX INFO: renamed from: e */
    private String f64188e;

    /* JADX INFO: renamed from: f */
    private C17324y f64189f;

    /* JADX INFO: renamed from: h */
    private Context f64191h;

    /* JADX INFO: renamed from: j */
    private ArrayList<String> f64193j;

    /* JADX INFO: renamed from: k */
    private AbstractC17236d.a f64194k;

    /* JADX INFO: renamed from: g */
    private boolean f64190g = false;

    /* JADX INFO: renamed from: i */
    private a f64192i = new a();

    /* JADX INFO: renamed from: a */
    public static C17303n m75549a(String str, String str2, String str3, long j, String str4, C17324y c17324y, Context context, ArrayList<String> arrayList) {
        if (c17324y == null) {
            return null;
        }
        C17303n c17303n = new C17303n(str, str2, str3, j, str4, c17324y, context, arrayList);
        c17324y.m75636a(c17303n.f64192i);
        return c17303n;
    }

    private C17303n(String str, String str2, String str3, long j, String str4, C17324y c17324y, Context context, ArrayList<String> arrayList) {
        this.f64184a = str;
        this.f64185b = str2;
        this.f64186c = str3;
        this.f64187d = j;
        this.f64188e = str4;
        this.f64189f = c17324y;
        this.f64191h = context;
        this.f64193j = arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m75550a() {
        Context context;
        try {
            if (!this.f64190g && (context = this.f64191h) != null) {
                C17231g c17231gM75031a = C17231g.m75031a(context.getApplicationContext());
                if (c17231gM75031a.m75037b(this.f64191h)) {
                    m75552b();
                    this.f64189f.m75638b(this.f64192i);
                    this.f64192i = null;
                } else {
                    c17231gM75031a.m75036a(this.f64188e, this.f64191h);
                }
                this.f64190g = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m75552b() {
        C17310u c17310u = new C17310u(this.f64184a, this.f64185b, this.f64186c, this.f64187d, this.f64188e, this.f64193j, true);
        c17310u.m75621a(new AbstractC17236d.a() { // from class: com.octopus.ad.internal.n.1
            @Override // com.octopus.p1218ad.internal.p1260c.AbstractC17236d.a
            /* JADX INFO: renamed from: a */
            public void mo74910a(int i, boolean z, String str) {
                if (C17303n.this.f64194k != null) {
                    C17303n.this.f64194k.mo74910a(i, z, str);
                }
            }
        });
        c17310u.m75620a();
    }

    /* JADX INFO: renamed from: a */
    public void m75554a(AbstractC17236d.a aVar) {
        this.f64194k = aVar;
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.n$a */
    /* JADX INFO: compiled from: ImpressionTracker.java */
    public class a implements C17324y.a {

        /* JADX INFO: renamed from: a */
        long f64196a;

        private a() {
            this.f64196a = 0L;
        }

        @Override // com.octopus.p1218ad.internal.C17324y.a
        /* JADX INFO: renamed from: a */
        public void mo75555a(boolean z) {
            if (z) {
                this.f64196a += 250;
            } else {
                this.f64196a = 0L;
            }
            if (this.f64196a >= 500) {
                if (C17303n.this.f64189f != null) {
                    C17303n.this.f64189f.m75635a();
                }
                C17303n.this.m75550a();
            }
        }
    }
}
