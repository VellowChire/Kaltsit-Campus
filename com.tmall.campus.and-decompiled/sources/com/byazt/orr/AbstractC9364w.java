package com.byazt.orr;

import com.byazt.p575oy.C9400jq;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.orr.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1096, 80})
public abstract class AbstractC9364w {

    /* JADX INFO: renamed from: vf */
    public static final String f41523vf = "w";

    /* JADX INFO: renamed from: a */
    public final Set<String> f41524a = new HashSet(1);

    /* JADX INFO: renamed from: vf */
    public abstract void mo44255vf();

    /* JADX INFO: renamed from: vf */
    public abstract void mo44256vf(String str);

    /* JADX INFO: renamed from: a */
    public synchronized boolean m44254a(String str) {
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public final synchronized boolean m44258vf(String str, int i) {
        if (i == 0) {
            return m44259vf(str, EnumC9360dt.GRANTED);
        }
        return m44259vf(str, EnumC9360dt.DENIED);
    }

    /* JADX INFO: renamed from: com.byazt.orr.w$5, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 1096, 918})
    public static /* synthetic */ class AnonymousClass5 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f41531vf;

        static {
            int[] iArr = new int[EnumC9360dt.values().length];
            f41531vf = iArr;
            try {
                iArr[EnumC9360dt.GRANTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41531vf[EnumC9360dt.DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41531vf[EnumC9360dt.NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public final synchronized boolean m44259vf(final String str, EnumC9360dt enumC9360dt) {
        this.f41524a.remove(str);
        int i = AnonymousClass5.f41531vf[enumC9360dt.ordinal()];
        if (i != 1) {
            if (i == 2) {
                C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.orr.w.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC9364w.this.mo44256vf(str);
                    }
                });
                return true;
            }
            if (i == 3) {
                if (m44254a(str)) {
                    if (this.f41524a.isEmpty()) {
                        C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.orr.w.3
                            @Override // java.lang.Runnable
                            public void run() {
                                AbstractC9364w.this.mo44255vf();
                            }
                        });
                        return true;
                    }
                } else {
                    C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.orr.w.4
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractC9364w.this.mo44256vf(str);
                        }
                    });
                    return true;
                }
            }
        } else if (this.f41524a.isEmpty()) {
            C9400jq.m44657w().post(new Runnable() { // from class: com.byazt.orr.w.1
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC9364w.this.mo44255vf();
                }
            });
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public final synchronized void m44257vf(String[] strArr) {
        Collections.addAll(this.f41524a, strArr);
    }
}
