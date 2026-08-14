package com.byazt.p313cv;

import android.text.TextUtils;
import android.util.SparseArray;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.evl.C7714t;
import com.byazt.p545nl.C9154g;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.plugin.Plugin;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.TTPluginListener;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.cv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SECURITYBODY_INCORRECT_DATA_FILE, 16})
public final class C7434vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public static volatile C7434vf f31304vf;

    public static C7434vf instance() {
        if (f31304vf == null) {
            synchronized (C7434vf.class) {
                try {
                    if (f31304vf == null) {
                        f31304vf = new C7434vf();
                    }
                } finally {
                }
            }
        }
        return f31304vf;
    }

    /* JADX INFO: renamed from: vf */
    private Plugin m31346vf(ValueSet valueSet) {
        if (valueSet == null) {
            return null;
        }
        String strStringValue = valueSet.stringValue(0);
        if (TextUtils.isEmpty(strStringValue)) {
            return null;
        }
        return Zeus.getPlugin(strStringValue);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b9  */
    @Override // java.util.function.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object apply(SparseArray<Object> sparseArray) {
        String strM42995vf;
        if (sparseArray == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        int iIntValue = valueSetM33661a.intValue(-99999987);
        if (iIntValue != -99999986) {
            if (iIntValue != 13) {
                if (iIntValue == 109) {
                    m31347vf();
                } else {
                    if (iIntValue != 110) {
                        switch (iIntValue) {
                            case 4:
                                break;
                            case 5:
                                break;
                            case 6:
                                break;
                            case 7:
                                break;
                            case 8:
                                String strStringValue = valueSetM33661a.stringValue(0);
                                if (TextUtils.isEmpty(strStringValue)) {
                                    strM42995vf = "";
                                } else {
                                    strM42995vf = C9154g.m42995vf(strStringValue);
                                    if (TextUtils.isEmpty(strM42995vf)) {
                                        strM42995vf = C9154g.m42983a(strStringValue);
                                    }
                                }
                                if (TextUtils.isEmpty(strM42995vf)) {
                                }
                                break;
                            default:
                                switch (iIntValue) {
                                    case 100:
                                        Zeus.unInstallPlugin(valueSetM33661a.stringValue(0), valueSetM33661a.intValue(1));
                                        break;
                                    case 101:
                                        C9154g.m42993vf(TTAppContextHolder.getContext());
                                        Plugin pluginM31346vf = m31346vf(valueSetM33661a);
                                        if (pluginM31346vf != null) {
                                        }
                                        break;
                                    case 102:
                                        Plugin pluginM31346vf2 = m31346vf(valueSetM33661a);
                                        if (pluginM31346vf2 != null) {
                                        }
                                        break;
                                    case 103:
                                        Plugin pluginM31346vf3 = m31346vf(valueSetM33661a);
                                        if (pluginM31346vf3 != null) {
                                        }
                                        break;
                                    case 106:
                                        TTPluginListener tTPluginListener = (TTPluginListener) valueSetM33661a.objectValue(0, TTPluginListener.class);
                                        if (tTPluginListener != null) {
                                            C9154g.m42993vf(TTAppContextHolder.getContext()).m43005a(tTPluginListener);
                                        }
                                        break;
                                }
                                break;
                        }
                        return null;
                    }
                    Plugin pluginM31346vf4 = m31346vf(valueSetM33661a);
                    if (pluginM31346vf4 != null) {
                        return pluginM31346vf4.getInstalledVersionCodes();
                    }
                }
                return null;
            }
            Plugin pluginM31346vf5 = m31346vf(valueSetM33661a);
            if (pluginM31346vf5 != null) {
                return pluginM31346vf5.getJsonConfig();
            }
        }
        return C7714t.m33658vf().m33664vf(10000, 4).m33661a().sparseArray();
    }

    /* JADX INFO: renamed from: vf */
    private void m31347vf() {
        if (Zeus.hasInit()) {
            return;
        }
        C9154g.m42993vf(TTAppContextHolder.getContext());
    }
}
