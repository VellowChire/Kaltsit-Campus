package com.xiaomi.mipush.sdk;

import com.xiaomi.push.EnumC24351hf;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.am */
/* JADX INFO: loaded from: classes8.dex */
public /* synthetic */ class C24128am {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f75950a;

    static {
        int[] iArr = new int[EnumC24351hf.values().length];
        f75950a = iArr;
        try {
            iArr[EnumC24351hf.SendMessage.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f75950a[EnumC24351hf.Registration.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f75950a[EnumC24351hf.UnRegistration.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f75950a[EnumC24351hf.Subscription.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f75950a[EnumC24351hf.UnSubscription.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f75950a[EnumC24351hf.Command.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f75950a[EnumC24351hf.Notification.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
    }
}
