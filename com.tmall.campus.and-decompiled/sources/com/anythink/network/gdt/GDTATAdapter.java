package com.anythink.network.gdt;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATInitMediation;
import com.anythink.core.api.MediationInitCallback;
import com.anythink.core.api.bridge.ATBaseAdInternalAdapter;
import com.anythink.core.common.C4813k;
import com.anythink.nativead.unitgroup.api.CustomNativeAd;
import com.anythink.nativead.unitgroup.api.CustomNativeAdapter;
import com.p1274qq.p1275e.ads.nativ.NativeADUnifiedListener;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedAD;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADData;
import com.p1274qq.p1275e.comm.constants.LoadAdParams;
import com.p1274qq.p1275e.comm.util.AdError;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class GDTATAdapter extends CustomNativeAdapter {

    /* JADX INFO: renamed from: a */
    String f19321a;

    /* JADX INFO: renamed from: b */
    String f19322b;

    /* JADX INFO: renamed from: c */
    int f19323c;

    /* JADX INFO: renamed from: d */
    String f19324d;

    /* JADX INFO: renamed from: g */
    int f19327g;

    /* JADX INFO: renamed from: h */
    int f19328h;

    /* JADX INFO: renamed from: i */
    int f19329i;

    /* JADX INFO: renamed from: j */
    int f19330j;

    /* JADX INFO: renamed from: e */
    private int f19325e = -1;

    /* JADX INFO: renamed from: f */
    private int f19326f = -2;

    /* JADX INFO: renamed from: k */
    boolean f19331k = false;

    /* JADX INFO: renamed from: l */
    boolean f19332l = false;

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATAdapter$a */
    public class C5379a implements InterfaceC5404a {
        public C5379a() {
        }

        @Override // com.anythink.network.gdt.InterfaceC5404a
        public void notifyError(String str, String str2) {
            GDTATAdapter.this.notifyATLoadFail(str, str2);
        }

        @Override // com.anythink.network.gdt.InterfaceC5404a
        public void notifyLoaded(CustomNativeAd... customNativeAdArr) {
            GDTATAdapter gDTATAdapter = GDTATAdapter.this;
            if (gDTATAdapter.f19331k) {
                CustomNativeAd customNativeAd = customNativeAdArr[0];
                if (customNativeAd instanceof GDTATNativeExpressAd) {
                    GDTATNativeExpressAd gDTATNativeExpressAd = (GDTATNativeExpressAd) customNativeAd;
                    if (gDTATAdapter.mBiddingListener != null) {
                        double ecpm = gDTATNativeExpressAd.f19416b.getECPM();
                        GDTATBiddingNotice gDTATBiddingNotice = new GDTATBiddingNotice(gDTATNativeExpressAd);
                        GDTATAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", gDTATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), gDTATNativeExpressAd);
                        return;
                    }
                    return;
                }
            }
            if (((ATBaseAdInternalAdapter) gDTATAdapter).mLoadListener != null) {
                ((ATBaseAdInternalAdapter) GDTATAdapter.this).mLoadListener.onAdCacheLoaded(customNativeAdArr);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATAdapter$b */
    public class C5380b implements NativeADUnifiedListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19334a;

        public C5380b(Context context) {
            this.f19334a = context;
        }

        @Override // com.p1274qq.p1275e.ads.nativ.NativeADUnifiedListener
        public void onADLoaded(List<NativeUnifiedADData> list) {
            ArrayList arrayList = new ArrayList();
            if (list == null || list.size() <= 0) {
                GDTATAdapter.this.notifyATLoadFail("", "Ad list is empty");
                return;
            }
            GDTATNativePatchAd gDTATNativePatchAd = null;
            GDTATNativeAd gDTATNativeAd = null;
            for (NativeUnifiedADData nativeUnifiedADData : list) {
                if (GDTATAdapter.this.f19327g == 4) {
                    Context context = this.f19334a;
                    GDTATAdapter gDTATAdapter = GDTATAdapter.this;
                    gDTATNativePatchAd = new GDTATNativePatchAd(context, nativeUnifiedADData, gDTATAdapter.f19328h, gDTATAdapter.f19329i, gDTATAdapter.f19330j, gDTATAdapter.f19332l);
                    arrayList.add(gDTATNativePatchAd);
                } else {
                    Context context2 = this.f19334a;
                    GDTATAdapter gDTATAdapter2 = GDTATAdapter.this;
                    gDTATNativeAd = new GDTATNativeAd(context2, nativeUnifiedADData, gDTATAdapter2.f19328h, gDTATAdapter2.f19329i, gDTATAdapter2.f19330j, gDTATAdapter2.f19332l);
                    arrayList.add(gDTATNativeAd);
                }
            }
            CustomNativeAd[] customNativeAdArr = (CustomNativeAd[]) arrayList.toArray(new CustomNativeAd[arrayList.size()]);
            GDTATAdapter gDTATAdapter3 = GDTATAdapter.this;
            if (!gDTATAdapter3.f19331k) {
                if (((ATBaseAdInternalAdapter) gDTATAdapter3).mLoadListener != null) {
                    ((ATBaseAdInternalAdapter) GDTATAdapter.this).mLoadListener.onAdCacheLoaded(customNativeAdArr);
                    return;
                }
                return;
            }
            if (gDTATAdapter3.mBiddingListener != null) {
                if (gDTATAdapter3.f19327g == 4 && gDTATNativePatchAd != null) {
                    double ecpm = gDTATNativePatchAd.f19400c.getECPM();
                    GDTATBiddingNotice gDTATBiddingNotice = new GDTATBiddingNotice(gDTATNativePatchAd);
                    GDTATAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm, System.currentTimeMillis() + "", gDTATBiddingNotice, ATAdConst.CURRENCY.RMB_CENT), gDTATNativePatchAd);
                    return;
                }
                if (gDTATNativeAd != null) {
                    double ecpm2 = gDTATNativeAd.f19400c.getECPM();
                    GDTATBiddingNotice gDTATBiddingNotice2 = new GDTATBiddingNotice(gDTATNativeAd);
                    GDTATAdapter.this.mBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.success(ecpm2, System.currentTimeMillis() + "", gDTATBiddingNotice2, ATAdConst.CURRENCY.RMB_CENT), gDTATNativeAd);
                }
            }
        }

        @Override // com.qq.e.ads.NativeAbstractAD.BasicADListener
        public void onNoAD(AdError adError) {
            GDTATAdapter.this.notifyATLoadFail(adError.getErrorCode() + "", adError.getErrorMsg());
        }
    }

    /* JADX INFO: renamed from: com.anythink.network.gdt.GDTATAdapter$c */
    public class C5381c implements MediationInitCallback {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f19336a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f19337b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f19338c;

        public C5381c(Context context, Map map, Map map2) {
            this.f19336a = context;
            this.f19337b = map;
            this.f19338c = map2;
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onFail(String str) {
            GDTATAdapter.this.notifyATLoadFail("", str);
        }

        @Override // com.anythink.core.api.MediationInitCallback
        public void onSuccess() {
            GDTATAdapter.this.m16205a(this.f19336a, this.f19337b, this.f19338c);
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        return GDTATInitManager.getInstance().getAdapterBridgeVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        this.f19322b = ATInitMediation.getStringFromMap(map, "unit_id");
        GDTATInitManager.getInstance().m16229a(context, map, map2, aTBidRequestInfoListener);
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter
    public ATInitMediation getMediationInitManager() {
        return GDTATInitManager.getInstance();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        return GDTATInitManager.getInstance().getNetworkName();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        return this.f19322b;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        return GDTATInitManager.getInstance().getNetworkVersion();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
        m16210a(map, map2);
        if (TextUtils.isEmpty(this.f19321a) || TextUtils.isEmpty(this.f19322b)) {
            notifyATLoadFail("", "GTD appid or unitId is empty.");
        } else {
            GDTATInitManager.getInstance().initSDK(context, map, new C5381c(context, map, map2));
        }
    }

    @Override // com.anythink.core.api.bridge.ATBaseAdAdapter, com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        this.f19331k = true;
        loadCustomNetworkAd(context, map, map2);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m16205a(Context context, Map<String, Object> map, Map<String, Object> map2) {
        try {
            GDTATInitManager.getInstance().setExtraUserData(map2);
            int i = this.f19327g;
            if (i != 2 && i != 4) {
                C5379a c5379a = new C5379a();
                if (this.f19327g == 3) {
                    new GDTATNativeExpressPatchAd(context, this.f19322b, this.f19325e, this.f19326f, this.f19328h, this.f19329i, this.f19330j, this.f19324d).m16273a(c5379a, GDTATInitManager.getInstance().m16226a(map));
                } else {
                    new GDTATNativeExpressAd(context, this.f19322b, this.f19325e, this.f19326f, this.f19328h, this.f19329i, this.f19330j, this.f19324d).m16273a(c5379a, GDTATInitManager.getInstance().m16226a(map));
                }
            } else {
                m16204a(context.getApplicationContext(), map);
            }
        } catch (Throwable th) {
            notifyATLoadFail("", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m16204a(Context context, Map<String, Object> map) {
        NativeUnifiedAD nativeUnifiedAD;
        C5380b c5380b = new C5380b(context);
        if (TextUtils.isEmpty(this.f19324d)) {
            nativeUnifiedAD = new NativeUnifiedAD(context, this.f19322b, c5380b);
        } else {
            nativeUnifiedAD = new NativeUnifiedAD(context, this.f19322b, c5380b, this.f19324d);
        }
        int i = this.f19330j;
        if (i != -1) {
            nativeUnifiedAD.setMaxVideoDuration(i);
        }
        if (TextUtils.isEmpty(this.f19324d)) {
            LoadAdParams loadAdParamsM16226a = GDTATInitManager.getInstance().m16226a(map);
            if (loadAdParamsM16226a != null) {
                nativeUnifiedAD.loadData(this.f19323c, loadAdParamsM16226a);
                return;
            } else {
                nativeUnifiedAD.loadData(this.f19323c);
                return;
            }
        }
        nativeUnifiedAD.loadData(this.f19323c);
    }

    /* JADX INFO: renamed from: a */
    public void m16210a(Map<String, Object> map, Map<String, Object> map2) {
        this.f19321a = ATInitMediation.getStringFromMap(map, "app_id");
        this.f19322b = ATInitMediation.getStringFromMap(map, "unit_id");
        this.f19327g = ATInitMediation.getIntFromMap(map, "unit_type");
        this.f19324d = ATInitMediation.getStringFromMap(map, "payload");
        this.f19323c = this.f19331k ? 1 : this.mRequestNum;
        try {
            this.f19325e = ATInitMediation.getIntFromMap(map2, ATAdConst.KEY.AD_WIDTH, -1);
            if (map2.containsKey(GDTATConst.AD_HEIGHT)) {
                this.f19326f = ATInitMediation.getIntFromMap(map2, GDTATConst.AD_HEIGHT, -2);
            } else if (map2.containsKey(ATAdConst.KEY.AD_HEIGHT)) {
                this.f19326f = ATInitMediation.getIntFromMap(map2, ATAdConst.KEY.AD_HEIGHT, -2);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        int intFromMap = ATInitMediation.getIntFromMap(map, "video_muted", 0);
        int intFromMap2 = ATInitMediation.getIntFromMap(map, "video_autoplay", 1);
        int intFromMap3 = ATInitMediation.getIntFromMap(map, "video_duration", -1);
        this.f19328h = intFromMap;
        this.f19329i = intFromMap2;
        this.f19330j = intFromMap3;
        this.f19332l = ATInitMediation.getIntFromMap(map, C4813k.f14655aJ, -1) == 2;
    }
}
