package com.byazt.ugc;

import com.byazt.gpz.C8042vf;
import com.byazt.p505ln.C8811fo;
import com.byazt.p544nj.InterfaceC9148vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9744t;
import com.byazt.rfk.C9747y;
import com.byazt.rfk.InterfaceC9746w;
import com.byazt.rzg.EnumC9867vf;

/* JADX INFO: renamed from: com.byazt.ugc.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 502, 16})
public class C10212vf extends AbstractC9744t<EnumC9867vf, C8042vf> {
    public C10212vf(String str, String str2) {
        this.f43819t = new C8042vf(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public void m49858vf(final EnumC9867vf enumC9867vf, final C9747y c9747y) {
        this.f43818a = enumC9867vf;
        if (c9747y == null) {
            c9747y = new C9747y(System.currentTimeMillis());
        }
        C8811fo.m40999t().post(new Runnable() { // from class: com.byazt.ugc.vf.1
            @Override // java.lang.Runnable
            public void run() {
                for (InterfaceC9746w interfaceC9746w : C10212vf.this.f43820vf) {
                    if (interfaceC9746w instanceof InterfaceC9148vf) {
                        switch (AnonymousClass2.f46187vf[enumC9867vf.ordinal()]) {
                            case 1:
                                ((InterfaceC9148vf) interfaceC9746w).mo33585vf(C10212vf.this.getContext(), c9747y);
                                break;
                            case 2:
                                ((InterfaceC9148vf) interfaceC9746w).mo33578a(C10212vf.this.getContext(), c9747y);
                                break;
                            case 3:
                                ((InterfaceC9148vf) interfaceC9746w).mo33584t(C10212vf.this.getContext(), c9747y);
                                break;
                            case 4:
                                ((InterfaceC9148vf) interfaceC9746w).mo33579dt(C10212vf.this.getContext(), c9747y);
                                break;
                            case 5:
                                ((InterfaceC9148vf) interfaceC9746w).mo33582i(C10212vf.this.getContext(), c9747y);
                                break;
                            case 6:
                                ((InterfaceC9148vf) interfaceC9746w).mo33586w(C10212vf.this.getContext(), c9747y);
                                break;
                            case 7:
                                ((InterfaceC9148vf) interfaceC9746w).mo33583mj(C10212vf.this.getContext(), c9747y);
                                break;
                            case 8:
                                ((InterfaceC9148vf) interfaceC9746w).mo33587y(C10212vf.this.getContext(), c9747y);
                                break;
                            case 9:
                                ((InterfaceC9148vf) interfaceC9746w).mo33581g(C10212vf.this.getContext(), c9747y);
                                break;
                            case 10:
                                ((InterfaceC9148vf) interfaceC9746w).mo33580fo(C10212vf.this.getContext(), c9747y);
                                break;
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.ugc.vf$2, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 502, 42})
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f46187vf;

        static {
            int[] iArr = new int[EnumC9867vf.values().length];
            f46187vf = iArr;
            try {
                iArr[EnumC9867vf.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46187vf[EnumC9867vf.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46187vf[EnumC9867vf.MARKET_OPENED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46187vf[EnumC9867vf.MARKET_CLOSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46187vf[EnumC9867vf.DOWNLOAD_STARTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f46187vf[EnumC9867vf.DOWNLOAD_PAUSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f46187vf[EnumC9867vf.DOWNLOAD_FAILED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f46187vf[EnumC9867vf.DOWNLOAD_CANCELED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f46187vf[EnumC9867vf.DOWNLOAD_FINISHED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f46187vf[EnumC9867vf.END.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }
}
