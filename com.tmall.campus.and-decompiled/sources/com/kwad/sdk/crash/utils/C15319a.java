package com.kwad.sdk.crash.utils;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.kwad.sdk.crash.utils.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15319a {
    public static final Charset US_ASCII = Charset.forName("US-ASCII");
    public static final Charset UTF_8 = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public static Charset m69820a(Charset charset) {
        return charset == null ? Charset.defaultCharset() : charset;
    }
}
