package com.ubix.ssp.p1504ad.p1508d;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.p1274qq.p1275e.comm.constants.ErrorCode;
import com.ubix.ssp.open.AdError;
import com.ubix.ssp.open.UBiXAdLossInfo;
import com.ubix.ssp.open.nativee.NativeAd;
import com.ubix.ssp.open.nativee.UBiXImage;
import com.ubix.ssp.open.nativee.UBiXNativeAdDownloadListener;
import com.ubix.ssp.open.nativee.UBiXNativeInteractionListener;
import com.ubix.ssp.open.nativee.UBiXNativeVideoListener;
import com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e;
import com.ubix.ssp.p1504ad.p1569i.C23432c;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.ubix.ssp.ad.d.i */
/* JADX INFO: loaded from: classes7.dex */
public class C23165i implements NativeAd, NativeAd.CustomizeVideo {

    /* JADX INFO: renamed from: A */
    private String f71888A;

    /* JADX INFO: renamed from: B */
    private boolean f71889B;

    /* JADX INFO: renamed from: C */
    private long f71890C = 0;

    /* JADX INFO: renamed from: D */
    private int f71891D = 0;

    /* JADX INFO: renamed from: E */
    int f71892E = 0;

    /* JADX INFO: renamed from: F */
    private boolean f71893F = false;

    /* JADX INFO: renamed from: a */
    private C23432c f71894a;

    /* JADX INFO: renamed from: b */
    private C23157a f71895b;

    /* JADX INFO: renamed from: c */
    private String f71896c;

    /* JADX INFO: renamed from: d */
    private String f71897d;

    /* JADX INFO: renamed from: e */
    private String f71898e;

    /* JADX INFO: renamed from: f */
    private ArrayList<UBiXImage> f71899f;

    /* JADX INFO: renamed from: g */
    private String f71900g;

    /* JADX INFO: renamed from: h */
    private String f71901h;

    /* JADX INFO: renamed from: i */
    private int f71902i;

    /* JADX INFO: renamed from: j */
    private String f71903j;

    /* JADX INFO: renamed from: k */
    private String f71904k;

    /* JADX INFO: renamed from: l */
    private boolean f71905l;

    /* JADX INFO: renamed from: m */
    private String f71906m;

    /* JADX INFO: renamed from: n */
    private String f71907n;

    /* JADX INFO: renamed from: o */
    private String f71908o;

    /* JADX INFO: renamed from: p */
    private String f71909p;

    /* JADX INFO: renamed from: q */
    private String f71910q;

    /* JADX INFO: renamed from: r */
    private String f71911r;

    /* JADX INFO: renamed from: s */
    private String f71912s;

    /* JADX INFO: renamed from: t */
    private long f71913t;

    /* JADX INFO: renamed from: u */
    private String f71914u;

    /* JADX INFO: renamed from: v */
    private String f71915v;

    /* JADX INFO: renamed from: w */
    private Drawable f71916w;

    /* JADX INFO: renamed from: x */
    private long f71917x;

    /* JADX INFO: renamed from: y */
    private String f71918y;

    /* JADX INFO: renamed from: z */
    private ViewOnClickListenerC23163g f71919z;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.d.i$a */
    public class a implements InterfaceC23186e {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ UBiXNativeAdDownloadListener f71920a;

