package anet.channel.util;

import android.text.TextUtils;
import anet.channel.strategy.StrategyCenter;
import com.anythink.core.common.p115b.C4541e;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import java.net.MalformedURLException;
import java.net.URL;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes.dex */
public class HttpUrl {
    public String host;
    public volatile boolean isNoStrategy;
    public volatile boolean isSchemeLocked;
    public String path;
    public int port;
    public String scheme;
    public String simpleUrl;
    public String url;

    public HttpUrl() {
        this.isNoStrategy = false;
        this.isSchemeLocked = false;
    }

    public HttpUrl(HttpUrl httpUrl) {
        this.isNoStrategy = false;
        this.isSchemeLocked = false;
        this.scheme = httpUrl.scheme;
        this.host = httpUrl.host;
        this.path = httpUrl.path;
        this.url = httpUrl.url;
        this.simpleUrl = httpUrl.simpleUrl;
        this.isSchemeLocked = httpUrl.isSchemeLocked;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static HttpUrl parse(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            ALog.m356e("HttpUrl", "url is null", null, new Object[0]);
            return null;
        }
        String strTrim = str.trim();
        HttpUrl httpUrl = new HttpUrl();
        httpUrl.url = strTrim;
        int i2 = 0;
        if (strTrim.startsWith("//")) {
            httpUrl.scheme = null;
        } else if (strTrim.regionMatches(true, 0, "https:", 0, 6)) {
            httpUrl.scheme = "https";
            i2 = 6;
        } else if (strTrim.regionMatches(true, 0, "http:", 0, 5)) {
            httpUrl.scheme = "http";
            i2 = 5;
        } else {
            ALog.m356e("HttpUrl", "scheme not match", null, "url", strTrim);
            return null;
        }
        int length = strTrim.length();
        int i3 = i2 + 2;
        boolean z = false;
        int i4 = i3;
        while (i4 < length) {
            char cCharAt = strTrim.charAt(i4);
            if (cCharAt == '[') {
                z = true;
            } else if (cCharAt == ']') {
                z = false;
            } else if (cCharAt == '/' || cCharAt == '?' || cCharAt == '#' || (cCharAt == ':' && !z)) {
                httpUrl.host = strTrim.substring(i3, i4);
                break;
            }
            i4++;
        }
        if (i4 == length) {
            httpUrl.host = strTrim.substring(i3);
        }
        int i5 = 0;
        while (i4 < length) {
            char cCharAt2 = strTrim.charAt(i4);
            if (cCharAt2 == ':' && i5 == 0) {
                i5 = i4 + 1;
            } else if (cCharAt2 == '/' || cCharAt2 == '#' || cCharAt2 == '?') {
                i = i4;
                break;
            }
            i4++;
        }
        i = length;
        if (i5 != 0) {
            try {
                int i6 = Integer.parseInt(strTrim.substring(i5, i));
                httpUrl.port = i6;
                if (i6 <= 0 || i6 > 65535) {
                    return null;
                }
            } catch (NumberFormatException e) {
                ALog.m356e("HttpUrl", "port fail！", null, "url", strTrim, C4541e.f11120a, e);
                return null;
            }
        }
        int i7 = 0;
        while (i4 < length) {
            char cCharAt3 = strTrim.charAt(i4);
            if (cCharAt3 == '/' && i7 == 0) {
                i7 = i4;
            } else if (cCharAt3 == '?' || cCharAt3 == '#') {
                int i8 = i7 != 0 ? i4 : length;
                if (i7 == 0) {
                    httpUrl.path = strTrim.substring(i7, i8);
                } else {
                    httpUrl.path = null;
                }
                if (httpUrl.scheme == null) {
                    int i9 = httpUrl.port;
                    if (i9 == 80) {
                        httpUrl.scheme = "http";
                    } else if (i9 == 443) {
                        httpUrl.scheme = "https";
                    } else {
                        httpUrl.scheme = StrategyCenter.getInstance().getSchemeByHost(httpUrl.host, null);
                    }
                }
                if (!TextUtils.isEmpty(httpUrl.scheme) || TextUtils.isEmpty(httpUrl.host)) {
                    ALog.m356e("HttpUrl", "scheme or host is null！", null, "url", strTrim, NativeModel.JSON_KEY_SCHEME, httpUrl.scheme, "host", httpUrl.host);
                    return null;
                }
                StringBuilder sb = new StringBuilder(httpUrl.scheme);
                sb.append("://");
                sb.append(httpUrl.host);
                if (httpUrl.containsNonDefaultPort()) {
                    sb.append(SymbolExpUtil.SYMBOL_COLON);
                    sb.append(httpUrl.port);
                }
                String str2 = httpUrl.path;
                if (str2 != null) {
                    sb.append(str2);
                } else if (i4 != length) {
                    sb.append("/");
                }
                httpUrl.simpleUrl = sb.toString();
                sb.append(strTrim.substring(i4));
                httpUrl.url = sb.toString();
                return httpUrl;
            }
            i4++;
        }
        if (i7 == 0) {
        }
        if (httpUrl.scheme == null) {
        }
        if (!TextUtils.isEmpty(httpUrl.scheme)) {
        }
        ALog.m356e("HttpUrl", "scheme or host is null！", null, "url", strTrim, NativeModel.JSON_KEY_SCHEME, httpUrl.scheme, "host", httpUrl.host);
        return null;
    }

