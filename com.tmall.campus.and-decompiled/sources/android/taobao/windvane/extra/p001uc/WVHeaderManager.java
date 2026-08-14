package android.taobao.windvane.extra.p001uc;

import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.network.util.Constants;

/* JADX INFO: loaded from: classes.dex */
public class WVHeaderManager {
    public static final String[] W3CHEADERS = {"Accept", "Accept-Charset", "Accept-Encoding", "Accept-Language", "Accept-Ranges", "Authorization", "Cache-Control", "Connection", "Cookie", Constants.Protocol.CONTENT_LENGTH, "Content-Type", "Date", "Expect", "From", "Host", "If-Match", "If-Modified-Since", "If-None-Match", "If-Range", "If-Unmodified-Since", "Max-Forwards", "Pragma", "Proxy-Authorization", "Range", "Referer", "TE", "Upgrade", RequestParamsUtils.USER_AGENT_KEY, "Via", "Warning"};
    public static volatile WVHeaderManager wvHeaderManager = null;
    public List<CustomRequestHeader> registerCustomHeadersList = new ArrayList();

    public static class CustomRequestHeader {
        public Map<String, String> headers;
        public List<String> urls;
    }

    public static WVHeaderManager getInstance() {
        if (wvHeaderManager == null) {
            synchronized (WVHeaderManager.class) {
                try {
                    if (wvHeaderManager == null) {
                        wvHeaderManager = new WVHeaderManager();
                    }
                } finally {
                }
            }
        }
        return wvHeaderManager;
    }

    public synchronized void addCustomRequestHeaderCheck(String str, Map<String, String> map) {
        if (map == null) {
            try {
                TaoLog.m19e("WVHeaderManager", "addHeaderCheck: 待添加的header为空");
            } catch (Throwable th) {
                throw th;
            }
        }
        if (TextUtils.isEmpty(str)) {
            TaoLog.m19e("WVHeaderManager", "addHeaderCheck: url为空!");
            return;
        }
        List<CustomRequestHeader> list = this.registerCustomHeadersList;
        if (list == null || list.isEmpty()) {
            TaoLog.m17d("WVHeaderManager", "addHeaderCheck: 配置的url组为空，不添加任何header");
            return;
        }
        try {
            String strConvertUrl = convertUrl(str);
            for (CustomRequestHeader customRequestHeader : this.registerCustomHeadersList) {
                Iterator<String> it = customRequestHeader.urls.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (strConvertUrl.equals(it.next())) {
                        for (Map.Entry<String, String> entry : customRequestHeader.headers.entrySet()) {
                            if (TextUtils.isEmpty(entry.getKey()) || TextUtils.isEmpty(entry.getValue())) {
                                TaoLog.m19e("WVHeaderManager", "addHeaderCheck: 添加header为空!");
                            } else if (map.containsKey(entry.getKey())) {
                                TaoLog.m19e("WVHeaderManager", "addHeaderCheck: 重复添加header:" + entry.getKey());
                            } else if (isInW3CHeaders(entry.getKey())) {
                                TaoLog.m19e("WVHeaderManager", "addHeaderCheck: 添加W3C已存在的header:" + entry.getKey());
                            } else {
                                map.put(entry.getKey(), entry.getValue());
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            TaoLog.m19e("WVHeaderManager", "addHeaderCheck: 发生异常!");
            e.printStackTrace();
        }
    }

    public static boolean isInW3CHeaders(String str) {
        if (TextUtils.isEmpty(str)) {
            TaoLog.m19e("WVHeaderManager", "isInW3CHeaders: 检测对象为空");
            return false;
        }
        for (String str2 : W3CHEADERS) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public static String convertUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            TaoLog.m19e("WVHeaderManager", "convertUrl: 需转换的url为空!");
            return str;
        }
        int iIndexOf = str.indexOf("://");
        if (iIndexOf != -1) {
            str = str.substring(iIndexOf + 3);
        }
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == '/' || str.charAt(i) == '?' || str.charAt(i) == '#') {
                return str.substring(0, i);
            }
        }
        return str;
    }
}
