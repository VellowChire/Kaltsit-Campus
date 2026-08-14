package com.beizi.fusion;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.Objects;

/* JADX INFO: renamed from: com.beizi.fusion.zh */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6820zh implements InterfaceC6816zd {

    /* JADX INFO: renamed from: a */
    private final Context f28008a;

    public C6820zh(Context context) {
        this.f28008a = context;
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public boolean mo19443a() {
        Context context = this.f28008a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().resolveContentProvider("com.meizu.flyme.openidsdk", 0) != null;
        } catch (Exception e) {
            AbstractC6007ak.m19535a(e);
            return false;
        }
    }

    @Override // com.beizi.fusion.InterfaceC6816zd
    /* JADX INFO: renamed from: a */
    public void mo19442a(InterfaceC6363lc interfaceC6363lc) {
        if (this.f28008a == null || interfaceC6363lc == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.f28008a.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null);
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
