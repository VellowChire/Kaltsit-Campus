package com.kwad.components.core.offline.p1016b.p1017a;

import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.annotation.WorkerThread;
import com.kwad.components.core.offline.moitor.AdLivePlayMonitorInfo;
import com.kwad.components.core.offline.p1016b.p1018b.C13811a;
import com.kwad.components.core.offline.p1016b.p1019c.C13816e;
import com.kwad.components.core.offline.p1016b.p1020d.C13818b;
import com.kwad.components.core.p984h.C13628d;
import com.kwad.components.core.webview.tachikoma.C14175g;
import com.kwad.components.core.webview.tachikoma.C14176h;
import com.kwad.components.offline.api.core.IOfflineHostApi;
import com.kwad.components.offline.api.core.adInnerEc.IAdInnerEcHostProvider;
import com.kwad.components.offline.api.core.adInnerEc.IFullLive;
import com.kwad.components.offline.api.core.adlive.ILive;
import com.kwad.components.offline.api.core.api.IAsync;
import com.kwad.components.offline.api.core.api.IBundleLoadListener;
import com.kwad.components.offline.api.core.api.IBundleService;
import com.kwad.components.offline.api.core.api.ICache;
import com.kwad.components.offline.api.core.api.ICrash;
import com.kwad.components.offline.api.core.api.ICrashCustomKeyValue;
import com.kwad.components.offline.api.core.api.ICrashOccurListener;
import com.kwad.components.offline.api.core.api.IDownloader;
import com.kwad.components.offline.api.core.api.IEncrypt;
import com.kwad.components.offline.api.core.api.IEnvironment;
import com.kwad.components.offline.api.core.api.IFlowUuid;
import com.kwad.components.offline.api.core.api.IImageLoader;
import com.kwad.components.offline.api.core.api.ILifeCycle;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.components.offline.api.core.api.INet;
import com.kwad.components.offline.api.core.api.IOfflineCompoLogcat;
import com.kwad.components.offline.api.core.api.ISensorManagerProxy;
import com.kwad.components.offline.api.core.api.ISystemProperties;
import com.kwad.components.offline.api.core.api.IVibratorUtil;
import com.kwad.components.offline.api.core.api.IZipper;
import com.kwad.components.offline.api.core.imageplayer.IImagePlayer;
import com.kwad.components.offline.api.core.network.IIdc;
import com.kwad.components.offline.api.core.network.INetworkManager;
import com.kwad.components.offline.api.core.video.IVideo;
import com.kwad.components.offline.api.core.webview.IWebView;
import com.kwad.components.offline.api.p1051tk.model.report.TKExceptionUploadParams;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.C14480d;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.download.C15003a;
import com.kwad.sdk.service.C15535d;
import com.kwad.sdk.service.p1169a.InterfaceC15525c;
import com.kwad.sdk.service.p1169a.InterfaceC15529g;
import com.kwad.sdk.utils.C15546aa;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.utils.C15577bc;
import com.kwad.sdk.utils.C15579be;
import com.kwad.sdk.utils.C15596bv;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.C15674b;
import java.io.File;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C13799l implements IOfflineHostApi {
    private IAsync abL;
    private IEnvironment abM;
    private IZipper abN;
    private INet abO;
    private IEncrypt abP;
    private IOfflineCompoLogcat abQ;
    private ICrash abR;
    private ILoggerReporter abS;
    private IDownloader abT;
    private IImageLoader abU;
    private IVideo abV;
    private ILive abW;
    private ICache abX;
    private IWebView abY;
    private IVibratorUtil abZ;
    private IIdc aca;
    private IImagePlayer acb;
    private ILifeCycle acc;
    private INetworkManager acd;
    private ISystemProperties ace;
    private IFlowUuid acf;
    private ISensorManagerProxy acg;
    private C13802o ach;
    private C13788a aci;
    private IFullLive acj;

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IEnvironment env() {
        if (this.abM == null) {
            this.abM = new C13792e();
        }
        return this.abM;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IAsync async() {
        if (this.abL == null) {
            this.abL = new C13789b();
        }
        return this.abL;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IZipper zipper() {
        if (this.abN == null) {
            this.abN = new C13809v();
        }
        return this.abN;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final INet net() {
        if (this.abO == null) {
            this.abO = new C13797j();
        }
        return this.abO;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IEncrypt encrypt() {
        if (this.abP == null) {
            this.abP = new C13791d();
        }
        return this.abP;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IOfflineCompoLogcat log() {
        if (this.abQ == null) {
            this.abQ = new C13800m();
        }
        return this.abQ;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final ICrash crash() {
        if (this.abR == null) {
            this.abR = new ICrash() { // from class: com.kwad.components.core.offline.b.a.l.1
                @Override // com.kwad.components.offline.api.core.api.ICrash
                public final void gatherException(Throwable th) {
                    C15535d.gatherException(th);
                }

                @Override // com.kwad.components.offline.api.core.api.ICrash
                public final void gatherException(TKExceptionUploadParams tKExceptionUploadParams) {
                    C15535d.m70665J(tKExceptionUploadParams.key, tKExceptionUploadParams.toJson().toString());
                }

                @Override // com.kwad.components.offline.api.core.api.ICrash
                public final void addCustomKeyValue(final ICrashCustomKeyValue iCrashCustomKeyValue) {
                    C15535d.m70667b(new InterfaceC15525c() { // from class: com.kwad.components.core.offline.b.a.l.1.1
                        @Override // com.kwad.sdk.service.p1169a.InterfaceC15525c
                        public final String getKey() {
                            ICrashCustomKeyValue iCrashCustomKeyValue2 = iCrashCustomKeyValue;
                            if (iCrashCustomKeyValue2 != null) {
                                return iCrashCustomKeyValue2.getKey();
                            }
                            return null;
                        }

                        @Override // com.kwad.sdk.service.p1169a.InterfaceC15525c
                        public final JSONObject getValue() {
                            ICrashCustomKeyValue iCrashCustomKeyValue2 = iCrashCustomKeyValue;
                            if (iCrashCustomKeyValue2 != null) {
                                return iCrashCustomKeyValue2.getValue();
                            }
                            return null;
                        }
                    });
                }

                @Override // com.kwad.components.offline.api.core.api.ICrash
                public final void addOnCrashListener(final ICrashOccurListener iCrashOccurListener) {
                    C15535d.m70666a(new InterfaceC15529g() { // from class: com.kwad.components.core.offline.b.a.l.1.2
                        @Override // com.kwad.sdk.service.p1169a.InterfaceC15529g
                        /* JADX INFO: renamed from: p */
                        public final void mo64020p(int i, String str) {
                            ICrashOccurListener iCrashOccurListener2 = iCrashOccurListener;
                            if (iCrashOccurListener2 != null) {
                                iCrashOccurListener2.onCrashOccur(i, str);
                            }
                        }
                    });
                }
            };
        }
        return this.abR;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final ILoggerReporter loggerReporter() {
        if (this.abS == null) {
            this.abS = new ILoggerReporter() { // from class: com.kwad.components.core.offline.b.a.l.2
                @Override // com.kwad.components.offline.api.core.api.ILoggerReporter
                public final void reportEvent(C14480d c14480d) {
                    C14471c.m66800d(c14480d);
                }
            };
        }
        return this.abS;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IDownloader downloader() {
        if (this.abT == null) {
            this.abT = new IDownloader() { // from class: com.kwad.components.core.offline.b.a.l.3
                @Override // com.kwad.components.offline.api.core.api.IDownloader
                @WorkerThread
                public final boolean downloadSync(File file, String str) {
                    return C15003a.m68348d(str, file);
                }
            };
        }
        return this.abT;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IImageLoader imageLoader() {
        if (this.abU == null) {
            this.abU = new C13795h();
        }
        return this.abU;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IVideo video() {
        if (this.abV == null) {
            this.abV = new C13816e();
        }
        return this.abV;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final ILive live() {
        if (this.abW == null) {
            this.abW = new C13811a();
        }
        return this.abW;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final ICache cache() {
        if (this.abX == null) {
            this.abX = new C13790c();
        }
        return this.abX;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IWebView webview() {
        if (this.abY == null) {
            this.abY = new C13818b();
        }
        return this.abY;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IVibratorUtil vibratorUtil() {
        if (this.abZ == null) {
            this.abZ = new C13808u();
        }
        return this.abZ;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IIdc idc() {
        if (this.aca == null) {
            this.aca = new C13803p();
        }
        return this.aca;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IImagePlayer imagePlayer() {
        C13628d c13628d = new C13628d();
        this.acb = c13628d;
        return c13628d;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IBundleService bundleService() {
        return new IBundleService() { // from class: com.kwad.components.core.offline.b.a.l.4
            @Override // com.kwad.components.offline.api.core.api.IBundleService
            public final void loadBundle(Context context, String str, final IBundleLoadListener iBundleLoadListener) {
                C14175g.m65267yH().m65269b(context, str, new C14175g.b() { // from class: com.kwad.components.core.offline.b.a.l.4.1
                    @Override // com.kwad.components.core.webview.tachikoma.C14175g.b
                    public final void onSuccess() {
                        IBundleLoadListener iBundleLoadListener2 = iBundleLoadListener;
                        if (iBundleLoadListener2 != null) {
                            iBundleLoadListener2.onSuccess();
                        }
                    }

                    @Override // com.kwad.components.core.webview.tachikoma.C14175g.b
                    public final void onFailed(String str2) {
                        IBundleLoadListener iBundleLoadListener2 = iBundleLoadListener;
                        if (iBundleLoadListener2 != null) {
                            iBundleLoadListener2.onFailed(str2);
                        }
                    }
                });
            }

            @Override // com.kwad.components.offline.api.core.api.IBundleService
            public final void loadBundleWithString(Context context, String str, final IBundleLoadListener iBundleLoadListener) {
                C14175g.m65267yH().m65268a(context, str, new C14175g.b() { // from class: com.kwad.components.core.offline.b.a.l.4.2
                    @Override // com.kwad.components.core.webview.tachikoma.C14175g.b
                    public final void onSuccess() {
                        IBundleLoadListener iBundleLoadListener2 = iBundleLoadListener;
                        if (iBundleLoadListener2 != null) {
                            iBundleLoadListener2.onSuccess();
                        }
                    }

                    @Override // com.kwad.components.core.webview.tachikoma.C14175g.b
                    public final void onFailed(String str2) {
                        IBundleLoadListener iBundleLoadListener2 = iBundleLoadListener;
                        if (iBundleLoadListener2 != null) {
                            iBundleLoadListener2.onFailed(str2);
                        }
                    }
                });
            }

            @Override // com.kwad.components.offline.api.core.api.IBundleService
            public final void unloadBundle(String str) {
                C14175g.m65267yH().unloadBundle(str);
            }
        };
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final ILifeCycle lifeCycle() {
        if (this.acc == null) {
            this.acc = new C13796i();
        }
        return this.acc;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final INetworkManager networkManager() {
        if (this.acd == null) {
            this.acd = new C13798k();
        }
        return this.acd;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final ISystemProperties systemProperty() {
        if (this.ace == null) {
            this.ace = new C13805r();
        }
        return this.ace;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IFlowUuid flowUuid() {
        if (this.acf == null) {
            this.acf = new C13793f();
        }
        return this.acf;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final ISensorManagerProxy sensorManager() {
        if (this.acg == null) {
            this.acg = new C13806s();
        }
        return this.acg;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final long getSystemTimeInMs(Context context, boolean z) {
        return C15596bv.m71269C(context, z);
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final void saveTKTemplateCache(String str, int i, String str2) {
        C14176h.m65277yK().m65278b(str, i, str2);
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final List<String> getTKPreloadMemCacheTemplates() {
        return C14969e.getTKPreloadMemCacheTemplates();
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final boolean isOrientationPortrait() {
        return C15564as.isOrientationPortrait();
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final int getTKErrorDetailCount() {
        return C14969e.getTKErrorDetailCount();
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final int getAppIconId(Context context) {
        return C15577bc.getAppIconId(context);
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final int getId(Context context, String str) {
        return C15577bc.getId(context, str);
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final int getDrawableId(Context context, String str) {
        return C15577bc.m71072aD(context, str);
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final PackageInfo getPackageInfo(Context context, String str, int i) {
        return C15546aa.getPackageInfo(context, str, i);
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final boolean canUseStorage() {
        return !C15579be.useStoragePermissionDisable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    /* JADX INFO: renamed from: tF, reason: merged with bridge method [inline-methods] */
    public C13802o deviceManager() {
        if (this.ach == null) {
            this.ach = new C13802o();
        }
        return this.ach;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final String getWaynePlayerPlayConfig() {
        return C14969e.m68161KM();
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IAdInnerEcHostProvider getAdInnerEcHostProvider() {
        if (this.aci == null) {
            this.aci = new C13788a();
        }
        return this.aci;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final IFullLive getFullLive() {
        if (this.acj == null) {
            this.acj = new C13794g();
        }
        return this.acj;
    }

    @Override // com.kwad.components.offline.api.core.IOfflineHostApi
    public final void adLiveErrorReport(int i, String str, String str2, Long l, int i2, String str3) {
        if (l == null) {
            l = -1L;
        }
        C14471c.m66800d(C14480d.m66884In().m66890do(ILoggerReporter.Category.ERROR_LOG).m66892g(1.0d).m66886Q("ad_sdk_live_video_error_monitor", "status").m66889b(BusinessType.OTHER).m66885A(new AdLivePlayMonitorInfo().setScene(i).setAppId(str).setAuthorId(str2).setUserId(l).setErrorCode(i2).setErrorMsg(str3)).m66888a(C15674b.buV));
    }
}
