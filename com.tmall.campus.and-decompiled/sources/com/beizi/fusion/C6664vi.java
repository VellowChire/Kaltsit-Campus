package com.beizi.fusion;

import android.content.Context;
import android.view.ViewGroup;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.AppEventId;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.vi */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6664vi extends AbstractC6426n3 {

    /* JADX INFO: renamed from: Z */
    private int f26814Z;

    /* JADX INFO: renamed from: a0 */
    private boolean f26815a0;

    /* JADX INFO: renamed from: b0 */
    private boolean f26816b0;

    public C6664vi(Context context, String str, InterfaceC6298j3 interfaceC6298j3, long j, int i) {
        super(context, str, interfaceC6298j3, j);
        this.f26814Z = i;
    }

    @Override // com.beizi.fusion.AbstractC6426n3
    /* JADX INFO: renamed from: R */
    public void mo20712R() {
        AppEventId.getInstance(AbstractC6426n3.f25349X).setAppNativeRequest(this.f25385l);
        EventBean eventBean = this.f25375b;
        if (eventBean != null) {
            eventBean.setAdType("5");
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m25024Y() {
        m23253c();
    }

    /* JADX INFO: renamed from: Z */
    public int m25025Z() {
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
        long sleepTime = forwardBean.getSleepTime();
        return this.f25370T ? new C6676w2(this.f25374a, this.f25377d, this.f25378e, sleepTime, buyerBean, forwardBean, this) : (AbstractC6558ro.m24331b().equalsIgnoreCase(str) || "BEIZI".equalsIgnoreCase(str)) ? new C6216g4(this.f25374a, this.f25378e, sleepTime, buyerBean, forwardBean, this, this.f26814Z, this.f26815a0, this.f26816b0) : abstractC6157e2;
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m25026a0() {
        return this.f25384k;
    }

    /* JADX INFO: renamed from: b */
    public void m25027b(boolean z) {
        this.f26815a0 = z;
    }

    /* JADX INFO: renamed from: b0 */
    public void m25028b0() {
        m23236a((ViewGroup) null);
    }

    /* JADX INFO: renamed from: c */
    public void m25029c(boolean z) {
        this.f26816b0 = z;
    }

    /* JADX INFO: renamed from: c0 */
    public void m25030c0() {
        m23232a();
    }
}
