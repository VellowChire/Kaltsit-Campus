package com.byazt.p366fi;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p344ef.C7627vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.AdConfig;
import java.util.Map;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.fi.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 987, 16})
public class C7772vf {
    /* JADX INFO: renamed from: vf */
    public static SparseArray<Object> m34258vf(final AdConfig adConfig) {
        if (adConfig == null) {
            return new SparseArray<>();
        }
        C7714t c7714tM33658vf = C7714t.m33658vf();
        c7714tM33658vf.m33667vf(261001, adConfig.getAppId());
        c7714tM33658vf.m33667vf(261002, adConfig.getAppName());
        c7714tM33658vf.m33668vf(261003, adConfig.isPaid());
        c7714tM33658vf.m33667vf(261004, adConfig.getKeywords());
        c7714tM33658vf.m33667vf(261005, adConfig.getData());
        c7714tM33658vf.m33664vf(261006, adConfig.getTitleBarTheme());
        c7714tM33658vf.m33668vf(261007, adConfig.isAllowShowNotify());
        c7714tM33658vf.m33668vf(261008, adConfig.isDebug());
        c7714tM33658vf.m33666vf(261009, adConfig.getDirectDownloadNetworkType());
        c7714tM33658vf.m33668vf(261011, adConfig.isSupportMultiProcess());
        c7714tM33658vf.m33666vf(261012, C7770dt.m34241vf(adConfig.getCustomController()));
        c7714tM33658vf.m33666vf(261013, new Supplier<Integer>() { // from class: com.byazt.fi.vf.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(adConfig.getPluginUpdateConfig());
            }
        });
        c7714tM33658vf.m33666vf(261014, new Supplier<Integer>() { // from class: com.byazt.fi.vf.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(adConfig.getAgeGroup());
            }
        });
        c7714tM33658vf.m33666vf(261015, new Supplier<Integer>() { // from class: com.byazt.fi.vf.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(adConfig.getThemeStatus());
            }
        });
        c7714tM33658vf.m33666vf(261016, adConfig.getMediationConfig() != null ? C7627vf.m33017vf(adConfig.getMediationConfig()) : null);
        c7714tM33658vf.m33668vf(261017, adConfig.isUseMediation());
        c7714tM33658vf.m33666vf(261018, new Supplier<Map<String, Object>>() { // from class: com.byazt.fi.vf.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return adConfig.getInitExtra();
            }
        });
        return c7714tM33658vf.m33661a().sparseArray();
    }
}
