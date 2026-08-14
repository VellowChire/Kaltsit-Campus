package com.byazt.p442io;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.byazt.hel.C8116dt;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.io.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 829, 63})
public class C8388a implements C8116dt.vf {

    /* JADX INFO: renamed from: vf */
    public static volatile C8388a f36933vf;

    /* JADX INFO: renamed from: a */
    public C8390vf f36934a = new C8390vf();

    @Override // com.byazt.hel.C8116dt.vf
    public void init() {
    }

    @Override // com.byazt.hel.C8116dt.vf
    public void injectContext(Context context) {
    }

    private C8388a() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8388a m38416vf() {
        if (f36933vf == null) {
            synchronized (C8388a.class) {
                try {
                    if (f36933vf == null) {
                        f36933vf = new C8388a();
                    }
                } finally {
                }
            }
        }
        return f36933vf;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getTableName() {
        return "";
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getType(Uri uri) {
        return this.f36934a.getType(uri);
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return this.f36934a.query(uri, strArr, str, strArr2, str2);
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Uri insert(Uri uri, ContentValues contentValues) {
        return this.f36934a.insert(uri, contentValues);
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int delete(Uri uri, String str, String[] strArr) {
        return this.f36934a.delete(uri, str, strArr);
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return this.f36934a.update(uri, contentValues, str, strArr);
    }
}
