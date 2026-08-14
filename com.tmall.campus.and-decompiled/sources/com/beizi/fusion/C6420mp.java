package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.mp */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6420mp extends AbstractC6326k3 {

    /* JADX INFO: renamed from: b */
    private int f25323b;

    /* JADX INFO: renamed from: c */
    private List f25324c;

    /* JADX INFO: renamed from: d */
    private View f25325d;

    public C6420mp(Context context, String str, InterfaceC6441ni interfaceC6441ni) {
        C6091bj c6091bj = new C6091bj(context, str, 1);
        this.f24826a = c6091bj;
        c6091bj.m20223a(interfaceC6441ni);
    }

    /* JADX INFO: renamed from: a */
    public void m23142a(int i, View view, View view2, String str) {
        int iM23146x = m23146x();
        boolean zM23030a = AbstractC6400ml.m23030a(iM23146x);
        AbstractC6440nh.m23344c("BeiZisAd", "percent = " + iM23146x + ",isPass = " + zM23030a);
        if (zM23030a) {
            this.f25325d = AbstractC6782y7.m26124a(i, view, view2, str);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m23145b(int i) {
        this.f25323b = i;
    }

    /* JADX INFO: renamed from: x */
    public int m23146x() {
        int iIntValue;
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 == null || !(abstractC6354l3 instanceof C6091bj)) {
            return -1;
        }
        String strMo20225s = ((C6091bj) abstractC6354l3).mo20225s();
        if (TextUtils.isEmpty(strMo20225s)) {
            return -1;
        }
        List<Pair> list = this.f25324c;
        if (list != null) {
            iIntValue = -1;
            for (Pair pair : list) {
                if (strMo20225s.contains((CharSequence) pair.first)) {
                    iIntValue = ((Integer) pair.second).intValue();
                }
            }
        } else {
            iIntValue = -1;
        }
        return iIntValue == -1 ? this.f25323b : iIntValue;
    }

    /* JADX INFO: renamed from: y */
    public void m23147y() {
        View view = this.f25325d;
        if (view != null) {
            AbstractC6181eq.m21115a(view);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m23144a(List list) {
        this.f25324c = list;
    }

    /* JADX INFO: renamed from: a */
    public void m23143a(View view, InterfaceC6552ri interfaceC6552ri) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 == null || view == null || interfaceC6552ri == null || !(abstractC6354l3 instanceof C6091bj)) {
            return;
        }
        ((C6091bj) abstractC6354l3).m20222a(view, interfaceC6552ri);
    }
}
