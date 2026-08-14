package com.amap.api.col.p0933l;

import android.content.Context;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.xstate.util.XStateConstants;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: renamed from: com.amap.api.col.3l.ez */
/* JADX INFO: compiled from: AbstractBasicLbsRestHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3937ez<T, V> extends AbstractC3936ey<T, V> {
    /* JADX INFO: renamed from: c */
    public abstract String mo4229c();

    @Override // com.amap.api.col.p0933l.AbstractC3887db, com.amap.api.col.p0933l.AbstractC4020ia
    public Map<String, String> getParams() {
        return null;
    }

    public AbstractC3937ez(Context context, T t) {
        super(context, t);
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public byte[] getEntityBytes() {
        try {
            return mo4229c().getBytes(SymbolExpUtil.CHARSET_UTF8);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.amap.api.col.p0933l.AbstractC3936ey, com.amap.api.col.p0933l.AbstractC4020ia
    public Map<String, String> getRequestHead() {
        HashMap map = new HashMap(16);
        map.put("Content-Type", " application/json");
        map.put("Accept-Encoding", "gzip");
        map.put(RequestParamsUtils.USER_AGENT_KEY, "AMAP SDK Android Trace 9.6.0");
        map.put("x-INFO", C3947fi.m4367b(((AbstractC3936ey) this).f6617c));
        map.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", "9.6.0", AgooConstants.MESSAGE_TRACE));
        map.put("logversion", XStateConstants.VALUE_SSR_PV);
        return map;
    }
}
