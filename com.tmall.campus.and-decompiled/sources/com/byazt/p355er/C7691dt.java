package com.byazt.p355er;

import android.text.TextUtils;
import com.byazt.p280bh.AbstractC7204vf;
import com.byazt.p291bw.C7303vf;
import com.byazt.p315cx.C7454mj;
import com.byazt.p483kk.C8651a;
import com.byazt.p617qv.InterfaceC9670a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.qrv.C9655a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.er.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1043, 71})
public class C7691dt extends AbstractC7204vf {

    /* JADX INFO: renamed from: vf */
    public C7454mj f32741vf;

    public C7691dt(C7454mj c7454mj) {
        this.f32741vf = c7454mj;
    }

    @Override // com.byazt.p280bh.AbstractC7204vf
    public void loadDrawAdByAdm(String str, C9655a c9655a) {
        loadByAdm(str, c9655a);
    }

    public void loadByAdm(String str, final C9655a c9655a) {
        C7454mj c7454mj;
        if (!TextUtils.isEmpty(str) && (c7454mj = this.f32741vf) != null && c9655a != null) {
            c7454mj.m31547vf(str, new InterfaceC9670a() { // from class: com.byazt.er.dt.1
                @Override // com.byazt.p617qv.InterfaceC9670a
                /* JADX INFO: renamed from: vf */
                public void mo33315vf(List<AbstractC10288t> list) {
                    if (list != null) {
                        ArrayList arrayList = new ArrayList();
                        for (AbstractC10288t abstractC10288t : list) {
                            if (abstractC10288t != null) {
                                arrayList.add(new C7693vf(C7691dt.this.f32741vf, abstractC10288t, C7691dt.this.f32741vf.m31405tn()));
                            }
                        }
                        c9655a.mo39225vf(arrayList);
                        return;
                    }
                    c9655a.mo39225vf(null);
                }

                @Override // com.byazt.p617qv.InterfaceC9670a
                /* JADX INFO: renamed from: vf */
                public void mo33314vf(C7303vf c7303vf) {
                    if (c7303vf != null) {
                        c9655a.mo39224vf(c7303vf.f30746vf, c7303vf.f30742a);
                    }
                }
            });
        } else {
            C8651a.m40003dt("TMe", "adm 参数错误 或者 drawTokenInfo is null");
        }
    }
}
