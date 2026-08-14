package com.byazt.p817zn;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.byazt.ezd.C7726a;
import com.byazt.ezd.C7727vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p593ps.C9519a;
import com.byazt.p595pw.C9530i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10778c;
import com.byazt.p772xn.InterfaceC10800qa;

/* JADX INFO: renamed from: com.byazt.zn.qa */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 50})
public class C11138qa {

    /* JADX INFO: renamed from: com.byazt.zn.qa$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo40303vf();

        /* JADX INFO: renamed from: vf */
        void mo40304vf(C7726a c7726a, InterfaceC10800qa interfaceC10800qa);
    }

    /* JADX INFO: renamed from: vf */
    public static void m54613vf(C9519a c9519a, int i, int i2, final vf vfVar, String str, int i3, InterfaceC10778c interfaceC10778c, boolean z) {
        C8826qa.m41125dt("splashLoadAd", " getImageBytes url ".concat(String.valueOf(c9519a)));
        C9530i.m45672vf().m45674t().m33755vf(c9519a, new C7727vf.a() { // from class: com.byazt.zn.qa.1
            @Override // com.byazt.ezd.C7727vf.a
            /* JADX INFO: renamed from: vf */
            public void mo33758vf(InterfaceC10800qa interfaceC10800qa, C7726a c7726a) {
                vf vfVar2;
                if (c7726a.m33744dt() && (vfVar2 = vfVar) != null) {
                    vfVar2.mo40304vf(c7726a, interfaceC10800qa);
                    return;
                }
                vf vfVar3 = vfVar;
                if (vfVar3 != null) {
                    vfVar3.mo40303vf();
                }
            }

            @Override // com.byazt.ezd.C7727vf.a
            /* JADX INFO: renamed from: vf */
            public void mo33757vf(int i4, String str2, Throwable th) {
                vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo40303vf();
                }
            }
        }, i, i2, str, i3, interfaceC10778c, z);
    }

    /* JADX INFO: renamed from: vf */
    public static Drawable m54612vf(byte[] bArr, int i) {
        if (bArr == null || bArr.length <= 0) {
            return new ColorDrawable(0);
        }
        try {
            return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
        } catch (Throwable unused) {
            return new ColorDrawable(0);
        }
    }
}
