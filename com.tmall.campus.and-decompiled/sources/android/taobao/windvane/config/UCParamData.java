package android.taobao.windvane.config;

import android.app.Application;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import com.autonavi.amap.mapcore.AMapEngineUtils;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class UCParamData {
    public String hostUcmVersionsCd;
    public String scCopyToSdcardCd;
    public String scLoadPolicyCd;
    public String scPkgNames;
    public String scStillUpd;
    public String scWaitMilts;
    public String thirtyUcmVersionsCd;
    public static final String[] HOST_APP_PACKAGE_NAMES = {"com.taobao.taobao", "com.youku.phone"};
    public static final String[] HIGH_SECURITY_CLIENT_APP_PACKAGE_NAMES = {"com.taobao.taobao"};
    public static final String[] COMMON_CLIENT_APP_PACKAGE_NAMES = {"com.tmall.wireless", "com.youku.phone", "com.huawei.hwvplayer.youku", "cn.damai"};
    public String u4FocusAutoPopupInputHostList = "";
    public String cdResourceEmbedSurfaceEmbedViewEnableList = "0^^*,map,video,camera,ai-camera,canvas,weex-view";
    public String cdResourceEmbedViewReAttachList = AtomString.ATOM_EXT_map;
    public String ucPageTimerCount = MUSAppMonitor.DownloadErrorCode.DOWNLOAD_ERROR;
    public boolean openGPUWatchDogOptimize = false;
    public List<String> glLostReloadList = new ArrayList();
    public List<String> glLostUnreloadList = new ArrayList();
    public int cachePageNumber = 5;
    public int discardableLimitBytes = AMapEngineUtils.HALF_MAX_P20_WIDTH;
    public boolean discardableReleaseFreeAfterTimeSwitch = false;
    public int discardableReleaseFreeAfterSecond = 60;
    public int discardableReleaseFreeUntilByte = 8388608;
    public boolean discardableReleaseForAllocFailedSwitch = true;
    public int grDiscardableLimitByte = 100663296;
    public int grResourceCacheLimitByte = 100663296;
    public int webglErrorRate = 10;

    public UCParamData(String str) {
        parse(str);
    }

    public void parse(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            TaoLog.m17d("UCParamData", str);
            JSONObject jSONObject = new JSONObject(str);
            this.hostUcmVersionsCd = jSONObject.optString("hostUcmVersionsCd", "");
            this.scLoadPolicyCd = jSONObject.optString("scLoadPolicyCd", needLoadNeedShareCoreApp() ? "sc_lshco" : "");
            this.scCopyToSdcardCd = jSONObject.optString("scCopyToSdcardCd", "true");
            this.thirtyUcmVersionsCd = jSONObject.optString("thirtyUcmVersionsCd", getClientUCMVersionConfig());
            this.scPkgNames = jSONObject.optString("scPkgNames", "com.eg.android.AlipayGphone^^com.taobao.taobao");
            this.scStillUpd = jSONObject.optString("scStillUpd", "true");
            this.scWaitMilts = jSONObject.optString("scWaitMilts", needLoadNeedShareCoreApp() ? "1" : "600000");
            this.u4FocusAutoPopupInputHostList = jSONObject.optString("u4FocusAutoPopupInputHostList", "");
            this.cachePageNumber = jSONObject.optInt("cachePageNumber", this.cachePageNumber);
            this.discardableLimitBytes = jSONObject.optInt("discardableLimitBytes", AMapEngineUtils.HALF_MAX_P20_WIDTH);
            this.discardableReleaseFreeAfterTimeSwitch = jSONObject.optBoolean("discardableReleaseFreeAfterTimeSwitch", false);
            this.discardableReleaseFreeAfterSecond = jSONObject.optInt("discardableReleaseFreeAfterSecond", 60);
            this.discardableReleaseFreeUntilByte = jSONObject.optInt("discardableReleaseFreeUntilByte", 8388608);
            this.discardableReleaseForAllocFailedSwitch = jSONObject.optBoolean("discardableReleaseForAllocFailedSwitch", true);
            this.grDiscardableLimitByte = jSONObject.optInt("grDiscardableLimitByte", 100663296);
            this.grResourceCacheLimitByte = jSONObject.optInt("grResourceCacheLimitByte", 100663296);
            this.cdResourceEmbedSurfaceEmbedViewEnableList = jSONObject.optString("cdResourceEmbedSurfaceEmbedViewEnableList", this.cdResourceEmbedSurfaceEmbedViewEnableList);
            this.cdResourceEmbedViewReAttachList = jSONObject.optString("cdResourceEmbedViewReAttachList", this.cdResourceEmbedViewReAttachList);
            this.ucPageTimerCount = jSONObject.optString("ucPageTimerCount", this.ucPageTimerCount);
            this.openGPUWatchDogOptimize = jSONObject.optBoolean("openGPUWatchDogOptimize", this.openGPUWatchDogOptimize);
            obtainGLLostReloadList(jSONObject);
            obtainGLLostUnreloadList(jSONObject);
            this.webglErrorRate = jSONObject.optInt("webglErrorRate", this.webglErrorRate);
        } catch (Throwable unused) {
            TaoLog.m27w("UCParamData", "failed to parse uc params", str);
        }
    }

    public final void obtainGLLostReloadList(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("glLostReloadArray");
        if (jSONArrayOptJSONArray == null) {
            return;
        }
        if (this.glLostReloadList.size() > 0) {
            this.glLostReloadList.clear();
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            this.glLostReloadList.add(jSONArrayOptJSONArray.optString(i));
        }
    }

    public final void obtainGLLostUnreloadList(JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("glLostUnreloadArray");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            if (this.glLostUnreloadList.size() > 0) {
                this.glLostUnreloadList.clear();
            }
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                this.glLostUnreloadList.add(jSONArrayOptJSONArray.optString(i));
            }
        } catch (Exception e) {
            e.printStackTrace();
            TaoLog.m19e("UCParamData", "obtainGLLostUnreloadList: obtatin unreload url list error!");
        }
    }

    public static boolean includedAppPackageName(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean commonClientApp() {
        Application application = GlobalConfig.context;
        if (application != null) {
            return includedAppPackageName(application.getPackageName(), COMMON_CLIENT_APP_PACKAGE_NAMES);
        }
        return false;
    }

    public static boolean highSecurityClientApp() {
        Application application = GlobalConfig.context;
        if (application != null) {
            return includedAppPackageName(application.getPackageName(), HIGH_SECURITY_CLIENT_APP_PACKAGE_NAMES);
        }
        return false;
    }

    public static String getClientUCMVersionConfig() {
        highSecurityClientApp();
        return "";
    }

    public static boolean needLoadNeedShareCoreApp() {
        return commonClientApp() || highSecurityClientApp();
    }
}
