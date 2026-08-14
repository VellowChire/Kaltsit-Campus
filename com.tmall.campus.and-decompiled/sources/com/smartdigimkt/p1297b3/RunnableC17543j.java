package com.smartdigimkt.p1297b3;

import android.content.ContentValues;
import com.anythink.core.common.p119f.C4583h;
import com.smartdigimkt.p1331g3.C17984h;
import com.smartdigimkt.p1343i3.C18073b;

/* JADX INFO: renamed from: com.smartdigimkt.b3.j */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17543j implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C18073b f65121a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17544k f65122b;

    public RunnableC17543j(C17544k c17544k, C18073b c18073b) {
        this.f65122b = c17544k;
        this.f65121a = c18073b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17544k c17544k = this.f65122b;
        String str = c17544k.f65124a;
        C18073b c18073b = this.f65121a;
        String str2 = c18073b.f67011p0;
        String str3 = c18073b.f67010o0;
        String str4 = c18073b.f66781m;
        C17984h c17984h = c17544k.f65126c;
        synchronized (c17984h) {
            if (c17984h.m76954b() != null) {
                if (!c17984h.m76972a(str3, str2)) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("dsp_id", str3);
                        contentValues.put("dsp_offer_id", str2);
                        contentValues.put("package_name", str4);
                        contentValues.put("last_update_time", Long.valueOf(System.currentTimeMillis()));
                        c17984h.m76954b().insert(C4583h.a.f12077a, null, contentValues);
                    } catch (Exception unused) {
                    }
                }
            }
        }
    }
}
