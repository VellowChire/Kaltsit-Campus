package com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.p1533h;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.alipay.sdk.p048m.p080p0.C3756c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23273e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23274f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.C23275g;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23271c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d;
import java.util.Objects;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.a0.h.q */
/* JADX INFO: loaded from: classes7.dex */
class C23292q implements InterfaceC23272d {

    /* JADX INFO: renamed from: a */
    private final Context f72726a;

    public C23292q(Context context) {
        this.f72726a = context;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.p1532a0.InterfaceC23272d
    /* JADX INFO: renamed from: a */
    public void mo79848a(InterfaceC23271c interfaceC23271c) {
        if (this.f72726a == null || interfaceC23271c == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.f72726a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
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
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return C23275g.m79851a(C3756c.f5447c, "0").equals("1");
    }
}
