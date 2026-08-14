package android.taobao.windvane.monitor;

import android.net.Uri;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WebpSampleUtil {
    public static List<String> imageCdnDomains = Arrays.asList("heic.alicdn.com", "img.alicdn.com", "gw.alicdn.com", "picasso.alicdn.com");
    public static Boolean isSampleWebpResource;

    public static boolean needSampleWebp() {
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (!wVCommonConfigData.enableWebpResourceLoadMonitor) {
            return false;
        }
        Boolean bool = isSampleWebpResource;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean boolValueOf = Boolean.valueOf(wVCommonConfigData.webpResourceLoadMonitorSample > Math.random());
        isSampleWebpResource = boolValueOf;
        return boolValueOf.booleanValue();
    }

    public static boolean isImageSpaceUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return false;
            }
            Iterator<String> it = imageCdnDomains.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next(), uri.getHost())) {
                    return true;
                }
            }
        } catch (Exception unused) {
            TaoLog.m19e("WebpSampleUtil", "url parse fail");
        }
        return false;
    }

    public static boolean isWebpUrl(String str) {
        return str != null && str.endsWith(".webp");
    }

    public static void commitWebpResource(String str, String str2, int i) {
        if (!needSampleWebp() || isImageSpaceUrl(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pageUrl", str2);
            jSONObject.put("resourceUrl", str);
            jSONObject.put("coreType", i);
            AppMonitorUtil.commitSuccess("WebpResource", jSONObject.toString());
        } catch (JSONException e) {
            TaoLog.m20e("WebpSampleUtil", "commitWebpResource error", e, new Object[0]);
        }
    }
}
