package com.beizi.fusion;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: com.beizi.fusion.jj */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6314jj extends AbstractC6326k3 {
    public C6314jj(Context context, String str, int i) {
        this.f24826a = new C6398mj(context, str, i != 1 ? i != 2 ? i != 3 ? i != 6 ? null : EnumC6691wh.NATIVE : EnumC6691wh.INTERSTITIAL : EnumC6691wh.NEW_SPLASH : EnumC6691wh.REWARDEDVIDEO);
    }

    /* JADX INFO: renamed from: a */
    public void m22434a(InterfaceC6370lj interfaceC6370lj) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6398mj)) {
            ((C6398mj) abstractC6354l3).m23026a(interfaceC6370lj);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22432a(View view) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6398mj)) {
            ((C6398mj) abstractC6354l3).m23027b(view);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m22433a(ViewGroup viewGroup, C6342kj c6342kj) {
        AbstractC6354l3 abstractC6354l3 = this.f24826a;
        if (abstractC6354l3 != null && (abstractC6354l3 instanceof C6398mj)) {
            ((C6398mj) abstractC6354l3).m23025a(viewGroup, c6342kj);
        }
    }
}
