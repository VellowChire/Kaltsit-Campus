package com.qumeng.advlib.open.oaid.qma;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.alipay.sdk.p048m.p080p0.C3756c;
import com.qumeng.advlib.open.oaid.C17431c;
import com.qumeng.advlib.open.oaid.InterfaceC17429a;
import com.qumeng.advlib.open.oaid.InterfaceC17430b;
import com.qumeng.advlib.open.oaid.OAIDException;
import java.util.Objects;

/* JADX INFO: renamed from: com.qumeng.advlib.open.oaid.qma.i */
/* JADX INFO: loaded from: classes6.dex */
class C17444i implements InterfaceC17430b {

    /* JADX INFO: renamed from: a */
    private final Context f64970a;

    public C17444i(Context context) {
        this.f64970a = context;
    }

    @Override // com.qumeng.advlib.open.oaid.InterfaceC17430b
    /* JADX INFO: renamed from: a */
    public boolean mo76412a() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return C17431c.m76413a(C3756c.f5447c, "0").equals("1");
    }

    @Override // com.qumeng.advlib.open.oaid.InterfaceC17430b
    /* JADX INFO: renamed from: a */
    public void mo76411a(InterfaceC17429a interfaceC17429a) {
        if (this.f64970a == null || interfaceC17429a == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.f64970a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
            try {
                Objects.requireNonNull(cursorQuery);
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                if (string != null && string.length() != 0) {
                    interfaceC17429a.mo76408a(string);
                    cursorQuery.close();
                    return;
                }
                throw new OAIDException("OAID query failed");
            } finally {
            }
        } catch (Exception e) {
            interfaceC17429a.mo76407a(e);
        }
    }
}
