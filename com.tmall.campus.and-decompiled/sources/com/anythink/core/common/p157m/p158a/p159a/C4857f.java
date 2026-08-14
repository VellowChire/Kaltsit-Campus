package com.anythink.core.common.p157m.p158a.p159a;

import com.anythink.core.common.p157m.p158a.AbstractC4867k;
import com.anythink.core.common.p164n.p166b.AbstractC5005ag;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.anythink.core.common.m.a.a.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4857f extends AbstractC4867k {

    /* JADX INFO: renamed from: a */
    private final AbstractC5005ag f14887a;

    public C4857f(AbstractC5005ag abstractC5005ag) {
        this.f14887a = abstractC5005ag;
    }

    @Override // com.anythink.core.common.p157m.p158a.AbstractC4867k
    /* JADX INFO: renamed from: a */
    public final long mo11562a() {
        AbstractC5005ag abstractC5005ag = this.f14887a;
        if (abstractC5005ag != null) {
            return abstractC5005ag.mo12159b();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: d */
    private InputStream m11576d() {
        AbstractC5005ag abstractC5005ag = this.f14887a;
        if (abstractC5005ag != null) {
            return abstractC5005ag.mo12160c().mo13116i();
        }
        return null;
    }

    @Override // com.anythink.core.common.p157m.p158a.AbstractC4867k
    /* JADX INFO: renamed from: b */
    public final String mo11563b() {
        try {
            AbstractC5005ag abstractC5005ag = this.f14887a;
            return abstractC5005ag != null ? abstractC5005ag.m12605d() : null;
        } finally {
            AbstractC5005ag abstractC5005ag2 = this.f14887a;
            if (abstractC5005ag2 != null) {
                abstractC5005ag2.close();
            }
        }
    }

    @Override // com.anythink.core.common.p157m.p158a.AbstractC4867k
    /* JADX INFO: renamed from: c */
    public final String mo11564c() {
        try {
            StringBuilder sb = new StringBuilder();
            AbstractC5005ag abstractC5005ag = this.f14887a;
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(abstractC5005ag != null ? abstractC5005ag.mo12160c().mo13116i() : null));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append('\n');
            }
            String string = sb.toString();
            AbstractC5005ag abstractC5005ag2 = this.f14887a;
            if (abstractC5005ag2 != null) {
                abstractC5005ag2.close();
            }
            return string;
        } catch (Throwable th) {
            AbstractC5005ag abstractC5005ag3 = this.f14887a;
            if (abstractC5005ag3 != null) {
                abstractC5005ag3.close();
            }
            throw th;
        }
    }
}
