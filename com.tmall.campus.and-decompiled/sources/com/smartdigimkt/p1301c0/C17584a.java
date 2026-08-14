package com.smartdigimkt.p1301c0;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.anythink.core.common.p119f.C4592q;
import com.smartdigimkt.p1308d0.C17630c;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;

/* JADX INFO: renamed from: com.smartdigimkt.c0.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C17584a {

    /* JADX INFO: renamed from: b */
    public static C17584a f65238b;

    /* JADX INFO: renamed from: a */
    public final Context f65239a;

    public C17584a(Context context) {
        this.f65239a = context;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m76559a(C17630c c17630c) {
        synchronized (this) {
            if (c17630c == null) {
                return;
            }
            try {
                if (C17585b.m76561a(this.f65239a).getWritableDatabase() == null) {
                    return;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("offer_id", c17630c.f65383a);
                contentValues.put("show_num", Integer.valueOf(c17630c.f65386d));
                contentValues.put(C4592q.a.f12179i, Long.valueOf(c17630c.f65387e));
                contentValues.put("record_date", c17630c.f65388f);
                contentValues.put("offer_cap", Integer.valueOf(c17630c.f65384b));
                contentValues.put("offer_pacing", Long.valueOf(c17630c.f65385c));
                if (!m76560a(c17630c.f65383a)) {
                    C17585b.m76561a(this.f65239a).getWritableDatabase().insert("my_offer_cap_pacing", null, contentValues);
                    return;
                }
                C17585b.m76561a(this.f65239a).getWritableDatabase().update("my_offer_cap_pacing", contentValues, "offer_id = '" + c17630c.f65383a + DXBindingXConstant.SINGLE_QUOTE, null);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m76560a(String str) {
        Cursor cursorQuery = C17585b.m76561a(this.f65239a).getReadableDatabase().query("my_offer_cap_pacing", new String[]{"offer_id"}, "offer_id = ?", new String[]{str}, null, null, null);
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            cursorQuery.close();
            return true;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return false;
    }
}
