package com.smartdigimkt.p1311d3;

import android.content.ContentValues;
import android.content.Context;
import com.anythink.core.common.p119f.C4587l;
import com.smartdigimkt.p1331g3.C17980d;
import com.smartdigimkt.p1331g3.C17987k;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: renamed from: com.smartdigimkt.d3.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C17712c extends AbstractC17713d {

    /* JADX INFO: renamed from: e */
    public final boolean f65572e;

    public C17712c(Context context, String str, String str2) {
        super(context, str, str2, 0L);
    }

    @Override // com.smartdigimkt.p1311d3.AbstractC17713d
    /* JADX INFO: renamed from: a */
    public final C17711b mo76622a() {
        boolean z;
        boolean zM78336b = this.f65572e;
        if (System.currentTimeMillis() - this.f65576d > C17722m.m76626b().f65604j) {
            zM78336b = AbstractC19247k.m78336b(this.f65574b, this.f65573a);
            C17987k c17987kM76979a = C17987k.m76979a(C17980d.m76955a(this.f65574b));
            String str = this.f65575c;
            String str2 = this.f65573a;
            synchronized (c17987kM76979a) {
                z = true;
                if (c17987kM76979a.m76954b() != null) {
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put(C4587l.a.f12125b, str);
                        contentValues.put("inspect_name", AbstractC19240d.m78249b(str2));
                        contentValues.put(C4587l.a.f12127d, Integer.valueOf(zM78336b ? 1 : 2));
                        contentValues.put("update_time", Long.valueOf(System.currentTimeMillis()));
                        if (c17987kM76979a.m76980a(str)) {
                            c17987kM76979a.m76954b().update(C4587l.a.f12124a, contentValues, "inspect_id = ? ", new String[]{str});
                        } else {
                            c17987kM76979a.m76954b().insert(C4587l.a.f12124a, null, contentValues);
                        }
                    } catch (Exception unused) {
                    }
                }
            }
        } else {
            z = false;
        }
        boolean z2 = z;
        return new C17711b(this.f65573a, this.f65575c, z2, z2 ? System.currentTimeMillis() : this.f65576d, zM78336b, null);
    }

    @Override // com.smartdigimkt.p1311d3.AbstractC17713d
    /* JADX INFO: renamed from: b */
    public final int mo76623b() {
        return 2;
    }

    public C17712c(Context context, String str, String str2, long j, boolean z) {
        super(context, str, str2, j);
        this.f65572e = z;
    }
}
