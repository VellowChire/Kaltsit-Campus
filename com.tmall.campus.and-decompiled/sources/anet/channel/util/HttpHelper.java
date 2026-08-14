package anet.channel.util;

import android.text.TextUtils;
import anet.channel.request.Request;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.network.util.Constants;

/* JADX INFO: loaded from: classes.dex */
public class HttpHelper {
    public static Map<String, List<String>> cloneMap(Map<String, List<String>> map) {
        if (map == null) {
            return null;
        }
        if (map.isEmpty()) {
            return Collections.EMPTY_MAP;
        }
        HashMap map2 = new HashMap(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            map2.put(entry.getKey(), new ArrayList(entry.getValue()));
        }
        return map2;
    }

    public static List<String> getHeaderFieldByKey(Map<String, List<String>> map, String str) {
        if (map != null && !map.isEmpty() && !TextUtils.isEmpty(str)) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                if (str.equalsIgnoreCase(entry.getKey())) {
                    return entry.getValue();
                }
            }
        }
        return null;
    }

    public static String getSingleHeaderFieldByKey(Map<String, List<String>> map, String str) {
        List<String> headerFieldByKey = getHeaderFieldByKey(map, str);
        if (headerFieldByKey == null || headerFieldByKey.isEmpty()) {
            return null;
        }
        return headerFieldByKey.get(0);
    }

    public static void removeHeaderFiledByKey(Map<String, List<String>> map, String str) {
        String next;
        if (str == null) {
            return;
        }
        Iterator<String> it = map.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (str.equalsIgnoreCase(next)) {
                    break;
                }
            }
        }
        if (next != null) {
            map.remove(next);
        }
    }

    public static boolean checkRedirect(Request request, int i) {
        return request.isRedirectEnable() && i >= 300 && i < 400 && i != 304 && request.getRedirectTimes() < 10;
    }

    public static int parseContentLength(Map<String, List<String>> map) {
        try {
            return Integer.parseInt(getSingleHeaderFieldByKey(map, Constants.Protocol.CONTENT_LENGTH));
        } catch (Exception unused) {
            return 0;
        }
    }

    public static long parseServerRT(Map<String, List<String>> map, int i) {
        List<String> list;
        try {
            if (i == 1) {
                list = map.get(HttpHeaderConstant.SERVER_RT);
            } else {
                list = i == 2 ? map.get(HttpHeaderConstant.SERVER_BRT) : null;
            }
            if (list == null || list.isEmpty()) {
                return 0L;
            }
            return Long.parseLong(list.get(0));
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    public static String parseEagleId(Map<String, List<String>> map) {
        String singleHeaderFieldByKey = getSingleHeaderFieldByKey(map, HttpHeaderConstant.EAGLE_TRACE_ID);
        if (singleHeaderFieldByKey == null || singleHeaderFieldByKey.isEmpty()) {
            singleHeaderFieldByKey = getSingleHeaderFieldByKey(map, "x-eagleeye-id");
        }
        return (singleHeaderFieldByKey == null || singleHeaderFieldByKey.isEmpty()) ? getSingleHeaderFieldByKey(map, "eagleid") : singleHeaderFieldByKey;
    }

    public static int parseStatusCode(Map<String, List<String>> map) {
        try {
            List<String> list = map.get(":status");
            if (list != null && !list.isEmpty()) {
                return Integer.parseInt(list.get(0));
            }
        } catch (NumberFormatException unused) {
        }
        return 0;
    }

    public static String trySolveFileExtFromUrlPath(String str) {
        int iLastIndexOf;
        int iLastIndexOf2;
        if (str == null) {
            return null;
        }
        try {
            int length = str.length();
            if (length > 1 && (iLastIndexOf = str.lastIndexOf(47)) != -1 && iLastIndexOf != length - 1 && (iLastIndexOf2 = str.lastIndexOf(46)) != -1 && iLastIndexOf2 > iLastIndexOf) {
                return str.substring(iLastIndexOf2 + 1, length);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean parseCache(Map<String, List<String>> map) {
        try {
            List<String> list = map.get("X-Cache");
            if (list != null && !list.isEmpty()) {
                return list.get(0).toUpperCase().startsWith("HIT");
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static String parseXCache(Map<String, List<String>> map) {
        try {
            List<String> list = map.get("X-Cache");
            if (list != null && !list.isEmpty()) {
                return list.toString();
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static String parseVia(Map<String, List<String>> map) {
        try {
            List<String> list = map.get("Via");
            if (list != null && !list.isEmpty()) {
                return list.toString();
            }
            return "";
        } catch (Exception unused) {
            return "";
        }
    }
}
