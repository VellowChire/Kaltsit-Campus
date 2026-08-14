package com.byazt.ugc;

import com.byazt.gpz.C8039i;
import com.byazt.p505ln.C8811fo;
import com.byazt.p544nj.InterfaceC9145i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9744t;
import com.byazt.rfk.C9747y;
import com.byazt.rfk.InterfaceC9746w;
import com.byazt.rzg.EnumC9864i;

/* JADX INFO: renamed from: com.byazt.ugc.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 502, 73})
public class C10209i extends AbstractC9744t<EnumC9864i, C8039i> {
    public C10209i(String str, String str2) {
        this.f43819t = new C8039i(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public void m49852vf(final EnumC9864i enumC9864i, final C9747y c9747y) {
        this.f43818a = enumC9864i;
        if (c9747y == null) {
            c9747y = new C9747y(System.currentTimeMillis());
        }
        C8811fo.m40999t().post(new Runnable() { // from class: com.byazt.ugc.i.1
            @Override // java.lang.Runnable
            public void run() {
                for (InterfaceC9746w interfaceC9746w : C10209i.this.f43820vf) {
                    if (interfaceC9746w instanceof InterfaceC9145i) {
                        switch (AnonymousClass2.f46175vf[enumC9864i.ordinal()]) {
                            case 1:
                                ((InterfaceC9145i) interfaceC9746w).mo33637vf(C10209i.this.getContext(), c9747y);
                                break;
                            case 2:
                                ((InterfaceC9145i) interfaceC9746w).mo33632a(C10209i.this.getContext(), c9747y);
                                break;
                            case 3:
                                ((InterfaceC9145i) interfaceC9746w).mo33636t(C10209i.this.getContext(), c9747y);
                                break;
                            case 4:
                                ((InterfaceC9145i) interfaceC9746w).mo33633dt(C10209i.this.getContext(), c9747y);
                                break;
                            case 5:
                                ((InterfaceC9145i) interfaceC9746w).mo33634i(C10209i.this.getContext(), c9747y);
                                break;
                            case 6:
                                ((InterfaceC9145i) interfaceC9746w).mo33638w(C10209i.this.getContext(), c9747y);
                                break;
                            case 7:
                                ((InterfaceC9145i) interfaceC9746w).mo33635mj(C10209i.this.getContext(), c9747y);
                                break;
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.ugc.i$2, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 502, 577})
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f46175vf;

        static {
            int[] iArr = new int[EnumC9864i.values().length];
            f46175vf = iArr;
            try {
                iArr[EnumC9864i.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46175vf[EnumC9864i.ATTACHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46175vf[EnumC9864i.FOCUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46175vf[EnumC9864i.VISIBLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46175vf[EnumC9864i.INVISIBLED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f46175vf[EnumC9864i.DETACHED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f46175vf[EnumC9864i.END.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }
}
