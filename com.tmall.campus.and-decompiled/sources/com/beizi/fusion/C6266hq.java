package com.beizi.fusion;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.alipay.sdk.p048m.p080p0.C3756c;
import java.util.Objects;

/* JADX INFO: renamed from: com.beizi.fusion.hq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6266hq implements InterfaceC6816zd {

    /* JADX INFO: renamed from: a */
    private final Context f24516a;

    public C6266hq(Context context) {
        this.f24516a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public boolean mo19443a() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return AbstractC6120ck.m20458a(C3756c.f5447c, "0").equals("1");
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public void mo19442a(InterfaceC6363lc interfaceC6363lc) {
        if (this.f24516a == null || interfaceC6363lc == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.f24516a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
            try {
                Objects.requireNonNull(cursorQuery);
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                if (string != null && string.length() != 0) {
                    AbstractC6007ak.m19535a("OAID query success: " + string);
                    interfaceC6363lc.mo22726a(string);
                    cursorQuery.close();
                    return;
                }
                throw new C6665vj("OAID query failed");
            } finally {
            }
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
            interfaceC6363lc.mo22725a(e);
        }
    }
}
