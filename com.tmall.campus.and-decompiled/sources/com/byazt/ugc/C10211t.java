package com.byazt.ugc;

import com.byazt.gpz.C8041t;
import com.byazt.p505ln.C8811fo;
import com.byazt.p544nj.InterfaceC9147t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9744t;
import com.byazt.rfk.C9747y;
import com.byazt.rfk.InterfaceC9746w;
import com.byazt.rzg.EnumC9866t;

/* JADX INFO: renamed from: com.byazt.ugc.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 502, 15})
public class C10211t extends AbstractC9744t<EnumC9866t, C8041t> {
    public C10211t(String str, String str2) {
        this.f43819t = new C8041t(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public void m49856vf(final EnumC9866t enumC9866t, final C9747y c9747y) {
        this.f43818a = enumC9866t;
        if (c9747y == null) {
            c9747y = new C9747y(System.currentTimeMillis());
        }
        C8811fo.m40999t().post(new Runnable() { // from class: com.byazt.ugc.t.1
            @Override // java.lang.Runnable
            public void run() {
                for (InterfaceC9746w interfaceC9746w : C10211t.this.f43820vf) {
                    if (interfaceC9746w instanceof InterfaceC9147t) {
                        switch (AnonymousClass2.f46183vf[enumC9866t.ordinal()]) {
                            case 1:
                                ((InterfaceC9147t) interfaceC9746w).mo33598vf(C10211t.this.getContext(), c9747y);
                                break;
                            case 2:
                                ((InterfaceC9147t) interfaceC9746w).mo33593a(C10211t.this.getContext(), c9747y);
                                break;
                            case 3:
                                ((InterfaceC9147t) interfaceC9746w).mo33597t(C10211t.this.getContext(), c9747y);
                                break;
                            case 4:
                                ((InterfaceC9147t) interfaceC9746w).mo33594dt(C10211t.this.getContext(), c9747y);
                                break;
                            case 5:
                                ((InterfaceC9147t) interfaceC9746w).mo33595i(C10211t.this.getContext(), c9747y);
                                break;
                            case 6:
                                ((InterfaceC9147t) interfaceC9746w).mo33599w(C10211t.this.getContext(), c9747y);
                                break;
                            case 7:
                                ((InterfaceC9147t) interfaceC9746w).mo33596mj(C10211t.this.getContext(), c9747y);
                                break;
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.ugc.t$2, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 502, 200})
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f46183vf;

        static {
            int[] iArr = new int[EnumC9866t.values().length];
            f46183vf = iArr;
            try {
                iArr[EnumC9866t.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46183vf[EnumC9866t.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46183vf[EnumC9866t.SHOWED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46183vf[EnumC9866t.VISIBLED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46183vf[EnumC9866t.INVISIBLED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f46183vf[EnumC9866t.CLICKED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f46183vf[EnumC9866t.END.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }
}
