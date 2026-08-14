package com.taobao.opentracing.impl;

import com.taobao.opentracing.api.Logger;
import com.taobao.opentracing.api.ScopeManager;
import com.taobao.opentracing.api.Span;
import com.taobao.opentracing.api.SpanContext;
import com.taobao.opentracing.api.Tracer$SpanBuilder;
import com.taobao.opentracing.api.propagation.Format;
import com.taobao.opentracing.impl.exception.UnsupportedFormatException;
import com.taobao.opentracing.impl.propagation.BinaryCodec;
import com.taobao.opentracing.impl.propagation.Codec;
import com.taobao.opentracing.impl.propagation.TextMapCodec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class OTTracer {
    public Map<Format<?>, Codec<?>> formatCodecs;
    public Logger logger;
    public ScopeManager scopeManager;

    public OTTracer(ScopeManager scopeManager) {
        HashMap map = new HashMap();
        this.formatCodecs = map;
        map.put(Format.Builtin.TEXT_MAP, new TextMapCodec(false));
        this.formatCodecs.put(Format.Builtin.HTTP_HEADERS, new TextMapCodec(true));
        this.formatCodecs.put(Format.Builtin.BINARY, new BinaryCodec());
        this.scopeManager = scopeManager;
    }

    public ScopeManager scopeManager() {
        return this.scopeManager;
    }

    public <T> void inject(SpanContext spanContext, Format<T> format, T t) {
        Codec<?> codec = this.formatCodecs.get(format);
        if (codec == null) {
            throw new UnsupportedFormatException(format);
        }
        codec.inject((OTSpanContext) spanContext, t);
    }

    public <C> SpanContext extract(Format<C> format, C c) {
        Codec<?> codec = this.formatCodecs.get(format);
        if (codec == null) {
            throw new UnsupportedFormatException(format);
        }
        return codec.extract(c);
    }

    public void registerLogger(Logger logger) {
        if (logger == null) {
            return;
        }
        this.logger = logger;
    }

    public Logger logger() {
        if (this.logger == null) {
            this.logger = new OTLogger();
        }
        return this.logger;
    }

    public class OTSpanBuilder implements Tracer$SpanBuilder {
        public String operationName;
        public long startTimeMicroseconds;
        public List<Reference> references = Collections.emptyList();
        public final Map<String, Object> tags = new HashMap();
        public boolean ignoreActiveSpan = false;

        public OTSpanBuilder(String str) {
            this.operationName = str;
        }

        /* JADX INFO: renamed from: asChildOf */
        public Tracer$SpanBuilder m87155asChildOf(SpanContext spanContext) {
            return addReference("child_of", spanContext);
        }

        public Tracer$SpanBuilder asChildOf(Span span) {
            return addReference("child_of", span != null ? span.context() : null);
        }

        public Tracer$SpanBuilder addReference(String str, SpanContext spanContext) {
            if (this.references == null) {
                return this;
            }
            OTSpanContext oTSpanContext = (OTSpanContext) spanContext;
            if (!"child_of".equals(str) && !"follows_from".equals(str)) {
                return this;
            }
            if (this.references.isEmpty()) {
                this.references = Collections.singletonList(new Reference(oTSpanContext, str));
            } else {
                if (this.references.size() == 1) {
                    this.references = new ArrayList(this.references);
                }
                this.references.add(new Reference(oTSpanContext, str));
            }
            return this;
        }

        public Tracer$SpanBuilder withStartTimestamp(long j) {
            this.startTimeMicroseconds = j;
            return this;
        }

        public List<Reference> getReferences() {
            return this.references;
        }

        public Map<String, Object> getTags() {
            return this.tags;
        }

        public long getStartTimeMicroseconds() {
            return this.startTimeMicroseconds;
        }

        public boolean isIgnoreActiveSpan() {
            return this.ignoreActiveSpan;
        }
    }
}
