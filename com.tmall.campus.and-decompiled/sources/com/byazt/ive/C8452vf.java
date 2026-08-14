package com.byazt.ive;

import android.text.TextUtils;
import com.byazt.p280bh.AbstractC7203a;
import com.byazt.p291bw.C7303vf;
import com.byazt.p315cx.C7450g;
import com.byazt.p321de.InterfaceC7493dt;
import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.byazt.qrv.C9659t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ive.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 547, 16})
public class C8452vf extends AbstractC7203a {

    /* JADX INFO: renamed from: vf */
    public C7450g f37254vf;

    public C8452vf(C7450g c7450g) {
        this.f37254vf = c7450g;
    }

    @Override // com.byazt.p280bh.AbstractC7203a
    public void loadNativeAdByAdm(String str, C9659t c9659t) {
        loadAdByAdm(str, c9659t);
    }

    public void loadAdByAdm(String str, final C9659t c9659t) {
        C7450g c7450g;
        if (!TextUtils.isEmpty(str) && (c7450g = this.f37254vf) != null && c9659t != null) {
            c7450g.m31470vf(str, new InterfaceC7493dt() { // from class: com.byazt.ive.vf.1
                @Override // com.byazt.p321de.InterfaceC7493dt
                /* JADX INFO: renamed from: vf */
                public void mo32041vf(List<AbstractC10288t> list) {
                    if (list != null) {
                        ArrayList arrayList = new ArrayList();
                        for (AbstractC10288t abstractC10288t : list) {
                            if (abstractC10288t != null) {
                                arrayList.add(new C8448a(C8452vf.this.f37254vf, abstractC10288t, C8452vf.this.f37254vf.m31405tn()));
                            }
                        }
                        c9659t.mo39255vf(arrayList);
                        return;
                    }
                    c9659t.mo39255vf(null);
                }

                @Override // com.byazt.p321de.InterfaceC7493dt
                /* JADX INFO: renamed from: vf */
                public void mo32040vf(C7303vf c7303vf) {
                    if (c7303vf != null) {
                        c9659t.mo39254vf(c7303vf.f30746vf, c7303vf.f30742a);
                    }
                }
            });
        } else {
            C8651a.m40003dt("TMe", "adm 参数错误 或者 nativeAdManager is null");
        }
    }
}
