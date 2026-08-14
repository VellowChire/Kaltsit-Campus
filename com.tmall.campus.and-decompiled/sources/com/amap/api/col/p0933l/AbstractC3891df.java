package com.amap.api.col.p0933l;

import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: renamed from: com.amap.api.col.3l.df */
/* JADX INFO: compiled from: BaseTileRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3891df extends AbstractC3887db {
    @Override // com.amap.api.col.p0933l.AbstractC3887db, com.amap.api.col.p0933l.AbstractC4020ia
    public Map<String, String> getParams() {
        return null;
    }

    public AbstractC3891df() {
        setProxy(C3955fq.m4500a(C3807ab.f5798a));
        setConnectionTimeout(5000);
        setSoTimeout(50000);
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public Map<String, String> getRequestHead() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put(RequestParamsUtils.USER_AGENT_KEY, C4112w.f7978c);
        hashtable.put("Accept-Encoding", "gzip");
        hashtable.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", "9.6.0", "3dmap"));
        hashtable.put("x-INFO", C3947fi.m4360a(C3807ab.f5798a));
        hashtable.put("key", C3945fg.m4293f(C3807ab.f5798a));
        hashtable.put("logversion", XStateConstants.VALUE_SSR_PV);
        return hashtable;
    }

    public String appendTsScode(String str) {
        String strM3833a = m3833a(str);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        String strM4359a = C3947fi.m4359a();
        stringBuffer.append("&ts=".concat(String.valueOf(strM4359a)));
        stringBuffer.append("&scode=" + C3947fi.m4361a(C3807ab.f5798a, strM4359a, strM3833a));
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: a */
    private static String m3833a(String str) {
        String[] strArrSplit = str.split("&");
        Arrays.sort(strArrSplit);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : strArrSplit) {
            stringBuffer.append(m3834b(str2));
            stringBuffer.append("&");
        }
        String string = stringBuffer.toString();
        return string.length() > 1 ? (String) string.subSequence(0, string.length() - 1) : str;
    }

    /* JADX INFO: renamed from: b */
    private static String m3834b(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8);
        } catch (UnsupportedEncodingException e) {
            C3987gv.m4789b(e, "AbstractProtocalHandler", "strReEncoder");
            return "";
        } catch (Exception e2) {
            C3987gv.m4789b(e2, "AbstractProtocalHandler", "strReEncoderException");
            return "";
        }
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public String getIPV6URL() {
        String url = getURL();
        return (url == null || !url.contains("http://restsdk.amap.com/v4/gridmap?")) ? url : C3908dx.m3947a(url);
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public boolean isSupportIPV6() {
        String url = getURL();
        return url != null && url.contains("http://restsdk.amap.com/v4/gridmap?");
    }
}
