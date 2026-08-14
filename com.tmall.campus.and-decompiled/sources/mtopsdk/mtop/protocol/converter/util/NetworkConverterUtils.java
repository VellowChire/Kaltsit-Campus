package mtopsdk.mtop.protocol.converter.util;

import java.net.URL;
import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: classes8.dex */
public class NetworkConverterUtils {
    private static final String TAG = "mtopsdk.NetworkConverterUtils";

    public static URL initUrl(String str, Map<String, String> map) {
        if (StringUtils.isBlank(str)) {
            TBSdkLog.m86610e(TAG, "[initUrl]baseUrl is blank,initUrl error");
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder(str);
            if (map != null) {
                String strCreateParamQueryStr = createParamQueryStr(map, SymbolExpUtil.CHARSET_UTF8);
                if (StringUtils.isNotBlank(strCreateParamQueryStr) && !str.contains("?")) {
                    sb.append("?");
                    sb.append(strCreateParamQueryStr);
                }
            }
            return new URL(sb.toString());
        } catch (Exception e) {
            TBSdkLog.m86613e(TAG, "[initUrl] build fullUrl error", e);
            return null;
        }
    }

    public static String createParamQueryStr(Map<String, String> map, String str) {
        if (map == null) {
            return null;
        }
        if (StringUtils.isBlank(str)) {
            str = SymbolExpUtil.CHARSET_UTF8;
        }
        StringBuilder sb = new StringBuilder(64);
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            try {
                String strEncode = next.getKey() != null ? URLEncoder.encode(next.getKey(), str) : null;
                String strEncode2 = next.getValue() != null ? URLEncoder.encode(next.getValue(), str) : null;
                sb.append(strEncode);
                sb.append("=");
                sb.append((Object) strEncode2);
                if (it.hasNext()) {
                    sb.append("&");
                }
            } catch (Throwable th) {
                TBSdkLog.m86610e(TAG, "[createParamQueryStr]getQueryStr error ---" + th.toString());
            }
        }
        return sb.toString();
    }
}
