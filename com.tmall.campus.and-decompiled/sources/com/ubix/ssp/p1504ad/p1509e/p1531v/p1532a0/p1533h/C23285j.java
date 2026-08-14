package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;
import java.util.Objects;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.j */
/* JADX INFO: loaded from: classes7.dex */
class C23285j implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72713a;

    public C23285j(Context context) {
        this.f72713a = context;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        if (this.f72713a == null || interfaceC23271c == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.f72713a.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null);
            try {
                Objects.requireNonNull(cursorQuery);
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                if (string == null || string.length() == 0) {
                    throw new C23273e("OAID query failed");
                }
                C23274f.m79850a("OAID query success: " + string);
                interfaceC23271c.mo79840a(string);
                cursorQuery.close();
            } finally {
            }
        } catch (Exception e) {
            C23274f.m79850a(e);
            interfaceC23271c.mo79839a(e);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public boolean mo79849a() {
        Context context = this.f72713a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().resolveContentProvider("com.meizu.flyme.openidsdk", 0) != null;
        } catch (Exception e) {
            C23274f.m79850a(e);
            return false;
        }
    }
}
