package com.beizi.fusion;

import android.content.Context;
import android.view.ViewGroup;
import com.beizi.fusion.bzunified.BeiZiUnifiedAdListener;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.AppEventId;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.r4 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6538r4 extends AbstractC6426n3 {
    public C6538r4(Context context, String str, int i, BeiZiUnifiedAdListener beiZiUnifiedAdListener) {
        super(context, str, beiZiUnifiedAdListener, i);
    }

    @Override // com.beizi.fusion.AbstractC6426n3
    /* JADX INFO: renamed from: R */
    public void mo20712R() {
        AppEventId.getInstance(AbstractC6426n3.f25349X).setAppSplashRequest(this.f25385l);
        EventBean eventBean = this.f25375b;
        if (eventBean != null) {
            eventBean.setAdType("5");
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m24076Y() {
        m23253c();
    }

    /* JADX INFO: renamed from: Z */
    public boolean m24077Z() {
        return this.f25384k;
    }

    @Override // com.beizi.fusion.AbstractC6426n3
    /* JADX INFO: renamed from: a */
    public AbstractC6157e2 mo20715a(AdSpacesBean.ForwardBean forwardBean, String str, AdSpacesBean.BuyerBean buyerBean, List list, AbstractC6157e2 abstractC6157e2) {
        return (AbstractC6558ro.m24331b().equalsIgnoreCase(str) || "BEIZI".equalsIgnoreCase(str)) ? new C6483p4(this.f25374a, this.f25378e, forwardBean.getSleepTime(), buyerBean, forwardBean, this) : abstractC6157e2;
    }

    /* JADX INFO: renamed from: a0 */
    public void m24078a0() {
        m23236a((ViewGroup) null);
    }
}
