package com.ubix.ssp.p1504ad.p1571j;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.ParamsReview;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1508d.C23157a;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23315f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23409f;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23419i;
import com.ubix.ssp.p1504ad.p1572k.C23449b;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.ubix.ssp.ad.j.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23447b extends C23449b implements InterfaceC23419i {

    /* JADX INFO: renamed from: P */
    public static final String f73589P = "b";

    /* JADX INFO: renamed from: Q */
    private InterfaceC23409f f73590Q;

    /* JADX INFO: renamed from: R */
    private Context f73591R;

    /* JADX INFO: renamed from: S */
    private AbstractC23137b f73592S;

    /* JADX INFO: renamed from: T */
    private int f73593T;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.j.b$a */
    public class a implements AbstractC23206e.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f73594a;

        public a(boolean z) {
            this.f73594a = z;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78766a(AbstractC23206e abstractC23206e, String str, String str2, boolean z) {
            if (this.f73594a) {
                C23447b.this.mo80873n(0);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78767a(AdError adError) {
            C23329t.m80212a(adError.getErrorMessage());
            if (this.f73594a) {
                C23447b.this.mo80864a(0, adError);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.j.b$b */
    public class b implements AbstractC23206e.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ boolean f73596a;

        public b(boolean z) {
            this.f73596a = z;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78766a(AbstractC23206e abstractC23206e, String str, String str2, boolean z) {
            if (this.f73596a) {
                C23447b.this.mo80873n(0);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78767a(AdError adError) {
            C23329t.m80212a("onFailure " + adError.getErrorMessage());
        }
    }

    public C23447b(Context context, String str) {
        super(context, str);
        this.f73593T = 5000;
        this.f73591R = context;
    }

    /* JADX INFO: renamed from: K */
    private boolean m80851K() {
        C23241a c23241a;
        C23157a c23157a = this.f73661A;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null || c23241a.ubixCreative == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("TEMPLATE_ID", this.f73661A.f71760a.ubixCreative.ubixTemplateId);
        bundle.putInt("SKIP_VIEW_STYLE", this.f73669I.m79032G());
        bundle.putBoolean("IS_DOWNLOAD", C23312c.m79989a(this.f73661A.f71760a.ubixCreative));
        bundle.putInt("VIDEO_RENDER_TYPE", this.f73669I.m79036K());
        bundle.putBoolean("SUPPORT_FEED_BACK", this.f73661A.f71760a.ubixFeedbackSwitch);
        AbstractC23137b abstractC23137bM78792a = AbstractC23137b.m78792a(this.f73591R, bundle, 1, false);
        this.f73592S = abstractC23137bM78792a;
        if (abstractC23137bM78792a == null) {
            mo80864a(0, C23353a.m80317e(6, "创建ViewClass失败，请勿重试"));
            return false;
        }
        abstractC23137bM78792a.setInnerListener(this);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private String m80852a(String str, boolean z, boolean z2) {
        File file = new File(C23319j.m80108f(C23312c.m80008e()), str.hashCode() + "");
        if (file.exists()) {
            return file.getAbsolutePath();
        }
        if (!z) {
            return null;
        }
        m80859e(str, z2);
        return null;
    }

    /* JADX INFO: renamed from: a */
    private boolean m80853a(C23157a c23157a, boolean z) {
        if (c23157a == null) {
            return false;
        }
        C23241a c23241a = c23157a.f71760a;
        C23241a.a aVar = c23241a.ubixCreative;
        switch (aVar.ubixTemplateId) {
            case 1001:
            case 1004:
                C23241a.a.b bVar = aVar.ubixImage[0];
                if (bVar == null || TextUtils.isEmpty(bVar.ubixUrl)) {
                }
                break;
            case 1002:
            case 1005:
                if (!m80855b(c23241a, z)) {
                }
                break;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m80854a(C23241a c23241a, boolean z) {
        C23241a.a.j jVar = c23241a.ubixCreative.ubixVideo;
        if (jVar == null || TextUtils.isEmpty(jVar.ubixUrl)) {
            return false;
        }
        if (z) {
            AbstractC23206e.m79414b().mo79400a(c23241a.ubixCreative.ubixVideo.ubixCoverImage, (AbstractC23206e.b) null);
        }
        return m80852a(c23241a.ubixCreative.ubixVideo.ubixUrl, z, false) != null;
    }

    /* JADX INFO: renamed from: b */
    private boolean m80855b(C23241a c23241a, boolean z) {
        return m80854a(c23241a, z);
    }

    /* JADX INFO: renamed from: c */
    private void m80856c(String str, boolean z) {
        AbstractC23206e.m79414b().mo79397a(str, 5, new a(z));
    }

    /* JADX INFO: renamed from: d */
    private void m80857d(C23241a c23241a) {
        if (c23241a != null) {
            try {
                this.f73669I = m78715b(c23241a);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private void m80858d(String str, boolean z) {
        if (TextUtils.isEmpty(m80852a(str, false, z))) {
            mo80864a(0, C23353a.m80318f(6, "本地文件丢失"));
        } else if (TextUtils.isEmpty(this.f73661A.f71760a.ubixCreative.ubixVideo.ubixCoverImage)) {
            mo80873n(0);
        } else {
            m80856c(this.f73661A.f71760a.ubixCreative.ubixVideo.ubixCoverImage, z);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m80859e(String str, boolean z) {
        AbstractC23206e.m79415c().mo79421a(str, new b(z));
    }

    /* JADX INFO: renamed from: i */
    private void m80860i(C23157a c23157a) {
        m80861l(c23157a);
    }

    /* JADX INFO: renamed from: l */
    private void m80861l(C23157a c23157a) {
        super.mo78754q();
        m80857d(c23157a.f71760a);
        if (m80851K()) {
            m80870c(c23157a.f71760a, true);
        }
    }

    /* JADX INFO: renamed from: p */
    private boolean m80862p(int i) {
        int i2;
        Bundle bundle = new Bundle();
        C23329t.m80213a(f73589P, "showAdWithType type:" + i);
        if (i == 1002 || i == 1005) {
            bundle = m78684a(this.f73661A.f71760a.ubixCreative.ubixVideo.ubixCoverImage);
            bundle.putString("VIDEO_URL", this.f73661A.f71760a.ubixCreative.ubixVideo.ubixUrl);
            bundle.putBoolean("IS_VIDEO", true);
            bundle.putBoolean("AUTO_MUTE", false);
            bundle.putInt("VIDEO_RENDER_TYPE", this.f73669I.m79036K());
        } else if (i == 1001 || i == 1004) {
            bundle = m78684a(this.f73661A.f71760a.ubixCreative.ubixImage[0].ubixUrl);
            bundle.putBoolean("IS_VIDEO", false);
        }
        if (this.f73669I.m79058b()) {
            bundle.putString("AD_SOURCE", this.f73661A.f71760a.ubixCreative.ubixSource);
        }
        C23241a.a.f fVar = this.f73661A.f71760a.ubixCreative.ubixRenderModel;
        if (fVar != null && (i2 = fVar.ubixRenderMode) != 0) {
            bundle.putInt("RENDER_MODE", i2);
            bundle.putFloat("SCALE_IGNORE_PERCENT", (this.f73661A.f71760a.ubixCreative.ubixRenderModel.ubixIngorePercent * 1.0f) / 100.0f);
            bundle.putInt("SCALE_HORIZONTAL_MARGIN", this.f73661A.f71760a.ubixCreative.ubixRenderModel.ubixHorizontalMargin);
            bundle.putInt("SCALE_VERTICAL_MARGIN", this.f73661A.f71760a.ubixCreative.ubixRenderModel.ubixVerticalMargin);
        }
        bundle.putInt("SKIP_VIEW_STYLE", this.f73669I.m79032G());
        return this.f73592S.mo78813a(bundle);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b
    /* JADX INFO: renamed from: F */
    public void mo80863F() {
        this.f71552f.sendEmptyMessage(3);
        super.mo78749l(1);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: a */
    public void mo78860a(int i) {
        m78701a(this.f73661A, this.f73669I);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23420j
    /* JADX INFO: renamed from: a */
    public void mo78862a(int i, long j, long j2) {
        super.mo78862a(i, j, j2);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: a */
    public void mo78863a(int i, Bundle bundle) {
        super.m78696a(bundle);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: a */
    public void mo78845a(int i, View view) {
        C23241a c23241a;
        C23241a.a aVar;
        String str;
        m78757t();
        m78735d(this.f73661A);
        m78727c(this.f73661A);
        InterfaceC23409f interfaceC23409f = this.f73590Q;
        if (interfaceC23409f != null) {
            interfaceC23409f.onAdExposed();
        }
        m78720b(this.f73592S, this.f73669I);
        m78698a(this.f73592S, this.f73669I);
        C23157a c23157a = this.f73661A;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null || (aVar = c23241a.ubixCreative) == null || (str = aVar.ubixIcon) == null) {
            return;
        }
        m78741e(str);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: a */
    public void mo78846a(int i, View view, HashMap<String, String> map) {
        if (this.f71562p) {
            return;
        }
        if (map == null) {
            map = this.f73592S.getClickMap();
            map.put("__CLICK_TRIGGER__", "");
        }
        m78700a(this.f73661A, this.f73592S, this.f73669I, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b
    /* JADX INFO: renamed from: a */
    public void mo80864a(int i, AdError adError) {
        super.mo78729c(adError);
        super.m78708a(adError);
        InterfaceC23409f interfaceC23409f = this.f73590Q;
        if (interfaceC23409f != null) {
            interfaceC23409f.onAdLoadFailed(adError);
        }
        this.f71552f.removeMessages(3);
        this.f71552f.removeMessages(4);
        this.f73590Q = null;
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b
    /* JADX INFO: renamed from: a */
    public void mo80865a(long j) {
        C23241a c23241a;
        C23157a c23157a = this.f73661A;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null) {
            return;
        }
        super.m78705a(c23241a, j);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b, com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: a */
    public void mo78697a(Message message) {
        String str;
        String str2;
        C23157a c23157aM80868b;
        AdError adErrorM80321i;
        String str3;
        StringBuilder sb;
        String str4;
        int i = message.what;
        if (i == 3) {
            Message message2 = new Message();
            message2.what = 4;
            message2.setAsynchronous(true);
            this.f71552f.sendMessageDelayed(message2, this.f73593T);
            str = f73589P;
            str2 = "ad is start requestTimeout:" + this.f73593T + "ms";
        } else {
            if (i != 4) {
                if (i != 5) {
                    if (i != 6) {
                        switch (i) {
                            case 12:
                                m78745j();
                                break;
                        }
                        return;
                    }
                    mo78723b((AdError) message.obj);
                    return;
                }
                C23157a c23157a = (C23157a) ((List) message.obj).get(0);
                this.f73661A = c23157a;
                C23157a c23157aM80868b2 = m80868b(c23157a, true);
                this.f73661A = c23157aM80868b2;
                if (c23157aM80868b2 != null && c23157aM80868b2.f71761b) {
                    if (m80853a(c23157aM80868b2, false)) {
                        c23157aM80868b = this.f73661A;
                        m80860i(c23157aM80868b);
                        C23329t.m80219c(f73589P, "ad is loadSuccess:");
                        return;
                    }
                    adErrorM80321i = C23353a.m80318f(1, "加载本地文件失败");
                    mo78723b(adErrorM80321i);
                    str3 = f73589P;
                    sb = new StringBuilder();
                    str4 = "ad is loadFail code:";
                    sb.append(str4);
                    sb.append(adErrorM80321i.getErrorCode());
                    sb.append(";msg:");
                    sb.append(adErrorM80321i.getErrorMessage());
                    C23329t.m80219c(str3, sb.toString());
                    return;
                }
                c23157aM80868b = m80868b(c23157aM80868b2, true);
                this.f73661A = c23157aM80868b;
                if (c23157aM80868b == null) {
                    adErrorM80321i = C23353a.m80321i(3, "加载本地文件失败");
                    mo80864a(0, adErrorM80321i);
                    str3 = f73589P;
                    sb = new StringBuilder();
                    str4 = "ad is renderFail code:";
                    sb.append(str4);
                    sb.append(adErrorM80321i.getErrorCode());
                    sb.append(";msg:");
                    sb.append(adErrorM80321i.getErrorMessage());
                    C23329t.m80219c(str3, sb.toString());
                    return;
                }
                m80860i(c23157aM80868b);
                C23329t.m80219c(f73589P, "ad is loadSuccess:");
                return;
            }
            m80872h(C23353a.m80321i(3, "请求超时"));
            str = f73589P;
            str2 = "ad is timeout";
        }
        C23329t.m80223e(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m80866a(ViewGroup viewGroup) {
        C23241a c23241a;
        C23241a.a aVar;
        mo78756s();
        if (viewGroup == null) {
            AdError adErrorM80317e = C23353a.m80317e(5, "广告外层为空或者广告不可见");
            m78736d(adErrorM80317e);
            InterfaceC23409f interfaceC23409f = this.f73590Q;
            if (interfaceC23409f != null) {
                interfaceC23409f.onAdExposeFailed(adErrorM80317e);
            }
            this.f73590Q = null;
            return;
        }
        if (m80957B()) {
            AdError adErrorM80317e2 = C23353a.m80317e(3, "广告重复展示");
            m78736d(adErrorM80317e2);
            InterfaceC23409f interfaceC23409f2 = this.f73590Q;
            if (interfaceC23409f2 != null) {
                interfaceC23409f2.onAdExposeFailed(adErrorM80317e2);
            }
            this.f73590Q = null;
            return;
        }
        if (!m80958C()) {
            AdError adErrorM80318f = C23353a.m80318f(5, "内容加载失败");
            m78736d(adErrorM80318f);
            InterfaceC23409f interfaceC23409f3 = this.f73590Q;
            if (interfaceC23409f3 != null) {
                interfaceC23409f3.onAdExposeFailed(adErrorM80318f);
            }
            this.f73590Q = null;
            return;
        }
        if (m80956A()) {
            AdError adErrorM80313b = C23353a.m80313b(4, "文件已经过期");
            m78736d(adErrorM80313b);
            InterfaceC23409f interfaceC23409f4 = this.f73590Q;
            if (interfaceC23409f4 != null) {
                interfaceC23409f4.onAdExposeFailed(adErrorM80313b);
            }
            this.f73590Q = null;
            return;
        }
        if (this.f73592S == null) {
            AdError adErrorM80317e3 = C23353a.m80317e(6, "创建ViewClass失败，请勿重试");
            m78736d(adErrorM80317e3);
            InterfaceC23409f interfaceC23409f5 = this.f73590Q;
            if (interfaceC23409f5 != null) {
                interfaceC23409f5.onAdExposeFailed(adErrorM80317e3);
            }
            this.f73590Q = null;
            return;
        }
        C23157a c23157a = this.f73661A;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null || (aVar = c23241a.ubixCreative) == null || !m80862p(aVar.ubixTemplateId)) {
            AdError adErrorM80319g = C23353a.m80319g(9, "内容加载失败");
            m78736d(adErrorM80319g);
            InterfaceC23409f interfaceC23409f6 = this.f73590Q;
            if (interfaceC23409f6 != null) {
                interfaceC23409f6.onAdExposeFailed(adErrorM80319g);
            }
            this.f73590Q = null;
            return;
        }
        C23241a.a aVar2 = this.f73661A.f71760a.ubixCreative;
        try {
            if (C23312c.m79989a(aVar2)) {
                this.f73592S.mo78809a(aVar2.ubixAppName, aVar2.ubixDownAppVersion, aVar2.ubixAppPublisher, aVar2.ubixPackageName, aVar2.ubixAppLcpNumber, aVar2.ubixAppSuitableAge, aVar2.ubixAppSize);
            }
            viewGroup.addView(this.f73592S);
            this.f73666F = true;
        } catch (Exception e) {
            e.printStackTrace();
            AdError adErrorM80319g2 = C23353a.m80319g(9, "合规六要素创建失败");
            m78736d(adErrorM80319g2);
            InterfaceC23409f interfaceC23409f7 = this.f73590Q;
            if (interfaceC23409f7 != null) {
                interfaceC23409f7.onAdExposeFailed(adErrorM80319g2);
            }
            this.f73590Q = null;
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b, com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: a */
    public void mo78703a(C23157a c23157a, HashMap<String, String> map) {
        super.mo78703a(c23157a, map);
        try {
            this.f71553g = false;
            this.f73592S.m78823k();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80867a(InterfaceC23409f interfaceC23409f) {
        this.f73590Q = interfaceC23409f;
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23419i
    /* JADX INFO: renamed from: a */
    public boolean mo80555a(int i, long j) {
        AbstractC23137b abstractC23137b = this.f73592S;
        if (abstractC23137b != null) {
            abstractC23137b.m78817e();
        }
        C23157a c23157a = this.f73661A;
        m78722b(c23157a.f71760a, super.m78689a(c23157a, this.f73663C, this.f73662B, 5000L));
        InterfaceC23409f interfaceC23409f = this.f73590Q;
        if (interfaceC23409f != null) {
            interfaceC23409f.onAdSkipped();
        }
        m78750m();
        this.f73590Q = null;
        return false;
    }

    /* JADX INFO: renamed from: b */
    public C23157a m80868b(C23157a c23157a, boolean z) {
        if (c23157a != null && m80853a(c23157a, z)) {
            return c23157a;
        }
        return null;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: b */
    public void mo78723b(AdError adError) {
        super.mo78723b(adError);
        super.m78708a(adError);
        this.f71552f.removeMessages(3);
        this.f71552f.removeMessages(4);
        InterfaceC23409f interfaceC23409f = this.f73590Q;
        if (interfaceC23409f != null) {
            interfaceC23409f.onAdLoadFailed(adError);
        }
        this.f73590Q = null;
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b
    /* JADX INFO: renamed from: b */
    public void mo80869b(HashMap<String, String> map) {
        C23241a c23241a;
        C23157a c23157a = this.f73661A;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null) {
            return;
        }
        super.m78706a(c23241a, map);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b, com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: b */
    public boolean mo78726b(C23157a c23157a, HashMap<String, String> map) {
        if (!m78742f()) {
            super.mo78726b(c23157a, map);
            AbstractC23137b abstractC23137b = this.f73592S;
            if (abstractC23137b != null) {
                abstractC23137b.m78819g();
                if (C23158b.f71806y == 1 && this.f73592S.m78821i()) {
                    this.f73592S.mo78808a(this.f73669I.m79098n(), this.f73669I.m79095m());
                }
            }
            int iM78683a = m78683a(c23157a, 1, map, c23157a.f71773n, false);
            if (iM78683a == 4 || iM78683a == 6) {
                AbstractC23137b abstractC23137b2 = this.f73592S;
                if (abstractC23137b2 != null) {
                    abstractC23137b2.m78823k();
                }
            } else if (iM78683a == 2) {
                m78690a(this.f73592S.getContext(), c23157a);
                m78695a(this.f73592S.getContext(), this.f73669I.m79042Q(), this.f73669I.m79080h());
                if (C23158b.f71797p) {
                    String str = c23157a.f71760a.ubixCreative.ubixPackageTagId;
                    m78693a(this.f73592S.getContext(), str, m78732c(str));
                }
            } else if (iM78683a == 22) {
                m78718b(this.f73592S.getContext(), c23157a, this.f73669I.m79083i());
            } else if (iM78683a == 23) {
                m78691a(this.f73592S.getContext(), c23157a, this.f73669I.m79083i());
            }
            if (this.f73590Q != null && !this.f73669I.m79038M()) {
                this.f73590Q.onAdClicked(null);
            }
            map.put("__MULTI_CLICK_KEY__", "TURE");
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m80870c(C23241a c23241a, boolean z) {
        String str;
        StringBuilder sb;
        try {
            C23241a.a aVar = c23241a.ubixCreative;
            int i = aVar.ubixTemplateId;
            if (i == 1002 || i == 1005) {
                m80858d(aVar.ubixVideo.ubixUrl, z);
                str = f73589P;
                sb = new StringBuilder();
                sb.append("material preloadVideo:");
                sb.append(c23241a.ubixCreative.ubixVideo.ubixUrl);
            } else {
                if (i != 1001 && i != 1004) {
                    return true;
                }
                m80856c(aVar.ubixImage[0].ubixUrl, z);
                str = f73589P;
                sb = new StringBuilder();
                sb.append("material preloadImage:");
                sb.append(c23241a.ubixCreative.ubixImage[0].ubixUrl);
            }
            C23329t.m80223e(str, sb.toString());
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            C23329t.m80220d("------preLoadImg Exception " + e.getMessage());
            AdError adErrorM80317e = C23353a.m80317e(5, "资源链接异常");
            mo80864a(0, adErrorM80317e);
            C23329t.m80219c(f73589P, "ad is material fail code:" + adErrorM80317e.getErrorCode() + "msg:" + adErrorM80317e.getErrorMessage());
            return false;
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b, com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: d */
    public void mo78734d() {
        ViewGroup viewGroup;
        super.mo78734d();
        try {
            if (this.f73592S != null) {
                if (C23158b.f71779A && (viewGroup = (ViewGroup) this.f73592S.getParent()) != null) {
                    viewGroup.removeView(this.f73592S);
                }
                this.f73592S.m78817e();
                this.f73592S.mo78818f();
                this.f73592S = null;
            }
            this.f73590Q = null;
        } catch (Exception unused) {
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: e */
    public void mo78852e(int i) {
        AbstractC23137b abstractC23137b = this.f73592S;
        if (abstractC23137b != null) {
            abstractC23137b.m78817e();
        }
        C23157a c23157a = this.f73661A;
        m78722b(c23157a.f71760a, super.m78689a(c23157a, 5000L, this.f73662B, 5000L));
        InterfaceC23409f interfaceC23409f = this.f73590Q;
        if (interfaceC23409f != null) {
            interfaceC23409f.onAdClosed();
        }
        m78747k();
        this.f73590Q = null;
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: f */
    public void mo78853f(int i) {
        C23241a c23241a;
        C23241a.a aVar;
        C23157a c23157a = this.f73661A;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null || (aVar = c23241a.ubixCreative) == null) {
            return;
        }
        C23315f.m80071a(this.f73591R, aVar.ubixPermissionLink, 1, this.f71550d, null);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b
    /* JADX INFO: renamed from: f */
    public void mo80871f(String str) {
        if (TextUtils.isEmpty(str)) {
            mo78723b(C23353a.m80320h(10, "竞价广告体为空或解析异常，请检查传入的参数是否正确"));
        } else {
            m78737d(str);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b, com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: g */
    public boolean mo78744g(C23157a c23157a) {
        C23241a.a.b bVar;
        C23241a.a aVar = c23157a.f71760a.ubixCreative;
        int i = aVar.ubixTemplateId;
        if (i == 1001 || i == 1004) {
            C23241a.a.b[] bVarArr = aVar.ubixImage;
            return (bVarArr == null || bVarArr.length <= 0 || (bVar = bVarArr[0]) == null || TextUtils.isEmpty(bVar.ubixUrl)) ? false : true;
        }
        if (i != 1002 && i != 1005) {
            return false;
        }
        C23241a.a.j jVar = aVar.ubixVideo;
        return (jVar == null || TextUtils.isEmpty(jVar.ubixUrl)) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public void m80872h(AdError adError) {
        super.m78708a(adError);
        this.f71552f.removeMessages(3);
        this.f71552f.removeMessages(4);
        InterfaceC23409f interfaceC23409f = this.f73590Q;
        if (interfaceC23409f != null) {
            interfaceC23409f.onAdLoadFailed(adError);
        }
        this.f73590Q = null;
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b, com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: i */
    public void mo78854i(int i) {
        C23241a c23241a;
        C23241a.a aVar;
        C23157a c23157a = this.f73661A;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null || (aVar = c23241a.ubixCreative) == null) {
            return;
        }
        C23315f.m80071a(this.f73591R, aVar.ubixPrivacyLink, 1, this.f71550d, null);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b
    /* JADX INFO: renamed from: n */
    public void mo80873n(int i) {
        super.mo78755r();
        super.m78753p();
        this.f71552f.removeMessages(3);
        this.f71552f.removeMessages(4);
        this.f73665E = true;
        InterfaceC23409f interfaceC23409f = this.f73590Q;
        if (interfaceC23409f != null) {
            interfaceC23409f.onAdLoadSucceed();
        }
    }

    /* JADX INFO: renamed from: o */
    public void m80874o(int i) {
        String str;
        if (this.f71552f.hasMessages(3)) {
            str = "Timer has been started,set it ahead of loadAd()";
        } else {
            if (i >= 3000 && i <= 30000) {
                this.f73593T = i;
                return;
            }
            str = "Timeout must between 3*1000 and 30*1000 milliseconds";
        }
        C23329t.m80212a(str);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b
    /* JADX INFO: renamed from: u */
    public String mo80875u() {
        return m78746k(1);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b
    /* JADX INFO: renamed from: v */
    public ParamsReview mo80876v() {
        return super.m78688a(this.f73661A.f71760a);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b
    /* JADX INFO: renamed from: w */
    public long mo80877w() {
        return super.m78738e(this.f73661A);
    }

    @Override // com.ubix.ssp.p1504ad.p1572k.C23449b
    /* JADX INFO: renamed from: x */
    public String mo80878x() {
        return super.mo80878x();
    }
}
