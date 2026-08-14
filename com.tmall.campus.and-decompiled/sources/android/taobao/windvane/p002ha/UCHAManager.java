package android.taobao.windvane.p002ha;

import android.annotation.SuppressLint;
import android.os.Message;
import android.taobao.windvane.WVPerformanceManager;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.UCHASettings;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.ValueCallback;
import com.p1574uc.webview.export.extension.WpkUtils;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi"})
public class UCHAManager implements ValueCallback<Pair<Message, Message>> {
    public static UCHAManager INSTANCE;
    public List<String> mMemoryLogType = Arrays.asList("mapsgrp", "jsobjheap", "jsexalloc", "gltex");

    public static UCHAManager getInstance() {
        if (INSTANCE == null) {
            synchronized (UCHAManager.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = new UCHAManager();
                    }
                } finally {
                }
            }
        }
        return INSTANCE;
    }

    public void initHAParam(UCHASettings uCHASettings) {
        try {
            if (WVPerformanceManager.getInstance().getConfig().isOpenHA() && uCHASettings != null) {
                HashMap map = new HashMap();
                map.put(AtomString.ATOM_EXT_context, GlobalConfig.context.getApplicationContext());
                map.put("appid", uCHASettings.appid);
                map.put("app_secret", uCHASettings.appSecret);
                map.put("log_upload_mode", Integer.valueOf(uCHASettings.logUploadMode));
                map.put("config_update_mode", Integer.valueOf(uCHASettings.configUpdateMode));
                map.put("debug", Boolean.valueOf(uCHASettings.debug));
                WpkUtils.initWpk(map);
                if (uCHASettings.logUploadMode == 1) {
                    initCallBack();
                }
                if (uCHASettings.configUpdateMode == 1) {
                    setPubOption();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public final void initCallBack() {
        HashMap map = new HashMap();
        map.put("log_upload_callback", this);
        WpkUtils.setWpkCallback(map);
    }

    public final void setPubOption() {
        HashMap map = new HashMap();
        map.put("bver", GlobalConfig.getInstance().getAppVersion());
        WpkUtils.setWpkCommonCustomFields(map);
        try {
            WpkUtils.setWpkConfigs(new JSONObject(getConfigsFromSomeWhere(GlobalConfig.getInstance().getConfigRates())));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ca A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cb  */
    @Override // android.webkit.ValueCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onReceiveValue(Pair<Message, Message> pair) {
        int i;
        boolean z;
        Map map = (Map) ((Message) pair.first).obj;
        String str = (String) map.get("log_type");
        String str2 = (String) map.get("log_data");
        String str3 = (String) map.get("link_key");
        String str4 = (String) map.get("link_id");
        if (TextUtils.isEmpty(str) || TextUtils.equals("pvuv", str)) {
            return;
        }
        if (!TextUtils.equals("bkpg", str3)) {
            if (TextUtils.equals("harLog", str)) {
                i = 1;
                z = true;
            } else if (TextUtils.equals("jssdkidx", str)) {
                i = 2;
            } else if (this.mMemoryLogType.contains(str)) {
                i = 3;
            } else {
                i = -1;
                z = false;
            }
            if (!z) {
                TaoLog.m19e("UCHA", "collect log, type:[" + str + "]; linkID:[" + str4 + "]; logData:[" + str2 + "]");
            } else {
                TaoLog.m22i("UCHA", "need not collect log, type:[" + str + "]; linkID:[" + str4 + "];logData:[" + str2 + "]");
            }
            if (WVPerformanceManager.getInstance().getConfig().closeUCHA()) {
                if (i == 2) {
                    WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
                    boolean z2 = ((double) wVCommonConfigData.ucParam.webglErrorRate) >= Math.random() * 100.0d;
                    TaoLog.m22i("UCHA", "webgl error report with " + wVCommonConfigData.ucParam.webglErrorRate + "% sample rate");
                    z = z2;
                }
                if (z) {
                    UCHAReporter.getInstance().set(str2, i, str4);
                    return;
                }
                return;
            }
            return;
        }
        i = 0;
        z = true;
        if (!z) {
        }
        if (WVPerformanceManager.getInstance().getConfig().closeUCHA()) {
        }
    }

    public void initApmCallback(String str, String str2) {
        if (WVPerformanceManager.getInstance().getConfig().isOpenHA()) {
            UCHAReporter.getInstance().reset(str, str2);
        }
    }

    public final String getConfigsFromSomeWhere(UCHASettings.ConfigRate configRate) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cver", 1);
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("u4_collect_url_query", configRate.u4CollectUrlQuery);
            jSONObject3.put("u4_collect_url_ref", configRate.u4CollectUrlRef);
            jSONObject3.put("u4_bkpg_sampling_rate", configRate.u4BkpgSamplingRate);
            jSONObject3.put("u4_t1t3detail_sampling_rate", configRate.u4T1t3detailSamplingRate);
            jSONObject3.put("u4_resloadfail_sampling_rate", configRate.u4ResloadfailSamplingRate);
            jSONObject3.put("u4_xhr_sampling_rate", configRate.u4XhrSamplingRate);
            jSONObject3.put("u4_jserr_sampling_rate", configRate.u4JserrSamplingRate);
            jSONObject3.put("u4_har_sampling_rate", configRate.u4HarSamplingRate);
            jSONObject3.put("u4_interaction_js_error_sampling_rate", configRate.u4InteractionJsErrorSamplingRate);
            jSONObject3.put("u4_webgl_error_state_api_sampling_rate", configRate.u4WebglErrorStateApiSamplingRate);
            jSONObject3.put("u4_maps_groups_sampling_rate", configRate.u4MapsGroupsSamplingRate);
            jSONObject3.put("u4_maps_groups_tpupload_define", configRate.u4MapsGroupsTpuploadDefine);
            jSONObject3.put("u4_maps_groups_max_script_memory", configRate.u4MapsGroupsMaxScriptMemory);
            jSONObject3.put("u4_maps_groups_max_gl_memory", configRate.u4MapsGroupsMaxGlMemory);
            jSONObject3.put("u4_uc_large_alloc_size", configRate.u4UcLargeAllocSize);
            jSONObject2.put("common", jSONObject3);
            jSONObject.put(WeexContainerFragment.KEY_CONFIG, jSONObject2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }
}
