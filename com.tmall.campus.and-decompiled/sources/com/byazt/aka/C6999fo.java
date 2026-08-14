package com.byazt.aka;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.hel.C8116dt;
import com.byazt.p442io.C8388a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.ubix.ssp.open.UBiXWinPlatform;

/* JADX INFO: renamed from: com.byazt.aka.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 524, 88})
public class C6999fo implements C8116dt.vf {

    /* JADX INFO: renamed from: a */
    public C8116dt.vf f28422a = C8388a.m38416vf();

    /* JADX INFO: renamed from: vf */
    public C8116dt.vf f28423vf;

    @Override // com.byazt.hel.C8116dt.vf
    public void init() {
    }

    public C6999fo(C8116dt.vf vfVar) {
        this.f28423vf = vfVar;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public void injectContext(Context context) {
        C8116dt.vf vfVar = this.f28423vf;
        if (vfVar != null) {
            vfVar.injectContext(context);
        }
        C8116dt.vf vfVar2 = this.f28422a;
        if (vfVar2 != null) {
            vfVar2.injectContext(context);
        }
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getTableName() {
        return "";
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getType(Uri uri) {
        return (m26905vf(uri) ? this.f28422a : this.f28423vf).getType(uri);
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (m26905vf(uri)) {
            return this.f28422a.query(uri, strArr, str, strArr2, str2);
        }
        return this.f28423vf.query(uri, strArr, str, strArr2, str2);
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Uri insert(Uri uri, ContentValues contentValues) {
        if (m26905vf(uri)) {
            return this.f28422a.insert(uri, contentValues);
        }
        return this.f28423vf.insert(uri, contentValues);
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int delete(Uri uri, String str, String[] strArr) {
        if (m26905vf(uri)) {
            return this.f28422a.delete(uri, str, strArr);
        }
        return this.f28423vf.delete(uri, str, strArr);
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (m26905vf(uri)) {
            return this.f28422a.update(uri, contentValues, str, strArr);
        }
        return this.f28423vf.update(uri, contentValues, str, strArr);
    }

    /* JADX INFO: renamed from: vf */
    private boolean m26905vf(Uri uri) {
        if (uri == null) {
            return false;
        }
        String[] strArrSplit = uri.getPath().split("/");
        if (strArrSplit.length < 2) {
            return false;
        }
        String str = strArrSplit[1];
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains(UBiXWinPlatform.PLATFORM_GM);
    }
}
