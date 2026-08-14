package com.taobao.android.weex_framework.performance;

import android.view.View;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.config.IWeexInjectPerformance;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public interface IWMApmMonitorAdapter {
    void addBiz(String str, Map<String, Object> map);

    void addProperty(String str, Object obj);

    void addStats(String str, double d);

    void onAppear();

    void onDisappear();

    void onEnd();

    void onEvent(String str, Object obj);

    void onRumEnd();

    void onStage(String str, long j);

    void onStart(String str, WeexInstanceImpl weexInstanceImpl);

    void onSubProcedureEvent(String str, String str2);

    void onSubProcedureStage(String str, String str2);

    void onWindowAttached(int i, View view, JSONObject jSONObject, IWeexInjectPerformance iWeexInjectPerformance, IWeexApmCalculateListener iWeexApmCalculateListener);

    void pageApmAddBiz(int i, String str, JSONObject jSONObject);

    void pageApmAddProperty(int i, String str, String str2);

    void pageApmOnStage(int i, String str, long j);

    @Deprecated
    String parseReportUrl(String str);

    void setSubProcedureProperties(String str, String str2, Object obj);

    void setSubProcedureStats(String str, String str2, double d);

    String toProcedureString();
}
