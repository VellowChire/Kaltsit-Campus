package com.ubix.ssp.p1504ad.p1509e.p1531v;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.ubix.ssp.p1504ad.p1508d.C23158b;
import com.ubix.ssp.p1504ad.p1509e.p1510n.C23183b;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23220k;
import com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a;
import com.ubix.ssp.p1504ad.p1509e.p1525s.C23237d;
import com.ubix.ssp.p1504ad.p1509e.p1525s.C23240g;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a.C23241a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.f */
/* JADX INFO: loaded from: classes7.dex */
public class C23315f {

    /* JADX INFO: renamed from: a */
    private static volatile boolean f72807a = false;

    /* JADX INFO: renamed from: b */
    private static Timer f72808b = null;

    /* JADX INFO: renamed from: c */
    private static TimerTask f72809c = null;

    /* JADX INFO: renamed from: d */
    private static volatile boolean f72810d = false;

    /* JADX INFO: renamed from: e */
    private static boolean f72811e = false;

    /* JADX INFO: renamed from: f */
    private HashMap<String, String> f72812f;

    /* JADX INFO: renamed from: g */
    private boolean f72813g;

    /* JADX INFO: renamed from: h */
    volatile boolean f72814h = false;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.f$a */
    public class a implements AbstractViewOnClickListenerC23267f.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ j f72815a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ l f72816b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C23241a f72817c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f72818d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ k f72819e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ i f72820f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ String f72821g;

