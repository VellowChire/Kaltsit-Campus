package com.byazt.p602qc;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.qc.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1769, 73})
public abstract class AbstractC9568i {

    /* JADX INFO: renamed from: vf */
    public static final String f42929vf = "i";

    /* JADX INFO: renamed from: a */
    public Looper f42930a = Looper.getMainLooper();

    /* JADX INFO: renamed from: t */
    public final Set<String> f42931t = new HashSet(1);

    /* JADX INFO: renamed from: vf */
    public abstract void mo45886vf();

    /* JADX INFO: renamed from: vf */
    public abstract void mo45887vf(String str);

    /* JADX INFO: renamed from: a */
    public synchronized boolean m45885a(String str) {
        C8651a.m40000a(f42929vf, "permission not found:".concat(String.valueOf(str)));
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public final synchronized boolean m45889vf(@NonNull String str, int i) {
        if (i == 0) {
            return m45890vf(str, EnumC9569t.GRANTED);
        }
        return m45890vf(str, EnumC9569t.DENIED);
    }

    /* JADX INFO: renamed from: com.byazt.qc.i$5, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 1769, 598})
    public static /* synthetic */ class AnonymousClass5 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f42938vf;

        static {
            int[] iArr = new int[EnumC9569t.values().length];
            f42938vf = iArr;
            try {
                iArr[EnumC9569t.GRANTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42938vf[EnumC9569t.DENIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42938vf[EnumC9569t.NOT_FOUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public final synchronized boolean m45890vf(@NonNull final String str, EnumC9569t enumC9569t) {
        this.f42931t.remove(str);
        int i = AnonymousClass5.f42938vf[enumC9569t.ordinal()];
        if (i != 1) {
            if (i == 2) {
                new Handler(this.f42930a).post(new Runnable() { // from class: com.byazt.qc.i.2
                    @Override // java.lang.Runnable
                    public void run() {
                        AbstractC9568i.this.mo45887vf(str);
                    }
                });
                return true;
            }
            if (i == 3) {
                if (m45885a(str)) {
                    if (this.f42931t.isEmpty()) {
                        new Handler(this.f42930a).post(new Runnable() { // from class: com.byazt.qc.i.3
                            @Override // java.lang.Runnable
                            public void run() {
                                AbstractC9568i.this.mo45886vf();
                            }
                        });
                        return true;
                    }
                } else {
                    new Handler(this.f42930a).post(new Runnable() { // from class: com.byazt.qc.i.4
                        @Override // java.lang.Runnable
                        public void run() {
                            AbstractC9568i.this.mo45887vf(str);
                        }
                    });
                    return true;
                }
            }
        } else if (this.f42931t.isEmpty()) {
            new Handler(this.f42930a).post(new Runnable() { // from class: com.byazt.qc.i.1
                @Override // java.lang.Runnable
                public void run() {
                    AbstractC9568i.this.mo45886vf();
                }
            });
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public final synchronized void m45888vf(@NonNull String[] strArr) {
        Collections.addAll(this.f42931t, strArr);
    }
}
