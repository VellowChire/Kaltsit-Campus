package com.octopus.p1218ad.p1232d.p1233a.p1255b;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.alipay.sdk.p048m.p080p0.C3756c;
import com.octopus.p1218ad.p1232d.p1233a.C17168e;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;
import com.octopus.p1218ad.p1232d.p1233a.C17170g;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d;
import java.util.Objects;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b.o */
/* JADX INFO: compiled from: VivoImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17164o implements InterfaceC17167d {

    /* JADX INFO: renamed from: a */
    private final Context f63059a;

    public C17164o(Context context) {
        this.f63059a = context;
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public boolean mo74393a() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return C17170g.m74408a(C3756c.f5447c, "0").equals("1");
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public void mo74392a(InterfaceC17166c interfaceC17166c) {
        if (this.f63059a == null || interfaceC17166c == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.f63059a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
            try {
                Objects.requireNonNull(cursorQuery);
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                if (string == null || string.length() == 0) {
                    throw new C17168e("OAID query failed");
                }
                C17169f.m74406a("OAID query success: " + string);
                interfaceC17166c.mo74332a(string);
                cursorQuery.close();
            } finally {
            }
        } catch (Exception e) {
            C17169f.m74406a(e);
            interfaceC17166c.mo74331a(e);
        }
    }
}
