package com.byazt.p442io;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.hel.C8116dt;
import com.byazt.p353ep.C7673vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.pgv.C9471vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: renamed from: com.byazt.io.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 829, 16})
public class C8390vf {

    /* JADX INFO: renamed from: a */
    public C8116dt.vf f36936a;

    /* JADX INFO: renamed from: vf */
    public final C7673vf f36937vf = new C7673vf(new C9471vf("csj_mediation"));

    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        C8116dt.vf vfVarM38417vf = m38417vf(uri);
        if (vfVarM38417vf != null) {
            return vfVarM38417vf.query(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    @Nullable
    public String getType(@NonNull Uri uri) {
        C8116dt.vf vfVarM38417vf = m38417vf(uri);
        if (vfVarM38417vf != null) {
            return vfVarM38417vf.getType(uri);
        }
        return null;
    }

    @Nullable
    public Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        C8116dt.vf vfVarM38417vf = m38417vf(uri);
        if (vfVarM38417vf != null) {
            return vfVarM38417vf.insert(uri, contentValues);
        }
        return null;
    }

    public int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        C8116dt.vf vfVarM38417vf = m38417vf(uri);
        if (vfVarM38417vf != null) {
            return vfVarM38417vf.delete(uri, str, strArr);
        }
        return 0;
    }

    public int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        C8116dt.vf vfVarM38417vf = m38417vf(uri);
        if (vfVarM38417vf != null) {
            return vfVarM38417vf.update(uri, contentValues, str, strArr);
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    private C8116dt.vf m38417vf(Uri uri) {
        if (uri == null) {
            return null;
        }
        String[] strArrSplit = uri.getPath().split("/");
        if (strArrSplit.length < 2) {
            C8651a.m40009vf(MediationConstant.TAG, "uri is error2");
            return null;
        }
        String str = strArrSplit[1];
        if (TextUtils.isEmpty(str)) {
            C8651a.m40009vf(MediationConstant.TAG, "uri is error3");
            return null;
        }
        if (this.f36936a == null) {
            C8389t c8389t = new C8389t();
            this.f36936a = c8389t;
            c8389t.init();
        }
        if (str.equals(this.f36936a.getTableName())) {
            return this.f36936a;
        }
        if (str.equals(this.f36937vf.getTableName())) {
            return this.f36937vf;
        }
        C8651a.m40009vf(MediationConstant.TAG, "uri is error4");
        return null;
    }
}
