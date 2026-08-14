package android.taobao.windvane.p002ha;

import android.taobao.windvane.config.GlobalConfig;
import com.alibaba.p035ha.bizerrorreporter.BizErrorReporter;
import com.alibaba.p035ha.bizerrorreporter.module.AggregationType;
import com.alibaba.p035ha.bizerrorreporter.module.BizErrorModule;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVHAManager {
    public static void commitData(String str, String str2, String str3, String str4, HashMap<String, String> map) {
        BizErrorModule bizErrorModule = new BizErrorModule();
        bizErrorModule.aggregationType = AggregationType.CONTENT;
        bizErrorModule.businessType = str;
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            try {
                jSONObject.put(entry.getKey(), entry.getValue());
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        bizErrorModule.exceptionDetail = jSONObject.toString();
        bizErrorModule.exceptionCode = str2;
        bizErrorModule.exceptionArg1 = str3;
        bizErrorModule.exceptionArg2 = str4;
        BizErrorReporter.getInstance().send(GlobalConfig.context, bizErrorModule);
    }

    public static void reportJSError(String str, String str2, String str3, String str4, String str5, String str6) {
        BizErrorModule bizErrorModule = new BizErrorModule();
        bizErrorModule.aggregationType = AggregationType.CONTENT;
        bizErrorModule.exceptionCode = str2;
        bizErrorModule.businessType = str;
        bizErrorModule.exceptionDetail = str3;
        if (str4 == null) {
            bizErrorModule.exceptionArg1 = "Script error";
        } else {
            bizErrorModule.exceptionArg1 = str4;
        }
        bizErrorModule.exceptionArg2 = "line: " + str5;
        bizErrorModule.exceptionArg3 = str6;
        BizErrorReporter.getInstance().send(GlobalConfig.context, bizErrorModule);
    }
}
