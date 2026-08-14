package com.beizi.fusion;

import android.content.Context;
import android.view.ViewGroup;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.AppEventId;
import com.beizi.fusion.unified.BZUnifiedAdActionData;
import com.beizi.fusion.unified.BZUnifiedAdListener;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.f3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6187f3 extends AbstractC6426n3 {

    /* JADX INFO: renamed from: Z */
    private int f23947Z;

    public C6187f3(Context context, String str, int i, int i2, BZUnifiedAdListener bZUnifiedAdListener) {
        super(context, str, bZUnifiedAdListener, i);
        this.f23947Z = i2;
    }

    @Override // com.beizi.fusion.AbstractC6426n3
    /* JADX INFO: renamed from: R */
    public void mo20712R() {
        AppEventId.getInstance(AbstractC6426n3.f25349X).setAppSplashRequest(this.f25385l);
        EventBean eventBean = this.f25375b;
        if (eventBean != null) {
            int i = this.f23947Z;
            if (i == 1) {
                eventBean.setAdType("1");
                return;
            }
            if (i == 2) {
                eventBean.setAdType("2");
            } else if (i == 3) {
                eventBean.setAdType("3");
            } else {
                if (i != 6) {
                    return;
                }
                eventBean.setAdType("5");
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    public void m21134Y() {
        m23253c();
    }

    /* JADX INFO: renamed from: Z */
    public void m21135Z() {
        m23236a((ViewGroup) null);
    }

    @Override // com.beizi.fusion.AbstractC6426n3
    /* JADX INFO: renamed from: a */
    public AbstractC6157e2 mo20715a(AdSpacesBean.ForwardBean forwardBean, String str, AdSpacesBean.BuyerBean buyerBean, List list, AbstractC6157e2 abstractC6157e2) {
        return (AbstractC6558ro.m24331b().equalsIgnoreCase(str) || "BEIZI".equalsIgnoreCase(str)) ? new C6158e3(this.f25374a, this.f25378e, this.f23947Z, buyerBean, forwardBean, this) : abstractC6157e2;
    }

    /* JADX INFO: renamed from: c */
    public void m21138c(int i) {
        AbstractC6157e2 abstractC6157e2 = this.f25381h;
        if (abstractC6157e2 == null) {
            return;
        }
        abstractC6157e2.mo20858b(i);
    }

    /* JADX INFO: renamed from: a */
    public void m21136a(ViewGroup viewGroup, List list) {
        AbstractC6157e2 abstractC6157e2 = this.f25381h;
        if (abstractC6157e2 == null) {
            return;
        }
        abstractC6157e2.mo20848a(viewGroup, list);
    }

    /* JADX INFO: renamed from: a */
    public void m21137a(BZUnifiedAdActionData bZUnifiedAdActionData) {
        AbstractC6157e2 abstractC6157e2;
        if (bZUnifiedAdActionData == null || (abstractC6157e2 = this.f25381h) == null) {
            return;
        }
        abstractC6157e2.mo20853a(bZUnifiedAdActionData);
    }
}
