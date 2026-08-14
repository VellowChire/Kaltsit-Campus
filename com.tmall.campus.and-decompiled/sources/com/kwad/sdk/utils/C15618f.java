package com.kwad.sdk.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.huawei.hms.common.PackageConstants;
import com.kwad.sdk.commercial.p1089b.C14469a;
import com.kwad.sdk.core.download.p1111a.C15005b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.kwad.sdk.utils.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C15618f {
    private static final Map<String, List<String>> bod;

    static {
        HashMap map = new HashMap();
        bod = map;
        map.put(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI, Arrays.asList(PackageConstants.SERVICES_PACKAGE_APPMARKET));
        map.put("oppo", Arrays.asList("com.oppo.market", "com.heytap.market"));
        map.put("vivo", Arrays.asList("com.bbk.appstore"));
        map.put("xiaomi", Arrays.asList("com.xiaomi.market"));
        map.put("oneplus", Arrays.asList("com.oppo.market"));
        map.put(AgooConstants.MESSAGE_SYSTEM_SOURCE_MEIZU, Arrays.asList("com.meizu.mstore"));
        map.put("samsung", Arrays.asList("com.sec.android.app.samsungapps"));
        map.put("smartisan", Arrays.asList("com.smartisanos.appstore"));
        map.put("realme", Arrays.asList("com.oppo.market"));
        map.put("honor", Arrays.asList("com.hihonor.appmarket", PackageConstants.SERVICES_PACKAGE_APPMARKET));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71336a(Context context, final String str, final AdTemplate adTemplate) {
        SceneImpl sceneImpl;
        if (C15578bd.m71077Wb() && (sceneImpl = adTemplate.mAdScene) != null && sceneImpl.adStyle != 4) {
            if (TextUtils.isEmpty(str)) {
                C14469a.m66759c(adTemplate, "com.xiaomi.market", 0, 1);
                return false;
            }
            if (C15005b.m68359a(context, str, new C15005b.b() { // from class: com.kwad.sdk.utils.f.1
                @Override // com.kwad.sdk.core.download.p1111a.C15005b.b, com.kwad.sdk.core.download.p1111a.C15005b.a
                public final void onStart() {
                    super.onStart();
                    C14469a.m66755a(adTemplate, str, "com.xiaomi.market", 0, 1);
                }

                @Override // com.kwad.sdk.core.download.p1111a.C15005b.b, com.kwad.sdk.core.download.p1111a.C15005b.a
                public final void onSuccess() {
                    super.onSuccess();
                    AdTemplate adTemplate2 = adTemplate;
                    adTemplate2.mXiaomiAppStoreDetailViewOpen = true;
                    adTemplate2.mClickOpenAppStore = true;
                    C14469a.m66758b(adTemplate2, str, "com.xiaomi.market", 0, 1);
                }

                @Override // com.kwad.sdk.core.download.p1111a.C15005b.b, com.kwad.sdk.core.download.p1111a.C15005b.a
                public final void onError(Throwable th) {
                    super.onError(th);
                    C14469a.m66756a(adTemplate, str, "com.xiaomi.market", 0, 1, C15599by.m71284y(th));
                }
            }) == 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m71338l(Context context, AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        return m71337c(adTemplate, context, C15132a.m68964dd(adInfoM69168eO), C15132a.m68795aE(adInfoM69168eO));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m71337c(AdTemplate adTemplate, Context context, String str, String str2) {
        String str3;
        int i;
        String str4;
        Intent intent;
        String str5;
        Map<String, List<String>> map = bod;
        String str6 = Build.BRAND;
        List<String> arrayList = map.get(str6.toLowerCase());
        if (arrayList == null || arrayList.isEmpty()) {
            arrayList = new ArrayList<>();
            str3 = "";
        } else {
            str3 = arrayList.get(0);
        }
        String str7 = str3;
        if (context == null) {
            return false;
        }
        if (TextUtils.isEmpty(str) && adTemplate != null) {
            C14469a.m66759c(adTemplate, str7, 1, 0);
            return false;
        }
        try {
            if ("samsung".equals(str6)) {
                str = "http://apps.samsung.com/appquery/appDetail.as?appId=" + str2;
            }
            if (adTemplate != null) {
                C14469a.m66755a(adTemplate, str, str7, 1, 0);
            }
            intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
            intent.addFlags(268435456);
        } catch (Throwable th) {
            th = th;
            i = 1;
            str4 = str;
        }
        for (String str8 : arrayList) {
            PackageInfo packageInfo = C15546aa.getPackageInfo(context, str8, 1);
            if (packageInfo != null && (str5 = packageInfo.packageName) != null && str5.equals(str8)) {
                intent.setPackage(str5);
                intent.setFlags(268435456);
                context.startActivity(intent);
                if (adTemplate != null) {
                    adTemplate.mClickOpenAppStore = true;
                    C14469a.m66758b(adTemplate, str, str8, 1, 0);
                }
                return true;
            }
            if (adTemplate != null) {
                C14469a.m66756a(adTemplate, str4, str7, i, 0, C15599by.m71284y(th));
            }
            return false;
        }
        try {
            context.startActivity(intent);
            if (adTemplate != null) {
                adTemplate.mClickOpenAppStore = true;
                C14469a.m66758b(adTemplate, str, str7, 0, 0);
            }
            return true;
        } catch (Throwable th2) {
            th = th2;
            str4 = str;
            i = 0;
        }
    }
}
