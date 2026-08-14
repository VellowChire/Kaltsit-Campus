package com.taobao.themis.kernel.monitor;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.adapter.IMonitorAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.logger.TMSRemoteLogger;
import com.taobao.themis.kernel.logger.TMSRemoteLoggerKt;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.utils.CommonExtKt;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class LaunchMonitorData {
    public String errorCode;
    public String errorMessage;
    public boolean hasError = false;
    public final Map<String, String> stageMap = new ConcurrentHashMap();
    public final Map<String, String> dataMap = new ConcurrentHashMap();
    public volatile boolean hasCommit = false;

    public void addPoint(String str) {
        addPoint(str, System.currentTimeMillis() + "");
    }

    public void addPoint(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.stageMap.put(str, str2);
    }

    @NonNull
    public boolean containsStagePoint(String str) {
        Map<String, String> map = this.stageMap;
        if (map == null) {
            return false;
        }
        return map.containsKey(str);
    }

    @Nullable
    public String getStagePoint(String str) {
        Map<String, String> map = this.stageMap;
        if (map == null) {
            return null;
        }
        return map.get(str);
    }

    public void addExtra(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.dataMap.put(str, str2);
    }

    public String getExtra(String str) {
        return this.dataMap.get(str);
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public void commit(@NonNull TMSInstance tMSInstance) {
        if (this.hasCommit) {
            return;
        }
        this.hasCommit = true;
        JSONObject commonDimensions = TMSMonitorUtils.getCommonDimensions(tMSInstance);
        commonDimensions.putAll(this.stageMap);
        commonDimensions.putAll(this.dataMap);
        if (!TextUtils.isEmpty(this.errorCode)) {
            this.hasError = true;
        }
        commonDimensions.put("hasError", (Object) Boolean.valueOf(this.hasError));
        commonDimensions.put("errorCode", (Object) this.errorCode);
        commonDimensions.put(MediationConstant.KEY_ERROR_MSG, (Object) this.errorMessage);
        if (CommonExtKt.isDebugMode()) {
            TMSRemoteLogger.m78617i("Themis/Monitor", "ON_COMMIT_LAUNCH", TMSRemoteLoggerKt.getLogTraceId(tMSInstance), TMSRemoteLoggerKt.getLogTraceId(tMSInstance) + "_monitor", commonDimensions);
        }
        try {
            ((IMonitorAdapter) TMSAdapterManager.getNotNull(IMonitorAdapter.class)).trackStat("Themis", "Launch", commonDimensions, new JSONObject());
            TMSLogger.m78603e("TMSLaunchMonitor", "TMS Launch monitor commit: " + commonDimensions.toJSONString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
