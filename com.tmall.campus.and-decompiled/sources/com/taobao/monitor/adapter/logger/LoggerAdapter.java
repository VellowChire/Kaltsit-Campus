package com.taobao.monitor.adapter.logger;

import android.text.TextUtils;
import com.taobao.android.weex_ability.modules.WXAPMModule;
import com.taobao.monitor.logger.IDataLogger;
import com.taobao.tao.log.TLog;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class LoggerAdapter implements IDataLogger {
    @Override // com.taobao.monitor.logger.IDataLogger
    public void log(String str, String str2, Object... objArr) {
        try {
            TLog.loge(WXAPMModule.NAME, str, format2String(str2, objArr));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final String format2String(String str, Object... objArr) {
        String string;
        if (TextUtils.isEmpty(str) && (objArr == null || objArr.length == 0)) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
        }
        if (objArr != null && objArr.length != 0) {
            for (Object obj : objArr) {
                if (obj != null) {
                    if (obj instanceof Map) {
                        string = map2Json((Map) obj);
                    } else {
                        string = obj.toString();
                    }
                    sb.append("->");
                    sb.append(string);
                }
            }
        }
        return sb.toString();
    }

    public final String map2Json(Map map) {
        return new JSONObject((Map<?, ?>) map).toString();
    }
}
