package com.meishu.sdk.core.oaid.impl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.alipay.sdk.p048m.p080p0.C3756c;
import com.meishu.sdk.core.oaid.C15997c;
import com.meishu.sdk.core.oaid.InterfaceC15995a;
import com.meishu.sdk.core.oaid.InterfaceC15996b;
import com.meishu.sdk.core.oaid.OAIDException;
import com.meishu.sdk.core.utils.C16096l;
import java.util.Objects;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.impl.p */
/* JADX INFO: compiled from: VivoImpl.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16015p implements InterfaceC15996b {

    /* JADX INFO: renamed from: a */
    public final Context f60005a;

    public C16015p(Context context) {
        this.f60005a = context;
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public boolean mo71759a() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return C15997c.m71760a(C3756c.f5447c, "0").equals("1");
    }

    @Override // com.meishu.sdk.core.oaid.InterfaceC15996b
    /* JADX INFO: renamed from: a */
    public void mo71758a(InterfaceC15995a interfaceC15995a) {
        if (this.f60005a == null || interfaceC15995a == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.f60005a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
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
