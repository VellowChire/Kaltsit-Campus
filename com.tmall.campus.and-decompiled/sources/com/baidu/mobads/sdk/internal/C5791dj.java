package com.baidu.mobads.sdk.internal;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import com.ali.user.mobile.rpc.ApiConstants;
import com.anythink.core.common.p119f.C4576a;
import com.baidu.mobads.sdk.api.BiddingListener;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.RequestParameters;
import com.baidu.mobads.sdk.api.RewardVideoAd;
import com.baidu.mobads.sdk.api.RewardVideoRewardInfo;
import com.baidu.mobads.sdk.api.ScreenVideoAdListener;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.dj */
/* JADX INFO: loaded from: classes2.dex */
public class C5791dj extends AbstractC5731bj {

    /* JADX INFO: renamed from: A */
    private String f21593A;

    /* JADX INFO: renamed from: B */
    private C5688a f21594B;

    /* JADX INFO: renamed from: C */
    private RequestParameters f21595C;

    /* JADX INFO: renamed from: a */
    private boolean f21596a;

    /* JADX INFO: renamed from: t */
    private int f21597t;

    /* JADX INFO: renamed from: u */
    private String f21598u;

    /* JADX INFO: renamed from: v */
    private ScreenVideoAdListener f21599v;

    /* JADX INFO: renamed from: w */
    private final String f21600w;

    /* JADX INFO: renamed from: x */
    private int f21601x;

    /* JADX INFO: renamed from: y */
    private int f21602y;

    /* JADX INFO: renamed from: z */
    private String f21603z;

    public C5791dj(Context context, String str, boolean z) {
        this(context, str, z, IAdInterListener.AdProdType.PRODUCT_REWARDVIDEO);
    }

    public C5791dj(Context context, String str, boolean z, String str2) {
        super(context);
        this.f21597t = 3;
        this.f21598u = str;
        this.f21596a = z;
        this.f21600w = str2;
    }

