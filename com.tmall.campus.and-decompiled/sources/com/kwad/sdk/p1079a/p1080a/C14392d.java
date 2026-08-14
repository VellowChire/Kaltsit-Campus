package com.kwad.sdk.p1079a.p1080a;

import android.text.TextUtils;
import com.kwad.components.core.p1037t.C13962e;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.model.AdInfo;

/* JADX INFO: renamed from: com.kwad.sdk.a.a.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14392d {
    /* JADX INFO: renamed from: H */
    public static String m66361H(AdInfo adInfo) {
        return C14969e.m68194Kt().replace("[appname]", adInfo.adBaseInfo.appName).replace("[appsize]", C13962e.m64694a(adInfo.adBaseInfo.packageSize, true)).replace("[appver]", adInfo.adBaseInfo.appVersion);
    }

    /* JADX INFO: renamed from: Hr */
    public static String m66362Hr() {
        String strM68195Ku = C14969e.m68195Ku();
        return TextUtils.isEmpty(strM68195Ku) ? "安装" : strM68195Ku;
    }

    /* JADX INFO: renamed from: Hs */
    public static String m66363Hs() {
        String strM68196Kv = C14969e.m68196Kv();
        return TextUtils.isEmpty(strM68196Kv) ? "取消" : strM68196Kv;
    }
}
