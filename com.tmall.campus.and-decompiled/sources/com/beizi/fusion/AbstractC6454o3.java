package com.beizi.fusion;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.beizi.fusion.events.EventBean;
import com.beizi.fusion.model.AdSpacesBean;
import com.beizi.fusion.model.UnifiedAdDownloadAppInfo;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.o3 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6454o3 extends AbstractC6157e2 implements InterfaceC6074b2 {

    /* JADX INFO: renamed from: U */
    protected Context f25534U;

    /* JADX INFO: renamed from: V */
    protected long f25535V;

    /* JADX INFO: renamed from: W */
    protected float f25536W;

    /* JADX INFO: renamed from: X */
    protected float f25537X;

    /* JADX INFO: renamed from: Y */
    protected NativeUnifiedAdResponse f25538Y;

    /* JADX INFO: renamed from: Z */
    protected FrameLayout f25539Z;

    /* JADX INFO: renamed from: a0 */
    protected boolean f25540a0 = false;

    /* JADX INFO: renamed from: b0 */
    protected boolean f25541b0 = false;

    /* JADX INFO: renamed from: com.beizi.fusion.o3$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements NativeUnifiedAdResponse {
        public a() {
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public String getActionText() {
            return AbstractC6454o3.this.mo21417N0();
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public String getAdLogoUrl() {
            return AbstractC6454o3.this.mo21424U0();
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public String getDescription() {
            return AbstractC6454o3.this.mo21419P0();
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public UnifiedAdDownloadAppInfo getDownloadAppInfo() {
            return AbstractC6454o3.this.mo21420Q0();
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public int getECPM() {
            String strMo20401s = AbstractC6454o3.this.mo20401s();
            if (strMo20401s == null) {
                return -1;
            }
            try {
                return Integer.parseInt(strMo20401s);
            } catch (Exception unused) {
                return -1;
            }
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public String getIconUrl() {
            return AbstractC6454o3.this.mo21421R0();
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public String getImageUrl() {
            return AbstractC6454o3.this.mo21422S0();
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public List getImgList() {
            return AbstractC6454o3.this.mo21423T0();
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public int getMaterialType() {
            return AbstractC6454o3.this.mo21425V0();
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public String getTitle() {
            return AbstractC6454o3.this.mo21426W0();
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public View getVideoView() {
            return AbstractC6454o3.this.mo21427X0();
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public ViewGroup getViewContainer() {
            return AbstractC6454o3.this.mo21418O0();
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public boolean isVideo() {
            return AbstractC6454o3.this.mo21429Z0();
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public void registerDownloadAppInfoClickEvent(View view) {
            AbstractC6454o3.this.mo21430a(view);
        }

        @Override // com.beizi.fusion.NativeUnifiedAdResponse
        public void registerViewForInteraction(List list) {
            AbstractC6454o3.this.mo21431a(list);
        }
    }

    public AbstractC6454o3(Context context, long j, AdSpacesBean.BuyerBean buyerBean, AdSpacesBean.ForwardBean forwardBean, AbstractC6426n3 abstractC6426n3, int i) {
        this.f25534U = context;
        this.f25535V = j;
        this.f23740e = buyerBean;
        this.f23739d = abstractC6426n3;
        this.f23719D = i;
        this.f23741f = forwardBean;
        this.f25536W = AbstractC6670vo.m25114h(context);
        this.f25537X = AbstractC6670vo.m25111e(context);
        m20810C();
    }

    /* JADX INFO: renamed from: a1 */
    private void m23475a1() {
        AbstractC6426n3 abstractC6426n3 = this.f23739d;
        if (abstractC6426n3 == null) {
            return;
        }
        Log.d("BeiZis", mo20402x() + " NativeUnifiedWorker:" + abstractC6426n3.m23220C().toString());
        m20869f();
        EnumC6623u5 enumC6623u5 = this.f23742g;
        if (enumC6623u5 == EnumC6623u5.SUCCESS) {
            m23476d1();
            this.f23739d.m23251b(mo20402x(), (View) null);
        } else if (enumC6623u5 == EnumC6623u5.FAIL) {
            Log.d("BeiZis", "other worker shown," + mo20402x() + " remove");
        }
    }

    /* JADX INFO: renamed from: d1 */
    private void m23476d1() {
        this.f25538Y = new a();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: A0 */
    public void mo20389A0() {
        m20872h0();
        m20827L0();
        mo21432b1();
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: B0 */
    public void mo20390B0() {
        if (this.f23739d == null) {
            return;
        }
        this.f23743h = this.f23740e.getAppId();
        this.f23744i = this.f23740e.getSpaceId();
        this.f23738c = this.f23740e.getBuyerSpaceUuId();
        C6371lk c6371lk = this.f23736a;
        if (c6371lk != null) {
            EventBean eventBeanM24358b = c6371lk.m22773a().m24358b(this.f23738c);
            this.f23737b = eventBeanM24358b;
            if (eventBeanM24358b != null) {
                m20812D();
                mo21428Y0();
            }
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: H0 */
    public void mo20391H0() {
    }

    /* JADX INFO: renamed from: N0 */
    public abstract String mo21417N0();

    /* JADX INFO: renamed from: O0 */
    public abstract ViewGroup mo21418O0();

    /* JADX INFO: renamed from: P0 */
    public abstract String mo21419P0();

    /* JADX INFO: renamed from: Q0 */
    public abstract UnifiedAdDownloadAppInfo mo21420Q0();

    /* JADX INFO: renamed from: R0 */
    public abstract String mo21421R0();

    /* JADX INFO: renamed from: S0 */
    public abstract String mo21422S0();

    /* JADX INFO: renamed from: T0 */
    public abstract List mo21423T0();

    /* JADX INFO: renamed from: U0 */
    public abstract String mo21424U0();

    /* JADX INFO: renamed from: V0 */
    public abstract int mo21425V0();

    /* JADX INFO: renamed from: W0 */
    public abstract String mo21426W0();

    /* JADX INFO: renamed from: X0 */
    public abstract View mo21427X0();

    /* JADX INFO: renamed from: Y0 */
    public abstract void mo21428Y0();

    /* JADX INFO: renamed from: Z0 */
    public abstract boolean mo21429Z0();

    /* JADX INFO: renamed from: a */
    public abstract void mo21430a(View view);

    /* JADX INFO: renamed from: a */
    public abstract void mo21431a(List list);

    /* JADX INFO: renamed from: b1 */
    public abstract void mo21432b1();

    /* JADX INFO: renamed from: c1 */
    public void m23477c1() {
        try {
            if (m20837W()) {
                m23475a1();
            } else {
                m20808A();
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: h */
    public EnumC6102c2 mo20397h() {
        return this.f23745j;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: m */
    public AdSpacesBean.BuyerBean mo20398m() {
        return this.f23740e;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: q */
    public NativeUnifiedAdResponse mo20886q() {
        return this.f25538Y;
    }

    @Override // com.beizi.fusion.AbstractC6157e2
    /* JADX INFO: renamed from: x */
    public abstract String mo20402x();
}
