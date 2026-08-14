package com.amap.api.col.p0933l;

import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;

/* JADX INFO: renamed from: com.amap.api.col.3l.la */
/* JADX INFO: compiled from: Table.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4101la {

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<CharsetDecoder> f7897b = new ThreadLocal<CharsetDecoder>() { // from class: com.amap.api.col.3l.la.1
        @Override // java.lang.ThreadLocal
        public final /* synthetic */ CharsetDecoder initialValue() {
            return m5550a();
        }

        /* JADX INFO: renamed from: a */
        public static CharsetDecoder m5550a() {
            return Charset.forName("UTF-8").newDecoder();
        }
    };

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<Charset> f7896a = new ThreadLocal<Charset>() { // from class: com.amap.api.col.3l.la.2
        @Override // java.lang.ThreadLocal
        public final /* synthetic */ Charset initialValue() {
            return m5551a();
        }

        /* JADX INFO: renamed from: a */
        public static Charset m5551a() {
            return Charset.forName("UTF-8");
        }
    };

    /* JADX INFO: renamed from: c */
    public static final ThreadLocal<CharBuffer> f7898c = new ThreadLocal<>();
}
