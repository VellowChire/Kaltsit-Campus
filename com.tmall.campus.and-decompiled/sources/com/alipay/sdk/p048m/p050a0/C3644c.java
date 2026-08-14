package com.alipay.sdk.p048m.p050a0;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.alipay.sdk.m.a0.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C3644c implements FileFilter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3643b f4918a;

    public C3644c(C3643b c3643b) {
        this.f4918a = c3643b;
    }

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        return Pattern.matches("cpu[0-9]+", file.getName());
    }
}
