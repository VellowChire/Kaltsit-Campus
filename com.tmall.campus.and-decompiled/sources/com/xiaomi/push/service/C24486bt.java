package com.xiaomi.push.service;

import com.xiaomi.push.EnumC24351hf;

/* JADX INFO: renamed from: com.xiaomi.push.service.bt */
/* JADX INFO: loaded from: classes8.dex */
public /* synthetic */ class C24486bt {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f78063a;

    static {
        int[] iArr = new int[EnumC24351hf.values().length];
        f78063a = iArr;
        try {
            iArr[EnumC24351hf.Registration.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f78063a[EnumC24351hf.UnRegistration.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f78063a[EnumC24351hf.Subscription.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f78063a[EnumC24351hf.UnSubscription.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f78063a[EnumC24351hf.SendMessage.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f78063a[EnumC24351hf.AckMessage.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f78063a[EnumC24351hf.SetConfig.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f78063a[EnumC24351hf.ReportFeedback.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f78063a[EnumC24351hf.Notification.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f78063a[EnumC24351hf.Command.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
    }
}
