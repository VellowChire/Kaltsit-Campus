package com.smartdigimkt.p1311d3;

import android.text.TextUtils;
import com.smartdigimkt.p1407t.C18926f;

/* JADX INFO: renamed from: com.smartdigimkt.d3.k */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17720k implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC17713d f65591a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17722m f65592b;

    public RunnableC17720k(C17722m c17722m, AbstractC17713d abstractC17713d) {
        this.f65592b = c17722m;
        this.f65591a = abstractC17713d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C18926f c18926f;
        C17711b c17711b = null;
        try {
            try {
                AbstractC17713d abstractC17713d = this.f65591a;
                if (abstractC17713d != null) {
                    C17711b c17711bMo76622a = abstractC17713d.mo76622a();
                    try {
                        synchronized (this.f65592b.f65600f) {
                            if (c17711bMo76622a != null) {
                                try {
                                    int iMo76623b = this.f65591a.mo76623b();
                                    if (iMo76623b != 1) {
                                        if (iMo76623b == 2) {
                                            this.f65592b.f65599e.put(c17711bMo76622a.f65571f, c17711bMo76622a);
                                            String str = c17711bMo76622a.f65566a;
                                            if (!TextUtils.isEmpty(str)) {
                                                C17722m c17722m = this.f65592b;
                                                if (c17722m.f65606l == null) {
                                                    c17722m.f65606l = Long.valueOf(System.currentTimeMillis());
                                                }
                                                this.f65592b.f65605k.remove(str);
                                                C17722m c17722m2 = this.f65592b;
                                                c17722m2.f65606l = Long.valueOf(Math.min(c17722m2.f65606l.longValue(), c17711bMo76622a.f65567b));
                                            }
                                        }
                                    } else if (!TextUtils.isEmpty(c17711bMo76622a.f65571f) && c17711bMo76622a.f65568c) {
                                        this.f65592b.f65598d.put(c17711bMo76622a.f65571f, c17711bMo76622a.f65569d);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                        if (this.f65592b.f65597c.size() == 0 && (c18926f = this.f65592b.f65607m) != null) {
                            c18926f.f69930a.m77867a(true);
                            this.f65592b.f65607m = null;
                        }
                        c17711b = c17711bMo76622a;
                    } catch (Throwable unused) {
                        c17711b = c17711bMo76622a;
                        if (c17711b == null || c17711b.f65570e) {
                            long j = this.f65592b.f65596b;
                            if (j > 0) {
                                Thread.sleep(j);
                            }
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
            if (c17711b == null || c17711b.f65570e) {
                long j2 = this.f65592b.f65596b;
                if (j2 > 0) {
                    Thread.sleep(j2);
                }
            }
        } catch (Throwable unused3) {
        }
        C17722m.m76624a(this.f65592b);
        this.f65592b.m76627a();
    }
}
