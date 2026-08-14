package android.taobao.windvane.extra.p001uc.font;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import com.p1574uc.webview.export.WebResourceResponse;
import com.p1574uc.webview.export.WebView;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.InputStream;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FontResourceInterceptor {
    public static final List<String> FONT_SUFFIX = Arrays.asList("ttf", "otf", "woff");

    public static WebResourceResponse interceptFontResources(WebView webView, String str) {
        Context context;
        if (!WVCommonConfig.commonConfig.enableFontResourceIntercept || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            if (!str.startsWith(AtomString.ATOM_EXT_font)) {
                return null;
            }
            String strSubstring = "";
            int iLastIndexOf = str.lastIndexOf(".");
            if (iLastIndexOf > 0 && iLastIndexOf < str.length() - 1) {
                strSubstring = str.substring(iLastIndexOf + 1);
            }
            if (!FONT_SUFFIX.contains(strSubstring)) {
                return null;
            }
            Uri uri = Uri.parse(str);
            if (!uri.isHierarchical()) {
                return null;
            }
            String host = uri.getHost();
            if (TextUtils.isEmpty(host) || (context = webView.getContext()) == null) {
                return null;
            }
            InputStream inputStreamOpen = context.getResources().getAssets().open("iconfonts/" + host);
            if (inputStreamOpen != null) {
                WebResourceResponse webResourceResponse = new WebResourceResponse("font/" + strSubstring, "UTF-8", inputStreamOpen);
                HashMap map = new HashMap();
                map.put("Access-Control-Allow-Origin", AtomString.ATOM__star_);
                map.put("Cache-Control", "max-age=2592000,s-maxage=86400");
                webResourceResponse.setResponseHeaders(map);
                return webResourceResponse;
            }
        } catch (Throwable th) {
            TaoLog.m20e("FontResourceInterceptor", "font resource load fail", th, new Object[0]);
        }
        return null;
    }
}
