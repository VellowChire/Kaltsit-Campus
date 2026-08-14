package com.byazt.ugc;

import com.byazt.gpz.C8043w;
import com.byazt.p505ln.C8811fo;
import com.byazt.p544nj.InterfaceC9149w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.AbstractC9744t;
import com.byazt.rfk.C9747y;
import com.byazt.rfk.InterfaceC9746w;
import com.byazt.rzg.EnumC9868w;

/* JADX INFO: renamed from: com.byazt.ugc.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 502, 80})
public class C10213w extends AbstractC9744t<EnumC9868w, C8043w> {
    public C10213w(String str, String str2) {
        this.f43819t = new C8043w(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public void m49860vf(final EnumC9868w enumC9868w, final C9747y c9747y) {
        this.f43818a = enumC9868w;
        if (c9747y == null) {
            c9747y = new C9747y(System.currentTimeMillis());
        }
        C8811fo.m40999t().post(new Runnable() { // from class: com.byazt.ugc.w.1
            @Override // java.lang.Runnable
            public void run() {
                for (InterfaceC9746w interfaceC9746w : C10213w.this.f43820vf) {
                    if (interfaceC9746w instanceof InterfaceC9149w) {
                        int i = AnonymousClass2.f46191vf[enumC9868w.ordinal()];
                        if (i == 1) {
                            ((InterfaceC9149w) interfaceC9746w).mo33620vf(C10213w.this.getContext(), c9747y);
                        } else if (i == 2) {
                            ((InterfaceC9149w) interfaceC9746w).mo33617a(C10213w.this.getContext(), c9747y);
                        } else if (i == 3) {
                            ((InterfaceC9149w) interfaceC9746w).mo33619t(C10213w.this.getContext(), c9747y);
                        } else if (i == 4) {
                            ((InterfaceC9149w) interfaceC9746w).mo33618dt(C10213w.this.getContext(), c9747y);
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.byazt.ugc.w$2, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 502, 25})
    public static /* synthetic */ class AnonymousClass2 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f46191vf;

        static {
            int[] iArr = new int[EnumC9868w.values().length];
            f46191vf = iArr;
            try {
                iArr[EnumC9868w.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f46191vf[EnumC9868w.FOREGROUNDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f46191vf[EnumC9868w.BACKGROUNDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f46191vf[EnumC9868w.END.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }
}
