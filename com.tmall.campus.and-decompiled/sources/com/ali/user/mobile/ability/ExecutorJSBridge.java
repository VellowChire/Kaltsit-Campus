package com.ali.user.mobile.ability;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.ali.user.mobile.ability.excutor.Executor;
import com.ali.user.mobile.ability.excutor.ExecutorCenter;
import com.ali.user.mobile.ability.excutor.ExecutorContext;
import com.ali.user.mobile.ability.excutor.ExecutorParams;
import com.ali.user.mobile.ability.excutor.ExecutorResult;
import com.ali.user.mobile.callback.DataCallback;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ExecutorJSBridge extends WVApiPlugin {
    public static void register() {
        try {
            WVPluginManager.registerPlugin("aluExecutorJSBridge", ExecutorJSBridge.class);
        } catch (Exception unused) {
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void initialize(Context context, IWVWebView iWVWebView) {
        super.initialize(context, iWVWebView);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, @NonNull final WVCallBackContext wVCallBackContext) {
        if (!IMUSWeexWatchAdapter.RECORD_EXECUTE.equals(str)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            String strOptString = jSONObject.optString("name");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
            if (TextUtils.isEmpty(strOptString)) {
                setResultParamError(wVCallBackContext);
            } else {
                Executor executorFindExecutor = ExecutorCenter.getInstance().findExecutor(strOptString);
                if (executorFindExecutor != null) {
                    executorFindExecutor.execute(new ExecutorContext.ExcutorContextBuilder().context(this.mContext).params((ExecutorParams) JSON.parseObject(jSONObjectOptJSONObject.toString(), executorFindExecutor.paramClass())).build(), new DataCallback<ExecutorResult>() { // from class: com.ali.user.mobile.ability.ExecutorJSBridge.1
                        @Override // com.ali.user.mobile.callback.DataCallback
                        public void result(ExecutorResult executorResult) {
                            if (executorResult.success) {
                                WVResult wVResult = new WVResult();
                                Map<String, Object> map = executorResult.bizInfo;
                                if (map != null) {
                                    for (String str3 : map.keySet()) {
                                        wVResult.addData(str3, executorResult.bizInfo.get(str3));
                                    }
                                }
                                wVCallBackContext.success(wVResult);
                                return;
                            }
                            WVResult wVResult2 = new WVResult();
                            wVResult2.addData("code", Integer.valueOf(executorResult.code));
                            wVResult2.addData("msg", executorResult.msg);
                            Map<String, Object> map2 = executorResult.bizInfo;
                            if (map2 != null) {
                                for (String str4 : map2.keySet()) {
                                    wVResult2.addData(str4, executorResult.bizInfo.get(str4));
                                }
                            }
                            wVCallBackContext.error(wVResult2);
                        }
                    });
                } else {
                    wVCallBackContext.error("NO_EXECUTOR_ERROR");
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            setResultFail(wVCallBackContext);
        }
        return true;
    }

    private void setResultFail(WVCallBackContext wVCallBackContext) {
        wVCallBackContext.error(WVResult.RET_FAIL);
    }

    private void setResultParamError(WVCallBackContext wVCallBackContext) {
        wVCallBackContext.error(WVResult.RET_PARAM_ERR);
    }
}
