package android.taobao.windvane.export.network;

import android.taobao.windvane.config.WVServerConfig;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class NetworkUtils {
    public static Map<String, String> fillMissingACAOHeaderValueIfNecessary(String str, Map<String, String> map) {
        return WVServerConfig.isAllowAccess(str) ? fillMissingACAOHeaderValue(map) : map;
    }

    public static Map<String, String> fillMissingACAOHeaderValue(Map<String, String> map) {
        if (map == null) {
            HashMap map2 = new HashMap();
            map2.put("Access-Control-Allow-Origin", AtomString.ATOM__star_);
            return map2;
        }
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            if (key != null && key.length() == 27 && key.equalsIgnoreCase("Access-Control-Allow-Origin")) {
                return map;
            }
        }
        HashMap map3 = new HashMap(map);
        map3.put("Access-Control-Allow-Origin", AtomString.ATOM__star_);
        return map3;
    }
}
