package com.ubix.ssp.p1504ad.p1567h;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.ParamsReview;
import com.ubix.ssp.p1504ad.AbstractC23136a;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1508d.C23157a;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1508d.C23168l;
import com.ubix.ssp.p1504ad.p1509e.p1510n.C23184c;
import com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e;
import com.ubix.ssp.p1504ad.p1509e.p1518q.InterfaceC23202a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23315f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23320k;
import com.ubix.ssp.p1504ad.p1509e.p1531v.p1554z.C23353a;
import com.ubix.ssp.p1504ad.p1565g.InterfaceC23406c;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23415e;
import java.io.File;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.ubix.ssp.ad.h.b */
/* JADX INFO: loaded from: classes7.dex */
public class C23422b extends AbstractC23136a implements InterfaceC23415e {

    /* JADX INFO: renamed from: A */
    private C23157a f73313A;

    /* JADX INFO: renamed from: B */
    private C23320k f73314B;

    /* JADX INFO: renamed from: C */
    private C23168l f73315C;

    /* JADX INFO: renamed from: D */
    private boolean f73316D;

    /* JADX INFO: renamed from: E */
    private boolean f73317E;

    /* JADX INFO: renamed from: F */
    private boolean f73318F;

    /* JADX INFO: renamed from: G */
    boolean f73319G;

    /* JADX INFO: renamed from: H */
    AbstractC23136a.s f73320H;

    /* JADX INFO: renamed from: x */
    private InterfaceC23406c f73321x;

    /* JADX INFO: renamed from: y */
    private AbstractC23137b f73322y;

    /* JADX INFO: renamed from: z */
    private Context f73323z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.h.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f73324a;

