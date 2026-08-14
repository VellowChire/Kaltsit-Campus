package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.byazt.mrm.C8985t;
import com.byazt.p335du.AbstractC7564vf;
import com.byazt.p335du.C7562i;
import com.byazt.p335du.C7565w;
import com.byazt.p545nl.C9153fo;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.IMediationManager;
import com.bytedance.sdk.openadsdk.mediation.MediationManagerVisitor;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 606})
public final class TTAdSdk {
    public static final String BRANCH = "";
    public static final String BUILT_IN_PLUGIN_NAME = "com.byted.pangle";
    public static final String C_H = "1eef38c92a";
    public static final int EXT_API_VERSION_CODE = 1000;
    public static final boolean INCLUDE_LIVE = true;
    public static final boolean IS_BOOST = true;
    public static final boolean IS_P = false;
    public static final String LIVE_PLUGIN_PACKAGE_NAME = "com.byted.live.lite";
    public static final boolean ONLY_API = false;
    public static final boolean PC_BOOST_ABI = true;
    public static final String PLUGIN_ADAPTER_PACKAGE_NAME = "com.byted.mixed";
    public static final int SDK_VERSION_CODE = 7611;
    public static final String SDK_VERSION_NAME = "7.6.1.1";
    public static final String S_C = "main";

    /* JADX INFO: renamed from: vf */
    private static volatile TTAdConfig f52024vf;

    public interface Callback extends InitCallback {
    }

    @Deprecated
    public interface InitCallback {
        void fail(int i, String str);

        void success();
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.TTAdSdk$vf */
    @InterfaceC10114vf(m49241vf = {0, 94, 95, 96, GLMapStaticValue.MAP_PARAMETERNAME_CLEAR_INDOORBUILDING_LAST})
    public static final class C11435vf {

        /* JADX INFO: renamed from: vf */
        private static final AbstractC7564vf f52025vf = new C9153fo();
    }

    @Deprecated
    public static boolean isInitSuccess() {
        return C11435vf.f52025vf.mo32312a();
    }

    public static boolean isSdkReady() {
        return C11435vf.f52025vf.mo32312a();
    }

    public static boolean init(Context context, TTAdConfig tTAdConfig) {
        Map<String, Object> initExtra;
        C9390c.m44360vf(context);
        if (tTAdConfig != null && (initExtra = tTAdConfig.getInitExtra()) != null) {
            initExtra.put("csj_c_i_ts", Long.valueOf(SystemClock.elapsedRealtime()));
        }
        f52024vf = tTAdConfig;
        m55444vf(context, f52024vf);
        return true;
    }

    public static void start(Callback callback) {
        m55445vf(f52024vf, "TTAdConfig is null, please exec TTAdSdk.init before TTAdSdk.start.");
        C11435vf.f52025vf.m32317vf(TTAppContextHolder.getContext(), f52024vf, callback);
    }

    /* JADX INFO: renamed from: vf */
    private static void m55444vf(Context context, TTAdConfig tTAdConfig) {
        if (tTAdConfig != null && tTAdConfig.isDebug()) {
            C7565w.m32360vf();
        }
        m55445vf(context, "Context is null, please check.");
        m55445vf(tTAdConfig, "TTAdConfig is null, please check.");
        TTAppContextHolder.setContext(context);
        updateConfigAuth(tTAdConfig);
    }

    public static TTAdManager getAdManager() {
        return C11435vf.f52025vf.mo32315t();
    }

    public static IMediationManager getMediationManager() {
        return MediationManagerVisitor.getInstance().getMediationManager();
    }

    public static boolean isOpenMediationMap() {
        TTAdManager adManager = getAdManager();
        if (adManager == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putString("extra_name", "use_mediation_map");
        Map map = (Map) adManager.getExtra(Map.class, bundle);
        if (map == null || !(map.get("use_mediation_map") instanceof Boolean)) {
            return false;
        }
        return ((Boolean) map.get("use_mediation_map")).booleanValue();
    }

    public static void updateAdConfig(TTAdConfig tTAdConfig) {
        AbstractC7564vf.t tVarMo32315t;
        if (C7562i.m32307vf() || tTAdConfig == null || (tVarMo32315t = C11435vf.f52025vf.mo32315t()) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(tTAdConfig.getData())) {
            bundle.putString("extra_data", tTAdConfig.getData());
        }
        if (!TextUtils.isEmpty(tTAdConfig.getKeywords())) {
            bundle.putString("keywords", tTAdConfig.getKeywords());
        }
        if (!bundle.keySet().isEmpty()) {
            tVarMo32315t.getExtra(SparseArray.class, bundle);
        }
        IMediationManager mediationManager = getMediationManager();
        if (mediationManager != null) {
            if (tTAdConfig.getCustomController() != null) {
                mediationManager.updatePrivacyConfig(tTAdConfig.getCustomController());
            }
            Map<String, Object> initExtra = tTAdConfig.getInitExtra();
            if (initExtra == null || initExtra.isEmpty()) {
                return;
            }
            mediationManager.updateLocalExtra(tTAdConfig.getInitExtra());
        }
    }

    public static void updateConfigAuth(TTAdConfig tTAdConfig) {
        Map<String, Object> initExtra;
        if (C7562i.m32307vf() || tTAdConfig == null || (initExtra = tTAdConfig.getInitExtra()) == null) {
            return;
        }
        Object obj = initExtra.get(TTAdConstant.KEY_INIT_FOR_LIVE);
        if (obj instanceof Map) {
            C8985t.instance().setLiveInitExtra((Map) obj);
        }
    }

    public static View getEcMallBackUpView() {
        AbstractC7564vf.t tVarMo32315t = C11435vf.f52025vf.mo32315t();
        if (tVarMo32315t == null) {
            return null;
        }
        return (View) tVarMo32315t.getExtra(View.class, null);
    }

    public static void updatePaid(boolean z) {
        AbstractC7564vf.t tVarMo32315t = C11435vf.f52025vf.mo32315t();
        if (tVarMo32315t == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_paid", z);
        if (bundle.keySet().isEmpty()) {
            return;
        }
        tVarMo32315t.getExtra(SparseArray.class, bundle);
    }

    /* JADX INFO: renamed from: vf */
    private static void m55445vf(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }
}