        public a(j jVar, l lVar, C23241a c23241a, int i, k kVar, i iVar, String str) {
            this.f72815a = jVar;
            this.f72816b = lVar;
            this.f72817c = c23241a;
            this.f72818d = i;
            this.f72819e = kVar;
            this.f72820f = iVar;
            this.f72821g = str;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78769a() {
            C23241a c23241a = this.f72817c;
            if (c23241a == null || c23241a.ubixCreative == null) {
                return;
            }
            C23315f.m80071a(C23312c.m79971a(), this.f72817c.ubixCreative.ubixPrivacyLink, 0, this.f72821g, null);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78770a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
            k kVar = this.f72819e;
            if (kVar != null) {
                kVar.mo78783a();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78771a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f, HashMap<String, String> map) {
            l lVar = this.f72816b;
            if (lVar == null || lVar.mo78784a()) {
                C23315f.m80076b(this.f72817c, this.f72818d);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: b */
        public void mo78772b() {
            C23241a c23241a = this.f72817c;
            if (c23241a == null || c23241a.ubixCreative == null) {
                return;
            }
            C23315f.m80071a(C23312c.m79971a(), this.f72817c.ubixCreative.ubixIntroduceLink, 0, this.f72821g, null);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: b */
        public void mo78773b(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
            i iVar = this.f72820f;
            if (iVar != null) {
                iVar.mo78785a();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: c */
        public void mo78774c() {
            C23241a c23241a = this.f72817c;
            if (c23241a == null || c23241a.ubixCreative == null) {
                return;
            }
            C23315f.m80071a(C23312c.m79971a(), this.f72817c.ubixCreative.ubixPermissionLink, 0, this.f72821g, null);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: c */
        public void mo78775c(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
            j jVar = this.f72815a;
            if (jVar != null) {
                jVar.mo78782a(abstractViewOnClickListenerC23267f);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.f$b */
    public class b implements AbstractViewOnClickListenerC23267f.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ j f72823a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ l f72824b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C23241a f72825c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f72826d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ k f72827e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ i f72828f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ String f72829g;

        public b(j jVar, l lVar, C23241a c23241a, int i, k kVar, i iVar, String str) {
            this.f72823a = jVar;
            this.f72824b = lVar;
            this.f72825c = c23241a;
            this.f72826d = i;
            this.f72827e = kVar;
            this.f72828f = iVar;
            this.f72829g = str;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78769a() {
            C23241a c23241a = this.f72825c;
            if (c23241a == null || c23241a.ubixCreative == null) {
                return;
            }
            C23315f.m80071a(C23312c.m79971a(), this.f72825c.ubixCreative.ubixPrivacyLink, 0, this.f72829g, null);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78770a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
            k kVar = this.f72827e;
            if (kVar != null) {
                kVar.mo78783a();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: a */
        public void mo78771a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f, HashMap<String, String> map) {
            l lVar = this.f72824b;
            if (lVar == null || lVar.mo78784a()) {
                C23315f.m80076b(this.f72825c, this.f72826d);
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: b */
        public void mo78772b() {
            C23241a c23241a = this.f72825c;
            if (c23241a == null || c23241a.ubixCreative == null) {
                return;
            }
            C23315f.m80071a(C23312c.m79971a(), this.f72825c.ubixCreative.ubixIntroduceLink, 0, this.f72829g, null);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: b */
        public void mo78773b(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
            i iVar = this.f72828f;
            if (iVar != null) {
                iVar.mo78785a();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: c */
        public void mo78774c() {
            C23241a c23241a = this.f72825c;
            if (c23241a == null || c23241a.ubixCreative == null) {
                return;
            }
            C23315f.m80071a(C23312c.m79971a(), this.f72825c.ubixCreative.ubixPermissionLink, 0, this.f72829g, null);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f.a
        /* JADX INFO: renamed from: c */
        public void mo78775c(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f) {
            j jVar = this.f72823a;
            if (jVar != null) {
                jVar.mo78782a(abstractViewOnClickListenerC23267f);
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.f$c */
    public static class c extends AbstractC23234a.e {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23241a f72831b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f72832c;

        public c(C23241a c23241a, int i) {
            this.f72831b = c23241a;
            this.f72832c = i;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a
        /* JADX INFO: renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public void mo78709a(String str) {
            try {
                C23329t.m80216b("testUrl-onResponse:  " + str);
                JSONObject jSONObject = new JSONObject(str);
                C23183b.m79260b().mo79267a(C23312c.m80008e(), jSONObject.getJSONObject("data").getString("clickid"), jSONObject.getJSONObject("data").getString("dstlink"), this.f72831b, this.f72832c);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1525s.AbstractC23234a
        /* JADX INFO: renamed from: b */
        public void mo78721b(C23237d c23237d) {
            C23329t.m80216b("launchSDK onFailure " + c23237d.f72544e);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.f$d */
    public static class d implements C23312c.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23241a f72833a;

        public d(C23241a c23241a) {
            this.f72833a = c23241a;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c.f
        /* JADX INFO: renamed from: a */
        public void mo80040a(int i, int i2) {
            try {
                HashMap<String, String> map = new HashMap<>();
                map.put("__U_TB_CHECK__", i + "");
                if (i == 0) {
                    C23220k.m79541a(C23312c.m80008e()).m79560a(this.f72833a.ubixCreative, map, 405);
                } else {
                    C23220k.m79541a(C23312c.m80008e()).m79560a(this.f72833a.ubixCreative, map, 406);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.f$e */
    public class e implements C23313d.f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23313d f72834a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23241a.a f72835b;

        public e(C23313d c23313d, C23241a.a aVar) {
            this.f72834a = c23313d;
            this.f72835b = aVar;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.f
        /* JADX INFO: renamed from: a */
        public void mo78764a() {
            C23315f.this.f72814h = true;
            this.f72834a.m80058c();
            C23329t.m80217b("new deeplink 目标app已安装 ", "调起成功");
            C23220k.m79541a(C23312c.m80008e()).m79560a(this.f72835b, C23315f.this.f72812f, 403);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.f
        /* JADX INFO: renamed from: b */
        public void mo78765b() {
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.f$f */
    public class f implements C23313d.d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23313d f72837a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23241a.a f72838b;

        public f(C23313d c23313d, C23241a.a aVar) {
            this.f72837a = c23313d;
            this.f72838b = aVar;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.d
        /* JADX INFO: renamed from: a */
        public void mo78758a(int i) {
            C23329t.m80217b("new deeplink 目标app已安装 ", "调起失败onDenied");
            C23315f.this.f72814h = true;
            this.f72837a.m80058c();
            C23220k.m79541a(C23312c.m80008e()).m79560a(this.f72838b, C23315f.this.f72812f, 404);
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1531v.C23313d.d
        /* JADX INFO: renamed from: b */
        public void mo78759b(int i) {
            C23329t.m80217b("new deeplink 目标app已安装 ", "调起成功 onAllowed");
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.f$g */
    public class g extends TimerTask {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C23241a.a f72840a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23313d f72841b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Timer f72842c;

        public g(C23241a.a aVar, C23313d c23313d, Timer timer) {
            this.f72840a = aVar;
            this.f72841b = c23313d;
            this.f72842c = timer;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                if (!C23315f.this.f72814h) {
                    C23329t.m80217b("new deeplink 目标app已安装 ", "但是调起失败");
                    C23220k.m79541a(C23312c.m80008e()).m79560a(this.f72840a, C23315f.this.f72812f, 404);
                    C23313d c23313d = this.f72841b;
                    if (c23313d != null) {
                        c23313d.m80058c();
                    }
                }
                boolean unused = C23315f.f72811e = true;
                Timer timer = this.f72842c;
                if (timer != null) {
                    timer.cancel();
                }
                cancel();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.f$h */
    public class h extends TimerTask {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int[] f72844a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C23241a.a f72845b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Timer f72846c;

        public h(int[] iArr, C23241a.a aVar, Timer timer) {
            this.f72844a = iArr;
            this.f72845b = aVar;
            this.f72846c = timer;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                boolean zM80039z = C23312c.m80039z();
                int[] iArr = this.f72844a;
                int i = iArr[0];
                if (i > 100) {
                    if (zM80039z) {
                        C23329t.m80217b("deeplink 目标app已安装 ", "但是调起失败" + this.f72844a[0]);
                        C23220k.m79541a(C23312c.m80008e()).m79560a(this.f72845b, C23315f.this.f72812f, 404);
                    } else {
                        C23220k.m79541a(C23312c.m80008e()).m79560a(this.f72845b, C23315f.this.f72812f, 403);
                    }
                    boolean unused = C23315f.f72811e = true;
                    Timer timer = this.f72846c;
                    if (timer != null) {
                        timer.cancel();
                    }
                    cancel();
                    return;
                }
                iArr[0] = i + 1;
                if (zM80039z) {
                    return;
                }
                if (!C23315f.f72807a) {
                    boolean unused2 = C23315f.f72807a = true;
                    C23220k.m79541a(C23312c.m80008e()).m79560a(this.f72845b, C23315f.this.f72812f, 403);
                }
                Timer timer2 = this.f72846c;
                if (timer2 != null) {
                    timer2.cancel();
                }
                cancel();
                if (C23315f.f72808b != null) {
                    C23315f.f72808b.cancel();
                }
                if (C23315f.f72809c != null) {
                    C23315f.f72809c.cancel();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.f$i */
    public interface i {
        /* JADX INFO: renamed from: a */
        void mo78785a();
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.f$j */
    public interface j {
        /* JADX INFO: renamed from: a */
        void mo78782a(AbstractViewOnClickListenerC23267f abstractViewOnClickListenerC23267f);
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.f$k */
    public interface k {
        /* JADX INFO: renamed from: a */
        void mo78783a();
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.f$l */
    public interface l {
        /* JADX INFO: renamed from: a */
        boolean mo78784a();
    }

    public C23315f(HashMap<String, String> map) {
        this.f72812f = new HashMap<>();
        this.f72812f = map;
        if (map == null || !map.containsKey("__NO_CLICK_CONFIRM_KEY__")) {
            return;
        }
        this.f72813g = Boolean.parseBoolean(map.get("__NO_CLICK_CONFIRM_KEY__"));
    }

    /* JADX INFO: renamed from: a */
    public static String m80063a(C23241a.b bVar) {
        if (bVar == null || !bVar.ubixReswitch) {
            return null;
        }
        return bVar.ubixRepkg;
    }

    /* JADX INFO: renamed from: a */
    private void m80065a(C23241a.a aVar) {
        if (f72810d) {
            return;
        }
        f72810d = true;
        Timer timer = new Timer();
        timer.schedule(new h(new int[]{0}, aVar, timer), 100L, 50L);
    }

    /* JADX INFO: renamed from: a */
    private void m80066a(C23241a.a aVar, int i2) {
        if (f72810d) {
            return;
        }
        f72810d = true;
        Timer timer = new Timer();
        C23313d c23313d = new C23313d(C23312c.m79971a());
        c23313d.m80057a(new e(c23313d, aVar));
        if (i2 == 2) {
            c23313d.m80055a(new f(c23313d, aVar));
        }
        timer.schedule(new g(aVar, c23313d, timer), 5000L);
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    public static void m80067a(C23241a c23241a, int i2) {
        C23240g.m79644b().m79649a(c23241a.ubixCreative.ubixTargetUrl, (Map<String, String>) null, new c(c23241a, i2));
    }

    /* JADX INFO: renamed from: a */
    private static void m80068a(C23241a c23241a, boolean z) {
        if (z && c23241a.ubixAdProjectId.equals("121")) {
            C23312c.m79985a(new d(c23241a));
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m80070a(Context context, C23241a.a aVar) {
        C23329t.m80217b("adClickAction: ", "小程序调起类广告 ");
        return C23332w.m80239a(context.getApplicationContext(), aVar.ubixMp);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m80071a(Context context, String str, int i2, String str2, C23241a c23241a) {
        return m80072a(context, str, i2, str2, c23241a, false);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m80072a(Context context, String str, int i2, String str2, C23241a c23241a, boolean z) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(context.getPackageName(), "com.ubix.ssp.open.comm.UBiXWebViewActivity"));
            intent.putExtra("webUrl", str);
            intent.putExtra("adType", i2 + "");
            intent.putExtra("slotId", str2);
            if (c23241a != null) {
                intent.putExtra("ubixAdBytes", AbstractC23259f.toByteArray(c23241a));
                if (m80063a(c23241a.ubixStrategy) != null) {
                    intent.putExtra("replacePkg", m80063a(c23241a.ubixStrategy));
                }
                C23241a.b bVar = c23241a.ubixStrategy;
                if (bVar != null) {
                    intent.putExtra("removePkg", bVar.ubixRmpkg);
                }
            }
            if (z) {
                ((Activity) context).startActivityForResult(intent, 866);
            } else {
                intent.addFlags(268435456);
                context.startActivity(intent);
            }
            if (c23241a == null) {
                return true;
            }
            C23220k.m79541a(context).m79559a(c23241a.ubixCreative, 102);
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m80075b(C23241a c23241a) {
        C23241a.a aVar;
        C23241a.a.h hVar;
        return (c23241a == null || (aVar = c23241a.ubixCreative) == null || (hVar = aVar.ubixSuperIntents) == null || TextUtils.isEmpty(hVar.ubixClassName) || TextUtils.isEmpty(c23241a.ubixCreative.ubixSuperIntents.ubixPackageName)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m80076b(C23241a c23241a, int i2) {
        try {
            if (!C23312c.m80013g(C23312c.m80008e())) {
                Toast.makeText(C23312c.m80008e(), "下载失败", 0).show();
                return false;
            }
            C23241a.a aVar = c23241a.ubixCreative;
            C23329t.m80217b("adClickAction: ", " downloadApp " + aVar.ubixDownloadUrl + " getTargetUrl" + aVar.ubixTargetUrl);
            if (!TextUtils.isEmpty(aVar.ubixDownloadUrl)) {
                C23183b.m79260b().mo79267a(C23312c.m80008e(), aVar.ubixAppName, aVar.ubixDownloadUrl, c23241a, i2);
                return true;
            }
            if (aVar.ubixTargetUrlType != 1) {
                return false;
            }
            m80067a(c23241a, i2);
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m80079c(C23241a c23241a) {
        try {
            C23241a.a.h hVar = c23241a.ubixCreative.ubixSuperIntents;
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(805339136);
            intent.setComponent(new ComponentName(hVar.ubixPackageName, hVar.ubixClassName));
            intent.setData(Uri.parse(c23241a.ubixCreative.ubixDeeplinkUrl));
            C23241a.a.c[] cVarArr = hVar.ubixIntentExtra;
            if (cVarArr != null && cVarArr.length > 0) {
                for (C23241a.a.c cVar : cVarArr) {
                    if (!TextUtils.isEmpty(cVar.ubixKey)) {
                        String str = cVar.ubixKey;
                        int i2 = cVar.ubixType;
                        if (i2 == 0) {
                            intent.putExtra(str, cVar.ubixValue);
                        } else if (i2 == 1) {
                            intent.putExtra(str, Integer.parseInt(cVar.ubixValue));
                        } else if (i2 == 2) {
                            try {
                                intent.putExtra(str, Boolean.parseBoolean(cVar.ubixValue));
                            } catch (Exception unused) {
                            }
                        }
                    }
                }
            }
            C23312c.m80008e().startActivity(intent);
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    private int m80080d(C23241a c23241a) {
        if (m80075b(c23241a)) {
            return !m80079c(c23241a) ? 23 : 22;
        }
        return 21;
    }

    /* JADX INFO: renamed from: a */
    public int m80081a(C23241a c23241a, int i2, String str, int i3, int i4, j jVar, k kVar, l lVar, i iVar) {
        C23241a.a aVar;
        int i5;
        String str2;
        boolean zM80070a = false;
        try {
            f72810d = false;
            f72807a = false;
            f72811e = false;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (c23241a != null && (aVar = c23241a.ubixCreative) != null) {
            if (!TextUtils.isEmpty(aVar.ubixDeeplinkUrl)) {
                int iM80080d = m80080d(c23241a);
                if (iM80080d != 21) {
                    return iM80080d;
                }
                zM80070a = m80082a(c23241a);
                if (zM80070a) {
                    return 2;
                }
            }
            if (aVar.ubixMp != null && (zM80070a = m80070a(C23312c.m80008e(), aVar)) && zM80070a) {
                return 5;
            }
            if (!TextUtils.isEmpty(aVar.ubixDownloadUrl)) {
                if (aVar.ubixTargetUrlType == 1) {
                    if (C23312c.m79990a(aVar.ubixPackageName, C23312c.m79981a(c23241a.ubixStrategy))) {
                        C23220k.m79541a(C23312c.m80008e()).m79560a(aVar, this.f72812f, 401);
                        C23220k.m79541a(C23312c.m80008e()).m79560a(aVar, this.f72812f, 307);
                        zM80070a = true;
                    }
                    if (zM80070a) {
                        return 2;
                    }
                }
                boolean zM80076b = zM80070a;
                HashMap<String, String> map = this.f72812f;
                if (map != null && map.containsKey("__NO_CLICK_CONFIRM_KEY__")) {
                    this.f72813g = Boolean.parseBoolean(this.f72812f.get("__NO_CLICK_CONFIRM_KEY__"));
                }
                if (C23158b.f71793l != 1 || this.f72813g) {
                    zM80076b = m80076b(c23241a, i4);
                } else {
                    Bundle bundle = new Bundle();
                    bundle.putInt("TYPE", 2);
                    try {
                        String str3 = aVar.ubixAppName;
                        String str4 = aVar.ubixDownAppVersion;
                        String str5 = aVar.ubixAppPublisher;
                        String str6 = aVar.ubixPermissionLink;
                        String str7 = aVar.ubixIntroduceLink;
                        String str8 = aVar.ubixPrivacyLink;
                        String str9 = aVar.ubixAppLcpNumber;
                        String str10 = aVar.ubixAppSuitableAge;
                        long j2 = aVar.ubixAppSize;
                        boolean zM79991a = C23312c.m79991a(str3, str4, str5, str6, str8, str7);
                        bundle.putBoolean("IS_DOWNLOAD", zM79991a);
                        bundle.putString("ICON_URL", aVar.ubixIcon);
                        if (zM79991a) {
                            bundle.putString("DOWNLOAD_APP_NAME", str3);
                            bundle.putString("DOWNLOAD_APP_PUBLISHER", str5);
                            bundle.putString("DOWNLOAD_APP_VERSION", str4);
                            bundle.putLong("DOWNLOAD_APP_SIZE", j2);
                            bundle.putString("DOWNLOAD_APP_LCP_NUMBER", str9);
                            bundle.putString("DOWNLOAD_APP_SUITABLE_AGE", str10);
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    if (i3 == 1) {
                        C23312c.m79988a(C23312c.m80008e(), bundle, new a(jVar, lVar, c23241a, i4, kVar, iVar, str));
                    } else {
                        C23312c.m79997b(C23312c.m79971a(), bundle, new b(jVar, lVar, c23241a, i4, kVar, iVar, str));
                    }
                    if (!TextUtils.isEmpty(aVar.ubixDownloadUrl)) {
                        return 6;
                    }
                }
                if (zM80076b) {
                    return 4;
                }
            }
            if (TextUtils.isEmpty(aVar.ubixTargetUrl)) {
                i5 = i2;
                str2 = str;
                C23329t.m80216b("clicked methods all failed ");
            } else {
                i5 = i2;
                str2 = str;
                if (m80071a(C23312c.m80008e(), aVar.ubixTargetUrl, i5, str2, c23241a)) {
                    return 3;
                }
            }
            if (m80071a(C23312c.m80008e(), aVar.ubixTargetUrl, i5, str2, c23241a)) {
                return 3;
            }
            return 1;
        }
        C23329t.m80216b("click ad is null");
        return 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0078  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m80082a(C23241a c23241a) {
        C23241a.a aVar;
        int iOptInt;
        if (c23241a != null && (aVar = c23241a.ubixCreative) != null) {
            String str = aVar.ubixDeeplinkUrl;
            if (!TextUtils.isEmpty(str)) {
                try {
                    String strM79981a = C23312c.m79981a(c23241a.ubixStrategy);
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                    if (!TextUtils.isEmpty(strM79981a)) {
                        intent.putExtra("android.intent.extra.REFERRER", Uri.parse("android-app://" + strM79981a));
                    }
                    intent.addFlags(805339136);
                    C23312c.m80008e().startActivity(intent);
                    C23241a.b bVar = c23241a.ubixStrategy;
                    if (bVar == null || TextUtils.isEmpty(bVar.ubixExt)) {
                        iOptInt = 0;
                    } else {
                        try {
                            JSONObject jSONObject = new JSONObject(c23241a.ubixStrategy.ubixExt);
                            if (jSONObject.has("dp_detect_type")) {
                                iOptInt = jSONObject.optInt("dp_detect_type");
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    if (iOptInt == 0) {
                        m80065a(aVar);
                    } else {
                        m80066a(aVar, iOptInt);
                    }
                    try {
                        m80068a(c23241a, "true".equals(this.f72812f.get("__SHOULD_CHECK__")));
                    } catch (Exception unused) {
                    }
                    C23329t.m80217b("打开deeplink  ", "安装该APP ");
                    C23220k.m79541a(C23312c.m80008e()).m79560a(aVar, this.f72812f, 401);
                    if (C23312c.m80014g("com.tencent.mm") && !TextUtils.isEmpty(str) && str.startsWith("weixin://")) {
                        f72810d = true;
                        C23220k.m79541a(C23312c.m80008e()).m79560a(aVar, this.f72812f, 403);
                    }
                    C23329t.m80217b("打开deeplink  ", "installed " + f72807a + " getTargetUrl: " + str);
                    return true;
                } catch (Exception unused2) {
                    C23329t.m80221d("打开deeplink  ", "没有安装该APP ");
                    C23220k.m79541a(C23312c.m80008e()).m79560a(aVar, this.f72812f, 402);
                }
            }
        }
        return false;
    }
}
