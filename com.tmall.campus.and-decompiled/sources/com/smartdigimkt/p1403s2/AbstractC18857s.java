package com.smartdigimkt.p1403s2;

import android.webkit.ConsoleMessage;

/* JADX INFO: renamed from: com.smartdigimkt.s2.s */
/* JADX INFO: loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC18857s {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f68854a;

    static {
        int[] iArr = new int[ConsoleMessage.MessageLevel.values().length];
        f68854a = iArr;
        try {
            iArr[ConsoleMessage.MessageLevel.LOG.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f68854a[ConsoleMessage.MessageLevel.WARNING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f68854a[ConsoleMessage.MessageLevel.ERROR.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f68854a[ConsoleMessage.MessageLevel.TIP.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f68854a[ConsoleMessage.MessageLevel.DEBUG.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
