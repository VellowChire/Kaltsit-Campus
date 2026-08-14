package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.AppEventId;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.km */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6345km extends AbstractC6426n3 {

    /* JADX INFO: renamed from: Z */
    private int f24881Z;

    /* JADX INFO: renamed from: a0 */
    private String f24882a0;

    /* JADX INFO: renamed from: b0 */
    private String f24883b0;

    public C6345km(Context context, String str, InterfaceC6298j3 interfaceC6298j3, long j, int i) {
        super(context, str, interfaceC6298j3, j);
        this.f24881Z = i;
    }

    @Override // com.beizi.fusion.AbstractC6426n3
    /* JADX INFO: renamed from: R */
    public void mo20712R() {
        AppEventId.getInstance(AbstractC6426n3.f25349X).setAppRewardedVideoRequest(this.f25385l);
        EventBean eventBean = this.f25375b;
        if (eventBean != null) {
            eventBean.setAdType("1");
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m22597Y() {
        m23253c();
    }

    /* JADX INFO: renamed from: Z */
    public int m22598Z() {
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
        return this.f25370T ? new C6777y2(this.f25374a, this.f25377d, this.f25378e, sleepTime, buyerBean, forwardBean, m22601b0(), m22600a0(), this) : (AbstractC6558ro.m24331b().equalsIgnoreCase(str) || "BEIZI".equalsIgnoreCase(str)) ? new C6272i4(this.f25374a, this.f25377d, this.f25378e, sleepTime, buyerBean, forwardBean, m22601b0(), m22600a0(), this) : abstractC6157e2;
    }

    /* JADX INFO: renamed from: a0 */
    public String m22600a0() {
        return this.f24883b0;
    }

    /* JADX INFO: renamed from: b0 */
    public String m22601b0() {
        return this.f24882a0;
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m22602c0() {
        return this.f25384k;
    }

    /* JADX INFO: renamed from: d0 */
    public void m22603d0() {
        m23236a((ViewGroup) null);
    }

    /* JADX INFO: renamed from: n */
    public void m22604n(String str) {
        this.f24883b0 = str;
    }

    /* JADX INFO: renamed from: o */
    public void m22605o(String str) {
        this.f24882a0 = str;
    }

    /* JADX INFO: renamed from: a */
    public void m22599a(Activity activity) {
        AbstractC6157e2 abstractC6157e2;
        if (activity == null || (abstractC6157e2 = this.f25381h) == null) {
            return;
        }
        abstractC6157e2.mo20393a(activity);
    }
}
