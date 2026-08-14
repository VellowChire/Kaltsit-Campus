package com.byazt.p401gx;

import android.text.TextUtils;
import com.byazt.p650sf.C9914vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10336a;
import com.byazt.p809zf.C11065a;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.gx.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1318, 63})
public class C8082a {

    /* JADX INFO: renamed from: com.byazt.gx.a$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo33840vf(AbstractC10337dt abstractC10337dt, C11065a c11065a);

        /* JADX INFO: renamed from: vf */
        void mo33841vf(AbstractC10337dt abstractC10337dt, IOException iOException);
    }

    /* JADX INFO: renamed from: vf */
    public static void m36260vf(String str, File file, String str2, final vf vfVar) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        C10336a c10336aMo44660dt = C9914vf.m47892vf().m47896t().mo44660dt();
        c10336aMo44660dt.m50510vf(str);
        c10336aMo44660dt.m50501vf(file.getAbsolutePath(), str2);
        c10336aMo44660dt.m50500vf(new AbstractC10149vf() { // from class: com.byazt.gx.a.1
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo33840vf(abstractC10337dt, c11065a);
                }
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo33841vf(abstractC10337dt, iOException);
                }
            }
        });
    }
}
