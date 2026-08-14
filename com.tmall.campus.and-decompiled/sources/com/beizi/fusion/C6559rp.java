package com.beizi.fusion;

import android.content.Context;
import android.view.ViewGroup;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.AppEventId;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.rp */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6559rp extends AbstractC6426n3 {
    public C6559rp(Context context, String str, InterfaceC6298j3 interfaceC6298j3, long j) {
        super(context, str, interfaceC6298j3, j);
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
    public void m24332Y() {
        m23253c();
    }

    /* JADX INFO: renamed from: Z */
    public int m24333Z() {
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
        return (AbstractC6558ro.m24331b().equalsIgnoreCase(str) || "BEIZI".equalsIgnoreCase(str)) ? new C6566s4(this.f25374a, this.f25378e, buyerBean, forwardBean, this) : abstractC6157e2;
    }

    /* JADX INFO: renamed from: a0 */
    public void m24335a0() {
        m23236a((ViewGroup) null);
    }

    /* JADX INFO: renamed from: c */
    public void m24336c(ViewGroup viewGroup) {
        AbstractC6157e2 abstractC6157e2;
        if (viewGroup == null || (abstractC6157e2 = this.f25381h) == null) {
            return;
        }
        abstractC6157e2.mo20847a(viewGroup);
    }

    /* JADX INFO: renamed from: a */
    public void m24334a(UnifiedSplashActionData unifiedSplashActionData) {
        AbstractC6157e2 abstractC6157e2;
        if (unifiedSplashActionData == null || (abstractC6157e2 = this.f25381h) == null) {
            return;
        }
        abstractC6157e2.mo20849a(unifiedSplashActionData);
    }
}
