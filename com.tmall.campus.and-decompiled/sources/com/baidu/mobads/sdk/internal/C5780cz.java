package com.baidu.mobads.sdk.internal;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.baidu.mobads.sdk.api.CPUNovelAd;
import com.baidu.mobads.sdk.api.CPUWebAdRequestParam;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.baidu.mobads.sdk.api.IOAdEvent;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.cz */
/* JADX INFO: loaded from: classes2.dex */
public class C5780cz extends AbstractC5731bj {

    /* JADX INFO: renamed from: A */
    public static final String f21524A = "pre_chapter_adstart_countdown";

    /* JADX INFO: renamed from: B */
    public static final String f21525B = "try_get_cuid";

    /* JADX INFO: renamed from: J */
    private static final String f21526J = "cz";

    /* JADX INFO: renamed from: a */
    public static final String f21527a = "enter_refresh_bookstore";

    /* JADX INFO: renamed from: t */
    public static final String f21528t = "enter_reader";

    /* JADX INFO: renamed from: u */
    public static final String f21529u = "notify_impression";

    /* JADX INFO: renamed from: v */
    public static final String f21530v = "request_int_ad_view";

    /* JADX INFO: renamed from: w */
    public static final String f21531w = "request_banner_ad_view";

    /* JADX INFO: renamed from: x */
    public static final String f21532x = "request_bookstore_bottom_view";

    /* JADX INFO: renamed from: y */
    public static final String f21533y = "request_shelf_ad_view";

    /* JADX INFO: renamed from: z */
    public static final String f21534z = "reader_background_status_change";

    /* JADX INFO: renamed from: C */
    public HashMap<String, Object> f21535C;

    /* JADX INFO: renamed from: D */
    public String f21536D;

    /* JADX INFO: renamed from: E */
    public int f21537E;

    /* JADX INFO: renamed from: F */
    public int f21538F;

    /* JADX INFO: renamed from: G */
    public int f21539G;

    /* JADX INFO: renamed from: H */
    public int f21540H;

    /* JADX INFO: renamed from: I */
    public String f21541I;

    /* JADX INFO: renamed from: K */
    private CPUNovelAd.CpuNovelListener f21542K;

    /* JADX INFO: renamed from: L */
    private SoftReference<RelativeLayout> f21543L;

    public C5780cz(Context context, String str, CPUWebAdRequestParam cPUWebAdRequestParam) {
        super(context);
        this.f21537E = 5;
        this.f21538F = 60;
        this.f21539G = 0;
        this.f21540H = 10006;
        this.f21541I = "";
        this.f21536D = str;
        this.f21535C = (HashMap) cPUWebAdRequestParam.getParameters();
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: a */
    public void mo17923a() {
        m18456e();
        if (this.f21278m == null) {
            this.f21279n = false;
            return;
        }
        this.f21279n = true;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(IAdInterListener.AdReqParam.PROD, "novel");
            this.f21278m.createProdHandler(jSONObject);
            m18222m();
            this.f21278m.addEventListener("Update_fbReader_Setting", new C5782da(this));
            this.f21278m.addEventListener("closeInterstitialAd", new C5783db(this));
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(this.f21536D)) {
                jSONObject2.put("appid", this.f21536D);
            }
            jSONObject2.put(IAdInterListener.AdReqParam.PROD, "novel");
            this.f21278m.loadAd(jSONObject2, C5802m.m18591a(this.f21535C));
        } catch (Throwable th) {
            this.f21276k.m18306c(f21526J, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public void m18454z() {
        C5708ao.m18010b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m18453c(Map<String, Object> map) {
        if (map != null) {
            Object obj = map.get("adInnerPageInterval");
            Object obj2 = map.get("adBottomRefreshInterval");
            Object obj3 = map.get("adFrontChapterInterval");
            Object obj4 = map.get("isShowFeeds");
            Object obj5 = map.get("isAdSwitch");
            Object obj6 = map.get("showCount");
            Object obj7 = map.get("clickCount");
            Object obj8 = map.get("motivateDeeplinkAdSwitch");
            Object obj9 = map.get("motivateDeeplinkAdFrequency");
            Object obj10 = map.get("motivateDeeplinkAdExpTime");
            Object obj11 = map.get("motivateDeeplinkNoAdTime");
            Object obj12 = map.get("isStartRewardAdTimer");
            Object obj13 = map.get("temporaryAdDensitySwitch");
            Object obj14 = map.get("temporaryAdDensityTimes");
            Object obj15 = map.get("temporaryAdDensityScreen");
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
            if ((obj8 instanceof Boolean) && (obj9 instanceof Integer) && (obj10 instanceof Integer) && (obj11 instanceof Integer)) {
                C5708ao.m18008a(((Boolean) obj8).booleanValue(), ((Integer) obj9).intValue(), ((Integer) obj10).intValue(), ((Integer) obj11).intValue());
            }
            if ((obj12 instanceof Boolean) && ((Boolean) obj12).booleanValue()) {
                C5708ao.m18018h();
            }
            if ((obj13 instanceof Boolean) && ((Boolean) obj13).booleanValue() && (obj14 instanceof Integer) && (obj15 instanceof Integer)) {
                C5708ao.m18012b(((Integer) obj14).intValue(), ((Integer) obj15).intValue());
            } else {
                C5708ao.m18012b(0, 0);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m18456e() {
        C5708ao.m18001a(this.f21537E);
        C5708ao.m18011b(this.f21538F);
        C5708ao.m18006a(new C5784dc(this));
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: h */
    public void mo18211h(IOAdEvent iOAdEvent) {
        CPUNovelAd.CpuNovelListener cpuNovelListener = this.f21542K;
        if (cpuNovelListener != null) {
            cpuNovelListener.onAdClick();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: e */
    public void mo18204e(IOAdEvent iOAdEvent) {
        CPUNovelAd.CpuNovelListener cpuNovelListener = this.f21542K;
        if (cpuNovelListener != null) {
            cpuNovelListener.onAdImpression();
        }
    }

    @Override // com.baidu.mobads.sdk.internal.AbstractC5731bj
    /* JADX INFO: renamed from: w */
    public View mo18232w() {
        View viewM17998a = C5708ao.m17998a(this.f21274i);
        if (viewM17998a instanceof FrameLayout) {
            RelativeLayout relativeLayout = new RelativeLayout(this.f21274i);
            this.f21543L = new SoftReference<>(relativeLayout);
            relativeLayout.setId(33);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C5723bb.m18157a(this.f21274i, 53.0f));
            layoutParams.gravity = 80;
            ((FrameLayout) viewM17998a).addView(relativeLayout, layoutParams);
            if (C5735bn.m18234a((Context) null).m18245a() >= 18) {
                relativeLayout.getViewTreeObserver().addOnWindowFocusChangeListener(new ViewTreeObserverOnWindowFocusChangeListenerC5785dd(this, relativeLayout));
            }
        }
        return viewM17998a;
    }

    /* JADX INFO: renamed from: f */
    public Activity m18457f() {
        return C5708ao.m18013c();
    }

    /* JADX INFO: renamed from: g */
    public boolean m18458g() {
        return C5708ao.m18014d();
    }

    /* JADX INFO: renamed from: x */
    public boolean m18459x() {
        return C5708ao.m18015e();
    }

    /* JADX INFO: renamed from: a */
    public void m18455a(CPUNovelAd.CpuNovelListener cpuNovelListener) {
        this.f21542K = cpuNovelListener;
    }

    /* JADX INFO: renamed from: y */
    public void m18460y() {
        C5708ao.m18017g();
    }
}
