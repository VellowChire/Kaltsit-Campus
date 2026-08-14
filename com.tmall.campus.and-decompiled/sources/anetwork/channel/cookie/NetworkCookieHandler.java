package anetwork.channel.cookie;

import anet.channel.AwcnConfig;
import anet.channel.util.ALog;
import java.net.CookieHandler;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class NetworkCookieHandler extends CookieHandler {

    /* JADX INFO: renamed from: cm */
    public android.webkit.CookieManager f158cm;

    public NetworkCookieHandler(android.webkit.CookieManager cookieManager) {
        this.f158cm = cookieManager;
    }

    @Override // java.net.CookieHandler
    public Map<String, List<String>> get(URI uri, Map<String, List<String>> map) {
        android.webkit.CookieManager cookieManager;
        if (!CookieManager.checkSetup() || !CookieManager.isCookieValid) {
            return null;
        }
        HashMap map2 = new HashMap();
        try {
            cookieManager = this.f158cm;
        } catch (Throwable th) {
            ALog.m355e("NetworkCookieHandler", "[network cookie][NetworkCookieHandler] get cookie failed", null, th, "url", uri.toString(), "\nheaders", map);
        }
        if (cookieManager != null && uri != null) {
            String cookie = cookieManager.getCookie(uri.toString());
            if (cookie != null && !cookie.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(cookie);
                map2.put("Cookie", arrayList);
            }
            return map2;
        }
        ALog.m356e("NetworkCookieHandler", "[network cookie][NetworkCookieHandler] get, cm or uri is null", null, "url", uri.toString(), "\nheaders", map);
        return map2;
    }

    @Override // java.net.CookieHandler
    public void put(URI uri, Map<String, List<String>> map) {
        if (CookieManager.checkSetup() && CookieManager.isCookieValid) {
            if (this.f158cm == null || uri == null) {
                ALog.m356e("NetworkCookieHandler", "[network cookie][NetworkCookieHandler] put, cm or uri is null", null, "url", uri.toString(), "\nheaders", map);
                return;
            }
            String string = uri.toString();
            try {
                for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (key != null && (key.equalsIgnoreCase("Set-Cookie") || key.equalsIgnoreCase("Set-Cookie2"))) {
                        for (String str : entry.getValue()) {
                            this.f158cm.setCookie(string, str);
                            if (AwcnConfig.isHostInCookiePrintLogWhiteList(uri.getHost())) {
                                ALog.m356e("NetworkCookieHandler", "[network cookie][NetworkCookieHandler] set cookie.", null, "url", string, "cookies", str);
                            }
                            this.f158cm.flush();
                        }
                    }
                }
            } catch (Throwable th) {
                ALog.m355e("NetworkCookieHandler", "[network cookie][NetworkCookieHandler] set cookie failed", null, th, "url", string, "\nheaders", map);
            }
        }
    }
}
