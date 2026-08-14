package com.octopus.p1218ad.p1232d.p1233a.p1255b;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.octopus.p1218ad.p1232d.p1233a.C17168e;
import com.octopus.p1218ad.p1232d.p1233a.C17169f;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17166c;
import com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d;
import java.util.Objects;

/* JADX INFO: renamed from: com.octopus.ad.d.a.b.h */
/* JADX INFO: compiled from: MeizuImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17157h implements InterfaceC17167d {

    /* JADX INFO: renamed from: a */
    private final Context f63046a;

    public C17157h(Context context) {
        this.f63046a = context;
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public boolean mo74393a() {
        Context context = this.f63046a;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().resolveContentProvider("com.meizu.flyme.openidsdk", 0) != null;
        } catch (Exception e) {
            C17169f.m74406a(e);
            return false;
        }
    }

    @Override // com.octopus.p1218ad.p1232d.p1233a.InterfaceC17167d
    /* JADX INFO: renamed from: a */
    public void mo74392a(InterfaceC17166c interfaceC17166c) {
        if (this.f63046a == null || interfaceC17166c == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.f63046a.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null);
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
