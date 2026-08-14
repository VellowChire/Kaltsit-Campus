package com.byazt.cpz;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.byazt.p505ln.C8826qa;
import com.byazt.p600qa.TTEncryptUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.cpz.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 477, 16})
public class C7412vf {

    /* JADX INFO: renamed from: a */
    public static boolean f31182a = false;

    /* JADX INFO: renamed from: vf */
    public static vf f31183vf;

    /* JADX INFO: renamed from: com.byazt.cpz.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        boolean m31200a();

        /* JADX INFO: renamed from: t */
        boolean m31201t();

        /* JADX INFO: renamed from: vf */
        boolean m31202vf();
    }

    /* JADX INFO: renamed from: vf */
    public static String m31196vf(String str, List<Pair<String, String>> list) {
        if (TextUtils.isEmpty(str) || f31183vf == null || f31182a) {
            return str;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Uri uri = Uri.parse(str);
            m31198vf(uri, linkedHashMap);
            LinkedList linkedList = new LinkedList();
            m31199vf(linkedHashMap, linkedList, "device_id");
            m31199vf(linkedHashMap, linkedList, "device_type");
            m31199vf(linkedHashMap, linkedList, "device_brand");
            m31199vf(linkedHashMap, linkedList, AlipayConstant.SSO_ALIPAY_UUID_KEY);
            m31199vf(linkedHashMap, linkedList, "openudid");
            String strM31197vf = m31197vf((List<Pair<String, List<String>>>) linkedList, false, "UTF-8");
            if (TextUtils.isEmpty(strM31197vf)) {
                return str;
            }
            byte[] bytes = strM31197vf.getBytes();
            byte[] bArrM45777a = TTEncryptUtils.m45777a(bytes, bytes.length);
            if (bArrM45777a == null) {
                return str;
            }
            String strEncodeToString = Base64.encodeToString(bArrM45777a, 2);
            LinkedList linkedList2 = new LinkedList();
            if (f31183vf.m31202vf()) {
                LinkedList linkedList3 = new LinkedList();
                linkedList3.add(strEncodeToString);
                linkedList2.add(new Pair("ss_queries", linkedList3));
            }
            if (f31183vf.m31200a() && list != null) {
                list.add(new Pair<>("X-SS-QUERIES", m31195vf(strEncodeToString, "UTF-8")));
            }
            if (!linkedHashMap.isEmpty()) {
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    if (entry != null) {
                        linkedList2.add(new Pair(entry.getKey(), entry.getValue()));
                    }
                }
            }
            return m31194vf(uri.getScheme(), uri.getHost(), uri.getPort(), uri.getPath(), m31197vf((List<Pair<String, List<String>>>) linkedList2, true, "UTF-8"), uri.getFragment()).toString();
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return str;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m31199vf(Map<String, List<String>> map, List<Pair<String, List<String>>> list, String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str) || list == null || !map.containsKey(str)) {
            return false;
        }
        list.add(new Pair<>(str, map.get(str)));
        if (f31183vf.m31201t()) {
            return true;
        }
        map.remove(str);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m31198vf(Uri uri, Map<String, List<String>> map) throws IOException {
        if (uri == null) {
            throw new IOException("parseUrl url is null !!!");
        }
        if (map != null) {
            try {
                String query = uri.getQuery();
                if (query != null) {
                    for (String str : query.split("&")) {
                        int iIndexOf = str.indexOf("=");
                        if (iIndexOf >= 0) {
                            String strDecode = URLDecoder.decode(str.substring(0, iIndexOf), "UTF-8");
                            List<String> linkedList = map.get(strDecode);
                            if (linkedList == null) {
                                linkedList = new LinkedList<>();
                            }
                            linkedList.add(URLDecoder.decode(str.substring(iIndexOf + 1), "UTF-8"));
                            map.put(strDecode, linkedList);
                        } else {
                            String strDecode2 = URLDecoder.decode(str, "UTF-8");
                            List<String> linkedList2 = map.get(strDecode2);
                            if (linkedList2 == null) {
                                linkedList2 = new LinkedList<>();
                            }
                            linkedList2.add("");
                            map.put(strDecode2, linkedList2);
                        }
                    }
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                throw new IOException("parseUrl url is null !!!");
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private static Uri m31194vf(String str, String str2, int i, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder();
        if (str2 != null) {
            if (str != null) {
                sb.append(str);
                sb.append("://");
            }
            sb.append(str2);
            if (i > 0) {
                sb.append(':');
                sb.append(i);
            }
        }
        if (str3 == null || !str3.startsWith("/")) {
            sb.append(DXTemplateNamePathUtil.DIR);
        }
        if (str3 != null) {
            sb.append(str3);
        }
        if (str4 != null) {
            sb.append('?');
            sb.append(str4);
        }
        if (str5 != null) {
            sb.append('#');
            sb.append(str5);
        }
        return Uri.parse(sb.toString());
    }

    /* JADX INFO: renamed from: vf */
    private static String m31197vf(List<Pair<String, List<String>>> list, boolean z, String str) {
        StringBuilder sb = new StringBuilder();
        for (Pair<String, List<String>> pair : list) {
            Object obj = pair.first;
            String strM31195vf = (String) obj;
            if (z) {
                strM31195vf = m31195vf((String) obj, str);
            }
            List<String> list2 = (List) pair.second;
            if (list2 != null && list2.size() > 0) {
                for (String strM31195vf2 : list2) {
                    if (z) {
                        strM31195vf2 = strM31195vf2 != null ? m31195vf(strM31195vf2, str) : "";
                    }
                    if (sb.length() > 0) {
                        sb.append("&");
                    }
                    sb.append(strM31195vf);
                    sb.append("=");
                    sb.append(strM31195vf2);
                }
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    private static String m31195vf(String str, String str2) {
        if (str2 == null) {
            str2 = "ISO-8859-1";
        }
        try {
            return URLEncoder.encode(str, str2);
        } catch (UnsupportedEncodingException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
