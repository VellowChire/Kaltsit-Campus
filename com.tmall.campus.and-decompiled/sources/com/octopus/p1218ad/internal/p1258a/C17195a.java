package com.octopus.p1218ad.internal.p1258a;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: renamed from: com.octopus.ad.internal.a.a */
/* JADX INFO: compiled from: AnimationFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17195a {
    /* JADX INFO: renamed from: a */
    public static InterfaceC17201g m74628a(EnumC17203i enumC17203i, long j, EnumC17202h enumC17202h) {
        EnumC17203i enumC17203i2 = EnumC17203i.RANDOM;
        if (enumC17203i == enumC17203i2) {
            ArrayList arrayList = new ArrayList();
            Collections.addAll(arrayList, EnumC17203i.values());
            arrayList.remove(EnumC17203i.NONE);
            arrayList.remove(enumC17203i2);
            Collections.shuffle(arrayList);
            enumC17203i = (EnumC17203i) arrayList.get(0);
        }
        int i = AnonymousClass1.f63182a[enumC17203i.ordinal()];
        if (i == 1) {
            return new C17197c(j);
        }
        if (i == 2) {
            return new C17199e(j, enumC17202h);
        }
        if (i == 3) {
            return new C17198d(j, enumC17202h);
        }
        if (i != 4) {
            return null;
        }
        return new C17200f(j, enumC17202h);
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.a.a$1, reason: invalid class name */
    /* JADX INFO: compiled from: AnimationFactory.java */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f63182a;

        static {
            int[] iArr = new int[EnumC17203i.values().length];
            f63182a = iArr;
            try {
                iArr[EnumC17203i.FADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63182a[EnumC17203i.PUSH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63182a[EnumC17203i.MOVEIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63182a[EnumC17203i.REVEAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
