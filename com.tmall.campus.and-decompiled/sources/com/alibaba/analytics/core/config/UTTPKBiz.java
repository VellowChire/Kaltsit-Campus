package com.alibaba.analytics.core.config;

import android.net.Uri;
import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class UTTPKBiz {
    public static UTTPKBiz s_instance;
    public String[] TPK_ONLINECONF_KEY = {"B01N16"};
    public List<UTTPKItem> mTPKItems = new LinkedList();
    public Map<String, String> mTPKCache = new HashMap();
    public String mTPKMD5 = null;

    public synchronized void addTPKItem(UTTPKItem uTTPKItem) {
        if (uTTPKItem != null) {
            this.mTPKItems.add(uTTPKItem);
        }
    }

    public synchronized void addTPKCache(String str, String str2) {
        try {
            if (!StringUtils.isEmpty(str)) {
                if (str2 == null) {
                    this.mTPKCache.remove(str);
                } else {
                    this.mTPKCache.put(str, str2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized UTTPKBiz getInstance() {
        try {
            if (s_instance == null) {
                s_instance = new UTTPKBiz();
            }
        } catch (Throwable th) {
            throw th;
        }
        return s_instance;
    }

    public final void _onTPKConfArrive(String str, String str2) {
        Logger.m1865d("UTMCTPKBiz", "", "pConfName", str, "pConfContent", str2);
        if (StringUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str2);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("kn") && !jSONObjectOptJSONObject.isNull("kn")) {
                    String string = jSONObjectOptJSONObject.getString("kn");
                    if (!"a".equals(string)) {
                        UTTPKItem uTTPKItem = new UTTPKItem();
                        String strOptString = jSONObjectOptJSONObject.optString("v");
                        if (StringUtils.isEmpty(strOptString)) {
                            strOptString = "${" + string + C3781i.f5608d;
                        }
                        String strOptString2 = jSONObjectOptJSONObject.optString(C3770a.f5517s, "far");
                        uTTPKItem.setKname(string);
                        uTTPKItem.setKvalue(strOptString);
                        uTTPKItem.setType(strOptString2);
                        this.mTPKItems.add(uTTPKItem);
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    public final String _getTPKValue(String str, Uri uri, Map<String, String> map) {
        String str2;
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        if (str.startsWith("${url|") && str.length() > 7) {
            String strSubstring = str.substring(6, str.length() - 1);
            if (!StringUtils.isEmpty(strSubstring) && uri != null) {
                return uri.getQueryParameter(strSubstring);
            }
        } else if (str.startsWith("${ut|") && str.length() > 6) {
            String strSubstring2 = str.substring(5, str.length() - 1);
            if (!StringUtils.isEmpty(strSubstring2) && map != null) {
                return map.get(strSubstring2);
            }
        } else {
            if (!str.startsWith("${") || str.length() <= 3) {
                return str;
            }
            String strSubstring3 = str.substring(2, str.length() - 1);
            if (!StringUtils.isEmpty(strSubstring3)) {
                if (map != null && (str2 = map.get(strSubstring3)) != null) {
                    return str2;
                }
                if (uri != null) {
                    return uri.getQueryParameter(strSubstring3);
                }
            }
        }
        return null;
    }

    public synchronized String getTpkString(Uri uri, Map<String, String> map) {
        String value;
        try {
            String str = UTClientConfigMgr.getInstance().get("tpk_md5");
            Logger.m1865d("UTTPKBiz", "tpk_md5", str);
            if (str != null && !str.equals(this.mTPKMD5) && (value = AnalyticsMgr.getValue("tpk_string")) != null) {
                _onTPKConfArrive(null, value);
                this.mTPKMD5 = "" + value.hashCode();
            }
            for (UTTPKItem uTTPKItem : this.mTPKItems) {
                String kname = uTTPKItem.getKname();
                String type = uTTPKItem.getType();
                String kvalue = uTTPKItem.getKvalue();
                if (StringUtils.isEmpty(kname)) {
                    return null;
                }
                if (StringUtils.isEmpty(this.mTPKCache.get(kname))) {
                    String str_getTPKValue = _getTPKValue(kvalue, uri, map);
                    if (!StringUtils.isEmpty(str_getTPKValue)) {
                        this.mTPKCache.put(kname, str_getTPKValue);
                    }
                } else if (!"far".equals(type)) {
                    String str_getTPKValue2 = _getTPKValue(kvalue, uri, map);
                    if (!StringUtils.isEmpty(str_getTPKValue2)) {
                        this.mTPKCache.put(kname, str_getTPKValue2);
                    }
                }
            }
            if (!this.mTPKCache.containsKey("ttid") && !StringUtils.isEmpty(ClientVariables.getInstance().getOutsideTTID())) {
                this.mTPKCache.put("ttid", ClientVariables.getInstance().getOutsideTTID());
            }
            if (this.mTPKCache.size() <= 0) {
                return null;
            }
            return "{" + StringUtils.convertMapToString(this.mTPKCache) + C3781i.f5608d;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void sessionTimeout() {
        this.mTPKCache.clear();
    }
}
