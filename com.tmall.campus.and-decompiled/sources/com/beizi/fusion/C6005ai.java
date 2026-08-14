package com.beizi.fusion;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.Objects;

/* JADX INFO: renamed from: com.beizi.fusion.ai */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6005ai implements InterfaceC6001ae {

    /* JADX INFO: renamed from: a */
    private final Context f22783a;

    public C6005ai(Context context) {
        this.f22783a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public boolean mo19516a() {
        Context context = this.f22783a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().resolveContentProvider("com.meizu.flyme.openidsdk", 0) != null;
        } catch (Exception e) {
            AbstractC6092bk.m20226a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6001ae
    /* JADX INFO: renamed from: a */
    public void mo19515a(InterfaceC6391mc interfaceC6391mc) {
        if (this.f22783a == null || interfaceC6391mc == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.f22783a.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null);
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
