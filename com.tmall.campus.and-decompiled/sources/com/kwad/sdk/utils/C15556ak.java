package com.kwad.sdk.utils;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.commercial.p1096i.C14492a;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15557al;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import java.util.ArrayList;
import java.util.Iterator;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.kwad.sdk.utils.ak */
/* JADX INFO: loaded from: classes5.dex */
public final class C15556ak {
    @WorkerThread
    /* JADX INFO: renamed from: a */
    public static String m70959a(Context context, String str, C15557al.a aVar, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strM70962av = C15557al.m70962av(context, C15557al.m70961a(str, aVar));
        String strM71105dQ = C15580bf.m71105dQ(context);
        if (!TextUtils.isEmpty(strM71105dQ)) {
            strM70962av = strM70962av.replace("__MAC__", strM71105dQ).replace("__MAC2__", C15559an.md5(strM71105dQ)).replace("__MAC3__", C15559an.md5(strM71105dQ.replace(SymbolExpUtil.SYMBOL_COLON, "")));
        }
        String strM71103dO = C15580bf.m71103dO(context);
        if (!TextUtils.isEmpty(strM71103dO)) {
            strM70962av = strM70962av.replace("__IMEI__", strM71103dO).replace("__IMEI2__", C15559an.md5(strM71103dO)).replace("__IMEI3__", C15559an.sha1(strM71103dO));
        }
        String oaid = C15580bf.getOaid();
        if (!TextUtils.isEmpty(oaid)) {
            strM70962av = strM70962av.replace("__OAID__", oaid).replace("__OAID2__", C15559an.md5(oaid));
        }
        String strM71104dP = C15580bf.m71104dP(context);
        if (!TextUtils.isEmpty(strM71104dP)) {
            strM70962av = strM70962av.replace("__ANDROIDID2__", C15559an.md5(strM71104dP)).replace("__ANDROIDID3__", C15559an.sha1(strM71104dP)).replace("__ANDROIDID__", strM71104dP);
        }
        return C15557al.m70963d(context, strM70962av, z);
    }

    /* JADX INFO: renamed from: f */
    public static void m70960f(AdTemplate adTemplate, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        Context context = ServiceProvider.getContext();
        if (!TextUtils.isEmpty(C15580bf.m71105dQ(context))) {
            if (str2.contains("__MAC__")) {
                arrayList.add("__MAC__");
            }
            if (str2.contains("__MAC2__")) {
                arrayList.add("__MAC2__");
            }
            if (str2.contains("__MAC3__")) {
                arrayList.add("__MAC3__");
            }
            if (!arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C14492a.m66958a(adTemplate, "MAC", str, str2, (String) it.next());
                }
                arrayList.clear();
            }
        }
        if (!TextUtils.isEmpty(C15580bf.m71103dO(context))) {
            if (str2.contains("__IMEI__")) {
                arrayList.add("__IMEI__");
            }
            if (str2.contains("__IMEI2__")) {
                arrayList.add("__IMEI2__");
            }
            if (str2.contains("__IMEI3__")) {
                arrayList.add("__IMEI3__");
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    C14492a.m66958a(adTemplate, SecureSignatureDefine.SG_KEY_SIGN_IMEI, str, str2, (String) it2.next());
                }
                arrayList.clear();
            }
        }
        if (!TextUtils.isEmpty(C15580bf.getOaid())) {
            if (str2.contains("__OAID__")) {
                arrayList.add("__OAID__");
            }
            if (str2.contains("__OAID2__")) {
                arrayList.add("__OAID2__");
            }
            if (!arrayList.isEmpty()) {
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    C14492a.m66958a(adTemplate, "OAID", str, str2, (String) it3.next());
                }
                arrayList.clear();
            }
        }
        if (TextUtils.isEmpty(C15580bf.m71104dP(context))) {
            return;
        }
        if (str2.contains("__ANDROIDID__")) {
            arrayList.add("__ANDROIDID__");
        }
        if (str2.contains("__ANDROIDID2__")) {
            arrayList.add("__ANDROIDID2__");
        }
        if (str2.contains("__ANDROIDID3__")) {
            arrayList.add("__ANDROIDID3__");
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            C14492a.m66958a(adTemplate, "ANDROID", str, str2, (String) it4.next());
        }
        arrayList.clear();
    }
}
