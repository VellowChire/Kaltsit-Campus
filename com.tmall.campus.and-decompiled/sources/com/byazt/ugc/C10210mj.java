package com.byazt.ugc;

import com.byazt.gpz.C8044y;
import com.byazt.p505ln.C8811fo;
import com.byazt.p544nj.InterfaceC9146mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9744t;
import com.byazt.rfk.C9747y;
import com.byazt.rfk.InterfaceC9746w;
import com.byazt.rzg.EnumC9865mj;

/* JADX INFO: renamed from: com.byazt.ugc.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 502, 120})
public class C10210mj extends AbstractC9744t<EnumC9865mj, C8044y> {
    public C10210mj(String str, String str2) {
        this.f43819t = new C8044y(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public void m49854vf(final EnumC9865mj enumC9865mj, final C9747y c9747y) {
        this.f43818a = enumC9865mj;
        if (c9747y == null) {
            c9747y = new C9747y(System.currentTimeMillis());
        }
        C8811fo.m40999t().post(new Runnable() { // from class: com.byazt.ugc.mj.1
            @Override // java.lang.Runnable
            public void run() {
                for (InterfaceC9746w interfaceC9746w : C10210mj.this.f43820vf) {
                    if (interfaceC9746w instanceof InterfaceC9146mj) {
                        switch (AnonymousClass2.f46179vf[enumC9865mj.ordinal()]) {
                            case 1:
                                ((InterfaceC9146mj) interfaceC9746w).mo33649vf(C10210mj.this.getContext(), c9747y);
                                break;
                            case 2:
                                ((InterfaceC9146mj) interfaceC9746w).mo33644a(C10210mj.this.getContext(), c9747y);
                                break;
                            case 3:
                                ((InterfaceC9146mj) interfaceC9746w).mo33648t(C10210mj.this.getContext(), c9747y);
                                break;
                            case 4:
                                ((InterfaceC9146mj) interfaceC9746w).mo33645dt(C10210mj.this.getContext(), c9747y);
                                break;
                            case 5:
                                ((InterfaceC9146mj) interfaceC9746w).mo33646i(C10210mj.this.getContext(), c9747y);
                                break;
                            case 6:
                                ((InterfaceC9146mj) interfaceC9746w).mo33650w(C10210mj.this.getContext(), c9747y);
                                break;
                            case 7:
                                ((InterfaceC9146mj) interfaceC9746w).mo33647mj(C10210mj.this.getContext(), c9747y);
                                break;
                            case 8:
                                ((InterfaceC9146mj) interfaceC9746w).mo33651y(C10210mj.this.getContext(), c9747y);
                                break;
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.ugc.mj$2, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 502, 219})
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f46179vf;

        static {
            int[] iArr = new int[EnumC9865mj.values().length];
            f46179vf = iArr;
            try {
                iArr[EnumC9865mj.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46179vf[EnumC9865mj.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46179vf[EnumC9865mj.LOADED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46179vf[EnumC9865mj.RENDER_STARTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f46179vf[EnumC9865mj.RENDERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f46179vf[EnumC9865mj.SHOWED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f46179vf[EnumC9865mj.CLICKED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f46179vf[EnumC9865mj.END.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }
}
