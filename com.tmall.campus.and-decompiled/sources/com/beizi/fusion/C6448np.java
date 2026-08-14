package com.beizi.fusion;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.AppEventId;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.np */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6448np extends AbstractC6426n3 {

    /* JADX INFO: renamed from: Z */
    private int f25518Z;

    public C6448np(Context context, String str, InterfaceC6298j3 interfaceC6298j3, long j, int i) {
        super(context, str, interfaceC6298j3, j);
        this.f25518Z = i;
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
    public void m23441Y() {
        m23253c();
    }

    /* JADX INFO: renamed from: Z */
    public boolean m23442Z() {
        return this.f25384k;
    }

    @Override // com.beizi.fusion.AbstractC6426n3
    /* JADX INFO: renamed from: a */
    public AbstractC6157e2 mo20715a(AdSpacesBean.ForwardBean forwardBean, String str, AdSpacesBean.BuyerBean buyerBean, List list, AbstractC6157e2 abstractC6157e2) {
        return (AbstractC6558ro.m24331b().equalsIgnoreCase(str) || "BEIZI".equalsIgnoreCase(str)) ? new ViewOnClickListenerC6511q4(this.f25374a, forwardBean.getSleepTime(), buyerBean, forwardBean, this, this.f25518Z) : abstractC6157e2;
    }

    /* JADX INFO: renamed from: a0 */
    public void m23444a0() {
        m23236a((ViewGroup) null);
    }

    /* JADX INFO: renamed from: b0 */
    public void m23445b0() {
        m23232a();
    }

    /* JADX INFO: renamed from: a */
    public void m23443a(Activity activity) {
        AbstractC6157e2 abstractC6157e2;
        if (activity == null || (abstractC6157e2 = this.f25381h) == null) {
            return;
        }
        abstractC6157e2.mo20393a(activity);
    }
}
