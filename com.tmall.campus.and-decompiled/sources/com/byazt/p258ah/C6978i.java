package com.byazt.p258ah;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.bhj.C7238vf;
import com.byazt.p581pe.EnumC9451t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ah.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 110, 73})
public class C6978i {

    /* JADX INFO: renamed from: vf */
    @SuppressLint({"StaticFieldLeak"})
    public static volatile C6978i f28231vf;

    /* JADX INFO: renamed from: a */
    public Context f28232a;

    /* JADX INFO: renamed from: dt */
    public C6976a f28233dt;

    /* JADX INFO: renamed from: i */
    public C6977dt f28234i;

    /* JADX INFO: renamed from: t */
    public Map<EnumC9451t, AbstractC6980t> f28235t = new HashMap();

    private C6978i(@NonNull Context context) {
        this.f28232a = context;
        this.f28233dt = new C6976a(this.f28232a);
        this.f28234i = new C6977dt(this.f28232a);
    }

    /* JADX INFO: renamed from: vf */
    public static C6978i m26731vf() {
        if (f28231vf == null) {
            throw new IllegalArgumentException("CrashContextAssembly not init");
        }
        return f28231vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m26733vf(Context context) {
        if (f28231vf == null) {
            f28231vf = new C6978i(context);
        }
    }

    @Nullable
    /* JADX INFO: renamed from: vf */
    private AbstractC6980t m26732vf(EnumC9451t enumC9451t) {
        AbstractC6980t c6979mj = this.f28235t.get(enumC9451t);
        if (c6979mj != null) {
            return c6979mj;
        }
        int i = AnonymousClass1.f28236vf[enumC9451t.ordinal()];
        if (i == 1) {
            c6979mj = new C6979mj(this.f28232a, this.f28233dt, this.f28234i);
        } else if (i == 2) {
            c6979mj = new C6981vf(this.f28232a, this.f28233dt, this.f28234i);
        } else if (i == 3) {
            c6979mj = new C6982w(this.f28232a, this.f28233dt, this.f28234i);
        }
        if (c6979mj != null) {
            this.f28235t.put(enumC9451t, c6979mj);
        }
        return c6979mj;
    }

    /* JADX INFO: renamed from: com.byazt.ah.i$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 110, 55})
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f28236vf;

        static {
            int[] iArr = new int[EnumC9451t.values().length];
            f28236vf = iArr;
            try {
                iArr[EnumC9451t.JAVA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28236vf[EnumC9451t.ANR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28236vf[EnumC9451t.CUSTOM_JAVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public C7238vf m26734vf(EnumC9451t enumC9451t, C7238vf c7238vf) {
        AbstractC6980t abstractC6980tM26732vf;
        return (enumC9451t == null || (abstractC6980tM26732vf = m26732vf(enumC9451t)) == null) ? c7238vf : abstractC6980tM26732vf.mo26735vf(c7238vf);
    }
}
