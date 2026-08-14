package com.anythink.core.common.p121h;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.h.bp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4644bp {

    /* JADX INFO: renamed from: a */
    public int f12850a;

    /* JADX INFO: renamed from: b */
    public String f12851b;

    /* JADX INFO: renamed from: c */
    public int f12852c;

    /* JADX INFO: renamed from: d */
    public int f12853d;

    /* JADX INFO: renamed from: e */
    public long f12854e;

    /* JADX INFO: renamed from: f */
    public String f12855f;

    /* JADX INFO: renamed from: g */
    public String f12856g;

    /* JADX INFO: renamed from: h */
    public ConcurrentHashMap<String, a> f12857h;

    public final String toString() {
        return "PlacementImpressionInfo{format=" + this.f12850a + ", placementId='" + this.f12851b + DinamicTokenizer.TokenSQ + ", dayShowCount=" + this.f12852c + ", hourShowCount=" + this.f12853d + ", showTime=" + this.f12854e + ", hourTimeFormat='" + this.f12855f + DinamicTokenizer.TokenSQ + ", dateTimeFormat='" + this.f12856g + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.h.bp$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f12858a;

        /* JADX INFO: renamed from: b */
        public String f12859b;

        /* JADX INFO: renamed from: c */
        public String f12860c;

        /* JADX INFO: renamed from: d */
        public int f12861d;

        /* JADX INFO: renamed from: e */
        public int f12862e;

        /* JADX INFO: renamed from: f */
        public long f12863f;

        public final String toString() {
            return "AdSourceImpressionInfo{unitId='" + this.f12858a + DinamicTokenizer.TokenSQ + ", hourTimeFormat='" + this.f12859b + DinamicTokenizer.TokenSQ + ", dateTimeFormat='" + this.f12860c + DinamicTokenizer.TokenSQ + ", dayShowCount=" + this.f12861d + ", hourShowCount=" + this.f12862e + ", showTime=" + this.f12863f + DinamicTokenizer.TokenRBR;
        }
    }

    /* JADX INFO: renamed from: a */
    public final a m9459a(String str) {
        ConcurrentHashMap<String, a> concurrentHashMap = this.f12857h;
        if (concurrentHashMap != null) {
            return concurrentHashMap.get(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m9458a(String str, a aVar) {
        try {
            if (this.f12857h == null) {
                this.f12857h = new ConcurrentHashMap<>(3);
            }
            this.f12857h.put(str, aVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
