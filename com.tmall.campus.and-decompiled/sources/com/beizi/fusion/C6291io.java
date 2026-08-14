package com.beizi.fusion;

import android.content.Context;
import android.view.View;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.events.EventCar;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.AppEventId;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.io */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6291io extends AbstractC6426n3 {

    /* JADX INFO: renamed from: Z */
    private int f24627Z;

    /* JADX INFO: renamed from: a0 */
    private int f24628a0;

    /* JADX INFO: renamed from: com.beizi.fusion.io$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            EventCar.getInstance(AbstractC6426n3.f25349X).goRoadWithoutThread(new EventBean(C6508q1.f25814u, "", "200.500", "", C6508q1.m23854i().m23867c(), "", "", String.valueOf(System.currentTimeMillis()), ""));
        }
    }

    public C6291io(Context context, String str, View view, InterfaceC6298j3 interfaceC6298j3, long j) {
        super(context, str, interfaceC6298j3, j);
        this.f25379f = view;
    }

    @Override // com.beizi.fusion.AbstractC6426n3
    /* JADX INFO: renamed from: R */
    public void mo20712R() {
        AppEventId.getInstance(AbstractC6426n3.f25349X).setAppSplashRequest(this.f25385l);
        EventBean eventBean = this.f25375b;
        if (eventBean != null) {
            eventBean.setAdType("2");
        }
    }

    /* JADX INFO: renamed from: Y */
    public int m22156Y() {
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

    /* JADX INFO: renamed from: Z */
    public Map m22157Z() {
        AbstractC6157e2 abstractC6157e2 = this.f25381h;
        if (abstractC6157e2 == null) {
            return null;
        }
        return abstractC6157e2.mo20883o();
    }

    @Override // com.beizi.fusion.AbstractC6426n3
    /* JADX INFO: renamed from: a */
    public AbstractC6157e2 mo20715a(AdSpacesBean.ForwardBean forwardBean, String str, AdSpacesBean.BuyerBean buyerBean, List list, AbstractC6157e2 abstractC6157e2) {
        return this.f25370T ? new C6805z2(this.f25374a, this.f25377d, this.f25378e, forwardBean.getSleepTime(), this.f25376c, buyerBean, forwardBean, m22160b0(), m22159a0(), this) : (AbstractC6558ro.m24331b().equalsIgnoreCase(str) || "BEIZI".equalsIgnoreCase(str)) ? new C6299j4(this.f25374a, this.f25377d, this.f25378e, this.f25379f, this.f25376c, buyerBean, forwardBean, list, m22160b0(), m22159a0(), this) : abstractC6157e2;
    }

    /* JADX INFO: renamed from: a0 */
    public int m22159a0() {
        return this.f24628a0;
    }

    /* JADX INFO: renamed from: b0 */
    public int m22160b0() {
        return this.f24627Z;
    }

    /* JADX INFO: renamed from: c */
    public void m22161c(int i) {
        this.f24628a0 = i;
    }

    /* JADX INFO: renamed from: c0 */
    public void m22162c0() {
        C6677w3.m25192b().m25194a().execute(new a());
    }

    /* JADX INFO: renamed from: d */
    public void m22163d(int i) {
        this.f24627Z = i;
    }

    /* JADX INFO: renamed from: d0 */
    public void m22164d0() {
        AbstractC6157e2 abstractC6157e2;
        if (this.f25364N || (abstractC6157e2 = this.f25381h) == null || this.f25360J) {
            return;
        }
        abstractC6157e2.m20815E0();
        this.f25381h.mo20391H0();
        this.f25360J = true;
    }

    /* JADX INFO: renamed from: a */
    public void m22158a(Context context) {
        try {
            AbstractC6157e2 abstractC6157e2 = this.f25381h;
            if (abstractC6157e2 != null) {
                abstractC6157e2.m20844a(context);
            }
        } catch (Exception unused) {
        }
    }
}