        public a(UBiXNativeAdDownloadListener uBiXNativeAdDownloadListener) {
            this.f71920a = uBiXNativeAdDownloadListener;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: a */
        public int mo78788a() {
            return 0;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: a */
        public void mo78776a(int i) {
            UBiXNativeAdDownloadListener uBiXNativeAdDownloadListener = this.f71920a;
            if (uBiXNativeAdDownloadListener != null) {
                uBiXNativeAdDownloadListener.onDownloadStarted();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: a */
        public void mo78777a(int i, int i2) {
            UBiXNativeAdDownloadListener uBiXNativeAdDownloadListener = this.f71920a;
            if (uBiXNativeAdDownloadListener != null) {
                uBiXNativeAdDownloadListener.onDownloadPaused(i2);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: a */
        public void mo78778a(int i, AdError adError, String str) {
            UBiXNativeAdDownloadListener uBiXNativeAdDownloadListener = this.f71920a;
            if (uBiXNativeAdDownloadListener != null) {
                uBiXNativeAdDownloadListener.onDownloadFailed(adError);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: a */
        public void mo78779a(int i, String str) {
            UBiXNativeAdDownloadListener uBiXNativeAdDownloadListener = this.f71920a;
            if (uBiXNativeAdDownloadListener != null) {
                uBiXNativeAdDownloadListener.onDownloadFinished(str);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: b */
        public void mo78780b(int i, int i2) {
            UBiXNativeAdDownloadListener uBiXNativeAdDownloadListener = this.f71920a;
            if (uBiXNativeAdDownloadListener != null) {
                uBiXNativeAdDownloadListener.onDownloadResume(i2);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1510n.InterfaceC23186e
        /* JADX INFO: renamed from: c */
        public void mo78781c(int i, int i2) {
            UBiXNativeAdDownloadListener uBiXNativeAdDownloadListener = this.f71920a;
            if (uBiXNativeAdDownloadListener != null) {
                uBiXNativeAdDownloadListener.onDownloading(i2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m78987a(int i) {
        this.f71902i = i;
    }

    /* JADX INFO: renamed from: a */
    public void m78988a(long j) {
        this.f71913t = j;
    }

    /* JADX INFO: renamed from: a */
    public void m78989a(Drawable drawable) {
        this.f71916w = drawable;
    }

    /* JADX INFO: renamed from: a */
    public void m78990a(C23157a c23157a) {
        this.f71895b = c23157a;
    }

    /* JADX INFO: renamed from: a */
    public void m78991a(ViewOnClickListenerC23163g viewOnClickListenerC23163g) {
        this.f71919z = viewOnClickListenerC23163g;
    }

    /* JADX INFO: renamed from: a */
    public void m78992a(C23432c c23432c) {
        this.f71894a = c23432c;
    }

    /* JADX INFO: renamed from: a */
    public void m78993a(String str) {
        this.f71904k = str;
    }

    /* JADX INFO: renamed from: a */
    public void m78994a(ArrayList<UBiXImage> arrayList) {
        this.f71899f = arrayList;
    }

    /* JADX INFO: renamed from: a */
    public void m78995a(boolean z) {
        this.f71905l = z;
    }

    /* JADX INFO: renamed from: b */
    public void m78996b(int i) {
        this.f71891D = i;
    }

    /* JADX INFO: renamed from: b */
    public void m78997b(long j) {
        this.f71917x = j;
    }

    /* JADX INFO: renamed from: b */
    public void m78998b(String str) {
        this.f71903j = str;
    }

    /* JADX INFO: renamed from: b */
    public void m78999b(boolean z) {
        this.f71889B = z;
    }

    /* JADX INFO: renamed from: c */
    public void m79000c(long j) {
        this.f71890C = j;
    }

    /* JADX INFO: renamed from: c */
    public void m79001c(String str) {
        this.f71901h = str;
    }

    /* JADX INFO: renamed from: d */
    public void m79002d(String str) {
        this.f71918y = str;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public void destroy() {
        C23432c c23432c = this.f71894a;
        if (c23432c != null) {
            c23432c.m80707i(this.f71895b);
        }
        this.f71919z = null;
    }

    /* JADX INFO: renamed from: e */
    public void m79003e(String str) {
        this.f71897d = str;
    }

    /* JADX INFO: renamed from: f */
    public void m79004f(String str) {
        this.f71906m = str;
    }

    /* JADX INFO: renamed from: g */
    public void m79005g(String str) {
        this.f71898e = str;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getActionButtonText() {
        return null;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public Drawable getAdLogo() {
        return this.f71916w;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getAdSource() {
        return this.f71903j;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public long getAppDownloadSize() {
        return this.f71913t;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getAppICPNumber() {
        return this.f71914u;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getAppIcon() {
        return this.f71906m;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getAppIntroduceLink() {
        return this.f71912s;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getAppLCPNumber() {
        return this.f71914u;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getAppName() {
        return this.f71907n;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getAppPackageName() {
        return this.f71888A;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getAppPermissionLink() {
        return this.f71910q;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getAppPrivacyLink() {
        return this.f71911r;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getAppPublisher() {
        return this.f71909p;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getAppSuitableAge() {
        return this.f71915v;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getAppVersion() {
        return this.f71908o;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd.CustomizeVideo
    public String getCoverUrl() {
        return this.f71901h;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getCreativeId() {
        return this.f71918y;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public int getCreativeType() {
        return this.f71902i;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public NativeAd.CustomizeVideo getCustomizeVideo() {
        return this;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getDesc() {
        return this.f71897d;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public List<UBiXImage> getImageList() {
        return this.f71899f;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getImageUrl() {
        return this.f71898e;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public View getMediaView() {
        C23432c c23432c = this.f71894a;
        if (c23432c != null) {
            c23432c.m80711n(this.f71895b);
        }
        return this.f71919z;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public long getPrice() {
        return this.f71917x;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public String getTitle() {
        return this.f71896c;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public long getVideoDuration() {
        return this.f71890C;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd.CustomizeVideo
    public String getVideoUrl() {
        return this.f71900g;
    }

    /* JADX INFO: renamed from: h */
    public void m79006h(String str) {
        this.f71896c = str;
    }

    /* JADX INFO: renamed from: i */
    public void m79007i(String str) {
        this.f71900g = str;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public boolean isDownloadAd() {
        return this.f71905l;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public boolean isSupportShake() {
        return this.f71891D == 514;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public boolean isValid() {
        C23432c c23432c = this.f71894a;
        if (c23432c != null) {
            return c23432c.m80710m(this.f71895b);
        }
        return false;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public boolean isVideoAd() {
        return this.f71889B;
    }

    /* JADX INFO: renamed from: j */
    public void m79008j(String str) {
        this.f71914u = str;
    }

    /* JADX INFO: renamed from: k */
    public void m79009k(String str) {
        this.f71912s = str;
    }

    /* JADX INFO: renamed from: l */
    public void m79010l(String str) {
        this.f71907n = str;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public void lossNotice(UBiXAdLossInfo uBiXAdLossInfo) {
        C23432c c23432c;
        if (uBiXAdLossInfo == null || (c23432c = this.f71894a) == null) {
            return;
        }
        c23432c.m80703d(this.f71895b, uBiXAdLossInfo.getInfo());
    }

    /* JADX INFO: renamed from: m */
    public void m79011m(String str) {
        this.f71910q = str;
    }

    /* JADX INFO: renamed from: n */
    public void m79012n(String str) {
        this.f71911r = str;
    }

    /* JADX INFO: renamed from: o */
    public void m79013o(String str) {
        this.f71909p = str;
    }

    /* JADX INFO: renamed from: p */
    public void m79014p(String str) {
        this.f71915v = str;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public void pauseVideo() {
    }

    /* JADX INFO: renamed from: q */
    public void m79015q(String str) {
        this.f71908o = str;
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public void registerViews(ViewGroup viewGroup, List<View> list, View view, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
        C23432c c23432c = this.f71894a;
        if (c23432c != null) {
            c23432c.m80702b(this.f71895b, viewGroup, list, view, uBiXNativeInteractionListener);
        }
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public void registerViews(ViewGroup viewGroup, List<View> list, List<View> list2, View view, UBiXNativeInteractionListener uBiXNativeInteractionListener) {
        C23432c c23432c = this.f71894a;
        if (c23432c != null) {
            c23432c.m80695a(this.f71895b, viewGroup, list, list2, view, uBiXNativeInteractionListener);
        }
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd.CustomizeVideo
    public void reportVideoComplete() {
        this.f71894a.m80693a(this.f71895b, 5100);
        this.f71894a.m80693a(this.f71895b, 5200);
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd.CustomizeVideo
    public void reportVideoError() {
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd.CustomizeVideo
    public void reportVideoPause() {
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd.CustomizeVideo
    public void reportVideoProgress(long j, long j2) {
        if (j2 > 0) {
            try {
                int i = (int) ((j * 100) / j2);
                int i2 = this.f71892E;
                if (i >= i2 * 25) {
                    if (i2 == 0) {
                        this.f71894a.m80693a(this.f71895b, 5000);
                    } else if (i2 == 1) {
                        this.f71894a.m80693a(this.f71895b, ErrorCode.NO_AD_FILL_FOR_LIST_EMPTY);
                    } else if (i2 == 2) {
                        this.f71894a.m80693a(this.f71895b, 5050);
                    } else if (i2 == 3) {
                        this.f71894a.m80693a(this.f71895b, 5075);
                    } else if (i2 == 4) {
                        this.f71894a.m80693a(this.f71895b, 5100);
                    }
                    this.f71892E++;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd.CustomizeVideo
    public void reportVideoResume() {
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd.CustomizeVideo
    public void reportVideoStart() {
        int i = this.f71892E;
        if (i == 0) {
            this.f71892E = i + 1;
            this.f71894a.m80693a(this.f71895b, 5000);
        }
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public void setAutoPlay(boolean z) {
        ViewOnClickListenerC23163g viewOnClickListenerC23163g = this.f71919z;
        if (viewOnClickListenerC23163g != null) {
            viewOnClickListenerC23163g.setAutoPlay(z);
        }
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public void setDownloadListener(UBiXNativeAdDownloadListener uBiXNativeAdDownloadListener) {
        if (uBiXNativeAdDownloadListener != null) {
            try {
                this.f71894a.m80697a(this.f71895b, new a(uBiXNativeAdDownloadListener));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public void setVideoListener(UBiXNativeVideoListener uBiXNativeVideoListener) {
        this.f71894a.m80698a(this.f71895b, uBiXNativeVideoListener);
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public void setVideoMute(boolean z) {
        ViewOnClickListenerC23163g viewOnClickListenerC23163g = this.f71919z;
        if (viewOnClickListenerC23163g != null) {
            viewOnClickListenerC23163g.setVideoMute(z);
        }
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public void shakeOff() {
        if (isSupportShake()) {
            C23432c c23432c = this.f71894a;
            C23157a c23157a = this.f71895b;
            this.f71893F = false;
            c23432c.m80700a(c23157a, false);
        }
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public void shakeOn() {
        if (isSupportShake()) {
            C23432c c23432c = this.f71894a;
            C23157a c23157a = this.f71895b;
            this.f71893F = true;
            c23432c.m80700a(c23157a, true);
        }
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public void startVideo() {
    }

    @Override // com.ubix.ssp.open.nativee.NativeAd
    public void winNotice(long j) {
        C23432c c23432c = this.f71894a;
        if (c23432c != null) {
            c23432c.m80694a(this.f71895b, j);
        }
    }
}
