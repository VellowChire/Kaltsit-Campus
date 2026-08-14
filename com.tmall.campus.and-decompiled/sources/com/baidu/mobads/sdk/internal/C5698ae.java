package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IXAdContainerFactory;
import com.baidu.mobads.sdk.api.NativeCPUAdData;
import com.baidu.mobads.sdk.api.NativeCPUManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ae */
/* JADX INFO: loaded from: classes2.dex */
public class C5698ae extends AbstractC5731bj {

    /* JADX INFO: renamed from: a */
    public static final int f21023a = 17;

    /* JADX INFO: renamed from: t */
    private static final String f21024t = "javascript:";

    /* JADX INFO: renamed from: A */
    private NativeCPUManager.CPUAdListener f21025A;

    /* JADX INFO: renamed from: B */
    private NativeCPUManager f21026B;

    /* JADX INFO: renamed from: C */
    private int f21027C;

    /* JADX INFO: renamed from: D */
    private int f21028D;

    /* JADX INFO: renamed from: E */
    private boolean f21029E;

    /* JADX INFO: renamed from: F */
    private String f21030F;

    /* JADX INFO: renamed from: u */
    private int f21031u;

    /* JADX INFO: renamed from: v */
    private int f21032v;

    /* JADX INFO: renamed from: w */
    private int[] f21033w;

    /* JADX INFO: renamed from: x */
    private boolean f21034x;

    /* JADX INFO: renamed from: y */
    private int f21035y;

    /* JADX INFO: renamed from: z */
    private HashMap<String, Object> f21036z;

    public C5698ae(Context context) {
        super(context);
        this.f21027C = 5;
        this.f21028D = 60;
    }

    public C5698ae(Context context, String str, NativeCPUManager nativeCPUManager) {
        super(context);
        this.f21027C = 5;
        this.f21028D = 60;
        this.f21282q = str;
        this.f21026B = nativeCPUManager;
    }

    /* JADX INFO: renamed from: a */
    public void m17929a(NativeCPUManager.CPUAdListener cPUAdListener) {
        this.f21025A = cPUAdListener;
    }

