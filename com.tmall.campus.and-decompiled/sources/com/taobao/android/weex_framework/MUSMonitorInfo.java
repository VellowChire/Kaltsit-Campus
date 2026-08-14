package com.taobao.android.weex_framework;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_framework.MUSInstanceConfig;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.MUSLog;

/* JADX INFO: loaded from: classes6.dex */
public class MUSMonitorInfo {
    private volatile String mActivityInfo;
    private volatile String mBundleUrl;
    private volatile String mByteCode;
    private volatile int mInstanceId;
    private volatile boolean mIsPreBuild;
    private volatile boolean mLocalReplace;
    private volatile String mPageName;
    private volatile String mScriptUrl;
    private volatile String mTItemType;
    private volatile MUSInstanceConfig.MUSRenderType renderType;

    public MUSMonitorInfo() {
    }

    public MUSMonitorInfo(String str, String str2) {
        this.mBundleUrl = str;
        this.mScriptUrl = str2;
    }

    public MUSMonitorInfo(String str, String str2, String str3) {
        this.mBundleUrl = str;
        this.mScriptUrl = str2;
        this.mPageName = str3;
    }

    public MUSMonitorInfo(String str, String str2, String str3, String str4) {
        this.mBundleUrl = str;
        this.mPageName = str2;
        this.mTItemType = str3;
        this.mScriptUrl = str4;
    }

    public MUSMonitorInfo(@Nullable MUSMonitorInfo mUSMonitorInfo, String str, String str2) {
        this.mBundleUrl = mUSMonitorInfo != null ? mUSMonitorInfo.mBundleUrl : "";
        this.mPageName = mUSMonitorInfo != null ? mUSMonitorInfo.mPageName : "";
        this.mInstanceId = mUSMonitorInfo != null ? mUSMonitorInfo.getInstanceId() : 0;
        this.mTItemType = str2;
        this.mScriptUrl = str;
    }

    public MUSInstanceConfig.MUSRenderType getRenderType() {
        return this.renderType;
    }

    public void setRenderType(MUSInstanceConfig.MUSRenderType mUSRenderType) {
        this.renderType = mUSRenderType;
    }

    public void setInstanceId(int i) {
        this.mInstanceId = i;
    }

    public int getInstanceId() {
        return this.mInstanceId;
    }

    public boolean isLocalReplace() {
        return this.mLocalReplace;
    }

    public void setLocalReplace(boolean z) {
        this.mLocalReplace = z;
    }

    public void setPreBuild(boolean z) {
        this.mIsPreBuild = z;
    }

    public boolean isPreBuild() {
        return this.mIsPreBuild;
    }

    public String getBundleUrl() {
        return this.mBundleUrl;
    }

    public void setBundleUrl(String str) {
        this.mBundleUrl = str;
    }

    public String getPageName() {
        return this.mPageName;
    }

    public void setPageName(String str) {
        this.mPageName = str;
    }

    public String getTItemType() {
        if (this.mIsPreBuild) {
            if (this.mTItemType == null) {
                return null;
            }
            return this.mTItemType + "/prebuild";
        }
        return this.mTItemType;
    }

    public String getRawTItemType() {
        return this.mTItemType;
    }

    public void setTItemType(String str) {
        this.mTItemType = str;
    }

    public String getScriptUrl() {
        if (this.mIsPreBuild) {
            if (this.mTItemType == null) {
                return null;
            }
            return "prebuild://" + this.mTItemType;
        }
        return this.mScriptUrl;
    }

    public String getRawScriptUrl() {
        return this.mScriptUrl;
    }

    public void setScriptUrl(String str) {
        try {
            this.mScriptUrl = Uri.parse(str).buildUpon().clearQuery().build().toString();
        } catch (Throwable unused) {
            MUSLog.m78533w(MUSAppMonitor.LOG_TAG);
            this.mScriptUrl = str;
        }
    }

    public String getByteCode() {
        return this.mByteCode;
    }

    public void setByteCode(String str) {
        this.mByteCode = str;
    }

    public String getMuiseSDkVersion() {
        return BuildConfig.VERSION_NAME_VALUE;
    }

    public String getAliMuiseSDkVersion() {
        try {
            return MUSEnvironment.getConfig("sdk", MUSConfig.ALIMUS_VERSION);
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return "[ERR_GET]";
        }
    }

    public String getActivityInfo() {
        return this.mActivityInfo;
    }

    public void setActivityInfo(String str) {
        this.mActivityInfo = str;
    }

    private String getValueOfBuildConfig(String str, String str2) {
        try {
            return Class.forName(str).getDeclaredField(str2).get(null).toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return "[NOT_EXIST]";
        }
    }

    public JSONObject generateArgs() {
        return generateArgs(false);
    }

    public JSONObject generateArgs(boolean z) {
        JSONObject jSONObject = new JSONObject();
        String bundleUrl = getBundleUrl();
        String pageName = getPageName();
        String rawTItemType = z ? getRawTItemType() : getTItemType();
        String rawScriptUrl = z ? getRawScriptUrl() : getScriptUrl();
        String byteCode = getByteCode();
        String sVersion = getSVersion();
        String muiseSDkVersion = getMuiseSDkVersion();
        String aliMuiseSDkVersion = getAliMuiseSDkVersion();
        if (!TextUtils.isEmpty(bundleUrl)) {
            jSONObject.put(MUSAppMonitor.BUNDLE_URL, (Object) bundleUrl);
        }
        if (pageName != null) {
            jSONObject.put(MUSAppMonitor.PAGE_NAME, (Object) pageName);
        }
        if (rawTItemType != null) {
            jSONObject.put(MUSAppMonitor.T_ITEM_TYPE, (Object) rawTItemType);
        }
        if (!TextUtils.isEmpty(rawScriptUrl)) {
            jSONObject.put(MUSAppMonitor.SCRIPT_URL, (Object) rawScriptUrl);
        }
        if (byteCode != null) {
            jSONObject.put(MUSAppMonitor.BYTECODE, (Object) byteCode);
        }
        if (!TextUtils.isEmpty(sVersion)) {
            jSONObject.put(MUSAppMonitor.SVERSION, (Object) sVersion);
        }
        if (muiseSDkVersion != null) {
            jSONObject.put(MUSAppMonitor.MUISE_SDK_VERSION, (Object) muiseSDkVersion);
        }
        if (aliMuiseSDkVersion != null) {
            jSONObject.put(MUSAppMonitor.ALIMUISE_SDK_VERSION, (Object) aliMuiseSDkVersion);
        }
        return jSONObject;
    }

    public String getSVersion() {
        try {
            return MUSEnvironment.getConfig("app", "serverVersion");
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return "[ERR_GET]";
        }
    }
}
