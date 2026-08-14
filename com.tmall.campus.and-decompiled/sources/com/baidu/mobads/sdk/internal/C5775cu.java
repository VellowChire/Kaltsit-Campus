package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import com.baidu.mobads.sdk.api.CPUWebAdRequestParam;
import com.baidu.mobads.sdk.api.CpuAdView;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.IOAdEvent;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cu */
/* JADX INFO: loaded from: classes2.dex */
public class C5775cu extends AbstractC5731bj {

    /* JADX INFO: renamed from: a */
    private HashMap<String, Object> f21513a;

    /* JADX INFO: renamed from: t */
    private int f21514t;

    /* JADX INFO: renamed from: u */
    private RelativeLayout f21515u;

    /* JADX INFO: renamed from: v */
    private CpuAdView.CpuAdViewInternalStatusListener f21516v;

    public C5775cu(Context context, RelativeLayout relativeLayout, String str, int i, CPUWebAdRequestParam cPUWebAdRequestParam) {
        super(context);
        this.f21282q = str;
        this.f21515u = relativeLayout;
        this.f21514t = i;
        if (cPUWebAdRequestParam == null) {
            C5719az.m18091c().mo18142e("内容联盟模板需要传入 CPUWebAdRequestParam配置信息");
        } else {
            this.f21513a = (HashMap) cPUWebAdRequestParam.getParameters();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17923a() {
        if (this.f21278m == null) {
            this.f21279n = false;
            return;
        }
        this.f21279n = true;
        JSONObject jSONObject = new JSONObject();
        if (this.f21278m != null) {
            try {
                jSONObject.put("channel", this.f21514t);
                jSONObject.put(IAdInterListener.AdReqParam.PROD, "cpu_h5");
                jSONObject.put("timeout", 10000);
                if (!TextUtils.isEmpty(this.f21282q)) {
                    jSONObject.put("appid", this.f21282q);
                }
                if (this.f21515u != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(IAdInterListener.AdReqParam.PROD, "cpu_h5");
                    this.f21278m.createProdHandler(jSONObject2);
                    this.f21278m.setAdContainer(this.f21515u);
                    m18222m();
                    this.f21278m.addEventListener("Update_fbReader_Setting", new C5776cv(this));
                    this.f21278m.addEventListener("closeInterstitialAd", new C5777cw(this));
                    this.f21278m.addEventListener("feOpenFbReader", new C5778cx(this));
                    JSONObject jSONObjectM18591a = C5802m.m18591a(this.f21513a);
                    jSONObjectM18591a.put("isInitNovelSDK", C5708ao.m18016f());
                    this.f21278m.loadAd(jSONObject, jSONObjectM18591a);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m18444c(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get("adInnerPageInterval");
            Object obj2 = map.get("adBottomRefreshInterval");
            Object obj3 = map.get("adFrontChapterInterval");
            Object obj4 = map.get("isShowFeeds");
            Object obj5 = map.get("isAdSwitch");
            Object obj6 = map.get("showCount");
            Object obj7 = map.get("clickCount");
            if (obj != null && obj2 != null) {
                C5708ao.m18001a(((Integer) obj).intValue());
                C5708ao.m18011b(((Integer) obj2).intValue());
            }
            if ((obj3 instanceof Integer) && (obj4 instanceof Boolean)) {
                C5708ao.m18003a(((Integer) obj3).intValue(), ((Boolean) obj4).booleanValue());
            }
            if (obj5 instanceof Integer) {
                C5708ao.m18007a(((Integer) obj5).intValue() != 0);
            }
            if ((obj6 instanceof Integer) && (obj7 instanceof Integer)) {
                C5708ao.m18002a(((Integer) obj6).intValue(), ((Integer) obj7).intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m18445g() {
        C5708ao.m18010b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m18440a(int i, int i2, String str, int i3, int i4, String str2) {
        C5708ao.m18001a(i);
        C5708ao.m18011b(i2);
        C5708ao.m18006a(new C5779cy(this, i3, i4, str2));
        C5708ao.m18004a(this.f21274i, str);
    }

    /* JADX INFO: renamed from: e */
    public Activity m18447e() {
        return C5708ao.m18013c();
    }

    /* JADX INFO: renamed from: f */
    public boolean m18448f() {
        return C5708ao.m18014d();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: h */
    public void mo18211h(IOAdEvent iOAdEvent) {
        Boolean bool = (Boolean) iOAdEvent.getData().get("isClickFeAd");
        if (this.f21516v != null && bool != null && bool.booleanValue()) {
            this.f21516v.onAdClick();
            return;
        }
        CpuAdView.CpuAdViewInternalStatusListener cpuAdViewInternalStatusListener = this.f21516v;
        if (cpuAdViewInternalStatusListener == null || bool == null) {
            return;
        }
        cpuAdViewInternalStatusListener.onContentClick();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: e */
    public void mo18204e(IOAdEvent iOAdEvent) {
        Map<String, Object> data = iOAdEvent.getData();
        Boolean bool = (Boolean) data.get("isImpressionFeAd");
        String str = (String) data.get("nums");
        if (this.f21516v != null && bool != null && bool.booleanValue()) {
            this.f21516v.onAdImpression(str);
            return;
        }
        CpuAdView.CpuAdViewInternalStatusListener cpuAdViewInternalStatusListener = this.f21516v;
        if (cpuAdViewInternalStatusListener == null || bool == null) {
            return;
        }
        cpuAdViewInternalStatusListener.onContentImpression(str);
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17931a(String str, int i, String str2) {
        CpuAdView.CpuAdViewInternalStatusListener cpuAdViewInternalStatusListener = this.f21516v;
        if (cpuAdViewInternalStatusListener != null) {
            cpuAdViewInternalStatusListener.loadDataError(str);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: d */
    public void mo17936d() {
        CpuAdView.CpuAdViewInternalStatusListener cpuAdViewInternalStatusListener = this.f21516v;
        if (cpuAdViewInternalStatusListener != null) {
            cpuAdViewInternalStatusListener.onExitLp();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: d */
    public void mo17937d(IOAdEvent iOAdEvent) {
        if (this.f21516v == null || iOAdEvent == null) {
            return;
        }
        this.f21516v.onLpContentStatus(iOAdEvent.getData());
    }

    /* JADX INFO: renamed from: a */
    public void m18446a(CpuAdView.CpuAdViewInternalStatusListener cpuAdViewInternalStatusListener) {
        this.f21516v = cpuAdViewInternalStatusListener;
    }
}
