package com.smartdigimkt.p1424v4;

import android.content.ContentValues;
import android.content.Context;
import com.anythink.core.common.p117d.C4570t;
import com.anythink.core.common.p119f.C4581f;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17981e;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19261y;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.v4.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC19110c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ JSONObject f70392a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19181a f70393b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19111d f70394c;

    public RunnableC19110c(C19111d c19111d, JSONObject jSONObject, C19181a c19181a) {
        this.f70394c = c19111d;
        this.f70392a = jSONObject;
        this.f70393b = c19181a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f70394c.getClass();
        Context contextM78225d = C19229g.m78213f().m78225d();
        C17981e c17981eM76959a = C17981e.m76959a(C17980d.m76955a(contextM78225d));
        String strM78214a = C19229g.m78213f().m78214a();
        String string = this.f70392a.toString();
        synchronized (c17981eM76959a) {
            if (c17981eM76959a.m76954b() != null) {
                try {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("key", strM78214a);
                    contentValues.put("type", C4570t.a.f11839k);
                    contentValues.put("value", string);
                    contentValues.put(C4581f.a.f12030e, System.currentTimeMillis() + "");
                    if (c17981eM76959a.m76961a(strM78214a)) {
                        c17981eM76959a.m76954b().update(C4581f.a.f12026a, contentValues, "key = ? AND type = ?", new String[]{strM78214a, C4570t.a.f11839k});
                    } else {
                        c17981eM76959a.m76954b().insert(C4581f.a.f12026a, null, contentValues);
                    }
                } catch (Exception unused) {
                }
            }
        }
        C19181a c19181a = this.f70393b;
        AbstractC19261y.m78367b(contextM78225d, "sdm_adx_rp_sdk", C4570t.a.f11852x, c19181a != null ? c19181a.f70671k : 0);
    }
}
