package com.taobao.opentracing.impl.propagation;

import android.text.TextUtils;
import com.taobao.opentracing.api.propagation.TextMap;
import com.taobao.opentracing.impl.OTSpanContext;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class TextMapCodec implements Codec<TextMap> {
    public final boolean urlEncoding;
    public final String KEY_TRACE_ID = "x-ctx-tid";
    public final String KEY_SPAN_ID = "x-ctx-sid";
    public final String KEY_BAGGAGE_PREFIX = "x-ctx-bag_";

    public TextMapCodec(boolean z) {
        this.urlEncoding = z;
    }

    @Override // com.taobao.opentracing.impl.propagation.Codec
    public void inject(OTSpanContext oTSpanContext, TextMap textMap) {
        textMap.put("x-ctx-tid", oTSpanContext.toTraceId());
        textMap.put("x-ctx-sid", oTSpanContext.toSpanId());
        for (Map.Entry<String, String> entry : oTSpanContext.baggageItems()) {
            textMap.put(encodedString("x-ctx-bag_" + entry.getKey()), encodedString(entry.getValue()));
        }
    }

    @Override // com.taobao.opentracing.impl.propagation.Codec
    public OTSpanContext extract(TextMap textMap) {
        HashMap map = new HashMap();
        String str = null;
        String str2 = null;
        for (Map.Entry<String, String> entry : textMap) {
            String strDecodedString = decodedString(entry.getKey());
            String strDecodedString2 = decodedString(entry.getValue());
            if (strDecodedString.equals("x-ctx-tid")) {
                str2 = strDecodedString2;
            } else if (strDecodedString.equals("x-ctx-sid")) {
                str = strDecodedString2;
            } else if (strDecodedString.startsWith("x-ctx-bag_")) {
                map.put(strDecodedString.substring(10), strDecodedString2);
            }
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return new OTSpanContext(str2, str, map);
    }

    public final String encodedString(String str) {
        if (!this.urlEncoding) {
            return str;
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    public final String decodedString(String str) {
        if (!this.urlEncoding) {
            return str;
        }
        try {
            return URLDecoder.decode(str, "UTF-8");
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }
}
