package com.meishu.sdk.platform;

import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.InterfaceC15970e;
import com.meishu.sdk.platform.csj.CSJSdkPlatform;
import com.meishu.sdk.platform.custom.CustomSdkPlatform;
import com.meishu.sdk.platform.gdt.GDTSdkPlatform;
import com.meishu.sdk.platform.huawei.HWSdkPlatform;
import com.meishu.sdk.platform.p1176bd.BDSdkPlatform;
import com.meishu.sdk.platform.p1177jd.JDSdkPlatform;
import com.meishu.sdk.platform.p1178ks.KSSdkPlatform;
import com.meishu.sdk.platform.p1179ms.C16474e;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class PlatformFactory {
    public static Set<String> ploatforms;

    public static Map<String, InterfaceC15970e> createAll() {
        HashMap map = new HashMap();
        if (AdSdk.adConfig() != null && AdSdk.adConfig().isUseMediation()) {
            if (AdSdk.getGDTVersionName() != null) {
                map.put("GDT", new GDTSdkPlatform());
            }
            if (AdSdk.getCSJVersionName() != null) {
                map.put("CSJ", new CSJSdkPlatform());
            }
            if (AdSdk.getBDVersionName() != null) {
                map.put("BAIDU", new BDSdkPlatform());
            }
            if (AdSdk.getKSVersionName() != null) {
                map.put("KS", new KSSdkPlatform());
            }
            if (AdSdk.getJDVersionName() != null) {
                map.put("JD", new JDSdkPlatform());
            }
            if (AdSdk.getHWVersionName() != null) {
                map.put("HW", new HWSdkPlatform());
            }
        }
        map.put("CUSTOM", new CustomSdkPlatform());
        map.put("MS", new C16474e());
        ploatforms = map.keySet();
        return map;
    }
}
