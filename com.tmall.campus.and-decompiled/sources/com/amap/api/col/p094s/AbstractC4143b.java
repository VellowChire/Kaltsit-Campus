package com.amap.api.col.p094s;

import android.content.Context;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.ServiceSettings;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: renamed from: com.amap.api.col.s.b */
/* JADX INFO: compiled from: BasicLBSRestHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4143b<T, V> extends AbstractC4116a<T, V> {
    @Override // com.amap.api.col.p094s.AbstractC4116a
    /* JADX INFO: renamed from: a */
    public abstract V mo5698a(String str) throws AMapException;

    /* JADX INFO: renamed from: a_ */
    public abstract String mo5710a_();

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: e */
    public Map<String, String> mo5789e() {
        return null;
    }

    public AbstractC4143b(Context context, T t) {
        super(context, t);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: g */
    public byte[] mo5810g() {
        try {
            String strMo5710a_ = mo5710a_();
            StringBuffer stringBuffer = new StringBuffer();
            if (strMo5710a_ != null) {
                stringBuffer.append(strMo5710a_);
                stringBuffer.append("&");
            }
            stringBuffer.append("language=");
            stringBuffer.append(ServiceSettings.getInstance().getLanguage());
            String string = stringBuffer.toString();
            String strM5808c = m5808c(string);
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(string);
            String strM5991a = C4164bu.m5991a();
            stringBuffer2.append("&ts=".concat(String.valueOf(strM5991a)));
            stringBuffer2.append("&scode=" + C4164bu.m5993a(((AbstractC4116a) this).f8085e, strM5991a, strM5808c));
            return stringBuffer2.toString().getBytes(SymbolExpUtil.CHARSET_UTF8);
        } catch (Throwable th) {
            C4249j.m6618a(th, "ProtocalHandler", "getEntity");
            return null;
        }
    }

    @Override // com.amap.api.col.p094s.AbstractC4116a, com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: f */
    public Map<String, String> mo5706f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Accept-Encoding", "gzip");
        map.put(RequestParamsUtils.USER_AGENT_KEY, "AMAP SDK Android Search 9.5.0");
        map.put("X-INFO", C4164bu.m5992a(((AbstractC4116a) this).f8085e));
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "9.5.0", "sea"));
        map.put("logversion", XStateConstants.VALUE_SSR_PV);
        return map;
    }

    /* JADX INFO: renamed from: c */
    public static String m5808c(String str) {
        String[] strArrSplit = str.split("&");
        Arrays.sort(strArrSplit);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : strArrSplit) {
            stringBuffer.append(m5809e(str2));
            stringBuffer.append("&");
        }
        String string = stringBuffer.toString();
        return string.length() > 1 ? (String) string.subSequence(0, string.length() - 1) : str;
    }

    /* JADX INFO: renamed from: b */
    public static String m5807b(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLEncoder.encode(str, SymbolExpUtil.CHARSET_UTF8);
        } catch (UnsupportedEncodingException e) {
            C4249j.m6618a(e, "ProtocalHandler", "strEncoderUnsupportedEncodingException");
            return "";
        } catch (Exception e2) {
            C4249j.m6618a(e2, "ProtocalHandler", "strEncoderException");
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    private static String m5809e(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8);
        } catch (UnsupportedEncodingException e) {
            C4249j.m6618a(e, "ProtocalHandler", "strReEncoder");
            return "";
        } catch (Exception e2) {
            C4249j.m6618a(e2, "ProtocalHandler", "strReEncoderException");
            return "";
        }
    }
}