    /* JADX INFO: renamed from: a */
    public void m17925a(int i, int i2, int[] iArr, boolean z, HashMap<String, Object> map) {
        this.f21032v = i;
        this.f21031u = i2;
        this.f21033w = iArr;
        this.f21034x = z;
        this.f21036z = map;
        this.f21029E = C5708ao.m18016f();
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
        JSONObject jSONObject2 = new JSONObject();
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put(IAdInterListener.AdReqParam.PROD, "cpu");
            this.f21278m.createProdHandler(jSONObject3);
            m18222m();
            this.f21278m.addEventListener("Update_fbReader_Setting", new C5699af(this));
            this.f21278m.addEventListener("closeInterstitialAd", new C5700ag(this));
            jSONObject.put(IAdInterListener.AdReqParam.PROD, "cpu");
            jSONObject.put("appsid", this.f21282q);
            jSONObject.put("pageIndex", this.f21032v);
            jSONObject.put("pageSize", this.f21031u);
            jSONObject.put("channels", this.f21033w);
            jSONObject.put("showAd", this.f21034x);
            jSONObject.put("openActivitylink", this.f21030F);
            if (!TextUtils.isEmpty(this.f21282q)) {
                jSONObject.put("appid", this.f21282q);
            }
            jSONObject2.put("timeout", this.f21035y);
            HashMap<String, Object> map = this.f21036z;
            if (map == null || map.isEmpty()) {
                C5719az.m18091c().mo18142e("内容联盟元素需要传入 CPUAdRequest配置信息");
            }
            jSONObject2 = C5802m.m18591a(this.f21036z);
            if (jSONObject2 != null) {
                jSONObject2.put("isInitNovelSDK", this.f21029E);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f21278m.loadAd(jSONObject, jSONObject2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m17920c(Map<String, Object> map) {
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
    /* JADX INFO: renamed from: x */
    public void m17922x() {
        C5708ao.m18010b();
    }

    /* JADX INFO: renamed from: a */
    public void m17924a(int i) {
        this.f21035y = i;
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17928a(IOAdEvent iOAdEvent) {
        if (this.f21025A != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((List) iOAdEvent.getData().get("cpuAdList")).iterator();
            while (it.hasNext()) {
                NativeCPUAdData nativeCPUAdData = new NativeCPUAdData(this.f21274i, it.next(), this.f21036z);
                arrayList.add(nativeCPUAdData);
                addObserver(nativeCPUAdData);
            }
            this.f21025A.onAdLoaded(arrayList);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17931a(String str, int i, String str2) {
        super.mo17931a(str, i, str2);
        NativeCPUManager.CPUAdListener cPUAdListener = this.f21025A;
        if (cPUAdListener != null) {
            cPUAdListener.onAdError(str, i);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17926a(int i, String str, String str2) {
        super.mo17926a(i, str, str2);
        NativeCPUManager.CPUAdListener cPUAdListener = this.f21025A;
        if (cPUAdListener != null) {
            cPUAdListener.onAdError(str, i);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: b */
    public void mo17933b(IOAdEvent iOAdEvent) {
        notifyObservers(iOAdEvent);
        setChanged();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: b */
    public void mo17932b() {
        NativeCPUManager.CPUAdListener cPUAdListener = this.f21025A;
        if (cPUAdListener != null) {
            cPUAdListener.onVideoDownloadSuccess();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: c */
    public void mo17934c() {
        NativeCPUManager.CPUAdListener cPUAdListener = this.f21025A;
        if (cPUAdListener != null) {
            cPUAdListener.onVideoDownloadFailed();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: c */
    public void mo17935c(IOAdEvent iOAdEvent) {
        if (iOAdEvent != null) {
            Map<String, Object> data = iOAdEvent.getData();
            Integer num = (Integer) data.get("position");
            String str = (String) data.get("mislikereason");
            NativeCPUManager.CPUAdListener cPUAdListener = this.f21025A;
            if (cPUAdListener == null || num == null || str == null) {
                return;
            }
            cPUAdListener.onDisLikeAdClick(num.intValue(), str);
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: d */
    public void mo17936d() {
        NativeCPUManager.CPUAdListener cPUAdListener = this.f21025A;
        if (cPUAdListener != null) {
            cPUAdListener.onExitLp();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: d */
    public void mo17937d(IOAdEvent iOAdEvent) {
        try {
            if (this.f21025A == null || iOAdEvent == null) {
                return;
            }
            HashMap<String, Object> map = (HashMap) iOAdEvent.getData();
            this.f21025A.onLpCustomEventCallBack(map, new C5701ah(this, map.get("activity")));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17927a(WebView webView, JSONObject jSONObject) {
        AbstractC5731bj.m18183a(new RunnableC5702ai(this, jSONObject, webView));
    }

    /* JADX INFO: renamed from: e */
    public void m17938e() {
        C5708ao.m18001a(this.f21027C);
        C5708ao.m18011b(this.f21028D);
        C5708ao.m18006a(new C5703aj(this));
    }

    /* JADX INFO: renamed from: j */
    private String m17921j(String str) {
        IXAdContainerFactory iXAdContainerFactoryM17904c;
        C5694aa c5694aaM17892a = C5694aa.m17892a();
        if (c5694aaM17892a != null && (iXAdContainerFactoryM17904c = c5694aaM17892a.m17904c()) != null) {
            Object remoteParam = iXAdContainerFactoryM17904c.getRemoteParam(str, new Object[0]);
            if (remoteParam instanceof String) {
                return (String) remoteParam;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public Activity m17939f() {
        return C5708ao.m18013c();
    }

    /* JADX INFO: renamed from: g */
    public boolean m17940g() {
        return C5708ao.m18014d();
    }

    /* JADX INFO: renamed from: a */
    public void m17930a(String str) {
        this.f21030F = str;
    }
}