    public String scheme() {
        return this.scheme;
    }

    public String host() {
        return this.host;
    }

    public String path() {
        return this.path;
    }

    public int getPort() {
        return this.port;
    }

    public String urlString() {
        return this.url;
    }

    public String simpleUrlString() {
        return this.simpleUrl;
    }

    public URL toURL() {
        try {
            return new URL(this.url);
        } catch (MalformedURLException unused) {
            return null;
        }
    }

    public boolean containsNonDefaultPort() {
        return this.port != 0 && (("http".equals(this.scheme) && this.port != 80) || ("https".equals(this.scheme) && this.port != 443));
    }

    public void downgradeSchemeAndLock() {
        this.isSchemeLocked = true;
        if ("http".equals(this.scheme)) {
            return;
        }
        this.scheme = "http";
        String str = this.url;
        this.url = StringUtils.concatString("http", SymbolExpUtil.SYMBOL_COLON, str.substring(str.indexOf("//")));
    }

    public boolean isSchemeLocked() {
        return this.isSchemeLocked;
    }

    public void lockScheme() {
        this.isSchemeLocked = true;
    }

    public void setScheme(String str) {
        if (this.isSchemeLocked || str.equalsIgnoreCase(this.scheme)) {
            return;
        }
        this.scheme = str;
        String str2 = this.url;
        String strConcatString = StringUtils.concatString(str, SymbolExpUtil.SYMBOL_COLON, str2.substring(str2.indexOf("//")));
        this.url = strConcatString;
        this.simpleUrl = StringUtils.concatString(str, SymbolExpUtil.SYMBOL_COLON, this.simpleUrl.substring(strConcatString.indexOf("//")));
    }

    public void replaceIpAndPort(String str, int i) {
        if (str != null) {
            int iIndexOf = this.url.indexOf("//") + 2;
            while (iIndexOf < this.url.length() && this.url.charAt(iIndexOf) != '/') {
                iIndexOf++;
            }
            boolean zIsIPV6Address = anet.channel.strategy.utils.Utils.isIPV6Address(str);
            StringBuilder sb = new StringBuilder(this.url.length() + str.length());
            sb.append(this.scheme);
            sb.append("://");
            if (zIsIPV6Address) {
                sb.append('[');
            }
            sb.append(str);
            if (zIsIPV6Address) {
                sb.append(']');
            }
            if (i != 0) {
                sb.append(':');
                sb.append(i);
            } else if (this.port != 0) {
                sb.append(':');
                sb.append(this.port);
            }
            sb.append(this.url.substring(iIndexOf));
            this.url = sb.toString();
        }
    }

    public String toString() {
        return this.url;
    }
}