        public a(Context context) {
            this.f73324a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C23422b c23422b = C23422b.this;
                c23422b.f73314B = new C23320k(c23422b.f73322y, 0, 0);
                C23422b.this.f73314B.m80118b(((Activity) this.f73324a).getWindow().getDecorView(), 1);
            } catch (Exception e) {
                e.printStackTrace();
                AdError adErrorM80313b = C23353a.m80313b(5, "创建/展示Popupwindow失败");
                C23422b.this.m78736d(adErrorM80313b);
                if (C23422b.this.f73321x != null) {
                    C23422b.this.f73321x.onAdExposeFailed(adErrorM80313b);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.h.b$b */
    public class b implements AbstractC23206e.b {

        /* JADX INFO: renamed from: com.ubix.ssp.ad.h.b$b$a */
        public class a implements AbstractC23206e.b {
            public a() {
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
            /* JADX INFO: renamed from: a */
            public void mo78766a(AbstractC23206e abstractC23206e, String str, String str2, boolean z) {
                C23422b.this.m80609m(0);
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
            /* JADX INFO: renamed from: a */
            public void mo78767a(AdError adError) {
                C23422b.this.m80602a(0, adError);
            }
        }

        public b() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78766a(AbstractC23206e abstractC23206e, String str, String str2, boolean z) {
            try {
                ((InterfaceC23202a) abstractC23206e).mo79402c(str);
                if (abstractC23206e.mo79401b(str) == null) {
                    C23422b.this.m80602a(0, C23353a.m80318f(5, "资源下载错误"));
                } else if (!C23422b.this.m80600B()) {
                    C23422b.this.m80609m(0);
                } else {
                    AbstractC23206e.m79415c().mo79421a(C23422b.this.f73313A.f71760a.ubixCreative.ubixVideo.ubixUrl, new a());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1518q.AbstractC23206e.b
        /* JADX INFO: renamed from: a */
        public void mo78767a(AdError adError) {
            C23422b.this.m80602a(0, adError);
        }
    }

    public C23422b(Context context, String str) {
        super(context, str);
        this.f73319G = false;
        this.f73323z = context;
    }

    /* JADX INFO: renamed from: D */
    private void m80588D() {
        try {
            AbstractC23206e.m79414b().mo79400a(m80600B() ? this.f73313A.f71760a.ubixCreative.ubixVideo.ubixCoverImage : this.f73313A.f71760a.ubixCreative.ubixImage[0].ubixUrl, new b());
        } catch (Throwable th) {
            th.printStackTrace();
            m80602a(0, C23353a.m80318f(5, "资源下载错误"));
        }
    }

    /* JADX INFO: renamed from: i */
    private void m80595i(C23157a c23157a) {
        m80608j(c23157a);
    }

    /* JADX INFO: renamed from: x */
    private boolean m80596x() {
        C23168l c23168l;
        return this.f73313A != null && (c23168l = this.f73315C) != null && c23168l.m79037L() && System.currentTimeMillis() / 1000 > this.f73313A.f71768i;
    }

    /* JADX INFO: renamed from: y */
    private boolean m80597y() {
        return this.f73317E;
    }

    /* JADX INFO: renamed from: z */
    private boolean m80598z() {
        return this.f73316D;
    }

    /* JADX INFO: renamed from: A */
    public boolean m80599A() {
        return (!m80598z() || m80597y() || m80596x()) ? false : true;
    }

    /* JADX INFO: renamed from: B */
    public boolean m80600B() {
        C23157a c23157a = this.f73313A;
        if (c23157a == null) {
            return false;
        }
        int i = c23157a.f71760a.ubixCreative.ubixTemplateId;
        return i == 6012 || i == 6013 || i == 6014;
    }

    /* JADX INFO: renamed from: C */
    public void m80601C() {
        super.mo78749l(6);
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: a */
    public void mo78860a(int i) {
        m78701a(this.f73313A, this.f73315C);
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23415e
    /* JADX INFO: renamed from: a */
    public void mo80543a(int i, long j, long j2) {
        if (j2 > 0) {
            m78699a(this.f73313A, i, j, j2, 0L);
            if (i <= 98 || this.f73319G) {
                return;
            }
            this.f73319G = true;
            C23157a c23157a = this.f73313A;
            m78722b(c23157a.f71760a, m78689a(c23157a, j, j2, j2));
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: a */
    public void mo78863a(int i, Bundle bundle) {
        super.m78696a(bundle);
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: a */
    public void mo78845a(int i, View view) {
        C23241a c23241a;
        C23241a.a aVar;
        String str;
        super.m78757t();
        this.f73317E = true;
        m78735d(this.f73313A);
        m78727c(this.f73313A);
        InterfaceC23406c interfaceC23406c = this.f73321x;
        if (interfaceC23406c != null) {
            interfaceC23406c.onAdExposed();
        }
        m78720b(this.f73322y, this.f73315C);
        m78698a(this.f73322y, this.f73315C);
        C23157a c23157a = this.f73313A;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null || (aVar = c23241a.ubixCreative) == null || (str = aVar.ubixIcon) == null) {
            return;
        }
        m78741e(str);
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: a */
    public void mo78846a(int i, View view, HashMap<String, String> map) {
        if (map == null) {
            map = this.f73322y.getClickMap();
            map.put("__CLICK_TRIGGER__", "");
        }
        m78700a(this.f73313A, this.f73322y, this.f73315C, map);
    }

    /* JADX INFO: renamed from: a */
    public void m80602a(int i, AdError adError) {
        super.mo78729c(adError);
        super.m78708a(adError);
        this.f73316D = false;
        InterfaceC23406c interfaceC23406c = this.f73321x;
        if (interfaceC23406c != null) {
            interfaceC23406c.onAdLoadFailed(adError);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80603a(long j) {
        C23241a c23241a;
        C23157a c23157a = this.f73313A;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null) {
            return;
        }
        super.m78705a(c23241a, j);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: a */
    public void mo78697a(Message message) {
        int i = message.what;
        if (i != 5) {
            if (i != 6) {
                if (i != 10) {
                    if (i != 11) {
                        return;
                    }
                }
            }
            mo78723b((AdError) message.obj);
            return;
        }
        C23157a c23157a = (C23157a) ((List) message.obj).get(0);
        this.f73313A = c23157a;
        m80595i(c23157a);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: a */
    public void mo78703a(C23157a c23157a, HashMap<String, String> map) {
        super.mo78703a(c23157a, map);
        try {
            this.f71553g = false;
            if (this.f73320H != null) {
                C23184c.m79271a().m79276a(this.f73320H, null);
            }
            AbstractC23137b abstractC23137b = this.f73322y;
            if (abstractC23137b != null) {
                if (C23158b.f71806y == 1 && abstractC23137b.m78821i()) {
                    return;
                }
                this.f73322y.m78807a((ImageView) null);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m80604a(InterfaceC23406c interfaceC23406c) {
        this.f73321x = interfaceC23406c;
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: b */
    public void mo78850b(int i) {
        C23315f.m80071a(this.f73323z, this.f71551e.get(i).f71760a.ubixCreative.ubixIntroduceLink, 0, this.f71550d, null);
    }

    /* JADX INFO: renamed from: b */
    public void m80605b(Context context) {
        Bundle bundleM78684a;
        int i;
        mo78756s();
        if (context == null) {
            AdError adErrorM80312a = C23353a.m80312a(4, "Activity/Context为空");
            m78736d(adErrorM80312a);
            InterfaceC23406c interfaceC23406c = this.f73321x;
            if (interfaceC23406c != null) {
                interfaceC23406c.onAdExposeFailed(adErrorM80312a);
                return;
            }
            return;
        }
        if (!m80598z()) {
            AdError adErrorM80318f = C23353a.m80318f(5, "内容加载失败");
            m78736d(adErrorM80318f);
            InterfaceC23406c interfaceC23406c2 = this.f73321x;
            if (interfaceC23406c2 != null) {
                interfaceC23406c2.onAdExposeFailed(adErrorM80318f);
                return;
            }
            return;
        }
        if (m80597y()) {
            AdError adErrorM80313b = C23353a.m80313b(3, "广告重复展示");
            m78736d(adErrorM80313b);
            InterfaceC23406c interfaceC23406c3 = this.f73321x;
            if (interfaceC23406c3 != null) {
                interfaceC23406c3.onAdExposeFailed(adErrorM80313b);
            }
        }
        if (m80596x()) {
            AdError adErrorM80313b2 = C23353a.m80313b(4, "文件已经过期");
            m78736d(adErrorM80313b2);
            InterfaceC23406c interfaceC23406c4 = this.f73321x;
            if (interfaceC23406c4 != null) {
                interfaceC23406c4.onAdExposeFailed(adErrorM80313b2);
                return;
            }
            return;
        }
        try {
            if (m80600B()) {
                bundleM78684a = m78684a(this.f73313A.f71760a.ubixCreative.ubixVideo.ubixCoverImage);
                bundleM78684a.putInt("VIDEO_RENDER_TYPE", this.f73315C.m79036K());
                File file = new File(C23319j.m80108f(C23312c.m80008e()), this.f73313A.f71760a.ubixCreative.ubixVideo.ubixUrl.hashCode() + "");
                bundleM78684a.putString("VIDEO_URL", file.getPath());
                bundleM78684a.putBoolean("AUTO_MUTE", this.f73315C.m79047V());
                try {
                    MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                    mediaMetadataRetriever.setDataSource(context, Uri.parse(file.getPath()));
                    String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                    String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                    bundleM78684a.putInt("AD_WIDTH", Integer.parseInt(strExtractMetadata));
                    bundleM78684a.putInt("AD_HEIGHT", Integer.parseInt(strExtractMetadata2));
                    mediaMetadataRetriever.release();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                bundleM78684a = m78684a(this.f73313A.f71760a.ubixCreative.ubixImage[0].ubixUrl);
                AbstractC23206e.m79414b().mo79402c(this.f73313A.f71760a.ubixCreative.ubixImage[0].ubixUrl);
                Bitmap bitmapMo79401b = AbstractC23206e.m79414b().mo79401b(this.f73313A.f71760a.ubixCreative.ubixImage[0].ubixUrl);
                bundleM78684a.putInt("AD_WIDTH", bitmapMo79401b.getWidth());
                bundleM78684a.putInt("AD_HEIGHT", bitmapMo79401b.getHeight());
            }
            bundleM78684a.putBoolean("IS_DOWNLOAD", C23312c.m79989a(this.f73313A.f71760a.ubixCreative));
            bundleM78684a.putInt("TEMPLATE_ID", this.f73313A.f71760a.ubixCreative.ubixTemplateId);
            bundleM78684a.putInt("AD_INDEX", this.f71551e.indexOf(this.f73313A));
            C23241a.a.f fVar = this.f73313A.f71760a.ubixCreative.ubixRenderModel;
            if (fVar != null && (i = fVar.ubixRenderMode) != 0) {
                bundleM78684a.putInt("RENDER_MODE", i);
                bundleM78684a.putFloat("SCALE_IGNORE_PERCENT", (this.f73313A.f71760a.ubixCreative.ubixRenderModel.ubixIngorePercent * 1.0f) / 100.0f);
                bundleM78684a.putInt("SCALE_HORIZONTAL_MARGIN", this.f73313A.f71760a.ubixCreative.ubixRenderModel.ubixHorizontalMargin);
                bundleM78684a.putInt("SCALE_VERTICAL_MARGIN", this.f73313A.f71760a.ubixCreative.ubixRenderModel.ubixVerticalMargin);
            }
            if (this.f73315C.m79058b()) {
                bundleM78684a.putString("AD_SOURCE", this.f73313A.f71760a.ubixCreative.ubixSource);
            }
            bundleM78684a.putBoolean("SUPPORT_FEED_BACK", this.f73313A.f71760a.ubixFeedbackSwitch);
            bundleM78684a.putInt("SKIP_VIEW_STYLE", this.f73315C.m79104p());
            bundleM78684a.putInt("SKIP_COUNT_TIME", this.f73315C.m79033H());
            AbstractC23137b abstractC23137bM78792a = AbstractC23137b.m78792a(context, bundleM78684a, 6, false);
            this.f73322y = abstractC23137bM78792a;
            abstractC23137bM78792a.setInnerListener(this);
            this.f73322y.mo78813a(bundleM78684a);
            this.f73322y.setShowCloseBtnDelay(this.f73315C.m79031F());
            C23241a.a aVar = this.f73313A.f71760a.ubixCreative;
            if (C23312c.m79989a(aVar)) {
                this.f73322y.mo78809a(aVar.ubixAppName, aVar.ubixDownAppVersion, aVar.ubixAppPublisher, aVar.ubixPackageName, aVar.ubixAppLcpNumber, aVar.ubixAppSuitableAge, aVar.ubixAppSize);
            }
            if (this.f73322y == null) {
                AdError adErrorM80313b3 = C23353a.m80313b(9, "内容加载失败");
                m78736d(adErrorM80313b3);
                InterfaceC23406c interfaceC23406c5 = this.f73321x;
                if (interfaceC23406c5 != null) {
                    interfaceC23406c5.onAdExposeFailed(adErrorM80313b3);
                    return;
                }
                return;
            }
            try {
                if (this.f71552f != null) {
                    ((Activity) context).getWindow().getDecorView().post(new a(context));
                } else {
                    AdError adErrorM80313b4 = C23353a.m80313b(9, "内容加载失败");
                    m78736d(adErrorM80313b4);
                    InterfaceC23406c interfaceC23406c6 = this.f73321x;
                    if (interfaceC23406c6 != null) {
                        interfaceC23406c6.onAdExposeFailed(adErrorM80313b4);
                    }
                }
            } catch (Exception unused) {
                AdError adErrorM80313b5 = C23353a.m80313b(9, "Activity/Context为空");
                m78736d(adErrorM80313b5);
                InterfaceC23406c interfaceC23406c7 = this.f73321x;
                if (interfaceC23406c7 != null) {
                    interfaceC23406c7.onAdExposeFailed(adErrorM80313b5);
                }
            }
        } catch (Exception unused2) {
            AdError adErrorM80313b6 = C23353a.m80313b(9, "内容加载失败");
            m78736d(adErrorM80313b6);
            InterfaceC23406c interfaceC23406c8 = this.f73321x;
            if (interfaceC23406c8 != null) {
                interfaceC23406c8.onAdExposeFailed(adErrorM80313b6);
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: b */
    public void mo78723b(AdError adError) {
        super.mo78723b(adError);
        super.m78708a(adError);
        InterfaceC23406c interfaceC23406c = this.f73321x;
        if (interfaceC23406c != null) {
            interfaceC23406c.onAdLoadFailed(adError);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m80606b(HashMap<String, String> map) {
        C23241a c23241a;
        C23157a c23157a = this.f73313A;
        if (c23157a == null || (c23241a = c23157a.f71760a) == null) {
            return;
        }
        super.m78706a(c23241a, map);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: b */
    public boolean mo78726b(C23157a c23157a, HashMap<String, String> map) {
        if (!m78742f()) {
            super.mo78726b(c23157a, map);
            AbstractC23137b abstractC23137b = this.f73322y;
            if (abstractC23137b != null && C23158b.f71806y == 1 && abstractC23137b.m78821i()) {
                this.f73322y.mo78808a(this.f73315C.m79098n(), this.f73315C.m79095m());
            }
            int iM78683a = m78683a(c23157a, 6, map, c23157a.f71773n, false);
            if (iM78683a != 4 && iM78683a != 6) {
                if (iM78683a == 22) {
                    m78718b(this.f73322y.getContext(), c23157a, this.f73315C.m79083i());
                } else if (iM78683a == 23) {
                    m78691a(this.f73322y.getContext(), c23157a, this.f73315C.m79083i());
                } else if (iM78683a == 2) {
                    m78690a(this.f73322y.getContext(), c23157a);
                }
            }
            try {
                if (this.f73321x != null && !this.f73315C.m79038M()) {
                    this.f73321x.onAdClicked();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            map.put("__MULTI_CLICK_KEY__", "TRUE");
            if (iM78683a != 6) {
                mo78852e(0);
            }
        }
        return true;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: d */
    public void mo78734d() {
        try {
            mo78852e(0);
            AbstractC23137b abstractC23137b = this.f73322y;
            if (abstractC23137b != null) {
                abstractC23137b.removeAllViews();
                this.f73322y.mo78818f();
                this.f73322y = null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: e */
    public void mo78740e() {
        super.mo78740e();
        mo78852e(0);
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: e */
    public void mo78852e(int i) {
        AbstractC23137b abstractC23137b = this.f73322y;
        if (abstractC23137b != null) {
            abstractC23137b.m78817e();
        }
        C23320k c23320k = this.f73314B;
        if (c23320k != null && c23320k.m80119b()) {
            this.f73314B.m80116a();
        }
        InterfaceC23406c interfaceC23406c = this.f73321x;
        if (interfaceC23406c == null || this.f73318F) {
            return;
        }
        this.f73318F = true;
        interfaceC23406c.onAdClosed();
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: f */
    public void mo78853f(int i) {
        C23315f.m80071a(this.f73323z, this.f71551e.get(i).f71760a.ubixCreative.ubixPermissionLink, 0, this.f71550d, null);
    }

    /* JADX INFO: renamed from: f */
    public void m80607f(String str) {
        if (TextUtils.isEmpty(str)) {
            mo78723b(C23353a.m80320h(10, "竞价广告体为空或解析异常，请检查传入的参数是否正确"));
        } else {
            m78737d(str);
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23136a
    /* JADX INFO: renamed from: g */
    public boolean mo78744g(C23157a c23157a) {
        C23241a.a.b bVar;
        C23241a.a aVar = c23157a.f71760a.ubixCreative;
        int i = aVar.ubixTemplateId;
        if (i == 6001 || i == 6002 || i == 6003 || i == 6004) {
            C23241a.a.b[] bVarArr = aVar.ubixImage;
            return (bVarArr == null || bVarArr.length <= 0 || (bVar = bVarArr[0]) == null || TextUtils.isEmpty(bVar.ubixUrl)) ? false : true;
        }
        if (i != 6013 && i != 6012 && i != 6014) {
            return false;
        }
        C23241a.a.j jVar = aVar.ubixVideo;
        return (jVar == null || TextUtils.isEmpty(jVar.ubixCoverImage) || TextUtils.isEmpty(c23157a.f71760a.ubixCreative.ubixVideo.ubixUrl)) ? false : true;
    }

    @Override // com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b
    /* JADX INFO: renamed from: i */
    public void mo78854i(int i) {
        C23315f.m80071a(this.f73323z, this.f71551e.get(i).f71760a.ubixCreative.ubixPrivacyLink, 0, this.f71550d, null);
    }

    /* JADX INFO: renamed from: j */
    public void m80608j(C23157a c23157a) {
        super.mo78754q();
        this.f73315C = m78715b(c23157a.f71760a);
        m80588D();
    }

    /* JADX INFO: renamed from: m */
    public void m80609m(int i) {
        super.mo78755r();
        super.m78753p();
        this.f73316D = true;
        InterfaceC23406c interfaceC23406c = this.f73321x;
        if (interfaceC23406c != null) {
            interfaceC23406c.onAdLoadSucceed();
        }
    }

    /* JADX INFO: renamed from: u */
    public String m80610u() {
        return m78746k(6);
    }

    /* JADX INFO: renamed from: v */
    public ParamsReview m80611v() {
        return super.m78688a(this.f73313A.f71760a);
    }

    /* JADX INFO: renamed from: w */
    public long m80612w() {
        return super.m78738e(this.f73313A);
    }
}
