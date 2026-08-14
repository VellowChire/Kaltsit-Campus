package com.byazt.ugc;

import com.byazt.gpz.C8038dt;
import com.byazt.p505ln.C8811fo;
import com.byazt.p544nj.InterfaceC9144dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9744t;
import com.byazt.rfk.C9747y;
import com.byazt.rfk.InterfaceC9746w;
import com.byazt.rzg.EnumC9863dt;

/* JADX INFO: renamed from: com.byazt.ugc.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 502, 71})
public class C10208dt extends AbstractC9744t<EnumC9863dt, C8038dt> {
    public C10208dt(String str, String str2) {
        this.f43819t = new C8038dt(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public void m49850vf(final EnumC9863dt enumC9863dt, final C9747y c9747y) {
        this.f43818a = enumC9863dt;
        if (c9747y == null) {
            c9747y = new C9747y(System.currentTimeMillis());
        }
        C8811fo.m40999t().post(new Runnable() { // from class: com.byazt.ugc.dt.1
            @Override // java.lang.Runnable
            public void run() {
                for (InterfaceC9746w interfaceC9746w : C10208dt.this.f43820vf) {
                    if (interfaceC9746w instanceof InterfaceC9144dt) {
                        switch (AnonymousClass2.f46171vf[enumC9863dt.ordinal()]) {
                            case 1:
                                ((InterfaceC9144dt) interfaceC9746w).mo33612vf(C10208dt.this.getContext(), c9747y);
                                break;
                            case 2:
                                ((InterfaceC9144dt) interfaceC9746w).mo33605a(C10208dt.this.getContext(), c9747y);
                                break;
                            case 3:
                                ((InterfaceC9144dt) interfaceC9746w).mo33611t(C10208dt.this.getContext(), c9747y);
                                break;
                            case 4:
                                ((InterfaceC9144dt) interfaceC9746w).mo33606dt(C10208dt.this.getContext(), c9747y);
                                break;
                            case 5:
                                ((InterfaceC9144dt) interfaceC9746w).mo33609i(C10208dt.this.getContext(), c9747y);
                                break;
                            case 6:
                                ((InterfaceC9144dt) interfaceC9746w).mo33613w(C10208dt.this.getContext(), c9747y);
                                break;
                            case 7:
                                ((InterfaceC9144dt) interfaceC9746w).mo33610mj(C10208dt.this.getContext(), c9747y);
                                break;
                            case 8:
                                ((InterfaceC9144dt) interfaceC9746w).mo33614y(C10208dt.this.getContext(), c9747y);
                                break;
                            case 9:
                                ((InterfaceC9144dt) interfaceC9746w).mo33608g(C10208dt.this.getContext(), c9747y);
                                break;
                            case 10:
                                ((InterfaceC9144dt) interfaceC9746w).mo33607fo(C10208dt.this.getContext(), c9747y);
                                break;
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.ugc.dt$2, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 502, 102})
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f46171vf;

        static {
            int[] iArr = new int[EnumC9863dt.values().length];
            f46171vf = iArr;
            try {
                iArr[EnumC9863dt.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46171vf[EnumC9863dt.INITIALIZED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46171vf[EnumC9863dt.STARTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46171vf[EnumC9863dt.PREPARED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46171vf[EnumC9863dt.PLAYED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f46171vf[EnumC9863dt.BUFFERED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f46171vf[EnumC9863dt.PAUSED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f46171vf[EnumC9863dt.STOPPED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f46171vf[EnumC9863dt.COMPLETED.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f46171vf[EnumC9863dt.END.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }
}
