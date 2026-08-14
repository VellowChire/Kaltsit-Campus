package com.octopus.p1218ad.internal.p1259b;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.widget.FrameLayout;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.octopus.p1218ad.AdRequest;
import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.Octopus;
import com.octopus.p1218ad.OctopusAdSdkController;
import com.octopus.p1218ad.internal.C17253d;
import com.octopus.p1218ad.internal.C17301l;
import com.octopus.p1218ad.internal.C17304o;
import com.octopus.p1218ad.internal.C17306q;
import com.octopus.p1218ad.internal.EnumC17305p;
import com.octopus.p1218ad.internal.InterfaceC17286e;
import com.octopus.p1218ad.internal.p1260c.C17233a;
import com.octopus.p1218ad.internal.p1260c.C17234b;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1260c.C17240h;
import com.octopus.p1218ad.internal.p1260c.C17244l;
import com.octopus.p1218ad.internal.p1260c.C17245m;
import com.octopus.p1218ad.internal.p1260c.C17247o;
import com.octopus.p1218ad.internal.p1260c.C17248p;
import com.octopus.p1218ad.internal.p1260c.C17250r;
import com.octopus.p1218ad.internal.p1260c.C17251s;
import com.octopus.p1218ad.internal.p1260c.C17252t;
import com.octopus.p1218ad.internal.p1264e.C17293g;
import com.octopus.p1218ad.p1219a.C17086b;
import com.octopus.p1218ad.p1219a.C17087c;
import com.octopus.p1218ad.p1219a.C17090f;
import com.octopus.p1218ad.p1219a.C17091g;
import com.octopus.p1218ad.p1232d.p1233a.C17149b;
import com.octopus.p1218ad.p1232d.p1256b.C17172a;
import com.octopus.p1218ad.p1232d.p1256b.C17176e;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import com.octopus.p1218ad.p1232d.p1256b.C17178g;
import com.octopus.p1218ad.p1232d.p1256b.C17180i;
import com.octopus.p1218ad.utils.ThreadUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.octopus.ad.internal.b.a */
/* JADX INFO: compiled from: AdRequestImpl.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17225a {

    /* JADX INFO: renamed from: b */
    private SoftReference<InterfaceC17286e> f63283b;

    /* JADX INFO: renamed from: d */
    private C17253d f63284d;

    /* JADX INFO: renamed from: e */
    private String f63285e;

    /* JADX INFO: renamed from: f */
    private int f63286f;

    /* JADX INFO: renamed from: g */
    private int f63287g;

    /* JADX INFO: renamed from: h */
    private long f63288h;

    /* JADX INFO: renamed from: i */
    private long f63289i;

    /* JADX INFO: renamed from: j */
    private boolean f63290j;

    /* JADX INFO: renamed from: k */
    private boolean f63291k;

    /* JADX INFO: renamed from: l */
    private volatile boolean f63292l;

    /* JADX INFO: renamed from: c */
    private static final C17230f f63282c = new C17230f(true);

    /* JADX INFO: renamed from: a */
    public static final String f63281a = C17240h.m75106a("emulator");

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74706a(boolean z, String str) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public boolean m74714b(int i) {
        return i == 200;
    }

    public C17225a() {
    }

    public C17225a(a aVar) {
    }

    /* JADX INFO: renamed from: a */
    public void m74726a(InterfaceC17286e interfaceC17286e) {
        C17177f.m74453d("OctopusAd_Time", "setDelegate");
        this.f63283b = new SoftReference<>(interfaceC17286e);
        Context contextM75598l = C17306q.m75560a().m75598l();
        if (contextM75598l != null) {
            C17306q.m75560a().m75591e();
            C17234b.m75051a(contextM75598l);
            C17251s.m75157a(contextM75598l);
            C17245m.m75134a(contextM75598l);
            if (C17231g.m75031a(contextM75598l).m75037b(contextM75598l)) {
                return;
            }
            m74699a(80001);
            return;
        }
        m74699a(80002);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74699a(int i) {
        InterfaceC17286e interfaceC17286e = this.f63283b.get();
        if (interfaceC17286e != null) {
            interfaceC17286e.mo74778a(i);
        }
        C17238f.m75090a();
    }

    /* JADX INFO: renamed from: a */
    public void m74727a(final String str) {
        C17177f.m74453d("OctopusAd_Time", "开始请求封装参数");
        if (this.f63289i == 0) {
            this.f63289i = System.currentTimeMillis();
        }
        this.f63288h = System.currentTimeMillis();
        InterfaceC17286e interfaceC17286e = this.f63283b.get();
        final Context contextM75598l = C17306q.m75560a().m75598l();
        if (contextM75598l == null || interfaceC17286e == null) {
            return;
        }
        C17253d c17253dMo74781b = interfaceC17286e.mo74781b();
        this.f63284d = c17253dMo74781b;
        if (c17253dMo74781b != null) {
            c17253dMo74781b.m75172b(this.f63288h);
            ThreadUtils.runOnThreadPool(new Runnable() { // from class: com.octopus.ad.internal.b.a.1
                @Override // java.lang.Runnable
                public void run() {
                    if (C17225a.this.f63284d == null) {
                        C17225a.this.m74699a(80100);
                        C17225a.this.m74706a(false, "80100 adParams is null");
                        return;
                    }
                    if (!C17248p.m75148a(str)) {
                        C17087c.u uVarM73736a = C17087c.u.m73736a(C17225a.this.f63284d.m75175c(), C17225a.this.f63285e, C17225a.this.f63284d.m75187h(), str, true);
                        C17225a.this.m74725a(new C17230f(uVarM73736a, C17225a.this.f63284d, C17225a.this.f63284d.m75196q(), C17225a.this.f63285e, uVarM73736a.m73760c()));
                        return;
                    }
                    boolean zM75145c = C17247o.m75145c(contextM75598l, "isPreload_" + C17225a.this.f63284d.m75175c());
                    if (zM75145c) {
                        String strM75143b = C17247o.m75143b(contextM75598l, "adPreRsp_" + C17225a.this.f63284d.m75175c());
                        if (TextUtils.isEmpty(strM75143b)) {
                            C17177f.m74453d("OctopusAd_Time", "返回错误码");
                            C17225a.this.m74699a(80100);
                        } else {
                            try {
                                String[] strArrSplit = strM75143b.split("@#&!");
                                String str2 = strArrSplit[0];
                                String str3 = strArrSplit[1];
                                String str4 = strArrSplit[2];
                                C17225a.this.f63284d.m75184e(str3);
                                C17225a.this.f63284d.m75166a(Long.parseLong(str4));
                                C17087c.u uVarM73736a2 = C17087c.u.m73736a(C17225a.this.f63284d.m75175c(), str3, C17225a.this.f63284d.m75187h(), str2, false);
                                C17225a.this.m74725a(new C17230f(uVarM73736a2, C17225a.this.f63284d, C17225a.this.f63284d.m75196q(), str3, uVarM73736a2.m73760c()));
                                C17247o.m75146d(contextM75598l, "adPreRsp_" + C17225a.this.f63284d.m75175c());
                                C17177f.m74453d("OctopusAd_Time", "走缓存创建ServerResponse耗时" + (System.currentTimeMillis() - C17225a.this.f63288h));
                            } catch (Exception e) {
                                C17177f.m74453d("OctopusAd_Time", "返回错误码:" + e.getMessage());
                                C17225a.this.m74699a(80100);
                            }
                        }
                    }
                    C17225a c17225a = C17225a.this;
                    byte[] bytes = c17225a.m74724a(c17225a.f63284d, false).getBytes();
                    C17177f.m74453d("OctopusAd_Time", "请求参数封装完成，耗时：" + (System.currentTimeMillis() - C17225a.this.f63288h));
                    C17177f.m74453d("OctopusAd_Time", "开始连接服务器");
                    C17225a.this.f63288h = System.currentTimeMillis();
                    ArrayList<String> arrayList = C17306q.m75560a().f64256k;
                    if (zM75145c || arrayList == null || arrayList.size() < 2) {
                        C17225a.this.m74700a(contextM75598l, C17306q.m75560a().m75576a(C17306q.m75560a().f64255j, C17225a.this.f63284d.m75191l(), C17225a.this.f63284d.m75192m()), bytes, zM75145c, null, null);
                        return;
                    }
                    C17225a.this.f63291k = true;
                    final CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
                    final ArrayList arrayList2 = new ArrayList();
                    Iterator<String> it = arrayList.iterator();
                    while (it.hasNext()) {
                        C17225a.this.m74700a(contextM75598l, C17306q.m75560a().m75576a(it.next(), C17225a.this.f63284d.m75191l(), C17225a.this.f63284d.m75192m()), bytes, zM75145c, countDownLatch, arrayList2);
                    }
                    new Thread(new Runnable() { // from class: com.octopus.ad.internal.b.a.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                countDownLatch.await(C17306q.m75560a().f64248c, TimeUnit.MILLISECONDS);
                                if (arrayList2.isEmpty()) {
                                    C17225a.this.m74725a((C17230f) null);
                                } else if (arrayList2.size() != 1) {
                                    C17225a.this.m74725a(C17225a.m74710b((ArrayList<C17230f>) arrayList2));
                                } else {
                                    C17225a.this.m74725a((C17230f) arrayList2.get(0));
                                }
                            } catch (Exception unused) {
                                C17225a.this.m74725a((C17230f) null);
                            }
                        }
                    }).start();
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public String m74724a(C17253d c17253d, boolean z) {
        String strM75596j;
        try {
            Context contextM75598l = C17306q.m75560a().m75598l();
            boolean z2 = c17253d.m75196q() == EnumC17305p.PREFETCH;
            C17306q c17306qM75560a = C17306q.m75560a();
            C17233a c17233aM75046a = C17233a.m75046a();
            C17090f.a aVarM74031a = new C17090f.a.C26204a().m74029a(c17233aM75046a.f63680c).m74044l(C17233a.f63670o).m74045m(C17233a.f63671p).m74032b(C17149b.m74384a(contextM75598l)).m74046n(C17149b.m74391e(contextM75598l)).m74049q(C17178g.m74455a()).m74048p(C17178g.m74457b(contextM75598l)).m74051s(C17178g.m74458c(contextM75598l)).m74050r(C17178g.m74459d(contextM75598l)).m74052t(c17233aM75046a.f63694s).m74053u(c17233aM75046a.f63695t).m74034c("").m74036d(c17233aM75046a.f63685h).m74028a(C17091g.e.PLATFORM_ANDROID).m74027a(c17233aM75046a.f63686i).m74037e(c17233aM75046a.f63687j).m74038f(c17233aM75046a.f63688k).m74039g(c17233aM75046a.f63689l).m74040h(c17233aM75046a.f63690m).m74041i(c17233aM75046a.f63691n).m74042j(c17233aM75046a.f63692q).m74043k(c17233aM75046a.f63693r).m74047o(c17233aM75046a.f63682e).m74054v(c17233aM75046a.f63696w).m74055w(c17233aM75046a.f63697x).m74056x(c17233aM75046a.f63698y).m74057y(c17233aM75046a.f63699z).m74058z(c17233aM75046a.f63674A).m74021A(c17233aM75046a.f63675B).m74022B(c17233aM75046a.f63676C).m74023C(c17233aM75046a.f63677D).m74030a(c17233aM75046a.f63678E).m74024D(C17233a.f63672u).m74025E(C17233a.f63673v).m74026F(c17233aM75046a.f63679F).m74033b(c17233aM75046a.f63683f).m74035c(c17233aM75046a.f63684g).m74031a();
            C17250r c17250rM75156a = C17250r.m75156a();
            C17090f.c cVarM74066a = new C17090f.c.a().m74065a(c17250rM75156a.f63789a).m74064a(c17250rM75156a.f63790b).m74066a();
            C17090f.b bVar = new C17090f.b();
            bVar.m74060a(C17244l.m75132a().f63778b);
            String strM75597k = c17306qM75560a.m75597k();
            if ("OctopusGroup".equals(c17253d.m75180d())) {
                strM75596j = c17306qM75560a.m75595i();
                if (!TextUtils.isEmpty(strM75596j)) {
                    strM75597k = strM75596j;
                }
            } else {
                strM75596j = c17306qM75560a.m75596j();
                if (!TextUtils.isEmpty(strM75596j)) {
                    strM75597k = strM75596j;
                }
            }
            if ("OctopusGroup".equals(c17253d.m75180d())) {
                this.f63285e = c17253d.m75183e();
            } else {
                this.f63285e = c17253d.m75164a();
            }
            C17086b.b.a aVarM73517c = new C17086b.b.a().m73511a("2.6.5.7").m73516b(C17180i.m74481f(contextM75598l)).m73518c(C17180i.m74483g(contextM75598l)).m73509a(C17091g.i.SRC_APP).m73521f(C17251s.m75158b(contextM75598l)).m73508a(z2 ? C17091g.g.REQ_WIFI_PRELOAD : C17091g.g.REQ_AD).m73504a(System.currentTimeMillis()).m73519d(strM75597k).m73520e(this.f63285e).m73503a(this.f63286f).m73505a(aVarM74031a).m73507a(cVarM74066a).m73506a(bVar).m73521f(C17180i.m74480e(contextM75598l)).m73522g(C17180i.m74488i(contextM75598l)).m73523h(C17180i.m74477d(contextM75598l)).m73515b(C17180i.m74462a(contextM75598l)).m73517c(C17180i.m74472c(contextM75598l));
            OctopusAdSdkController customController = Octopus.getCustomController();
            if (customController != null) {
                aVarM73517c.m73512a(customController.isCanShake());
                if (customController.getShakeValue() != null) {
                    aVarM73517c.m73510a(customController.getShakeValue());
                }
            }
            if (z2) {
                for (String str : C17306q.m75560a().m75606t()) {
                    if (!C17248p.m75148a(str)) {
                        aVarM73517c.m73514a(new C17086b.a.C26202a().m73478a(str).m73481c(c17253d.m75164a()).m73479a());
                    }
                }
            } else {
                aVarM73517c.m73514a(new C17086b.a.C26202a().m73478a(c17253d.m75175c()).m73481c(c17253d.m75164a()).m73480b(c17253d.m75198s()).m73479a());
            }
            C17086b.b bVarM73513a = aVarM73517c.m73513a();
            Boolean bool = (Boolean) C17247o.m75144c(contextM75598l, "encrypt", Boolean.TRUE);
            if (bool != null && !bool.booleanValue() && !z) {
                return bVarM73513a.toString();
            }
            String strM74435a = C17172a.m74435a(C17176e.m74448a(), bVarM73513a.toString());
            return strM74435a == null ? "" : strM74435a;
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static C17230f m74710b(ArrayList<C17230f> arrayList) {
        C17230f c17230f = null;
        for (C17230f c17230f2 : arrayList) {
            if (c17230f == null || c17230f2.m74946B() > c17230f.m74946B() || c17230f2.m75020q() > c17230f.m75020q()) {
                c17230f = c17230f2;
            }
        }
        return c17230f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m74700a(final Context context, final String str, final byte[] bArr, final boolean z, final CountDownLatch countDownLatch, final ArrayList<C17230f> arrayList) {
        ThreadUtils.runOnThreadPool(new Runnable() { // from class: com.octopus.ad.internal.b.a.2
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:115:0x031d A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:62:0x0244, B:64:0x0248, B:66:0x024c, B:69:0x0256, B:71:0x025c, B:73:0x0266, B:76:0x026e, B:81:0x0284, B:83:0x0289, B:84:0x028c, B:77:0x0279, B:79:0x027d, B:102:0x02eb, B:104:0x02ef, B:106:0x02f3, B:109:0x02fd, B:111:0x0303, B:113:0x030d, B:114:0x0312, B:119:0x0328, B:121:0x032d, B:123:0x0332, B:115:0x031d, B:117:0x0321), top: B:154:0x000f }] */
            /* JADX WARN: Removed duplicated region for block: B:117:0x0321 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:62:0x0244, B:64:0x0248, B:66:0x024c, B:69:0x0256, B:71:0x025c, B:73:0x0266, B:76:0x026e, B:81:0x0284, B:83:0x0289, B:84:0x028c, B:77:0x0279, B:79:0x027d, B:102:0x02eb, B:104:0x02ef, B:106:0x02f3, B:109:0x02fd, B:111:0x0303, B:113:0x030d, B:114:0x0312, B:119:0x0328, B:121:0x032d, B:123:0x0332, B:115:0x031d, B:117:0x0321), top: B:154:0x000f }] */
            /* JADX WARN: Removed duplicated region for block: B:119:0x0328 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:62:0x0244, B:64:0x0248, B:66:0x024c, B:69:0x0256, B:71:0x025c, B:73:0x0266, B:76:0x026e, B:81:0x0284, B:83:0x0289, B:84:0x028c, B:77:0x0279, B:79:0x027d, B:102:0x02eb, B:104:0x02ef, B:106:0x02f3, B:109:0x02fd, B:111:0x0303, B:113:0x030d, B:114:0x0312, B:119:0x0328, B:121:0x032d, B:123:0x0332, B:115:0x031d, B:117:0x0321), top: B:154:0x000f }] */
            /* JADX WARN: Removed duplicated region for block: B:121:0x032d A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:62:0x0244, B:64:0x0248, B:66:0x024c, B:69:0x0256, B:71:0x025c, B:73:0x0266, B:76:0x026e, B:81:0x0284, B:83:0x0289, B:84:0x028c, B:77:0x0279, B:79:0x027d, B:102:0x02eb, B:104:0x02ef, B:106:0x02f3, B:109:0x02fd, B:111:0x0303, B:113:0x030d, B:114:0x0312, B:119:0x0328, B:121:0x032d, B:123:0x0332, B:115:0x031d, B:117:0x0321), top: B:154:0x000f }] */
            /* JADX WARN: Removed duplicated region for block: B:123:0x0332 A[Catch: Exception -> 0x026c, TRY_LEAVE, TryCatch #2 {Exception -> 0x026c, blocks: (B:62:0x0244, B:64:0x0248, B:66:0x024c, B:69:0x0256, B:71:0x025c, B:73:0x0266, B:76:0x026e, B:81:0x0284, B:83:0x0289, B:84:0x028c, B:77:0x0279, B:79:0x027d, B:102:0x02eb, B:104:0x02ef, B:106:0x02f3, B:109:0x02fd, B:111:0x0303, B:113:0x030d, B:114:0x0312, B:119:0x0328, B:121:0x032d, B:123:0x0332, B:115:0x031d, B:117:0x0321), top: B:154:0x000f }] */
            /* JADX WARN: Removed duplicated region for block: B:129:0x033f A[Catch: Exception -> 0x0363, TryCatch #16 {Exception -> 0x0363, blocks: (B:127:0x033b, B:129:0x033f, B:131:0x0343, B:134:0x034d, B:136:0x0353, B:138:0x035d, B:141:0x0365, B:146:0x037b, B:148:0x0380, B:150:0x0385, B:142:0x0370, B:144:0x0374), top: B:163:0x033b }] */
            /* JADX WARN: Removed duplicated region for block: B:142:0x0370 A[Catch: Exception -> 0x0363, TryCatch #16 {Exception -> 0x0363, blocks: (B:127:0x033b, B:129:0x033f, B:131:0x0343, B:134:0x034d, B:136:0x0353, B:138:0x035d, B:141:0x0365, B:146:0x037b, B:148:0x0380, B:150:0x0385, B:142:0x0370, B:144:0x0374), top: B:163:0x033b }] */
            /* JADX WARN: Removed duplicated region for block: B:144:0x0374 A[Catch: Exception -> 0x0363, TryCatch #16 {Exception -> 0x0363, blocks: (B:127:0x033b, B:129:0x033f, B:131:0x0343, B:134:0x034d, B:136:0x0353, B:138:0x035d, B:141:0x0365, B:146:0x037b, B:148:0x0380, B:150:0x0385, B:142:0x0370, B:144:0x0374), top: B:163:0x033b }] */
            /* JADX WARN: Removed duplicated region for block: B:146:0x037b A[Catch: Exception -> 0x0363, TryCatch #16 {Exception -> 0x0363, blocks: (B:127:0x033b, B:129:0x033f, B:131:0x0343, B:134:0x034d, B:136:0x0353, B:138:0x035d, B:141:0x0365, B:146:0x037b, B:148:0x0380, B:150:0x0385, B:142:0x0370, B:144:0x0374), top: B:163:0x033b }] */
            /* JADX WARN: Removed duplicated region for block: B:148:0x0380 A[Catch: Exception -> 0x0363, TryCatch #16 {Exception -> 0x0363, blocks: (B:127:0x033b, B:129:0x033f, B:131:0x0343, B:134:0x034d, B:136:0x0353, B:138:0x035d, B:141:0x0365, B:146:0x037b, B:148:0x0380, B:150:0x0385, B:142:0x0370, B:144:0x0374), top: B:163:0x033b }] */
            /* JADX WARN: Removed duplicated region for block: B:150:0x0385 A[Catch: Exception -> 0x0363, TRY_LEAVE, TryCatch #16 {Exception -> 0x0363, blocks: (B:127:0x033b, B:129:0x033f, B:131:0x0343, B:134:0x034d, B:136:0x0353, B:138:0x035d, B:141:0x0365, B:146:0x037b, B:148:0x0380, B:150:0x0385, B:142:0x0370, B:144:0x0374), top: B:163:0x033b }] */
            /* JADX WARN: Removed duplicated region for block: B:175:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:177:? A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:77:0x0279 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:62:0x0244, B:64:0x0248, B:66:0x024c, B:69:0x0256, B:71:0x025c, B:73:0x0266, B:76:0x026e, B:81:0x0284, B:83:0x0289, B:84:0x028c, B:77:0x0279, B:79:0x027d, B:102:0x02eb, B:104:0x02ef, B:106:0x02f3, B:109:0x02fd, B:111:0x0303, B:113:0x030d, B:114:0x0312, B:119:0x0328, B:121:0x032d, B:123:0x0332, B:115:0x031d, B:117:0x0321), top: B:154:0x000f }] */
            /* JADX WARN: Removed duplicated region for block: B:79:0x027d A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:62:0x0244, B:64:0x0248, B:66:0x024c, B:69:0x0256, B:71:0x025c, B:73:0x0266, B:76:0x026e, B:81:0x0284, B:83:0x0289, B:84:0x028c, B:77:0x0279, B:79:0x027d, B:102:0x02eb, B:104:0x02ef, B:106:0x02f3, B:109:0x02fd, B:111:0x0303, B:113:0x030d, B:114:0x0312, B:119:0x0328, B:121:0x032d, B:123:0x0332, B:115:0x031d, B:117:0x0321), top: B:154:0x000f }] */
            /* JADX WARN: Removed duplicated region for block: B:81:0x0284 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:62:0x0244, B:64:0x0248, B:66:0x024c, B:69:0x0256, B:71:0x025c, B:73:0x0266, B:76:0x026e, B:81:0x0284, B:83:0x0289, B:84:0x028c, B:77:0x0279, B:79:0x027d, B:102:0x02eb, B:104:0x02ef, B:106:0x02f3, B:109:0x02fd, B:111:0x0303, B:113:0x030d, B:114:0x0312, B:119:0x0328, B:121:0x032d, B:123:0x0332, B:115:0x031d, B:117:0x0321), top: B:154:0x000f }] */
            /* JADX WARN: Removed duplicated region for block: B:83:0x0289 A[Catch: Exception -> 0x026c, TryCatch #2 {Exception -> 0x026c, blocks: (B:62:0x0244, B:64:0x0248, B:66:0x024c, B:69:0x0256, B:71:0x025c, B:73:0x0266, B:76:0x026e, B:81:0x0284, B:83:0x0289, B:84:0x028c, B:77:0x0279, B:79:0x027d, B:102:0x02eb, B:104:0x02ef, B:106:0x02f3, B:109:0x02fd, B:111:0x0303, B:113:0x030d, B:114:0x0312, B:119:0x0328, B:121:0x032d, B:123:0x0332, B:115:0x031d, B:117:0x0321), top: B:154:0x000f }] */
            /* JADX WARN: Type inference failed for: r0v17, types: [com.octopus.ad.internal.b.a] */
            /* JADX WARN: Type inference failed for: r0v76, types: [com.octopus.ad.internal.b.a] */
            /* JADX WARN: Type inference failed for: r0v8, types: [com.octopus.ad.internal.b.a] */
            /* JADX WARN: Type inference failed for: r0v85, types: [com.octopus.ad.internal.b.a] */
            /* JADX WARN: Type inference failed for: r11v0 */
            /* JADX WARN: Type inference failed for: r11v18, types: [int] */
            /* JADX WARN: Type inference failed for: r11v19 */
            /* JADX WARN: Type inference failed for: r11v2, types: [java.io.InputStream] */
            /* JADX WARN: Type inference failed for: r11v20 */
            /* JADX WARN: Type inference failed for: r11v21 */
            /* JADX WARN: Type inference failed for: r11v23 */
            /* JADX WARN: Type inference failed for: r11v27, types: [com.octopus.ad.internal.b.f, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r11v28 */
            /* JADX WARN: Type inference failed for: r11v30 */
            /* JADX WARN: Type inference failed for: r11v31 */
            /* JADX WARN: Type inference failed for: r11v32 */
            /* JADX WARN: Type inference failed for: r11v33 */
            /* JADX WARN: Type inference failed for: r11v8 */
            /* JADX WARN: Type inference failed for: r12v0 */
            /* JADX WARN: Type inference failed for: r12v1 */
            /* JADX WARN: Type inference failed for: r12v2 */
            /* JADX WARN: Type inference failed for: r12v22 */
            /* JADX WARN: Type inference failed for: r12v23 */
            /* JADX WARN: Type inference failed for: r12v24 */
            /* JADX WARN: Type inference failed for: r12v3 */
            /* JADX WARN: Type inference failed for: r12v4 */
            /* JADX WARN: Type inference failed for: r24v0 */
            /* JADX WARN: Type inference failed for: r8v0 */
            /* JADX WARN: Type inference failed for: r8v1 */
            /* JADX WARN: Type inference failed for: r8v17 */
            /* JADX WARN: Type inference failed for: r8v2, types: [com.octopus.ad.internal.b.f, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r8v22 */
            /* JADX WARN: Type inference failed for: r8v6 */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() throws Throwable {
                Throwable th;
                HttpURLConnection httpURLConnectionM74698a;
                OutputStream outputStreamM74696a;
                ?? r11;
                ?? r12;
                ?? r122;
                InputStream inputStream;
                Throwable th2;
                C17230f c17230f;
                String str2 = str;
                boolean z2 = false;
                ?? r8 = 0;
                InputStream inputStream2 = null;
                C17230f c17230f2 = null;
                inputStream = null;
                inputStream = null;
                r8 = 0;
                InputStream inputStream3 = null;
                try {
                    try {
                        if (!"OctopusGroup".equals(C17225a.this.f63284d.m75180d())) {
                            str2 = str2 + "&v=1";
                        }
                        httpURLConnectionM74698a = C17225a.this.m74698a(new URL(str2));
                        try {
                            outputStreamM74696a = C17225a.this.m74696a(httpURLConnectionM74698a, bArr);
                            try {
                                httpURLConnectionM74698a.connect();
                                C17177f.m74453d("OctopusAd_Time", "连接服务器耗时" + (System.currentTimeMillis() - C17225a.this.f63288h));
                                C17225a.this.f63288h = System.currentTimeMillis();
                                C17225a.this.f63287g = httpURLConnectionM74698a.getResponseCode();
                                C17177f.m74453d("OctopusAd_Time", "获取状态码耗时" + (System.currentTimeMillis() - C17225a.this.f63288h));
                                C17225a.this.f63288h = System.currentTimeMillis();
                                C17225a c17225a = C17225a.this;
                                ?? r112 = c17225a.f63287g;
                                try {
                                    if (!c17225a.m74714b((int) r112)) {
                                        C17230f c17230f3 = C17225a.f63282c;
                                        C17225a.this.m74706a(false, "responseCode:" + C17225a.this.f63287g);
                                        r112 = c17230f3;
                                    } else if (httpURLConnectionM74698a.getContentLength() == 0) {
                                        C17238f.m75102e(C17238f.f63736e, C17238f.m75089a(C17080R.string.response_blank));
                                        C17230f c17230f4 = C17225a.f63282c;
                                        C17225a.this.m74706a(false, "response is empty");
                                        r112 = c17230f4;
                                    } else {
                                        InputStream inputStream4 = httpURLConnectionM74698a.getInputStream();
                                        try {
                                            C17177f.m74453d("OctopusAd_Time", "reqId: " + C17225a.this.f63285e);
                                            C17087c.u uVarM73735a = C17087c.u.m73735a(inputStream4, C17225a.this.f63284d.m75175c(), C17225a.this.f63285e, C17225a.this.f63284d.m75187h(), z);
                                            String strM73760c = "0";
                                            if (!z) {
                                                strM73760c = uVarM73735a.m73760c();
                                            }
                                            String str3 = strM73760c;
                                            String str4 = "isPreload_" + C17225a.this.f63284d.m75175c();
                                            if (uVarM73735a.m73766d()) {
                                                C17247o.m75138a(context, str4, Boolean.TRUE);
                                            } else {
                                                C17247o.m75146d(context, str4);
                                            }
                                            C17177f.m74453d("OctopusAd_Time", "解析响应参数耗时" + (System.currentTimeMillis() - C17225a.this.f63288h));
                                            C17225a.this.f63288h = System.currentTimeMillis();
                                            c17230f = new C17230f(uVarM73735a, C17225a.this.f63284d, C17225a.this.f63284d.m75196q(), C17225a.this.f63285e, str3);
                                            try {
                                                try {
                                                    C17177f.m74453d("OctopusAd_Time", "创建ServerResponse耗时" + (System.currentTimeMillis() - C17225a.this.f63288h));
                                                    try {
                                                        if (uVarM73735a.m73774g()) {
                                                            C17306q.m75560a().m75590d();
                                                        }
                                                        if (uVarM73735a.m73775h()) {
                                                            C17306q.m75560a().m75578a(c17230f.m74989ag());
                                                        }
                                                    } catch (Exception e) {
                                                        C17177f.m74453d("OctopusAd", "Catch An Exception: " + e.getMessage());
                                                    }
                                                    inputStream2 = inputStream4;
                                                    r112 = c17230f;
                                                    if (arrayList == null && countDownLatch != null) {
                                                        if (C17306q.m75560a().f64249d == 1 && r112 != 0 && r112 != C17225a.f63282c && !r112.m75012i().equals("204")) {
                                                            C17225a.this.m74725a(r112);
                                                        }
                                                        arrayList.add(r112);
                                                        countDownLatch.countDown();
                                                    } else if (!z) {
                                                        C17225a.this.m74725a(r112);
                                                    }
                                                    if (inputStream2 != null) {
                                                        inputStream2.close();
                                                    }
                                                    if (outputStreamM74696a != null) {
                                                        outputStreamM74696a.close();
                                                    }
                                                    httpURLConnectionM74698a.disconnect();
                                                } catch (Exception e2) {
                                                    e = e2;
                                                    inputStream3 = inputStream4;
                                                    r12 = c17230f;
                                                    try {
                                                        C17225a c17225a2 = C17225a.this;
                                                        if (e.getMessage() != null && e.getMessage().startsWith("Unable to resolve host")) {
                                                            z2 = true;
                                                        }
                                                        c17225a2.f63290j = z2;
                                                        C17177f.m74453d("OctopusAd_Time", "参数封装或广告请求报错" + e);
                                                        C17225a.this.f63288h = System.currentTimeMillis();
                                                        C17230f c17230f5 = C17225a.f63282c;
                                                        try {
                                                            C17225a.this.m74713b(e.toString());
                                                            if (arrayList == null && countDownLatch != null) {
                                                                if (C17306q.m75560a().f64249d == 1 && c17230f5 != null && c17230f5 != C17225a.f63282c && !c17230f5.m75012i().equals("204")) {
                                                                    C17225a.this.m74725a(c17230f5);
                                                                }
                                                                arrayList.add(c17230f5);
                                                                countDownLatch.countDown();
                                                            } else if (!z) {
                                                                C17225a.this.m74725a(c17230f5);
                                                            }
                                                            if (inputStream3 != null) {
                                                                inputStream3.close();
                                                            }
                                                            if (outputStreamM74696a != null) {
                                                                outputStreamM74696a.close();
                                                            }
                                                            if (httpURLConnectionM74698a == null) {
                                                                httpURLConnectionM74698a.disconnect();
                                                                return;
                                                            }
                                                            return;
                                                        } catch (Throwable th3) {
                                                            th2 = th3;
                                                            inputStream4 = inputStream3;
                                                            c17230f2 = c17230f5;
                                                            th = th2;
                                                            r8 = c17230f2;
                                                            r11 = inputStream4;
                                                            try {
                                                                if (arrayList == null) {
                                                                    if (!z) {
                                                                    }
                                                                }
                                                                if (r11 != 0) {
                                                                }
                                                                if (outputStreamM74696a != null) {
                                                                }
                                                                if (httpURLConnectionM74698a == null) {
                                                                }
                                                            } catch (Exception e3) {
                                                                C17177f.m74450a("OctopusAd", "An Exception Caught", e3);
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        inputStream = inputStream3;
                                                        r122 = r12;
                                                        r8 = r122;
                                                        r11 = inputStream;
                                                        if (arrayList == null) {
                                                        }
                                                        if (r11 != 0) {
                                                        }
                                                        if (outputStreamM74696a != null) {
                                                        }
                                                        if (httpURLConnectionM74698a == null) {
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                inputStream = inputStream4;
                                                r122 = c17230f;
                                                r8 = r122;
                                                r11 = inputStream;
                                                if (arrayList == null && countDownLatch != null) {
                                                    if (C17306q.m75560a().f64249d == 1 && r8 != 0 && r8 != C17225a.f63282c && !r8.m75012i().equals("204")) {
                                                        C17225a.this.m74725a(r8);
                                                    }
                                                    arrayList.add(r8);
                                                    countDownLatch.countDown();
                                                } else if (!z) {
                                                    C17225a.this.m74725a(r8);
                                                }
                                                if (r11 != 0) {
                                                    r11.close();
                                                }
                                                if (outputStreamM74696a != null) {
                                                    outputStreamM74696a.close();
                                                }
                                                if (httpURLConnectionM74698a == null) {
                                                    httpURLConnectionM74698a.disconnect();
                                                    throw th;
                                                }
                                                throw th;
                                            }
                                        } catch (Exception e4) {
                                            e = e4;
                                            c17230f = null;
                                        } catch (Throwable th6) {
                                            th2 = th6;
                                            th = th2;
                                            r8 = c17230f2;
                                            r11 = inputStream4;
                                            if (arrayList == null) {
                                            }
                                            if (r11 != 0) {
                                            }
                                            if (outputStreamM74696a != null) {
                                            }
                                            if (httpURLConnectionM74698a == null) {
                                            }
                                        }
                                    }
                                    if (arrayList == null) {
                                        if (!z) {
                                        }
                                    }
                                    if (inputStream2 != null) {
                                    }
                                    if (outputStreamM74696a != null) {
                                    }
                                    httpURLConnectionM74698a.disconnect();
                                } catch (Exception e5) {
                                    e = e5;
                                    r12 = r112;
                                } catch (Throwable th7) {
                                    th = th7;
                                    ?? r24 = r112;
                                    r11 = 0;
                                    r8 = r24;
                                    if (arrayList == null) {
                                    }
                                    if (r11 != 0) {
                                    }
                                    if (outputStreamM74696a != null) {
                                    }
                                    if (httpURLConnectionM74698a == null) {
                                    }
                                }
                            } catch (Exception e6) {
                                e = e6;
                                r12 = 0;
                            } catch (Throwable th8) {
                                th = th8;
                                r11 = 0;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            outputStreamM74696a = null;
                            r12 = outputStreamM74696a;
                            C17225a c17225a22 = C17225a.this;
                            if (e.getMessage() != null) {
                                z2 = true;
                            }
                            c17225a22.f63290j = z2;
                            C17177f.m74453d("OctopusAd_Time", "参数封装或广告请求报错" + e);
                            C17225a.this.f63288h = System.currentTimeMillis();
                            C17230f c17230f52 = C17225a.f63282c;
                            C17225a.this.m74713b(e.toString());
                            if (arrayList == null) {
                                if (!z) {
                                }
                            }
                            if (inputStream3 != null) {
                            }
                            if (outputStreamM74696a != null) {
                            }
                            if (httpURLConnectionM74698a == null) {
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            outputStreamM74696a = null;
                            r11 = outputStreamM74696a;
                            if (arrayList == null) {
                            }
                            if (r11 != 0) {
                            }
                            if (outputStreamM74696a != null) {
                            }
                            if (httpURLConnectionM74698a == null) {
                            }
                        }
                    } catch (Exception e8) {
                        C17177f.m74450a("OctopusAd", "An Exception Caught", e8);
                    }
                } catch (Exception e9) {
                    e = e9;
                    httpURLConnectionM74698a = null;
                    outputStreamM74696a = null;
                } catch (Throwable th10) {
                    th = th10;
                    httpURLConnectionM74698a = null;
                    outputStreamM74696a = null;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public HttpURLConnection m74698a(URL url) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(C17306q.f64214w);
        httpURLConnection.setReadTimeout(C17306q.f64215x);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod("POST");
        return httpURLConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public OutputStream m74696a(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        httpURLConnection.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, C17306q.m75560a().m75599m());
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        String strM75160a = C17252t.m75160a();
        if (!TextUtils.isEmpty(strM75160a)) {
            httpURLConnection.setRequestProperty("Cookie", strM75160a);
        }
        httpURLConnection.setRequestProperty("Connect-Length", Integer.toString(bArr.length));
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.flush();
        return outputStream;
    }

    /* JADX INFO: renamed from: a */
    public void m74725a(final C17230f c17230f) {
        if (this.f63292l) {
            return;
        }
        this.f63292l = true;
        ThreadUtils.runOnUIThread(new Runnable() { // from class: com.octopus.ad.internal.b.a.3
            @Override // java.lang.Runnable
            public void run() {
                if (c17230f == null || C17225a.this.f63284d == null) {
                    C17238f.m75095a(C17238f.f63736e, C17238f.m75089a(C17080R.string.no_response));
                    C17225a.this.m74699a(80100);
                    C17225a.this.m74706a(false, "80100 response is null");
                    return;
                }
                if (c17230f.m75025v()) {
                    int i = C17306q.m75560a().f64247b;
                    if (C17225a.this.f63290j || i == 0 || System.currentTimeMillis() - C17225a.this.f63289i > i) {
                        C17225a.this.m74699a(80003);
                        return;
                    }
                    Log.i("OctopusAd", "80003重试");
                    C17225a.this.f63284d.m75168a(C17248p.m75147a());
                    C17225a.this.f63286f = 1;
                    if (C17225a.this.f63291k) {
                        return;
                    }
                    C17225a.this.m74727a("");
                    return;
                }
                if (!"204".equals(c17230f.m75012i())) {
                    InterfaceC17286e interfaceC17286e = (InterfaceC17286e) C17225a.this.f63283b.get();
                    if (interfaceC17286e != null) {
                        C17225a.this.m74706a(true, "");
                        interfaceC17286e.mo74780a(c17230f);
                        return;
                    } else {
                        C17225a.this.m74699a(80100);
                        C17225a.this.m74706a(false, "80100 adRequestDelegate is null");
                        return;
                    }
                }
                C17225a.m74712b(c17230f);
                C17225a.this.m74699a(80100);
                C17225a.this.m74706a(false, "80100 response code is 204");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m74713b(String str) {
        C17253d c17253d = this.f63284d;
        if (c17253d != null) {
            C17304o.m75556a(new C17301l("TIMEOUT", c17253d.m75175c(), this.f63284d.m75183e(), System.currentTimeMillis() - this.f63284d.m75187h(), "80003 " + str));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m74712b(C17230f c17230f) {
        if (c17230f != null) {
            m74705a(c17230f.m75009f(), false);
            String strM75010g = c17230f.m75010g();
            if (TextUtils.isEmpty(strM75010g)) {
                return;
            }
            for (String str : strM75010g.split(SymbolExpUtil.SYMBOL_COMMA)) {
                m74705a(str, false);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m74705a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Context contextM75598l = C17306q.m75560a().m75598l();
        a aVarM73422a = new AdRequest.Builder().build().m73422a();
        C17293g c17293g = new C17293g(contextM75598l, new FrameLayout(contextM75598l), "");
        c17293g.setAdSlotId(str);
        c17293g.setIsS2SBoost(z);
        c17293g.setIsBoost(true);
        c17293g.mo75435a(aVarM73422a);
        c17293g.m75442c(true);
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.b.a$a */
    /* JADX INFO: compiled from: AdRequestImpl.java */
    public static final class a {

        /* JADX INFO: renamed from: d */
        private Date f63311d;

        /* JADX INFO: renamed from: e */
        private String f63312e;

        /* JADX INFO: renamed from: h */
        private String f63315h;

        /* JADX INFO: renamed from: j */
        private boolean f63317j;

        /* JADX INFO: renamed from: a */
        private final HashSet<String> f63308a = new HashSet<>();

        /* JADX INFO: renamed from: b */
        private final Bundle f63309b = new Bundle();

        /* JADX INFO: renamed from: c */
        private final HashSet<String> f63310c = new HashSet<>();

        /* JADX INFO: renamed from: f */
        private int f63313f = -1;

        /* JADX INFO: renamed from: g */
        private boolean f63314g = false;

        /* JADX INFO: renamed from: i */
        private int f63316i = -1;

        /* JADX INFO: renamed from: a */
        public void m74730a(String str) {
            this.f63308a.add(str);
        }

        /* JADX INFO: renamed from: a */
        public void m74729a(Class<? extends Object> cls, Bundle bundle) {
            this.f63309b.putBundle(cls.getName(), bundle);
        }

        /* JADX INFO: renamed from: b */
        public void m74733b(String str) {
            this.f63310c.add(str);
        }

        /* JADX INFO: renamed from: a */
        public void m74731a(Date date) {
            this.f63311d = date;
        }

        /* JADX INFO: renamed from: c */
        public void m74735c(String str) {
            this.f63312e = str;
        }

        /* JADX INFO: renamed from: a */
        public void m74728a(int i) {
            this.f63313f = i;
        }

        /* JADX INFO: renamed from: d */
        public void m74736d(String str) {
            this.f63315h = str;
        }

        /* JADX INFO: renamed from: a */
        public void m74732a(boolean z) {
            this.f63316i = z ? 1 : 0;
        }

        /* JADX INFO: renamed from: b */
        public void m74734b(boolean z) {
            this.f63317j = z;
        }
    }
}
