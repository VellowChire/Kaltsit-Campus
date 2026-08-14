package com.meishu.sdk.platform.p1179ms.splash;

import android.text.TextUtils;
import android.view.View;
import com.google.gson.Gson;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.exception.ErrorCodeUtil;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.splash.InterfaceC15938d;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.C16127v0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.meishu_ad.C16276v;
import com.meishu.sdk.meishu_ad.C16304y;
import com.meishu.sdk.meishu_ad.splash.C16265d;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16262a;
import com.meishu.sdk.meishu_ad.splash.InterfaceC16263b;
import com.p1274qq.p1275e.comm.p1276pi.IReward;
import java.util.HashMap;

/* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.g */
/* JADX INFO: compiled from: SplashAdListenerAdapter.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16516g implements InterfaceC16262a {

    /* JADX INFO: renamed from: a */
    public String[] f61474a;

    /* JADX INFO: renamed from: b */
    public InterfaceC15938d f61475b;

    /* JADX INFO: renamed from: c */
    public C16510a f61476c;

    /* JADX INFO: renamed from: d */
    public C16511b f61477d;

    /* JADX INFO: renamed from: e */
    public volatile boolean f61478e;

    /* JADX INFO: renamed from: f */
    public boolean f61479f;

    /* JADX INFO: renamed from: g */
    public final C16276v f61480g;

    /* JADX INFO: renamed from: h */
    public boolean f61481h;

    /* JADX INFO: renamed from: i */
    public View f61482i;

    /* JADX INFO: renamed from: j */
    public boolean f61483j;

    /* JADX INFO: renamed from: k */
    public d f61484k;

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.g$a */
    /* JADX INFO: compiled from: SplashAdListenerAdapter.java */
    public class a extends RunnableC16036l {
        public a() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                C16516g c16516g = C16516g.this;
                C16510a c16510a = c16516g.f61476c;
                if (c16510a == null) {
                    try {
                        C16110p1.m71954b(c16516g.f61474a, ErrorCodeUtil.RENDER_AD_INTERRUPTED, "adWrapper 为空");
                        return;
                    } catch (Exception e) {
                        e.printStackTrace();
                        return;
                    }
                }
                C16127v0.m71994a(((C16265d) c16510a.f61198a).getPosId(), 3);
                String[] monitorUrl = ((C16265d) C16516g.this.f61476c.f61198a).getMonitorUrl();
                C16276v c16276v = C16516g.this.f61480g;
                if (c16276v != null) {
                    C16088i0.m71916b(monitorUrl, c16276v.m72162a());
                }
                try {
                    if (C16516g.m72300a(C16516g.this) == AdType.SPLASH.value()) {
                        C16088i0.m71911a(monitorUrl, C16516g.this.f61482i, (View) null);
                    } else {
                        C16088i0.m71911a(monitorUrl, C16516g.this.f61482i.findViewById(C15841R.id.activity_sdk_splash_mediaContainer), C16516g.this.f61482i);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                if (monitorUrl == null) {
                    try {
                        C16110p1.m71954b(C16516g.this.f61474a, ErrorCodeUtil.RENDER_AD_INTERRUPTED, "monitorUrls 为空");
                        return;
                    } catch (Exception e3) {
                        e3.printStackTrace();
                        return;
                    }
                }
                try {
                    LogUtil.m71801d("SplashAdListenerAdapter", "send onADExposure");
                    for (String str : monitorUrl) {
                        if (!TextUtils.isEmpty(str)) {
                            C16063a0.m71815a(C16516g.this.f61476c.getContext(), C16088i0.m71902a(C16088i0.m71903a(C16088i0.m71904a(str, ((C16265d) C16516g.this.f61476c.f61198a).getAct_type(), AdType.SPLASH), C16516g.this.f61482i.getWidth(), C16516g.this.f61482i.getHeight())), new C16087i());
                        }
                    }
                    C16516g c16516g2 = C16516g.this;
                    InterfaceC15938d interfaceC15938d = c16516g2.f61475b;
                    if (interfaceC15938d != null) {
                        interfaceC15938d.onAdPresent(c16516g2.f61477d);
                        C16516g.this.f61475b.onAdExposure();
                    }
                    C16511b c16511b = C16516g.this.f61477d;
                    if (c16511b != null && c16511b.getInteractionListener() != null) {
                        C16516g.this.f61477d.getInteractionListener().onAdExposure();
                    }
                    d dVar = C16516g.this.f61484k;
                    if (dVar != null) {
                        ((C16304y) dVar).m72214a();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            } catch (Throwable th2) {
                C16110p1.m71954b(C16516g.this.f61474a, ErrorCodeUtil.RENDER_AD_INTERRUPTED, "adWrapper 为空");
                th2.printStackTrace();
            }
            try {
                C16110p1.m71954b(C16516g.this.f61474a, ErrorCodeUtil.RENDER_AD_INTERRUPTED, "adWrapper 为空");
            } catch (Exception e4) {
                e4.printStackTrace();
            }
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.g$b */
    /* JADX INFO: compiled from: SplashAdListenerAdapter.java */
    public class b extends RunnableC16036l {
        public b() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                InterfaceC15938d interfaceC15938d = C16516g.this.f61475b;
                if (interfaceC15938d != null) {
                    interfaceC15938d.onAdClosed();
                }
                C16511b c16511b = C16516g.this.f61477d;
                if (c16511b == null || c16511b.getInteractionListener() == null) {
                    return;
                }
                C16516g.this.f61477d.getInteractionListener().onAdClosed();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.g$c */
    /* JADX INFO: compiled from: SplashAdListenerAdapter.java */
    public class c extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f61487a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f61488b;

        public c(String str, int i) {
            this.f61487a = str;
            this.f61488b = i;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                InterfaceC15938d interfaceC15938d = C16516g.this.f61475b;
                if (interfaceC15938d != null) {
                    interfaceC15938d.onAdRenderFail(this.f61487a, this.f61488b);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.platform.ms.splash.g$d */
    /* JADX INFO: compiled from: SplashAdListenerAdapter.java */
    public interface d {
    }

    public C16516g(C16510a c16510a, InterfaceC15938d interfaceC15938d, boolean z, C16276v c16276v) {
        this.f61476c = c16510a;
        this.f61475b = interfaceC15938d;
        this.f61479f = z;
        this.f61480g = c16276v;
        try {
            this.f61474a = c16510a.m72226a().getEventUrl();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final Integer m72301a() {
        T t;
        C16510a c16510a = this.f61476c;
        if (c16510a == null || (t = c16510a.f61198a) == 0) {
            return null;
        }
        return Integer.valueOf(((C16265d) t).getAdPatternType());
    }

    /* JADX INFO: renamed from: b */
    public void m72302b() {
        C16510a c16510a;
        ShakeUtil.getInstance().m72279a();
        if (!this.f61481h && (c16510a = this.f61476c) != null) {
            try {
                String[] closeUrl = ((C16265d) c16510a.f61198a).getCloseUrl();
                if (closeUrl != null) {
                    for (String str : closeUrl) {
                        if (!TextUtils.isEmpty(str)) {
                            C16063a0.m71815a(this.f61476c.getContext(), C16088i0.m71902a(str), new C16087i());
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        SdkHandler.getInstance().runOnUiThread(new b());
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public synchronized void onADExposure() {
        try {
            try {
                Gson gson = new Gson();
                HashMap map = new HashMap();
                map.put("stepNum", 6);
                map.put("msg", "start exposure");
                Integer numM72301a = m72301a();
                if (numM72301a != null) {
                    map.put("creativeType", numM72301a);
                }
                if (this.f61482i != null) {
                    map.put(IReward.AD_VIEW, 1);
                } else {
                    map.put(IReward.AD_VIEW, 0);
                }
                if (this.f61478e) {
                    map.put("hasExposed", 1);
                } else {
                    map.put("hasExposed", 0);
                }
                if (this.f61476c != null) {
                    map.put("adWrapper", 1);
                } else {
                    map.put("adWrapper", 0);
                }
                C16110p1.m71950a(this.f61474a, gson.toJson(map));
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!this.f61478e) {
                if (this.f61482i != null) {
                    this.f61478e = true;
                    this.f61482i.post(new a());
                } else {
                    try {
                        C16110p1.m71954b(this.f61474a, ErrorCodeUtil.RENDER_AD_INTERRUPTED, "adView 为空");
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        } catch (Throwable th) {
            try {
                C16110p1.m71954b(this.f61474a, ErrorCodeUtil.RENDER_AD_INTERRUPTED, "adWrapper 为空");
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public void onADLoaded(InterfaceC16263b interfaceC16263b) {
        InterfaceC16263b interfaceC16263b2 = interfaceC16263b;
        C16510a c16510a = this.f61476c;
        if (c16510a == null) {
            return;
        }
        C16511b c16511b = new C16511b(interfaceC16263b2, c16510a, this, this.f61479f);
        this.f61477d = c16511b;
        try {
            InterfaceC15938d interfaceC15938d = this.f61475b;
            if (interfaceC15938d != null) {
                interfaceC15938d.onAdReady(c16511b);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.meishu.sdk.meishu_ad.InterfaceC16221m0
    public void onAdRenderFail(String str, int i) {
        SdkHandler.getInstance().runOnUiThread(new c(str, i));
    }

    /* JADX INFO: renamed from: a */
    public static int m72300a(C16516g c16516g) {
        T t;
        C16510a c16510a = c16516g.f61476c;
        if (c16510a != null && (t = c16510a.f61198a) != 0) {
            int ad_type = ((C16265d) t).getAd_type();
            return ad_type != 0 ? ad_type : AdType.SPLASH.value();
        }
        return AdType.SPLASH.value();
    }
}
