package com.taobao.opentracing.impl;

import android.text.TextUtils;
import com.ali.user.open.core.util.ParamsConstants;
import com.taobao.opentracing.api.SpanContext;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class OTSpanContext implements SpanContext {
    public final Map<String, String> baggage;
    public final String spanId;
    public final String traceId;

    public OTSpanContext(String str, String str2, Map<String, String> map) {
        this.baggage = map != null ? new HashMap(map) : new HashMap();
        this.traceId = str;
        this.spanId = str2;
    }

    @Override // com.taobao.opentracing.api.SpanContext
    public String toTraceId() {
        return this.traceId;
    }

    @Override // com.taobao.opentracing.api.SpanContext
    public String toSpanId() {
        return this.spanId;
    }

    @Override // com.taobao.opentracing.api.SpanContext
    public Iterable<Map.Entry<String, String>> baggageItems() {
        Set setEntrySet;
        synchronized (this) {
            setEntrySet = new HashMap(this.baggage).entrySet();
        }
        return setEntrySet;
    }

    public void setBaggageItem(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this) {
            try {
                if (TextUtils.isEmpty(str2)) {
                    this.baggage.remove(str);
                } else {
                    this.baggage.put(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String getBaggageItem(String str) {
        String str2;
        synchronized (this) {
            str2 = this.baggage.get(str);
        }
        return str2;
    }

    public int baggageCount() {
        int size;
        synchronized (this) {
            size = this.baggage.size();
        }
        return size;
    }

    public Map<String, String> baggage() {
        HashMap map;
        synchronized (this) {
            map = new HashMap(this.baggage);
        }
        return map;
    }

    public String toString() {
        return ParamsConstants.Key.PARAM_TRACE_ID + SymbolExpUtil.SYMBOL_COLON + this.traceId + ", spanId" + SymbolExpUtil.SYMBOL_COLON + this.spanId;
    }
}
