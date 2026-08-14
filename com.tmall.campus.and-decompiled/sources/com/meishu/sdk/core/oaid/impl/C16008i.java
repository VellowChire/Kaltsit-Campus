package com.meishu.sdk.core.oaid.impl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.InterfaceC15996b;
import com.meishu.sdk.core.oaid.OAIDException;
import com.meishu.sdk.core.utils.C16096l;
import java.util.Objects;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.i */
/* JADX INFO: compiled from: MeizuImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16008i implements InterfaceC15996b {

    /* JADX INFO: renamed from: a */
    public final Context f59994a;

    public C16008i(Context context) {
        this.f59994a = context;
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        Context context = this.f59994a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().resolveContentProvider("com.meizu.flyme.openidsdk", 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (this.f59994a == null || interfaceC15995a == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.f59994a.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null);
            try {
                Objects.requireNonNull(cursorQuery);
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                if (string != null && string.length() != 0) {
                    ((C16096l) interfaceC15995a).m71926a(string);
                    cursorQuery.close();
                    return;
                }
                throw new OAIDException("OAID query failed");
            } finally {
            }
        } catch (Exception e) {
            ((C16096l) interfaceC15995a).m71925a(e);
        }
    }
}
