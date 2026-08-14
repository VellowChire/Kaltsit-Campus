package com.beizi.fusion;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: renamed from: com.beizi.fusion.ig */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6283ig {
    /* JADX INFO: renamed from: a */
    public C6256hg m22094a() {
        if (m22097d()) {
            return (C6256hg) this;
        }
        throw new IllegalStateException("Not a JSON Array: " + this);
    }

    /* JADX INFO: renamed from: b */
    public C6367lg m22095b() {
        if (m22099f()) {
            return (C6367lg) this;
        }
        throw new IllegalStateException("Not a JSON Object: " + this);
    }

    /* JADX INFO: renamed from: c */
    public C6467og m22096c() {
        if (m22100g()) {
            return (C6467og) this;
        }
        throw new IllegalStateException("Not a JSON Primitive: " + this);
    }

    /* JADX INFO: renamed from: d */
    public boolean m22097d() {
        return this instanceof C6256hg;
    }

    /* JADX INFO: renamed from: e */
    public boolean m22098e() {
        return this instanceof C6339kg;
    }

    /* JADX INFO: renamed from: f */
    public boolean m22099f() {
        return this instanceof C6367lg;
    }

    /* JADX INFO: renamed from: g */
    public boolean m22100g() {
        return this instanceof C6467og;
    }

    public String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            C6550rg c6550rg = new C6550rg(stringWriter);
            c6550rg.m24161a(EnumC6503po.LENIENT);
            AbstractC6475oo.m23546a(this, c6550rg);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }
}
