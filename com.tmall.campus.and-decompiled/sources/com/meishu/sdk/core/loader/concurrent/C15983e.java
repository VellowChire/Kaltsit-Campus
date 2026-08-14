package com.meishu.sdk.core.loader.concurrent;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.Gson;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.domain.SdkMonitor;
import com.meishu.sdk.core.loader.AbstractC15975c;
import com.meishu.sdk.core.loader.AdPlatformError;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.loader.cache.C15976a;
import com.meishu.sdk.core.loader.cache.C15977b;
import com.meishu.sdk.core.loader.cache.CacheManager;
import com.meishu.sdk.core.loader.loadbean.C15988a;
import com.meishu.sdk.core.loader.serverbidding.S2SBManager;
import com.meishu.sdk.core.loader.serverbidding.S2sbCacheEntity;
import com.meishu.sdk.core.loader.serverbidding.S2sbResultBean;
import com.meishu.sdk.core.loader.strategy.C15990b;
import com.meishu.sdk.core.loader.strategy.C15993e;
import com.meishu.sdk.core.loader.strategy.InterfaceC15989a;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.splash.AbstractC15937c;
import com.meishu.sdk.core.p1175ad.splash.SplashAdLoader;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.C16115r0;
import com.meishu.sdk.core.utils.C16120t;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.PackageBean;
import com.p1274qq.p1275e.comm.managers.setting.GlobalSetting;
import com.p1274qq.p1275e.comm.p1276pi.IBidding;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.concurrent.e */
/* JADX INFO: compiled from: ConCurrentManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15983e implements InterfaceC15985g {

    /* JADX INFO: renamed from: a */
    public Context f59919a;

    /* JADX INFO: renamed from: b */
    public MeishuAdInfo f59920b;

    /* JADX INFO: renamed from: c */
    public Map<String, Object> f59921c;

    /* JADX INFO: renamed from: d */
    public InterfaceC15989a f59922d;

    /* JADX INFO: renamed from: e */
    public AbstractC15975c f59923e;

    /* JADX INFO: renamed from: f */
    public InterfaceC15986d f59924f;

    /* JADX INFO: renamed from: g */
    public boolean f59925g;

    /* JADX INFO: renamed from: h */
    public long f59926h;

    /* JADX INFO: renamed from: j */
    public boolean f59928j;

    /* JADX INFO: renamed from: m */
    public boolean f59931m;

    /* JADX INFO: renamed from: i */
    public Handler f59927i = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k */
    public List<C15976a> f59929k = new LinkedList();

    /* JADX INFO: renamed from: l */
    public List<C15988a> f59930l = new ArrayList();

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.concurrent.e$b */
    /* JADX INFO: compiled from: ConCurrentManager.java */
    public static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f59935a;

        static {
            int[] iArr = new int[AdType.values().length];
            f59935a = iArr;
            try {
                iArr[AdType.SPLASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59935a[AdType.BANNER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59935a[AdType.REWARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f59935a[AdType.FEED_MIX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f59935a[AdType.INTERSTITIAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f59935a[AdType.FULL_SCREEN_VIDEO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C15983e(Context context, AbstractC15975c abstractC15975c, MeishuAdInfo meishuAdInfo, Map<String, Object> map) {
        this.f59919a = context;
        this.f59920b = meishuAdInfo;
        this.f59921c = map;
        this.f59923e = abstractC15975c;
    }

    /* JADX INFO: renamed from: a */
    public final void m71721a(C15976a c15976a) {
        try {
            Object obj = c15976a.f59907d;
            SdkAdInfo sdkAdInfo = c15976a.f59905b;
            if ("GDT".equals(sdkAdInfo.getSdk())) {
                if ("bidding".equals(sdkAdInfo.getOtype())) {
                    if (obj instanceof AbstractC15902a) {
                        Object sdkAd = ((AbstractC15902a) obj).getSdkAd();
                        if ((sdkAd instanceof IBidding) && sdkAdInfo.getCodPrice() > 0 && sdkAdInfo.getEcpm() > sdkAdInfo.getCodPrice()) {
                            HashMap map = new HashMap();
                            map.put("expectCostPrice", Integer.valueOf(sdkAdInfo.getOriginEcpm()));
                            map.put("highestLossPrice", Integer.valueOf(Math.min(sdkAdInfo.getPrice(), sdkAdInfo.getOriginEcpm())));
                            ((IBidding) sdkAd).sendWinNotification(map);
                        }
                    }
                } else if (!TextUtils.isEmpty(sdkAdInfo.getS2sb())) {
                    ArrayList arrayList = (ArrayList) m71719a(sdkAdInfo.getCodPrice());
                    if (arrayList.size() > 0) {
                        m71720a(sdkAdInfo, ((Integer) arrayList.get(0)).intValue());
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m71724b(SdkAdInfo[] sdkAdInfoArr, MeishuAdInfo meishuAdInfo) {
        String cacheKey = meishuAdInfo.getCacheKey();
        if (meishuAdInfo.getCache() > 0) {
            CacheManager cacheManager = CacheManager.INSTANCE;
            if (cacheManager.getFirstEntity(cacheKey) != null) {
                cacheManager.getFirstEntity(cacheKey);
            }
            while (true) {
                CacheManager cacheManager2 = CacheManager.INSTANCE;
                if (cacheManager2.getCacheListByKey(cacheKey) == null || cacheManager2.getCacheListByKey(cacheKey).size() <= 0) {
                    break;
                }
                C15976a firstEntity = cacheManager2.getFirstEntity(cacheKey);
                if (firstEntity != null && firstEntity.m71712a()) {
                    if (this.f59924f != null && firstEntity.f59906c <= meishuAdInfo.getCacheScore()) {
                        this.f59925g = true;
                        meishuAdInfo.setUsed(true);
                        m71722a(false);
                        return true;
                    }
                    cacheManager2.removeFirstEntity(cacheKey);
                    try {
                        this.f59925g = true;
                        this.f59928j = true;
                        Object obj = firstEntity.f59907d;
                        m71721a(firstEntity);
                        new C15977b().m71714a(this.f59919a, firstEntity, this.f59920b.getReq_id(), this.f59923e.startLoadTime, this.f59920b.getSdk_monitor());
                        if (this.f59923e.getLoaderListener() != null) {
                            this.f59923e.getLoaderListener().onAdLoaded(obj);
                            this.f59923e.getLoaderListener().onAdReady(obj);
                            if (obj instanceof AbstractC15902a) {
                                ((AbstractC15902a) obj).setCacheAdListener(new C15979a(this, firstEntity));
                            }
                            this.f59927i.post(new C15980b(this, obj));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        this.f59925g = false;
                        this.f59928j = false;
                    }
                    if (sdkAdInfoArr == null) {
                        m71722a(true);
                        return true;
                    }
                }
            }
        } else {
            CacheManager.INSTANCE.remove(cacheKey);
        }
        return false;
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.concurrent.e$a */
    /* JADX INFO: compiled from: ConCurrentManager.java */
    public class a implements InterfaceC15984f {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ boolean f59932a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean[] f59933b;

        public a(boolean z, boolean[] zArr) {
            this.f59932a = z;
            this.f59933b = zArr;
        }

        @Override // com.meishu.sdk.core.loader.concurrent.InterfaceC15984f
        /* JADX INFO: renamed from: a */
        public void mo71725a(AdPlatformError adPlatformError, int i) {
            if (this.f59932a || C15983e.this.f59923e.getLoaderListener() == null) {
                return;
            }
            LogUtil.m71802e("ConCurrentManager", "Meishu___onAdError");
            C15983e.this.f59923e.getLoaderListener().onAdError();
        }

        @Override // com.meishu.sdk.core.loader.concurrent.InterfaceC15984f
        /* JADX INFO: renamed from: b */
        public void mo71728b(Object obj, int i) {
            if (this.f59932a || C15983e.this.f59923e.getLoaderListener() == null) {
                return;
            }
            C15983e.this.f59923e.getLoaderListener().onAdLoaded(obj);
        }

        @Override // com.meishu.sdk.core.loader.concurrent.InterfaceC15984f
        public void onAdExposure() {
            boolean[] zArr = this.f59933b;
            if (zArr[0]) {
                return;
            }
            zArr[0] = true;
            try {
                C16120t.m71983a(C15983e.this.f59920b.getBakUrls(), C15983e.this.f59924f);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.meishu.sdk.core.loader.concurrent.InterfaceC15984f
        /* JADX INFO: renamed from: a */
        public void mo71726a(Object obj, int i) {
            if (this.f59932a) {
                String cacheKey = C15983e.this.f59920b.getCacheKey();
                C15983e.this.f59929k.clear();
                C15976a c15976a = new C15976a();
                MeishuAdInfo meishuAdInfo = C15983e.this.f59920b;
                c15976a.f59911h = meishuAdInfo;
                c15976a.f59907d = obj;
                c15976a.f59904a = cacheKey;
                c15976a.f59908e = true;
                c15976a.f59909f = meishuAdInfo.getLoadedTime();
                c15976a.f59910g = C15983e.this.f59920b.getExpire_timestamp();
                SdkAdInfo sdkAdInfo = new SdkAdInfo();
                sdkAdInfo.setSdk("MS");
                c15976a.f59905b = sdkAdInfo;
                c15976a.f59906c = C15983e.this.f59920b.getCacheScore();
                C15983e.this.f59929k.add(c15976a);
                CacheManager cacheManager = CacheManager.INSTANCE;
                C15983e c15983e = C15983e.this;
                cacheManager.handleCurrentList(cacheKey, c15983e.f59929k, c15983e.f59920b.getCache());
                return;
            }
            C15983e c15983e2 = C15983e.this;
            if (c15983e2.f59928j) {
                return;
            }
            c15983e2.f59928j = true;
            C15983e c15983e3 = C15983e.this;
            InterfaceC15989a interfaceC15989a = c15983e3.f59922d;
            if (interfaceC15989a != null) {
                ((C15993e) interfaceC15989a).f59965r = true;
            }
            if (c15983e3.f59923e.getLoaderListener() != null) {
                C15983e.this.f59923e.getLoaderListener().onAdReady(obj);
            }
            C15983e.m71716a(C15983e.this, obj);
        }

        @Override // com.meishu.sdk.core.loader.concurrent.InterfaceC15984f
        /* JADX INFO: renamed from: a */
        public void mo71727a(String str, int i, int i2) {
            if (this.f59932a) {
                return;
            }
            if (C15983e.this.f59923e.getAdType() != AdType.SPLASH) {
                try {
                    C16110p1.m71954b(C15983e.this.f59920b.getEventUrl(), i, str);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            if (C15983e.this.f59923e.getLoaderListener() != null) {
                C15983e.this.f59923e.getLoaderListener().onAdRenderFail(str, i);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71716a(C15983e c15983e, Object obj) {
        c15983e.getClass();
        if ((obj instanceof AbstractC15937c) && ((Boolean) c15983e.f59921c.get(SplashAdLoader.KEY_AUTO_SHOW)).booleanValue()) {
            AbstractC15975c abstractC15975c = c15983e.f59923e;
            if (abstractC15975c instanceof SplashAdLoader) {
                ((AbstractC15937c) obj).showAd(((SplashAdLoader) abstractC15975c).getAdContainer());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m71723a(SdkAdInfo[] sdkAdInfoArr, MeishuAdInfo meishuAdInfo) {
        long all_timeout;
        C15993e c15993e;
        String strReplace;
        List<S2sbCacheEntity.S2SBDataBean> arrayList;
        SdkAdInfo.GeneralExt generalExt;
        try {
            this.f59926h = SystemClock.uptimeMillis();
            try {
                try {
                    all_timeout = this.f59920b.getAll_timeout();
                } catch (Exception e) {
                    e.printStackTrace();
                    all_timeout = 0;
                }
                AbstractC15975c abstractC15975c = this.f59923e;
                if (abstractC15975c instanceof SplashAdLoader) {
                    int fetchDelay = ((SplashAdLoader) abstractC15975c).getFetchDelay();
                    int i = 500;
                    try {
                        PackageBean.AdBean adBean = C16115r0.f60278m;
                        if (adBean != null && adBean.getSplash() != null) {
                            int to = C16115r0.f60278m.getSplash().getTo();
                            if (to >= 0) {
                                i = to;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    int i2 = fetchDelay + i;
                    if (i2 >= 0) {
                        long j = i2;
                        if (j < all_timeout) {
                            this.f59920b.setAll_timeout(j);
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            List listAsList = Arrays.asList(sdkAdInfoArr);
            SdkMonitor sdk_monitor = meishuAdInfo.getSdk_monitor();
            for (int i3 = 0; i3 < listAsList.size(); i3++) {
                SdkAdInfo sdkAdInfo = (SdkAdInfo) listAsList.get(i3);
                try {
                    if (!TextUtils.isEmpty(sdkAdInfo.getGeneral_ext()) && (generalExt = (SdkAdInfo.GeneralExt) new Gson().fromJson(sdkAdInfo.getGeneral_ext(), SdkAdInfo.GeneralExt.class)) != null) {
                        sdkAdInfo.setApp_key(generalExt.getApp_key());
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                try {
                    if ("SGM".equals(sdkAdInfo.getSdk())) {
                        int i4 = b.f59935a[this.f59923e.getAdType().ordinal()];
                        if (i4 == 1) {
                            sdkAdInfo.setCls("com.meishu.sdk.platform.sigmob.custom.splash.SigmobCustomSplashAdapter");
                        } else if (i4 == 3) {
                            sdkAdInfo.setCls("com.meishu.sdk.platform.sigmob.custom.reward.SigmobCustomRewardAdapter");
                        } else if (i4 == 4) {
                            sdkAdInfo.setCls("com.meishu.sdk.platform.sigmob.custom.feed.SigmobCustomFeedAdapter");
                        } else if (i4 == 5) {
                            sdkAdInfo.setCls("com.meishu.sdk.platform.sigmob.custom.interstitial.SigmobCustomInterstitialAdapter");
                        } else if (i4 == 6) {
                            sdkAdInfo.setCls("com.meishu.sdk.platform.sigmob.custom.fullscreen.SigmobCustomFullscreenAdapter");
                        }
                    }
                } catch (Throwable th3) {
                    th3.printStackTrace();
                }
                try {
                    if (GlobalSetting.ADMOB_SDK_WRAPPER.equals(sdkAdInfo.getSdk())) {
                        sdkAdInfo.setSdk("CUSTOM");
                        int i5 = b.f59935a[this.f59923e.getAdType().ordinal()];
                        if (i5 == 2) {
                            sdkAdInfo.setCls("com.meishu.admob.banner.AdmobBannerAdWrapper");
                        } else if (i5 == 3) {
                            sdkAdInfo.setCls("com.meishu.admob.reward.AdmobRewardAdWrapper");
                        } else if (i5 == 4) {
                            sdkAdInfo.setCls("com.meishu.admob.feed.AdmobFeedAdWrapper");
                        } else if (i5 == 5) {
                            sdkAdInfo.setCls("com.meishu.admob.interstitial.AdmobIntertitialAdWrapper");
                        }
                    }
                } catch (Throwable th4) {
                    th4.printStackTrace();
                }
                try {
                    if (sdkAdInfo.getCls().contains("com.meishu.sdk.platform.pangle")) {
                        sdkAdInfo.setSdk("PANGLE");
                    }
                    if ("PANGLE".equals(sdkAdInfo.getSdk())) {
                        int i6 = b.f59935a[this.f59923e.getAdType().ordinal()];
                        if (i6 == 1) {
                            sdkAdInfo.setCls("com.meishu.sdk.platform.pangle.splash.PangleSplashAdapter");
                        } else if (i6 == 2) {
                            sdkAdInfo.setCls("com.meishu.sdk.platform.pangle.banner.PangleBannerAdapter");
                        } else if (i6 == 3) {
                            sdkAdInfo.setCls("com.meishu.sdk.platform.pangle.reward.PangleRewardAdapter");
                        } else if (i6 == 4) {
                            sdkAdInfo.setCls("com.meishu.sdk.platform.pangle.feed.PangleNativeAdapter");
                        } else if (i6 == 5) {
                            sdkAdInfo.setCls("com.meishu.sdk.platform.pangle.interstitial.PangleInterstitialAdapter");
                        }
                    }
                } catch (Throwable th5) {
                    th5.printStackTrace();
                }
                try {
                    if (sdkAdInfo.getCls().contains("com.meishu.sdk.platform.duomeng")) {
                        sdkAdInfo.setSdk("DM");
                    }
                    if ("DM".equals(sdkAdInfo.getSdk()) && b.f59935a[this.f59923e.getAdType().ordinal()] == 1) {
                        sdkAdInfo.setCls("com.meishu.sdk.platform.duomeng.splash.DMSplashAdapter");
                    }
                } catch (Throwable th6) {
                    th6.printStackTrace();
                }
                sdkAdInfo.setEventUrl(C16088i0.m71912a(meishuAdInfo.getSourceEventUrl(), sdkAdInfo.getAccept_id()));
                sdkAdInfo.setReq_uid((int) (((Math.random() * 9.0d) + 1.0d) * 1.0E7d));
                sdkAdInfo.setReq_id(meishuAdInfo.getReq_id());
                if (sdk_monitor != null) {
                    try {
                        sdkAdInfo.getAccept_id();
                        sdkAdInfo.getStrategy_dealid();
                        String clk = sdk_monitor.getClk();
                        String err = sdk_monitor.getErr();
                        String imp = sdk_monitor.getImp();
                        String req = sdk_monitor.getReq();
                        String rsp = sdk_monitor.getRsp();
                        if (imp.contains("__PRE__") && !"bidding".equals(sdkAdInfo.getOtype())) {
                            imp = imp.replace("__PRE__", "ssp" + Base64.encodeToString(String.valueOf(sdkAdInfo.getCodPrice() * 10).getBytes(), 2));
                        }
                        if (imp.contains("__PRICE__")) {
                            if (!"BAIDU".equals(sdkAdInfo.getSdk()) && !"JD".equals(sdkAdInfo.getSdk()) && !"GDT".equals(sdkAdInfo.getSdk()) && !"KS".equals(sdkAdInfo.getSdk()) && !"HW".equals(sdkAdInfo.getSdk()) && TextUtils.isEmpty(sdkAdInfo.getCls())) {
                                strReplace = imp.replace("__PRICE__", "ssp" + Base64.encodeToString(String.valueOf(sdkAdInfo.getPrice() * 10).getBytes(), 2));
                            } else if (!"bidding".equals(sdkAdInfo.getOtype())) {
                                strReplace = imp.replace("__PRICE__", "ssp" + Base64.encodeToString(String.valueOf(sdkAdInfo.getPrice() * 10).getBytes(), 2));
                            }
                            imp = strReplace;
                        }
                        sdkAdInfo.setClk(m71718a(sdkAdInfo, clk));
                        sdkAdInfo.setErr(m71718a(sdkAdInfo, err));
                        sdkAdInfo.setImp(m71718a(sdkAdInfo, imp));
                        sdkAdInfo.setReq(m71718a(sdkAdInfo, req));
                        sdkAdInfo.setRsp(m71718a(sdkAdInfo, rsp));
                    } catch (Throwable th7) {
                        th7.printStackTrace();
                    }
                }
                if (sdkAdInfo.getAct_type() == 0) {
                    if (meishuAdInfo.getAct_type() > 0) {
                        sdkAdInfo.setAct_type(meishuAdInfo.getAct_type());
                    } else {
                        sdkAdInfo.setAct_type(2);
                    }
                }
                sdkAdInfo.setCache_req(sdkAdInfo.getReq());
                sdkAdInfo.setCache_clk(sdkAdInfo.getClk());
                sdkAdInfo.setCache_err(sdkAdInfo.getErr());
                sdkAdInfo.setCache_imp(sdkAdInfo.getImp());
                sdkAdInfo.setCache_rsp(sdkAdInfo.getRsp());
                sdkAdInfo.setMsLoadedTime(meishuAdInfo.getLoadedTime());
                try {
                    sdkAdInfo.setReq(sdkAdInfo.getReq().replace("__UUID__", this.f59920b.getReq_id()));
                    sdkAdInfo.setRsp(sdkAdInfo.getRsp().replace("__UUID__", this.f59920b.getReq_id()));
                    sdkAdInfo.setClk(sdkAdInfo.getClk().replace("__UUID__", this.f59920b.getReq_id()));
                    sdkAdInfo.setErr(sdkAdInfo.getErr().replace("__UUID__", this.f59920b.getReq_id()));
                    sdkAdInfo.setImp(sdkAdInfo.getImp().replace("__UUID__", this.f59920b.getReq_id()));
                } catch (Throwable th8) {
                    th8.printStackTrace();
                }
                sdkAdInfo.setFinalRsp(sdkAdInfo.getRsp());
                try {
                    if ("GDT".equals(sdkAdInfo.getSdk()) && sdkAdInfo.getS2sb() != null) {
                        S2sbCacheEntity adByPid = S2SBManager.getAdByPid(this.f59919a, this.f59920b.getPid());
                        if (adByPid != null) {
                            arrayList = adByPid.getS2sbList();
                            if (arrayList == null) {
                                arrayList = new ArrayList<>();
                            }
                            Iterator<S2sbCacheEntity.S2SBDataBean> it = arrayList.iterator();
                            while (it.hasNext()) {
                                S2sbCacheEntity.S2SBDataBean next = it.next();
                                if (sdkAdInfo.getSdk().equals(next.getPlatform()) && !sdkAdInfo.getApp_id().equals(next.getAppId())) {
                                    it.remove();
                                } else if (next.getPid().equals(sdkAdInfo.getPid())) {
                                    next.setUpdateTime(System.currentTimeMillis());
                                    adByPid.setS2sbList(arrayList);
                                    S2SBManager.putAdByPid(this.f59919a, this.f59920b.getPid(), adByPid);
                                    break;
                                }
                            }
                        } else {
                            adByPid = new S2sbCacheEntity();
                            arrayList = null;
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList<>();
                        }
                        S2sbCacheEntity.S2SBDataBean s2SBDataBean = new S2sbCacheEntity.S2SBDataBean();
                        s2SBDataBean.setAppId(sdkAdInfo.getApp_id());
                        s2SBDataBean.setPid(sdkAdInfo.getPid());
                        s2SBDataBean.setPlatform(sdkAdInfo.getSdk());
                        s2SBDataBean.setUpdateTime(System.currentTimeMillis());
                        arrayList.add(s2SBDataBean);
                        adByPid.setS2sbList(arrayList);
                        S2SBManager.putAdByPid(this.f59919a, this.f59920b.getPid(), adByPid);
                    }
                } catch (Throwable th9) {
                    th9.printStackTrace();
                }
                C15988a c15988a = new C15988a();
                c15988a.f59936a = sdkAdInfo;
                c15988a.f59940e = (1000 - sdkAdInfo.getPriority()) * 1000000;
                this.f59930l.add(c15988a);
            }
            m71724b(sdkAdInfoArr, meishuAdInfo);
            synchronized (this) {
                try {
                    c15993e = new C15993e(this.f59923e, this.f59920b);
                    this.f59922d = c15993e;
                    if (this.f59928j) {
                        c15993e.f59965r = true;
                    }
                    c15993e.f59958k = this;
                    List<C15988a> list = this.f59930l;
                    Map<String, Object> map = this.f59921c;
                    long j2 = this.f59926h;
                    c15993e.f59954g = list;
                    c15993e.f59955h.clear();
                    c15993e.f59955h.addAll(list);
                    c15993e.f59956i = map;
                    c15993e.f59950c.clear();
                    if (list.size() != 0) {
                        if (c15993e.f59949b.isHasMeishuAd() && !c15993e.f59949b.isUsed()) {
                            c15993e.m71746b();
                        }
                        c15993e.f59972y = c15993e.f59949b.getBf_num();
                        c15993e.f59960m = j2;
                        MeishuAdInfo meishuAdInfo2 = c15993e.f59949b;
                        long all_timeout2 = 10000;
                        if (meishuAdInfo2 != null) {
                            c15993e.f59966s = meishuAdInfo2.getAll_timeout() <= 0 ? 10000L : c15993e.f59949b.getAll_timeout();
                        }
                        try {
                            if (c15993e.f59949b.getAll_timeout() > 0) {
                                all_timeout2 = c15993e.f59949b.getAll_timeout();
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        try {
                            c15993e.f59959l.postDelayed(new C15990b(c15993e), all_timeout2 - (SystemClock.uptimeMillis() - c15993e.f59960m));
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                        for (int i7 = 0; i7 < c15993e.f59972y; i7++) {
                            c15993e.m71756h();
                        }
                    }
                } catch (Throwable th10) {
                    c15993e.f59957j = true;
                    c15993e.f59963p.clear();
                    c15993e.m71753e();
                    th10.printStackTrace();
                } finally {
                }
            }
        } catch (Throwable th11) {
            throw th11;
        }
    }

    /* JADX INFO: renamed from: a */
    public final List<Integer> m71719a(int i) {
        List<WeakReference<C15976a>> cacheListByKey;
        ArrayList arrayList = new ArrayList();
        String cacheKey = this.f59920b.getCacheKey();
        try {
            if (this.f59920b.getCache() > 0 && (cacheListByKey = CacheManager.INSTANCE.getCacheListByKey(cacheKey)) != null && cacheListByKey.size() > 0) {
                Iterator<WeakReference<C15976a>> it = cacheListByKey.iterator();
                while (it.hasNext()) {
                    C15976a c15976a = it.next().get();
                    if (c15976a.m71712a()) {
                        SdkAdInfo sdkAdInfo = c15976a.f59905b;
                        int ecpm = sdkAdInfo.getEcpm();
                        if (ecpm < i && ecpm > 0) {
                            arrayList.add(Integer.valueOf(sdkAdInfo.getOriginEcpm()));
                        }
                        int codPrice = sdkAdInfo.getCodPrice();
                        if (codPrice < i && codPrice > 0) {
                            arrayList.add(Integer.valueOf(sdkAdInfo.getPrice()));
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m71720a(SdkAdInfo sdkAdInfo, int i) {
        S2sbResultBean s2sbResultBean;
        try {
            if (TextUtils.isEmpty(sdkAdInfo.getS2sb()) || (s2sbResultBean = (S2sbResultBean) new Gson().fromJson(sdkAdInfo.getS2sb(), S2sbResultBean.class)) == null) {
                return;
            }
            C16063a0.m71815a(this.f59923e.getContext(), s2sbResultBean.getNurl().replace("AUCTION_PRICE", String.valueOf(sdkAdInfo.getPrice())).replace("HIGHEST_LOSS_PRICE", String.valueOf(Math.min(i, sdkAdInfo.getPrice()))), new C16087i());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m71718a(SdkAdInfo sdkAdInfo, String str) {
        try {
            String[] strArr = {"__ACCEPT_ID__", "__STRATEGY_DEALID__", "__ACCEPT_APPID__", "__ACCEPT_PID__", "__SDK__", "__GROUP_ID__", "__P__"};
            String[] strArr2 = new String[7];
            strArr2[0] = sdkAdInfo.getAccept_id() == null ? "" : sdkAdInfo.getAccept_id();
            strArr2[1] = sdkAdInfo.getStrategy_dealid() == null ? "" : sdkAdInfo.getStrategy_dealid();
            strArr2[2] = sdkAdInfo.getApp_id() == null ? "" : sdkAdInfo.getApp_id();
            strArr2[3] = sdkAdInfo.getPid() == null ? "" : sdkAdInfo.getPid();
            strArr2[4] = sdkAdInfo.getSdk() == null ? "" : sdkAdInfo.getSdk();
            strArr2[5] = sdkAdInfo.getGroup_id() == null ? "" : sdkAdInfo.getGroup_id();
            strArr2[6] = String.valueOf(sdkAdInfo.getPrice());
            return TextUtils.replace(str, strArr, strArr2).toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m71722a(boolean z) {
        StringBuilder sbM71655a = C15897a.m71655a("handleLoadMeshu + isAdFinish=");
        sbM71655a.append(this.f59925g);
        sbM71655a.append(",needCache=");
        sbM71655a.append(z);
        LogUtil.m71801d("ConCurrentManager", sbM71655a.toString());
        if (this.f59924f != null) {
            String[] responUrl = this.f59920b.getResponUrl();
            if (!z && responUrl != null && responUrl.length > 0) {
                LogUtil.m71801d("ConCurrentManager", "send onAdLoaded");
                for (String str : responUrl) {
                    if (!TextUtils.isEmpty(str)) {
                        C15973a.m71710a(this.f59919a, C16088i0.m71902a(C16088i0.m71905a(str, System.currentTimeMillis() - this.f59923e.startLoadTime)));
                    }
                }
            }
            this.f59924f.setLocalParams(this.f59921c);
            this.f59924f.setConCurrentLoadListener(new a(z, new boolean[1]));
            this.f59924f.loadAd();
            return;
        }
        if (this.f59923e.getLoaderListener() == null || z || this.f59931m) {
            return;
        }
        this.f59931m = true;
        LogUtil.m71802e("ConCurrentManager", "no MS ad,load error");
        this.f59923e.getLoaderListener().onAdError();
    }
}