    /* JADX INFO: renamed from: e */
    public void m18511e() {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            iAdInterListener.showAd();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18506a(Context context) {
        if (this.f21278m != null) {
            JSONObject jSONObject = new JSONObject();
            HashMap map = new HashMap();
            try {
                jSONObject.put("msg", "setContext");
                map.put(AtomString.ATOM_EXT_context, context);
            } catch (JSONException e) {
                C5743bv.m18291a().m18296a(e);
            }
            m18192a(jSONObject, map);
            this.f21278m.showAd();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18505a(int i) {
        this.f21597t = i;
    }

    /* JADX INFO: renamed from: a */
    public void m18509a(String str) {
        this.f21603z = str;
    }

    /* JADX INFO: renamed from: j */
    public void m18514j(String str) {
        this.f21593A = str;
    }

    /* JADX INFO: renamed from: a */
    public void mo18498a(ScreenVideoAdListener screenVideoAdListener) {
        this.f21599v = screenVideoAdListener;
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17923a() {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener == null) {
            this.f21279n = false;
        } else {
            this.f21279n = true;
            iAdInterListener.loadAd(mo18216j(), mo18218k());
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m18512f() {
        IAdInterListener iAdInterListener = this.f21278m;
        if (iAdInterListener != null) {
            return iAdInterListener.isAdReady();
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void m18508a(RewardVideoRewardInfo rewardVideoRewardInfo) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C4576a.a.f11990b, "twoStageReward");
            jSONObject.put("msg", "setRewardInfo");
            jSONObject.put(ApiConstants.ApiField.INFO, rewardVideoRewardInfo.getTwoStageRewardInfo());
            m18191a(jSONObject);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: q */
    public void mo18226q() {
        ScreenVideoAdListener screenVideoAdListener = this.f21599v;
        if (screenVideoAdListener != null) {
            screenVideoAdListener.onAdShow();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17928a(IOAdEvent iOAdEvent) {
        List<C5688a> listM18152a;
        if (iOAdEvent != null && (listM18152a = C5720b.m18151a(iOAdEvent.getMessage()).m18152a()) != null && listM18152a.size() > 0) {
            this.f21594B = listM18152a.get(0);
        }
        ScreenVideoAdListener screenVideoAdListener = this.f21599v;
        if (screenVideoAdListener != null) {
            screenVideoAdListener.onAdLoaded();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: h */
    public void mo18211h(IOAdEvent iOAdEvent) {
        ScreenVideoAdListener screenVideoAdListener = this.f21599v;
        if (screenVideoAdListener != null) {
            screenVideoAdListener.onAdClick();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: g */
    public void mo18208g(IOAdEvent iOAdEvent) {
        super.mo18208g(iOAdEvent);
        float fFloatValue = (iOAdEvent == null || iOAdEvent.getData() == null) ? 0.0f : ((Float) iOAdEvent.getData().get("play_scale")).floatValue();
        ScreenVideoAdListener screenVideoAdListener = this.f21599v;
        if (screenVideoAdListener != null) {
            screenVideoAdListener.onAdClose(fFloatValue);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: g */
    public void mo18209g(String str) {
        ScreenVideoAdListener screenVideoAdListener = this.f21599v;
        if (screenVideoAdListener != null) {
            screenVideoAdListener.onAdSkip(Float.parseFloat(str));
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: b */
    public void mo17932b() {
        ScreenVideoAdListener screenVideoAdListener = this.f21599v;
        if (screenVideoAdListener != null) {
            screenVideoAdListener.onVideoDownloadSuccess();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: c */
    public void mo17934c() {
        ScreenVideoAdListener screenVideoAdListener = this.f21599v;
        if (screenVideoAdListener != null) {
            screenVideoAdListener.onVideoDownloadFailed();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17931a(String str, int i, String str2) {
        super.mo17931a(str, i, str2);
        ScreenVideoAdListener screenVideoAdListener = this.f21599v;
        if (screenVideoAdListener != null) {
            screenVideoAdListener.onAdFailed(str);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17926a(int i, String str, String str2) {
        super.mo17926a(i, str, str2);
        ScreenVideoAdListener screenVideoAdListener = this.f21599v;
        if (screenVideoAdListener != null) {
            screenVideoAdListener.onAdFailed(str);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: s */
    public void mo18228s() {
        ScreenVideoAdListener screenVideoAdListener = this.f21599v;
        if (screenVideoAdListener != null) {
            screenVideoAdListener.playCompletion();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo18194a(boolean z, Map<String, Object> map) {
        ScreenVideoAdListener screenVideoAdListener = this.f21599v;
        if (screenVideoAdListener == null || !(screenVideoAdListener instanceof RewardVideoAd.RewardVideoAdListener)) {
            return;
        }
        ((RewardVideoAd.RewardVideoAdListener) screenVideoAdListener).onRewardVerify(z, map);
    }

    /* JADX INFO: renamed from: g */
    public String m18513g() {
        C5688a c5688a = this.f21594B;
        if (c5688a != null) {
            return c5688a.m17815A();
        }
        return "";
    }

    /* JADX INFO: renamed from: x */
    public String m18516x() {
        C5688a c5688a = this.f21594B;
        if (c5688a != null) {
            return c5688a.m17816B();
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public void m18510a(boolean z, LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        C5688a c5688a = this.f21594B;
        if (c5688a != null) {
            m18189a(c5688a.m17827M(), z, linkedHashMap, biddingListener);
        } else {
            m18189a(this.f21275j, z, linkedHashMap, biddingListener);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: j */
    public JSONObject mo18216j() {
        this.f21284s = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(IAdInterListener.AdReqParam.PROD, this.f21600w);
            this.f21278m.createProdHandler(jSONObject2);
            m18222m();
            jSONObject.put(IAdInterListener.AdReqParam.PROD, this.f21600w);
            jSONObject.put(IAdInterListener.AdReqParam.APID, this.f21598u);
            jSONObject.put(IAdInterListener.AdReqParam.FET, "ANTI,MSSP,VIDEO,NMON");
            jSONObject.put("n", "1");
            jSONObject.put("at", "10");
            if (!TextUtils.isEmpty(this.f21282q)) {
                jSONObject.put("appid", this.f21282q);
            }
            Rect rectM18159a = C5723bb.m18159a(this.f21274i);
            this.f21601x = rectM18159a.width();
            this.f21602y = rectM18159a.height();
            if (this.f21274i.getResources().getConfiguration().orientation == 2) {
                this.f21601x = rectM18159a.height();
                this.f21602y = rectM18159a.width();
            }
            jSONObject.put("w", "" + this.f21601x);
            jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, "" + this.f21602y);
            jSONObject.put("opt", 1);
            if (IAdInterListener.AdProdType.PRODUCT_REWARDVIDEO.equals(this.f21600w)) {
                jSONObject.put("msa", 5293);
            }
            jSONObject = C5802m.m18592a(jSONObject, m18196b(this.f21280o));
            m18201b(jSONObject);
            return jSONObject;
        } catch (Throwable th) {
            th.printStackTrace();
            return jSONObject;
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: k */
    public JSONObject mo18218k() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("timeout", 8000);
            jSONObject.put("useSurfaceView", this.f21596a);
            jSONObject.put("downloadConfirmPolicy", this.f21597t);
            jSONObject.put("userid", this.f21603z);
            jSONObject.put("extra", this.f21593A);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public void m18507a(RequestParameters requestParameters) {
        this.f21595C = requestParameters;
        mo18190a(requestParameters.getExt());
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo18190a(Map<String, String> map) {
        try {
            this.f21280o = C5802m.m18587a(map);
        } catch (Throwable unused) {
            this.f21280o = new HashMap<>();
        }
    }

    /* JADX INFO: renamed from: k */
    public Object m18515k(String str) {
        if (this.f21594B == null) {
            return null;
        }
        if ("request_id".equals(str)) {
            return this.f21594B.m17840Z();
        }
        return this.f21594B.m17842a(str);
    }
}
