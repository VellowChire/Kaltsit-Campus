package android.taobao.windvane.jsbridge.api;

import android.content.Context;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.extra.performance2.IPerformance;
import android.taobao.windvane.fullspan.SpanWrapper;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.util.FullTraceUtils;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.IFullTrace;
import android.taobao.windvane.webview.IWVWebView;
import android.text.TextUtils;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVFalco extends WVApiPlugin {
    public IPerformance webView;
    public SpanWrapper webviewSpanWrapper;
    public SpanWrapper windvaneSpanWrapper;
    public boolean webviewSpanFinished = false;
    public int stageLimit = 1000;
    public int propertyLimit = 1000;
    public Map<String, SpanWrapper> phaseMap = new HashMap();
    public Map<String, SpanWrapper> stageMap = new HashMap();
    public String pageName = "h5_page";

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        TaoLog.m19e("WVFalco", "execute() called with: action = [" + str + "], params = [" + str2 + "], callback = [" + wVCallBackContext + "]");
        if ("addLog".equals(str)) {
            addLog(str2, wVCallBackContext);
            return true;
        }
        if ("addProperties".equals(str)) {
            addProperty(str2, wVCallBackContext);
            return true;
        }
        if ("startPhase".equals(str)) {
            startSpan(str2, wVCallBackContext, 1);
            return true;
        }
        if ("finishPhase".equals(str)) {
            finishSpan(str2, wVCallBackContext, 1);
            return true;
        }
        if ("startStage".equals(str)) {
            startSpan(str2, wVCallBackContext, 2);
            return true;
        }
        if (!"finishStage".equals(str)) {
            return false;
        }
        finishSpan(str2, wVCallBackContext, 2);
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void initialize(Context context, IWVWebView iWVWebView) {
        super.initialize(context, iWVWebView);
        WVCommonConfig.getInstance();
        if (WVCommonConfig.commonConfig.enableWVFullTrace) {
            if (iWVWebView instanceof IFullTrace) {
                this.windvaneSpanWrapper = ((IFullTrace) iWVWebView).getSpanWrapper();
            }
            if (iWVWebView instanceof IPerformance) {
                this.webView = (IPerformance) iWVWebView;
            }
        }
    }

    public final void startSpan(String str, WVCallBackContext wVCallBackContext, int i) {
        FalcoSpan falcoSpanMakeSpanChildOf;
        String spanId;
        Iterator<String> itKeys;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (i == 1) {
                String strOptString = jSONObject.optString("phaseName");
                SpanWrapper spanWrapper = this.webviewSpanWrapper;
                if (spanWrapper != null) {
                    String str2 = this.pageName;
                    falcoSpanMakeSpanChildOf = FullTraceUtils.makeSpanChildOf(str2, str2, spanWrapper);
                } else {
                    String str3 = this.pageName;
                    FalcoSpan falcoSpanMakeSpanChildOf2 = FullTraceUtils.makeSpanChildOf(str3, str3, this.windvaneSpanWrapper);
                    TaoLog.m19e("WVFalco", "pageName not set,use windvane span to make Span");
                    String cachedUrl = "unknown";
                    IPerformance iPerformance = this.webView;
                    if (iPerformance != null) {
                        cachedUrl = iPerformance.getCachedUrl();
                    }
                    AppMonitor.Alarm.commitFail("WindVane", "WVFalco", cachedUrl, "1", "makeSpan");
                    falcoSpanMakeSpanChildOf = falcoSpanMakeSpanChildOf2;
                }
                if (falcoSpanMakeSpanChildOf == null) {
                    wVCallBackContext.error("fail_reason", "fail to make new span");
                    return;
                } else {
                    falcoSpanMakeSpanChildOf.setOperationName(strOptString);
                    spanId = falcoSpanMakeSpanChildOf.context().toSpanId();
                    this.phaseMap.put(spanId, new SpanWrapper(falcoSpanMakeSpanChildOf));
                }
            } else {
                String strOptString2 = jSONObject.optString("phaseID");
                String strOptString3 = jSONObject.optString("stageName");
                SpanWrapper spanWrapper2 = this.phaseMap.get(strOptString2);
                if (spanWrapper2 == null) {
                    wVCallBackContext.error("fail_reason", "phase doesn't exist");
                    return;
                }
                String str4 = this.pageName;
                falcoSpanMakeSpanChildOf = FullTraceUtils.makeSpanChildOf(str4, str4, spanWrapper2);
                if (falcoSpanMakeSpanChildOf == null) {
                    wVCallBackContext.error("fail_reason", "fail to make new span");
                    return;
                } else {
                    falcoSpanMakeSpanChildOf.setOperationName(strOptString3);
                    spanId = falcoSpanMakeSpanChildOf.context().toSpanId();
                    this.stageMap.put(spanId, new SpanWrapper(falcoSpanMakeSpanChildOf));
                }
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(DXBindingXConstant.PROPERTY);
            if (jSONObjectOptJSONObject != null && (itKeys = jSONObjectOptJSONObject.keys()) != null) {
                while (this.propertyLimit > 0 && itKeys.hasNext()) {
                    String next = itKeys.next();
                    falcoSpanMakeSpanChildOf.setTag(next, jSONObjectOptJSONObject.getString(next));
                    this.propertyLimit--;
                }
            }
            WVResult wVResult = new WVResult();
            if (i == 1) {
                wVResult.addData("phaseID", spanId);
            } else {
                wVResult.addData("stageID", spanId);
            }
            wVCallBackContext.success(wVResult);
        } catch (Throwable th) {
            wVCallBackContext.error("fail_reason", th.toString());
        }
    }

    public final void finishSpan(String str, WVCallBackContext wVCallBackContext, int i) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("errorCode");
            if (i == 1) {
                SpanWrapper spanWrapperRemove = this.phaseMap.remove(jSONObject.optString("phaseID"));
                if (spanWrapperRemove == null) {
                    wVCallBackContext.error("fail_reason", "phase doesn't exist");
                    return;
                }
                finishSpan(strOptString, spanWrapperRemove);
            } else {
                SpanWrapper spanWrapperRemove2 = this.stageMap.remove(jSONObject.optString("stageID"));
                if (spanWrapperRemove2 == null) {
                    wVCallBackContext.error("fail_reason", "stage doesn't exist");
                    return;
                }
                finishSpan(strOptString, spanWrapperRemove2);
            }
            wVCallBackContext.success();
        } catch (Throwable th) {
            wVCallBackContext.error("fail_reason", th.toString());
        }
    }

    public final void finishSpan(String str, SpanWrapper spanWrapper) {
        if (TextUtils.isEmpty(str)) {
            spanWrapper.finish();
        } else {
            spanWrapper.setFailStatus();
            spanWrapper.finish(str);
        }
    }

    public final void addLog(String str, WVCallBackContext wVCallBackContext) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.getJSONObject("log");
            if (jSONObject2 == null) {
                wVCallBackContext.error("fail_reason", "There is no log");
                return;
            }
            SpanWrapper spanWrapper = new SpanWrapper();
            if (findSpan(spanWrapper, wVCallBackContext, jSONObject)) {
                Iterator<String> itKeys = jSONObject2.keys();
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        spanWrapper.releaseLog(next + "  " + jSONObject2.getString(next));
                    }
                }
                wVCallBackContext.success();
            }
        } catch (Throwable th) {
            wVCallBackContext.error("fail_reason", th.toString());
        }
    }

    public final void addProperty(String str, WVCallBackContext wVCallBackContext) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObject2 = jSONObject.getJSONObject(DXBindingXConstant.PROPERTY);
            if (jSONObject2 == null) {
                wVCallBackContext.error("fail_reason", "There is no property");
                return;
            }
            SpanWrapper spanWrapper = new SpanWrapper();
            if (findSpan(spanWrapper, wVCallBackContext, jSONObject)) {
                Iterator<String> itKeys = jSONObject2.keys();
                if (itKeys != null) {
                    while (this.propertyLimit > 0 && itKeys.hasNext()) {
                        String next = itKeys.next();
                        spanWrapper.setCustomTag(next, jSONObject2.getString(next));
                        this.propertyLimit--;
                    }
                }
                wVCallBackContext.success();
            }
        } catch (Throwable th) {
            wVCallBackContext.error("fail_reason", th.toString());
        }
    }

    public final boolean findSpan(SpanWrapper spanWrapper, WVCallBackContext wVCallBackContext, JSONObject jSONObject) {
        String cachedUrl;
        SpanWrapper spanWrapper2 = this.webviewSpanWrapper;
        if (spanWrapper2 != null) {
            spanWrapper.setFalcoSpan(spanWrapper2);
        } else {
            spanWrapper.setFalcoSpan(this.windvaneSpanWrapper);
            TaoLog.m19e("WVFalco", "pageName not set,use windvane span to findSpan");
            IPerformance iPerformance = this.webView;
            if (iPerformance == null) {
                cachedUrl = "unknown";
            } else {
                cachedUrl = iPerformance.getCachedUrl();
            }
            AppMonitor.Alarm.commitFail("WindVane", "WVFalco", cachedUrl, "2", "findSpan");
        }
        String strOptString = jSONObject.optString("phaseID");
        if (!TextUtils.isEmpty(strOptString)) {
            SpanWrapper spanWrapper3 = this.phaseMap.get(strOptString);
            if (spanWrapper3 == null) {
                wVCallBackContext.error("fail_reason", "no such phase");
                return false;
            }
            spanWrapper.setFalcoSpan(spanWrapper3);
        }
        String strOptString2 = jSONObject.optString("stageID");
        if (TextUtils.isEmpty(strOptString2)) {
            return true;
        }
        SpanWrapper spanWrapper4 = this.stageMap.get(strOptString2);
        if (spanWrapper4 == null) {
            wVCallBackContext.error("fail_reason", "no such stage");
            return false;
        }
        spanWrapper.setFalcoSpan(spanWrapper4);
        return true;
    }

    public void setPageName(String str) {
        SpanWrapper spanWrapper;
        WVCommonConfig.getInstance();
        if (WVCommonConfig.commonConfig.enableWVFullTrace && !TextUtils.isEmpty(str)) {
            if (TextUtils.equals("h5_" + str, this.pageName)) {
                return;
            }
            String str2 = "h5_" + str;
            if (!this.webviewSpanFinished && (spanWrapper = this.webviewSpanWrapper) != null) {
                spanWrapper.finish();
            }
            this.pageName = str2;
            TaoLog.m19e("WVFalco", "pageName=" + str2);
            this.webviewSpanWrapper = new SpanWrapper(FullTraceUtils.makeSpanChildOf(str2, str2, this.windvaneSpanWrapper));
            this.webviewSpanFinished = false;
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        SpanWrapper spanWrapper;
        if (this.webviewSpanFinished || (spanWrapper = this.webviewSpanWrapper) == null) {
            return;
        }
        spanWrapper.finish();
        this.webviewSpanFinished = true;
    }
}
