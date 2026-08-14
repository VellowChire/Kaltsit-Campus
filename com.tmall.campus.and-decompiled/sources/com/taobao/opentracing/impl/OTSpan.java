package com.taobao.opentracing.impl;

import android.text.TextUtils;
import com.taobao.opentracing.api.Span;
import com.taobao.opentracing.api.SpanContext;
import com.taobao.opentracing.api.tag.Tag;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class OTSpan implements Span {
    public static Map<String, Integer> childIndexRecords = new ConcurrentHashMap();
    public OTSpanContext context;
    public long durationMicroseconds;
    public long finishTimeMicroseconds;
    public boolean finished;
    public volatile String operationName;
    public List<Reference> references;
    public long startTimeMicroseconds;
    public Map<String, Object> tags;
    public OTTracer tracer;

    public OTSpan(OTTracer oTTracer, String str, long j, Map<String, Object> map, List<Reference> list) {
        this.finished = false;
        this.operationName = str;
        this.references = list != null ? new ArrayList(list) : null;
        this.tags = map != null ? new HashMap(map) : new HashMap();
        this.startTimeMicroseconds = j;
        this.tracer = oTTracer;
        if (list == null || list.isEmpty()) {
            this.context = createNewSpanContext();
            childIndexRecords.put(this.context.toTraceId() + this.context.toSpanId(), 0);
            return;
        }
        this.context = createChildSpanContext();
        if (isRootSpan()) {
            this.finished = true;
            return;
        }
        childIndexRecords.put(this.context.toTraceId() + this.context.toSpanId(), 0);
    }

    public final OTSpanContext createChildSpanContext() {
        Reference reference = this.references.get(0);
        Iterator<Reference> it = this.references.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Reference next = it.next();
            if ("child_of".equals(next.getReferenceType()) && !"child_of".equals(reference.getReferenceType())) {
                reference = next;
                break;
            }
        }
        OTSpanContext spanContext = reference.getSpanContext();
        if ("follows_from".equals(reference.getReferenceType())) {
            int iLastIndexOf = spanContext.toSpanId().lastIndexOf(".");
            if (iLastIndexOf != -1) {
                spanContext = new OTSpanContext(spanContext.toTraceId(), spanContext.toSpanId().substring(0, iLastIndexOf), spanContext.baggage());
            } else {
                return createNewSpanContext();
            }
        }
        int iNextChildIndex = nextChildIndex(spanContext);
        if (iNextChildIndex <= 0) {
            return createNewSpanContext();
        }
        return new OTSpanContext(spanContext.toTraceId(), spanContext.toSpanId() + "." + iNextChildIndex, spanContext.baggage());
    }

    public final OTSpanContext createNewSpanContext() {
        return new OTSpanContext(Utils.traceId(), "0", null);
    }

    @Override // com.taobao.opentracing.api.Span
    public SpanContext context() {
        return this.context;
    }

    @Override // com.taobao.opentracing.api.Span
    public synchronized Span setTag(String str, String str2) {
        return setTagInternal(str, str2);
    }

    @Override // com.taobao.opentracing.api.Span
    public synchronized Span setTag(String str, Number number) {
        return setTagInternal(str, number);
    }

    public synchronized <T> Span setTag(Tag<T> tag, T t) {
        return setTagInternal(tag.getKey(), t);
    }

    public Span setTagWithoutLock(String str, Object obj) {
        this.tags.put(str, obj);
        return this;
    }

    public final Span setTagInternal(String str, Object obj) {
        this.tags.put(str, obj);
        return this;
    }

    public Span setBaggageItem(String str, String str2) {
        this.context.setBaggageItem(str, str2);
        return this;
    }

    public String getBaggageItem(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.context.getBaggageItem(str);
    }

    @Override // com.taobao.opentracing.api.Span
    public Span setOperationName(String str) {
        this.operationName = str;
        return this;
    }

    @Override // com.taobao.opentracing.api.Span
    public Map<String, ?> tags() {
        HashMap map;
        synchronized (this) {
            map = new HashMap(this.tags);
        }
        return map;
    }

    public Object getTagItem(String str) {
        Object obj;
        synchronized (this) {
            obj = this.tags.get(str);
        }
        return obj;
    }

    @Override // com.taobao.opentracing.api.Span
    public long startTime() {
        return this.startTimeMicroseconds;
    }

    public long finishTime() {
        return this.finishTimeMicroseconds;
    }

    @Override // com.taobao.opentracing.api.Span
    public void finish(long j) {
        if (j < 0) {
            j = nowMicros();
        }
        synchronized (this) {
            try {
                if (this.finished) {
                    return;
                }
                this.finished = true;
                this.finishTimeMicroseconds = j;
                this.durationMicroseconds = j - this.startTimeMicroseconds;
                removeChildIndexRecord(this.context);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public String operationName() {
        return this.operationName;
    }

    public boolean isFinished() {
        boolean z;
        synchronized (this) {
            z = this.finished;
        }
        return z;
    }

    public static long nowMicros() {
        return System.currentTimeMillis();
    }

    public static long checkTimeMicros(Long l) {
        if (l != null && l.longValue() > 0) {
            return l.longValue();
        }
        return nowMicros();
    }

    public static int nextChildIndex(OTSpanContext oTSpanContext) {
        if (oTSpanContext == null) {
            return 0;
        }
        String str = oTSpanContext.toTraceId() + oTSpanContext.toSpanId();
        Integer num = childIndexRecords.get(str);
        if (num == null) {
            return -1;
        }
        int iIntValue = num.intValue() + 1;
        childIndexRecords.put(str, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    public final void removeChildIndexRecord(OTSpanContext oTSpanContext) {
        if (oTSpanContext == null) {
            return;
        }
        childIndexRecords.remove(oTSpanContext.toTraceId() + oTSpanContext.toSpanId());
    }

    public long getDurationMicroseconds() {
        return this.durationMicroseconds;
    }

    public boolean isRootSpan() {
        return "0".equalsIgnoreCase(context().toSpanId());
    }
}
