package android.taobao.windvane.jsbridge.api;

import android.content.Context;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.fullspan.SpanWrapper;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.IFullTrace;
import android.taobao.windvane.webview.IWVWebView;
import com.taobao.analysis.p1452v3.FalcoStage;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVFullTrace extends WVApiPlugin {
    public SpanWrapper spanWrapper;
    public int stageLimit = 1000;
    public int propertyLimit = 1000;

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) {
        if ("log".equals(str)) {
            log(str2, wVCallBackContext);
            return true;
        }
        if (TLogEventConst.PARAM_UPLOAD_STAGE.equals(str)) {
            stage(str2, wVCallBackContext);
            return true;
        }
        if (!DXBindingXConstant.PROPERTY.equals(str)) {
            return false;
        }
        property(str2, wVCallBackContext);
        return true;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void initialize(Context context, IWVWebView iWVWebView) {
        super.initialize(context, iWVWebView);
        WVCommonConfig.getInstance();
        if (WVCommonConfig.commonConfig.enableWVFullTrace && (iWVWebView instanceof IFullTrace)) {
            this.spanWrapper = ((IFullTrace) iWVWebView).getSpanWrapper();
        }
    }

    public final void log(String str, WVCallBackContext wVCallBackContext) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys != null && this.spanWrapper != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.spanWrapper.releaseLog(next + TextNode.PADDING_TEXT + jSONObject.getString(next));
                }
            }
            wVCallBackContext.success();
        } catch (Throwable th) {
            wVCallBackContext.error(th.toString());
        }
    }

    public final void stage(String str, WVCallBackContext wVCallBackContext) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys != null && this.spanWrapper != null) {
                while (this.stageLimit > 0 && itKeys.hasNext()) {
                    String next = itKeys.next();
                    FalcoStage falcoStageCustomStage = this.spanWrapper.customStage(next);
                    if (falcoStageCustomStage != null) {
                        Long lValueOf = Long.valueOf(jSONObject.getLong(next));
                        falcoStageCustomStage.start(lValueOf);
                        falcoStageCustomStage.finish(lValueOf);
                    }
                    this.stageLimit--;
                }
            }
            wVCallBackContext.success();
        } catch (Throwable th) {
            wVCallBackContext.error(th.toString());
        }
    }

    public final void property(String str, WVCallBackContext wVCallBackContext) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys != null && this.spanWrapper != null) {
                while (this.propertyLimit > 0 && itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.spanWrapper.setCustomTag(next, jSONObject.getString(next));
                    this.propertyLimit--;
                }
            }
            wVCallBackContext.success();
        } catch (Throwable th) {
            wVCallBackContext.error(th.toString());
        }
    }
}
