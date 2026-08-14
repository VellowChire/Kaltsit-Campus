package com.anythink.network.gdt;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.anythink.nativead.unitgroup.AbstractC5318a;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.p1274qq.p1275e.ads.cfg.VideoOption;
import com.p1274qq.p1275e.ads.nativ.ADSize;
import com.p1274qq.p1275e.ads.nativ.NativeExpressAD;
import com.p1274qq.p1275e.ads.nativ.NativeExpressADView;
import com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmCallBack;
import com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;
import com.p1274qq.p1275e.comm.p1276pi.AdData;
import com.p1274qq.p1275e.comm.util.AdError;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class GDTATNativeExpressAd extends CustomNativeAd {

    /* JADX INFO: renamed from: a */
    NativeExpressAD f19415a;

    /* JADX INFO: renamed from: b */
    NativeExpressADView f19416b;

    /* JADX INFO: renamed from: c */
    InterfaceC5404a f19417c;

    /* JADX INFO: renamed from: d */
    String f19418d;

    /* JADX INFO: renamed from: e */
    private Boolean f19419e = Boolean.FALSE;

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATNativeExpressAd$a */
    public class C5392a implements NativeExpressAD.NativeExpressADListener {

        /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATNativeExpressAd$a$a */
        public class a implements NativeExpressMediaListener {
            public a() {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
            public void onVideoCached(NativeExpressADView nativeExpressADView) {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
            public void onVideoComplete(NativeExpressADView nativeExpressADView) {
                GDTATNativeExpressAd.this.notifyAdVideoEnd();
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
            public void onVideoError(NativeExpressADView nativeExpressADView, AdError adError) {
                GDTATNativeExpressAd.this.notifyAdVideoVideoPlayFail("" + adError.getErrorCode(), adError.getErrorMsg());
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
            public void onVideoInit(NativeExpressADView nativeExpressADView) {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
            public void onVideoLoading(NativeExpressADView nativeExpressADView) {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
            public void onVideoPageClose(NativeExpressADView nativeExpressADView) {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
            public void onVideoPageOpen(NativeExpressADView nativeExpressADView) {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
            public void onVideoPause(NativeExpressADView nativeExpressADView) {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
            public void onVideoReady(NativeExpressADView nativeExpressADView, long j) {
            }

            @Override // com.p1274qq.p1275e.ads.nativ.NativeExpressMediaListener
            public void onVideoStart(NativeExpressADView nativeExpressADView) {
                GDTATNativeExpressAd.this.notifyAdVideoStart();
            }
        }

        public C5392a() {
        }

        @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
        public void onADClicked(NativeExpressADView nativeExpressADView) {
            GDTATNativeExpressAd.this.notifyAdClicked();
        }

        @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
        public void onADClosed(NativeExpressADView nativeExpressADView) {
            GDTATNativeExpressAd.this.notifyAdDislikeClick();
        }

        @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
        public void onADExposure(NativeExpressADView nativeExpressADView) {
            GDTATInitManager.getInstance().m16232a(GDTATNativeExpressAd.this.getShowId(), new WeakReference(GDTATNativeExpressAd.this.f19416b));
            GDTATNativeExpressAd.this.notifyAdImpression();
        }

        @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
        public void onADLeftApplication(NativeExpressADView nativeExpressADView) {
        }

        @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
        public void onADLoaded(List<NativeExpressADView> list) {
            try {
                if (list.size() <= 0) {
                    InterfaceC5404a interfaceC5404a = GDTATNativeExpressAd.this.f19417c;
                    if (interfaceC5404a != null) {
                        interfaceC5404a.notifyError("", "GDT Ad request success but no Ad return.");
                    }
                    GDTATNativeExpressAd.this.f19417c = null;
                    return;
                }
                NativeExpressADView nativeExpressADView = list.get(0);
                GDTATNativeExpressAd.this.setNetworkInfoMap(GDTATInitManager.getInstance().m16227a(nativeExpressADView.getExtraInfo(), (Map<String, Object>) null));
                GDTATNativeExpressAd.this.f19416b = nativeExpressADView;
                AdData boundData = nativeExpressADView.getBoundData();
                if (boundData != null) {
                    if (boundData.getAdPatternType() == 2) {
                        ((AbstractC5318a) GDTATNativeExpressAd.this).mAdSourceType = "1";
                    } else {
                        ((AbstractC5318a) GDTATNativeExpressAd.this).mAdSourceType = "2";
                    }
                }
                GDTATNativeExpressAd.this.setVideoDuration(boundData != null ? boundData.getVideoDuration() / 1000 : 0.0d);
                GDTATNativeExpressAd.this.f19416b.setMediaListener(new a());
                GDTATNativeExpressAd gDTATNativeExpressAd = GDTATNativeExpressAd.this;
                InterfaceC5404a interfaceC5404a2 = gDTATNativeExpressAd.f19417c;
                if (interfaceC5404a2 != null) {
                    interfaceC5404a2.notifyLoaded(gDTATNativeExpressAd);
                }
                GDTATNativeExpressAd.this.f19417c = null;
            } catch (Throwable th) {
                InterfaceC5404a interfaceC5404a3 = GDTATNativeExpressAd.this.f19417c;
                if (interfaceC5404a3 != null) {
                    interfaceC5404a3.notifyError("", "GDT Ad request fail:" + th.getMessage());
                }
                GDTATNativeExpressAd.this.f19417c = null;
                th.printStackTrace();
            }
        }

        @Override // com.qq.e.ads.NativeAbstractAD.BasicADListener
        public void onNoAD(AdError adError) {
            InterfaceC5404a interfaceC5404a = GDTATNativeExpressAd.this.f19417c;
            if (interfaceC5404a != null) {
                interfaceC5404a.notifyError(adError.getErrorCode() + "", adError.getErrorMsg());
            }
            GDTATNativeExpressAd.this.f19417c = null;
        }

        @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
        public void onRenderFail(NativeExpressADView nativeExpressADView) {
            InterfaceC5404a interfaceC5404a = GDTATNativeExpressAd.this.f19417c;
            if (interfaceC5404a != null) {
                interfaceC5404a.notifyError("", "GDT onRenderFail");
            }
            GDTATNativeExpressAd.this.f19417c = null;
        }

        @Override // com.qq.e.ads.nativ.NativeExpressAD.NativeExpressADListener
        public void onRenderSuccess(NativeExpressADView nativeExpressADView) {
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATNativeExpressAd$b */
    public class RunnableC5393b implements Runnable {
        public RunnableC5393b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                NativeExpressADView nativeExpressADView = GDTATNativeExpressAd.this.f19416b;
                if (nativeExpressADView != null) {
                    nativeExpressADView.render();
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATNativeExpressAd$c */
    public class C5394c implements DownloadConfirmListener {
        public C5394c() {
        }

        @Override // com.p1274qq.p1275e.comm.compliance.DownloadConfirmListener
        public void onDownloadConfirm(Activity activity, int i, String str, DownloadConfirmCallBack downloadConfirmCallBack) {
            GDTDownloadFirmInfo gDTDownloadFirmInfo = new GDTDownloadFirmInfo();
            gDTDownloadFirmInfo.appInfoUrl = str;
            gDTDownloadFirmInfo.scenes = i;
            gDTDownloadFirmInfo.confirmCallBack = downloadConfirmCallBack;
            GDTATNativeExpressAd.this.notifyDownloadConfirm(activity, null, gDTDownloadFirmInfo);
        }
    }

    public GDTATNativeExpressAd(Context context, String str, int i, int i2, int i3, int i4, int i5, String str2) {
        this.f19418d = str2;
        C5392a c5392a = new C5392a();
        int iM16225a = i > 0 ? GDTATInitManager.getInstance().m16225a(context, i) : -1;
        int iM16225a2 = i2 > 0 ? GDTATInitManager.getInstance().m16225a(context, i2) : -2;
        if (TextUtils.isEmpty(str2)) {
            this.f19415a = new NativeExpressAD(context, new ADSize(iM16225a, iM16225a2), str, c5392a);
        } else {
            this.f19415a = new NativeExpressAD(context, new ADSize(iM16225a, iM16225a2), str, c5392a, str2);
        }
        boolean zIsPlayMute = GDTATInitManager.getInstance().isPlayMute(i3);
        this.f19415a.setVideoOption(new VideoOption.Builder().setAutoPlayMuted(zIsPlayMute).setDetailPageMuted(zIsPlayMute).setAutoPlayPolicy(i4).build());
        if (i5 != -1) {
            this.f19415a.setMaxVideoDuration(i5);
        }
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public void destroy() {
        NativeExpressADView nativeExpressADView = this.f19416b;
        if (nativeExpressADView != null) {
            nativeExpressADView.setMediaListener(null);
            this.f19416b.destroy();
        }
        this.f19416b = null;
        this.f19417c = null;
        this.f19415a = null;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.nativead.unitgroup.AbstractC5318a, com.anythink.core.api.IATThirdPartyMaterial
    public View getAdMediaView(Object... objArr) {
        if (!this.f19419e.booleanValue() && this.f19416b != null) {
            synchronized (this.f19419e) {
                if (!this.f19419e.booleanValue()) {
                    this.f19419e = Boolean.TRUE;
                    try {
                        this.f19416b.post(new RunnableC5393b());
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return this.f19416b;
    }

    @Override // com.anythink.nativead.unitgroup.AbstractC5318a
    public Object getObject() {
        return this.f19415a;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd, com.anythink.core.api.BaseAd
    public boolean isNativeExpress() {
        return true;
    }

    @Override // com.anythink.nativead.unitgroup.api.CustomNativeAd
    public void registerDownloadConfirmListener() {
        NativeExpressADView nativeExpressADView = this.f19416b;
        if (nativeExpressADView != null) {
            nativeExpressADView.setDownloadConfirmListener(new C5394c());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m16273a(InterfaceC5404a interfaceC5404a, LoadAdParams loadAdParams) {
        this.f19417c = interfaceC5404a;
        if (!TextUtils.isEmpty(this.f19418d)) {
            this.f19415a.loadAD(1);
        } else if (loadAdParams != null) {
            this.f19415a.loadAD(1, loadAdParams);
        } else {
            this.f19415a.loadAD(1);
        }
    }
}
