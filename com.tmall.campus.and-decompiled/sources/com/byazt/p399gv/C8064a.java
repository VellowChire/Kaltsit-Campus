package com.byazt.p399gv;

import android.text.TextUtils;
import com.byazt.p271az.C7083i;
import com.byazt.p271az.C7088k;
import com.byazt.p532mx.C9018t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.gv.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 35, 63})
public class C8064a {
    /* JADX INFO: renamed from: vf */
    public static boolean m36148vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("app");
        String strOptString = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("package_name") : null;
        if (TextUtils.isEmpty(strOptString)) {
            strOptString = jSONObject.optString("package_name");
        }
        return m36147vf(strOptString);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m36146vf(C7088k c7088k) {
        if (c7088k == null) {
            return false;
        }
        C7083i c7083iMo28284lg = c7088k.mo28284lg();
        String strM28037dt = c7083iMo28284lg != null ? c7083iMo28284lg.m28037dt() : null;
        if (TextUtils.isEmpty(strM28037dt)) {
            strM28037dt = c7088k.m28255jc();
        }
        return m36147vf(strM28037dt);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m36147vf(String str) {
        List<DownloadInfo> listMo32685a;
        if (TextUtils.isEmpty(str) || (listMo32685a = C9018t.m42251pw().mo32685a()) == null) {
            return false;
        }
        for (DownloadInfo downloadInfo : listMo32685a) {
            int status = downloadInfo.getStatus();
            if (str.equals(downloadInfo.getPackageName()) && status == -3) {
                return true;
            }
        }
        return false;
    }
}
