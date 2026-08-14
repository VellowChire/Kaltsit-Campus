package com.beizi.fusion;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: renamed from: com.beizi.fusion.fq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6210fq {

    /* JADX INFO: renamed from: a */
    private Context f24026a;

    /* JADX INFO: renamed from: b */
    private boolean f24027b = false;

    /* JADX INFO: renamed from: c */
    String f24028c = null;

    public C6210fq(Context context) {
        this.f24026a = context;
    }

    /* JADX INFO: renamed from: a */
    public String m21251a() {
        Cursor cursorQuery = this.f24026a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
        if (cursorQuery != null) {
            string = cursorQuery.moveToNext() ? cursorQuery.getString(cursorQuery.getColumnIndex("value")) : null;
            cursorQuery.close();
        }
        return string;
    }
}
