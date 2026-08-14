package android.taobao.windvane.extra.jsbridge;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.export.webview.IWebViewContext;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.alibaba.ability.callback.IOnCallbackListener;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.env.PerfTracer;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class WVMega extends WVApiPlugin {
    public AbilityHubAdapter adapter;

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void initialize(Context context, IWVWebView iWVWebView) {
        super.initialize(context, iWVWebView);
        if (iWVWebView instanceof WVUCWebView) {
            this.adapter = ((WVUCWebView) iWVWebView).getAbilityHubAdapter();
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("call".equals(str)) {
            return call(str2, wVCallBackContext);
        }
        return true;
    }

    public final boolean call(final String str, final WVCallBackContext wVCallBackContext) {
        String str2 = wVCallBackContext.currentUrlFromAsyncChannel;
        if (TextUtils.isEmpty(str2)) {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                return callOnUIThread(str, wVCallBackContext);
            }
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: android.taobao.windvane.extra.jsbridge.WVMega.1
                @Override // java.lang.Runnable
                public void run() {
                    WVMega.this.callOnUIThread(str, wVCallBackContext);
                }
            });
            return true;
        }
        megaCall(str, wVCallBackContext, str2);
        return true;
    }

    @UiThread
    public final boolean callOnUIThread(String str, WVCallBackContext wVCallBackContext) {
        return megaCall(str, wVCallBackContext, wVCallBackContext.getWebview().getUrl());
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean megaCall(String str, final WVCallBackContext wVCallBackContext, String str2) {
        String customMegaNamespace;
        String customMegaBizId;
        try {
            JSONObject object = JSON.parseObject(str);
            String string = object.getString(MUSMonitor.MODULE_DIM_ABILITY);
            String string2 = object.getString("action");
            JSONObject jSONObject = object.getJSONObject(WeexContainerFragment.KEY_OPTIONS);
            WVMegaBridgeContext wVMegaBridgeContext = wVCallBackContext.wvMegaBridgeContext;
            if (wVMegaBridgeContext != null && wVMegaBridgeContext.getEnableLoggingAPIInvocation()) {
                RVLLog.build(RVLLevel.Info, "Bridge").event("invoke", wVMegaBridgeContext.getCallToken()).parentId(wVMegaBridgeContext.getParentId()).append("name", "WVMega.call").append("params", object).done();
            }
            AbilityContext abilityContext = new AbilityContext();
            IWVWebView webview = wVCallBackContext.getWebview();
            if (webview != null) {
                abilityContext.withUserData("url", str2);
                abilityContext.withUserData("pageId", wVCallBackContext.getPid());
                if (webview instanceof WVUCWebView) {
                    abilityContext.withInvokeView((WVUCWebView) webview);
                    IWebViewContext webViewContext = ((WVUCWebView) webview).getWebViewContext();
                    customMegaNamespace = webViewContext.getCustomMegaNamespace();
                    customMegaBizId = webViewContext.getCustomMegaBizId();
                    PerfTracer tracer = abilityContext.getTracer();
                    if (tracer != null) {
                        tracer.setTag("wvEnableAsyncJSAPIChannel", String.valueOf(webViewContext.getEnableAsyncJSAPIChannel()));
                    }
                } else {
                    customMegaNamespace = null;
                    customMegaBizId = null;
                }
            }
            if (WVCommonConfig.commonConfig.enableChangeBizId) {
                abilityContext.setEnv(CommonUtils.getAbilityEnv(str2, customMegaBizId, customMegaNamespace, this.mContext));
            }
            this.adapter.asyncCall(string, string2, abilityContext, jSONObject, new IOnCallbackListener() { // from class: android.taobao.windvane.extra.jsbridge.WVMega.2
                @Override // com.alibaba.ability.callback.IOnCallbackListener
                public void onCallback(@NonNull ExecuteResult executeResult) {
                    boolean z = executeResult.getMStatusCode() != 99;
                    WVResult wVResult = new WVResult();
                    wVResult.setKeepAlive(z);
                    org.json.JSONObject jSONObject2 = new org.json.JSONObject();
                    try {
                        jSONObject2.put("data", new org.json.JSONObject((Map<?, ?>) executeResult.toFormattedData()));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    wVResult.setData(jSONObject2);
                    wVCallBackContext.onSuccess(wVResult);
                }
            });
            return true;
        } catch (Throwable th) {
            WVResult wVResult = new WVResult();
            try {
                org.json.JSONObject jSONObject2 = new org.json.JSONObject();
                jSONObject2.put("data", (Object) ErrorResult.StandardError.megaException(th.getMessage()).toFormattedData());
                wVResult.setData(jSONObject2);
                wVCallBackContext.error(wVResult);
                return true;
            } catch (JSONException e) {
                e.printStackTrace();
                return true;
            }
        }
    }
}
