package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.dg */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6144dg extends AbstractC6426n3 {

    /* JADX INFO: renamed from: Z */
    private int f23548Z;

    /* JADX INFO: renamed from: a0 */
    private int f23549a0;

    public C6144dg(Context context, String str, InterfaceC6298j3 interfaceC6298j3, long j, int i) {
        super(context, str, interfaceC6298j3, j);
        this.f23549a0 = i;
    }

    @Override // com.beizi.fusion.AbstractC6426n3
    /* JADX INFO: renamed from: R */
    public void mo20712R() {
        EventBean eventBean = this.f25375b;
        if (eventBean != null) {
            eventBean.setAdType("3");
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m20713Y() {
        m23253c();
    }

    /* JADX INFO: renamed from: Z */
    public int m20714Z() {
        String strMo20401s;
        AbstractC6157e2 abstractC6157e2 = this.f25381h;
        if (abstractC6157e2 == null || (strMo20401s = abstractC6157e2.mo20401s()) == null) {
            return -1;
        }
        try {
            return Integer.parseInt(strMo20401s);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    @Override // com.beizi.fusion.AbstractC6426n3
    /* JADX INFO: renamed from: a */
    public AbstractC6157e2 mo20715a(AdSpacesBean.ForwardBean forwardBean, String str, AdSpacesBean.BuyerBean buyerBean, List list, AbstractC6157e2 abstractC6157e2) {
        buyerBean.getAdType();
        long sleepTime = forwardBean.getSleepTime();
        return this.f25370T ? new C6648v2(this.f25374a, this.f25377d, this.f25378e, sleepTime, buyerBean, forwardBean, this) : (AbstractC6558ro.m24331b().equalsIgnoreCase(str) || "BEIZI".equalsIgnoreCase(str)) ? new C6104c4(this.f25374a, this.f25377d, this.f25378e, sleepTime, buyerBean, forwardBean, this) : abstractC6157e2;
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m20717a0() {
        return this.f25384k;
    }

    /* JADX INFO: renamed from: b0 */
    public void m20718b0() {
        m23236a((ViewGroup) null);
    }

    /* JADX INFO: renamed from: c */
    public void m20719c(int i) {
        this.f23548Z = i;
    }

    /* JADX INFO: renamed from: a */
    public void m20716a(Activity activity) {
        AbstractC6157e2 abstractC6157e2;
        if (activity == null || (abstractC6157e2 = this.f25381h) == null) {
            return;
        }
        abstractC6157e2.mo20393a(activity);
    }
}
