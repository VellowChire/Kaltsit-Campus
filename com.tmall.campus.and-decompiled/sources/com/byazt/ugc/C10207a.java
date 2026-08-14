package com.byazt.ugc;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.gpz.C8037a;
import com.byazt.p505ln.C8811fo;
import com.byazt.p544nj.InterfaceC9143a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9744t;
import com.byazt.rfk.C9747y;
import com.byazt.rfk.InterfaceC9746w;
import com.byazt.rzg.EnumC9862a;

/* JADX INFO: renamed from: com.byazt.ugc.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 502, 63})
public class C10207a extends AbstractC9744t<EnumC9862a, C8037a> {
    public C10207a(String str, String str2) {
        this.f43819t = new C8037a(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public void m49848vf(final EnumC9862a enumC9862a, final C9747y c9747y) {
        this.f43818a = enumC9862a;
        if (c9747y == null) {
            c9747y = new C9747y(System.currentTimeMillis());
        }
        C8811fo.m40999t().post(new Runnable() { // from class: com.byazt.ugc.a.1
            @Override // java.lang.Runnable
            public void run() {
                for (InterfaceC9746w interfaceC9746w : C10207a.this.f43820vf) {
                    if (interfaceC9746w instanceof InterfaceC9143a) {
                        int i = AnonymousClass2.f46167vf[enumC9862a.ordinal()];
                        if (i == 1) {
                            ((InterfaceC9143a) interfaceC9746w).mo33625vf(C10207a.this.getContext(), c9747y);
                        } else if (i == 2) {
                            ((InterfaceC9143a) interfaceC9746w).mo33622a(C10207a.this.getContext(), c9747y);
                        } else if (i == 3) {
                            ((InterfaceC9143a) interfaceC9746w).mo33624t(C10207a.this.getContext(), c9747y);
                        } else if (i == 4) {
                            ((InterfaceC9143a) interfaceC9746w).mo33623dt(C10207a.this.getContext(), c9747y);
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.ugc.a$2, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 502, SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA})
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f46167vf;

        static {
            int[] iArr = new int[EnumC9862a.values().length];
            f46167vf = iArr;
            try {
                iArr[EnumC9862a.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46167vf[EnumC9862a.REQED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46167vf[EnumC9862a.RECEIVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46167vf[EnumC9862a.LOADED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
