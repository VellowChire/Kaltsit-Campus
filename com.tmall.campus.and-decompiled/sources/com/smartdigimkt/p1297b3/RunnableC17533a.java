package com.smartdigimkt.p1297b3;

import android.content.ContentValues;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4591p;
import com.smartdigimkt.p1304c3.C17612b;
import com.smartdigimkt.p1304c3.C17613c;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17993q;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1355k3.C18147b;
import com.smartdigimkt.p1440y2.C19229g;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.b3.a */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17533a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f65094a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18147b f65095b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17539f f65096c;

    public RunnableC17533a(C17539f c17539f, String str, C18147b c18147b) {
        this.f65096c = c17539f;
        this.f65094a = str;
        this.f65095b = c18147b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C17539f c17539f = this.f65096c;
        if (c17539f.f65115a == null) {
            c17539f.f65115a = C17993q.m76996a(C17980d.m76955a(C19229g.m78213f().m78225d()));
        }
        C17993q c17993q = this.f65096c.f65115a;
        String str = this.f65094a;
        C18147b c18147b = this.f65095b;
        synchronized (c17993q) {
            try {
                if (c17993q.m76954b() != null && c18147b != null) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("placement_id", str);
                        contentValues.put("adsource_id", c18147b.f67475z);
                        contentValues.put("network_firm_id", Integer.valueOf(c18147b.f67465p));
                        contentValues.put(C4591p.a.f12161c, c18147b.f67437e);
                        contentValues.put(C4591p.a.f12164f, c18147b.m77237a());
                        contentValues.put(C4591p.a.f12166h, Long.valueOf(c18147b.f67467r));
                        if (!TextUtils.isEmpty(c18147b.f67473x)) {
                            contentValues.put(C4591p.a.f12165g, c18147b.f67473x);
                        }
                        if (c17993q.m76997a(c18147b.f67437e)) {
                            c17993q.m76954b().update(C4591p.a.f12159a, contentValues, "bid_id = ? ", new String[]{c18147b.f67437e});
                        } else {
                            c17993q.m76954b().insert(C4591p.a.f12159a, null, contentValues);
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        C17539f c17539f2 = this.f65096c;
        C18147b c18147b2 = this.f65095b;
        c17539f2.getClass();
        if (c18147b2 == null || TextUtils.isEmpty(c18147b2.f67473x)) {
            return;
        }
        try {
            if (c18147b2.f67465p == 67) {
                JSONObject jSONObject = c18147b2.f67461Q;
                if (jSONObject == null) {
                    jSONObject = new JSONObject(c18147b2.f67473x);
                }
                C18073b c18073bM76511a = AbstractC17545l.m76511a(c18147b2.f67437e, jSONObject, c18147b2.f67473x, c18147b2.f67465p, true);
                if (c18073bM76511a == null) {
                    return;
                }
                C17613c.m76582a(C19229g.m78213f().m78225d()).m76579a(c18073bM76511a.f66765a, c18147b2.f67467r);
                C17612b.m76581a(C19229g.m78213f().m78225d()).m76579a(c18073bM76511a.f66767b, c18147b2.f67467r);
            }
        } catch (Throwable unused2) {
        }
    }
}
