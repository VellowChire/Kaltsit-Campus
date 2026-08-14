package com.beizi.fusion;

import android.content.Context;
import android.view.ViewGroup;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.AppEventId;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.oi */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6469oi extends AbstractC6426n3 {

    /* JADX INFO: renamed from: Z */
    private float f25566Z;

    /* JADX INFO: renamed from: a0 */
    private float f25567a0;

    /* JADX INFO: renamed from: b0 */
    private int f25568b0;

    public C6469oi(Context context, String str, InterfaceC6298j3 interfaceC6298j3, long j, int i) {
        super(context, str, interfaceC6298j3, j);
        this.f25568b0 = i;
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
    public void m23512Y() {
        m23253c();
    }

    /* JADX INFO: renamed from: Z */
    public int m23513Z() {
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
        if (this.f25370T) {
            return new C6749x2(this.f25374a, this.f25377d, this.f25378e, sleepTime, buyerBean, forwardBean, this.f25566Z, this.f25567a0, this);
        }
        if (!AbstractC6558ro.m24331b().equalsIgnoreCase(str) && !"BEIZI".equalsIgnoreCase(str)) {
            return abstractC6157e2;
        }
        int i = this.f25568b0;
        return i == 4 ? new C6159e4(this.f25374a, this.f25377d, this.f25378e, sleepTime, buyerBean, forwardBean, this, this.f25566Z, this.f25567a0) : i == 5 ? new C6188f4(this.f25374a, this.f25377d, this.f25378e, sleepTime, buyerBean, forwardBean, this, this.f25566Z, this.f25567a0) : new C6244h4(this.f25374a, this.f25377d, this.f25378e, sleepTime, buyerBean, forwardBean, this, this.f25566Z, this.f25567a0);
    }

    /* JADX INFO: renamed from: a0 */
    public void m23515a0() {
        AbstractC6157e2 abstractC6157e2 = this.f25381h;
        if (abstractC6157e2 != null) {
            abstractC6157e2.mo20836V();
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m23516b0() {
        m23232a();
    }

    /* JADX INFO: renamed from: a */
    public void m23514a(float f, float f2) {
        this.f25566Z = f;
        this.f25567a0 = f2;
        m23236a((ViewGroup) null);
    }
}
