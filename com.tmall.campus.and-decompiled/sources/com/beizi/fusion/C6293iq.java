package com.beizi.fusion;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.alipay.sdk.p048m.p080p0.C3756c;
import java.util.Objects;

/* JADX INFO: renamed from: com.beizi.fusion.iq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6293iq implements InterfaceC6001ae {

    /* JADX INFO: renamed from: a */
    private final Context f24635a;

    public C6293iq(Context context) {
        this.f24635a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public boolean mo19516a() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return AbstractC6148dk.m20747a(C3756c.f5447c, "0").equals("1");
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public void mo19515a(InterfaceC6391mc interfaceC6391mc) {
        if (this.f24635a == null || interfaceC6391mc == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.f24635a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
            try {
                Objects.requireNonNull(cursorQuery);
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                if (string != null && string.length() != 0) {
                    AbstractC6092bk.m20226a("OAID query success: " + string);
                    interfaceC6391mc.mo23005a(string);
                    cursorQuery.close();
                    return;
                }
                throw new C6738wj("OAID query failed");
            } finally {
            }
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
            interfaceC6391mc.mo23004a(e);
        }
    }
}
