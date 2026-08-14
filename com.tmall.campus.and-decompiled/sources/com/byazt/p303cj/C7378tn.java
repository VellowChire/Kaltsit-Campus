package com.byazt.p303cj;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import com.byazt.p600qa.C9549fo;
import com.byazt.p600qa.C9555t;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.tn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, 86})
public class C7378tn extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final Context f31085i;

    public C7378tn(Context context) {
        super(true, false);
        this.f31085i = context;
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws JSONException {
        PackageInfo packageInfo;
        Signature[] signatureArr;
        Signature signature;
        String strM45819a = null;
        try {
            packageInfo = this.f31085i.getPackageManager().getPackageInfo(this.f31085i.getPackageName(), 64);
        } catch (Throwable th) {
            C9549fo.m45783a(th);
            packageInfo = null;
        }
        if (packageInfo != null && (signatureArr = packageInfo.signatures) != null && signatureArr.length > 0 && (signature = signatureArr[0]) != null) {
            strM45819a = C9555t.m45819a(signature.toByteArray());
        }
        if (strM45819a == null) {
            return true;
        }
        jSONObject.put("sig_hash", strM45819a);
        return true;
    }
}
