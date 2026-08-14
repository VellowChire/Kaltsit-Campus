package com.anythink.core.common.p145l.p146a;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.ATBiddingListener;
import com.anythink.core.api.ATBiddingResult;
import com.anythink.core.api.ATCommonImpressionListener;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.api.bridge.IATBaseAdAdapter;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p145l.p151d.C4835b;
import com.anythink.core.common.p145l.p156g.C4846b;
import com.anythink.core.common.p145l.p156g.C4847c;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.C5206t;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.l.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C4823b implements IATBaseAdAdapter {

    /* JADX INFO: renamed from: a */
    private static final String f14784a = "b";

    /* JADX INFO: renamed from: b */
    private static final String f14785b = "not support this format: %s";

    /* JADX INFO: renamed from: c */
    private IATBaseAdAdapter f14786c;

    /* JADX INFO: renamed from: d */
    private Map<Integer, Class<? extends ATBaseAdAdapter>> f14787d;

    /* JADX INFO: renamed from: e */
    private String f14788e;

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2) {
    }

    public C4823b(IATBaseAdAdapter iATBaseAdAdapter) {
        this.f14786c = iATBaseAdAdapter;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void loadCustomNetworkAd(Context context, Map<String, Object> map, Map<String, Object> map2, ATCustomLoadListener aTCustomLoadListener) {
        if (this.f14786c != null) {
            this.f14786c = m11450a(map, map2);
            if (m11452a()) {
                if (aTCustomLoadListener != null) {
                    aTCustomLoadListener.onAdLoadError("", this.f14788e);
                    return;
                }
                return;
            }
            IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
            if (iATBaseAdAdapter == null || aTCustomLoadListener == null) {
                aTCustomLoadListener = null;
            } else {
                C4835b serverExtraInfo = iATBaseAdAdapter.getServerExtraInfo();
                if (serverExtraInfo != null && serverExtraInfo.m11504k()) {
                    aTCustomLoadListener = new C4847c(aTCustomLoadListener, serverExtraInfo);
                }
            }
            iATBaseAdAdapter.setLoadListener(aTCustomLoadListener);
            this.f14786c.loadCustomNetworkAd(context, map, map2);
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean startBiddingRequest(Context context, Map<String, Object> map, Map<String, Object> map2, ATBiddingListener aTBiddingListener) {
        if (this.f14786c == null) {
            return false;
        }
        this.f14786c = m11450a(map, map2);
        if (m11452a()) {
            if (aTBiddingListener != null) {
                aTBiddingListener.onC2SBiddingResultWithCache(ATBiddingResult.fail(this.f14788e), null);
            }
            return false;
        }
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter == null || aTBiddingListener == null) {
            aTBiddingListener = null;
        } else {
            C4835b serverExtraInfo = iATBaseAdAdapter.getServerExtraInfo();
            if (serverExtraInfo != null && serverExtraInfo.m11504k()) {
                aTBiddingListener = new C4846b(aTBiddingListener, serverExtraInfo);
            }
        }
        this.f14786c.setBiddingListener(aTBiddingListener);
        return this.f14786c.startBiddingRequest(context, map, map2, aTBiddingListener);
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void getBidRequestInfo(Context context, Map<String, Object> map, Map<String, Object> map2, ATBidRequestInfoListener aTBidRequestInfoListener) {
        if (this.f14786c != null) {
            this.f14786c = m11450a(map, map2);
            if (!m11452a()) {
                this.f14786c.getBidRequestInfo(context, map, map2, aTBidRequestInfoListener);
            } else if (aTBidRequestInfoListener != null) {
                aTBidRequestInfoListener.onFailed(this.f14788e);
            }
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean initNetworkObjectByPlacementId(Context context, Map<String, Object> map, Map<String, Object> map2) {
        if (this.f14786c != null) {
            IATBaseAdAdapter iATBaseAdAdapterM11450a = m11450a(map, map2);
            this.f14786c = iATBaseAdAdapterM11450a;
            if (iATBaseAdAdapterM11450a != null && iATBaseAdAdapterM11450a.initNetworkObjectByPlacementId(context, map, map2)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void internalFormatShow(Activity activity, ViewGroup viewGroup, ATCommonImpressionListener aTCommonImpressionListener) {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter != null) {
            iATBaseAdAdapter.internalFormatShow(activity, viewGroup, aTCommonImpressionListener);
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void setLoadListener(ATCustomLoadListener aTCustomLoadListener) {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter != null) {
            iATBaseAdAdapter.setLoadListener(aTCustomLoadListener);
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void setBiddingListener(ATBiddingListener aTBiddingListener) {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter != null) {
            iATBaseAdAdapter.setBiddingListener(aTBiddingListener);
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void parseGlobalParams(Map<String, Object> map, Map<String, Object> map2) {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter != null) {
            iATBaseAdAdapter.parseGlobalParams(map, map2);
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean setUserDataConsent(Context context, boolean z, boolean z2) {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter == null) {
            return false;
        }
        iATBaseAdAdapter.setUserDataConsent(context, z, z2);
        return false;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void destory() {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter != null) {
            iATBaseAdAdapter.destory();
        }
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String closeAd() {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        return iATBaseAdAdapter != null ? iATBaseAdAdapter.closeAd() : "";
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkPlacementId() {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        return iATBaseAdAdapter != null ? iATBaseAdAdapter.getNetworkPlacementId() : "";
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkSDKVersion() {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        return iATBaseAdAdapter != null ? iATBaseAdAdapter.getNetworkSDKVersion() : "";
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public int baseOnAdapterBridgeVersion() {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter != null) {
            return iATBaseAdAdapter.baseOnAdapterBridgeVersion();
        }
        return 1;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public String getNetworkName() {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        return iATBaseAdAdapter != null ? iATBaseAdAdapter.getNetworkName() : "";
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<String, Object> getNetworkInfoMap() {
        C4835b serverExtraInfo = getServerExtraInfo();
        if (serverExtraInfo != null && serverExtraInfo.m11510q() != null) {
            return serverExtraInfo.m11510q();
        }
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter != null) {
            return iATBaseAdAdapter.getNetworkInfoMap();
        }
        return null;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean isAdReady() {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        return iATBaseAdAdapter != null && iATBaseAdAdapter.isAdReady();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public C4835b getServerExtraInfo() {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter != null) {
            return iATBaseAdAdapter.getServerExtraInfo();
        }
        return null;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public View getMixView() {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter != null) {
            return iATBaseAdAdapter.getMixView();
        }
        return null;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public boolean supportImpressionCallback() {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        return iATBaseAdAdapter == null || iATBaseAdAdapter.supportImpressionCallback();
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public Map<Integer, Class<? extends ATBaseAdAdapter>> getFormatAdapterMap() {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter != null) {
            return iATBaseAdAdapter.getFormatAdapterMap();
        }
        return null;
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public void setTrackingInfo(C4672n c4672n) {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter == null || iATBaseAdAdapter.getTrackingInfo() != null || c4672n == null) {
            return;
        }
        this.f14786c.setTrackingInfo(c4672n);
    }

    @Override // com.anythink.core.api.bridge.IATBaseAdAdapter
    public C4672n getTrackingInfo() {
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter != null) {
            return iATBaseAdAdapter.getTrackingInfo();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private boolean m11452a() {
        return !TextUtils.isEmpty(this.f14788e) || this.f14786c == null;
    }

    /* JADX INFO: renamed from: a */
    private IATBaseAdAdapter m11450a(Map<String, Object> map, Map<String, Object> map2) {
        IATBaseAdAdapter iATBaseAdAdapterM14714a;
        Class<? extends ATBaseAdAdapter> cls;
        IATBaseAdAdapter iATBaseAdAdapter = this.f14786c;
        if (iATBaseAdAdapter != null) {
            iATBaseAdAdapter.parseGlobalParams(map, map2);
        }
        C4835b serverExtraInfo = getServerExtraInfo();
        if (serverExtraInfo != null && serverExtraInfo.m11504k()) {
            int iM11495b = serverExtraInfo.m11495b();
            if (this.f14787d == null) {
                this.f14787d = getFormatAdapterMap();
            }
            Map<Integer, Class<? extends ATBaseAdAdapter>> map3 = this.f14787d;
            if (map3 != null && map3.size() > 0 && (cls = this.f14787d.get(Integer.valueOf(iM11495b))) != null) {
                try {
                    iATBaseAdAdapterM14714a = C5206t.m14714a(cls.getName());
                } catch (Throwable th) {
                    Log.e("anythink", th.getMessage());
                    this.f14788e = th.getMessage();
                    iATBaseAdAdapterM14714a = null;
                }
            } else {
                this.f14788e = String.format(f14785b, Integer.valueOf(iM11495b));
            }
            iATBaseAdAdapterM14714a = null;
        } else {
            iATBaseAdAdapterM14714a = this.f14786c;
        }
        if (iATBaseAdAdapterM14714a != null && iATBaseAdAdapterM14714a != this.f14786c) {
            try {
                serverExtraInfo.m11493a(iATBaseAdAdapterM14714a);
                if (serverExtraInfo.m11505l()) {
                    int iIntValue = ((Integer) C5202p.m14643a(map, "nw_firm_id", 0)).intValue();
                    if (iIntValue == 39 && map2 != null) {
                        Object obj = map2.get("huawei_request_custom_dislike");
                        boolean zBooleanValue = obj instanceof Boolean ? ((Boolean) obj).booleanValue() : true;
                        map2.put("huawei_request_custom_dislike", Boolean.valueOf(zBooleanValue));
                        if (zBooleanValue && !map2.containsKey(ATAdConst.KEY.AD_CHOICES_PLACEMENT)) {
                            map2.put(ATAdConst.KEY.AD_CHOICES_PLACEMENT, 2);
                        }
                    }
                    if (!serverExtraInfo.m11500g() || map == null) {
                        if (serverExtraInfo.m11499f() && iIntValue == 2 && map2 != null && !map2.containsKey(ATAdConst.KEY.AD_CHOICES_PLACEMENT)) {
                            map2.put(ATAdConst.KEY.AD_CHOICES_PLACEMENT, 2);
                        }
                    } else if (iIntValue != 2) {
                        if (iIntValue != 6) {
                            if (iIntValue == 8) {
                                if (!map.containsKey("video_muted")) {
                                    map.put("video_muted", "1");
                                }
                            } else if (iIntValue == 28 && !map.containsKey("video_sound")) {
                                map.put("video_sound", 0);
                            }
                        } else if (!map.containsKey("video_muted")) {
                            map.put("video_muted", "0");
                        }
                    } else if (map2 != null && !map2.containsKey(ATAdConst.KEY.AD_CHOICES_PLACEMENT)) {
                        map2.put(ATAdConst.KEY.AD_CHOICES_PLACEMENT, 0);
                    }
                }
                iATBaseAdAdapterM14714a.parseGlobalParams(map, map2);
                iATBaseAdAdapterM14714a.setTrackingInfo(this.f14786c.getTrackingInfo());
            } catch (Throwable unused) {
            }
        }
        return iATBaseAdAdapterM14714a;
    }

    /* JADX INFO: renamed from: a */
    private static void m11451a(C4835b c4835b, Map<String, Object> map, Map<String, Object> map2) {
        if (c4835b.m11505l()) {
            int iIntValue = ((Integer) C5202p.m14643a(map, "nw_firm_id", 0)).intValue();
            if (iIntValue == 39 && map2 != null) {
                Object obj = map2.get("huawei_request_custom_dislike");
                boolean zBooleanValue = obj instanceof Boolean ? ((Boolean) obj).booleanValue() : true;
                map2.put("huawei_request_custom_dislike", Boolean.valueOf(zBooleanValue));
                if (zBooleanValue && !map2.containsKey(ATAdConst.KEY.AD_CHOICES_PLACEMENT)) {
                    map2.put(ATAdConst.KEY.AD_CHOICES_PLACEMENT, 2);
                }
            }
            if (!c4835b.m11500g() || map == null) {
                if (!c4835b.m11499f() || iIntValue != 2 || map2 == null || map2.containsKey(ATAdConst.KEY.AD_CHOICES_PLACEMENT)) {
                    return;
                }
                map2.put(ATAdConst.KEY.AD_CHOICES_PLACEMENT, 2);
                return;
            }
            if (iIntValue == 2) {
                if (map2 == null || map2.containsKey(ATAdConst.KEY.AD_CHOICES_PLACEMENT)) {
                    return;
                }
                map2.put(ATAdConst.KEY.AD_CHOICES_PLACEMENT, 0);
                return;
            }
            if (iIntValue == 6) {
                if (map.containsKey("video_muted")) {
                    return;
                }
                map.put("video_muted", "0");
            } else if (iIntValue == 8) {
                if (map.containsKey("video_muted")) {
                    return;
                }
                map.put("video_muted", "1");
            } else if (iIntValue == 28 && !map.containsKey("video_sound")) {
                map.put("video_sound", 0);
            }
        }
    }
}
