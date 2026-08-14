package com.xiaomi.push.service;

import com.xiaomi.push.EnumC24357hl;
import com.xiaomi.push.EnumC24358hm;

/* JADX INFO: renamed from: com.xiaomi.push.service.at */
/* JADX INFO: loaded from: classes8.dex */
public /* synthetic */ class C24459at {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int[] f77936a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int[] f77937b;

    static {
        int[] iArr = new int[EnumC24358hm.values().length];
        f77937b = iArr;
        try {
            iArr[EnumC24358hm.INT.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f77937b[EnumC24358hm.LONG.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f77937b[EnumC24358hm.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f77937b[EnumC24358hm.BOOLEAN.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        int[] iArr2 = new int[EnumC24357hl.values().length];
        f77936a = iArr2;
        try {
            iArr2[EnumC24357hl.MISC_CONFIG.ordinal()] = 1;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f77936a[EnumC24357hl.PLUGIN_CONFIG.ordinal()] = 2;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
