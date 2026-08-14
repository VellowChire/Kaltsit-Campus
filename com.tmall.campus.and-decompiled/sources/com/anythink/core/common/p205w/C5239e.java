package com.anythink.core.common.p205w;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATCustomLoadListener;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.C4520a;
import com.anythink.core.common.C4543c;
import com.anythink.core.common.C5125t;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4571u;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4644bp;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4653by;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4668j;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4674p;
import com.anythink.core.common.p180o.C5065e;
import com.anythink.core.common.p190t.C5129d;
import com.anythink.core.common.p190t.InterfaceRunnableC5127b;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5178ai;
import com.anythink.core.common.p202v.C5192f;
import com.anythink.core.common.p202v.C5197k;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5206t;
import com.anythink.core.common.p202v.p204b.C5182a;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p102a.C4439a;
import com.anythink.core.p109c.p112c.C4511c;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.anythink.core.p215e.C5273l;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.w.e */
/* JADX INFO: loaded from: classes2.dex */
public class C5239e {

    /* JADX INFO: renamed from: a */
    public static final String f17957a = "e";

    /* JADX INFO: renamed from: b */
    String f17958b;

    /* JADX INFO: renamed from: c */
    C4652bx f17959c;

    /* JADX INFO: renamed from: d */
    C4672n f17960d;

    /* JADX INFO: renamed from: e */
    String f17961e;

    /* JADX INFO: renamed from: f */
    int f17962f;

    /* JADX INFO: renamed from: g */
    ATBaseAdAdapter f17963g;

    /* JADX INFO: renamed from: h */
    InterfaceC5237c f17964h;

    /* JADX INFO: renamed from: i */
    boolean f17965i;

    /* JADX INFO: renamed from: j */
    boolean f17966j;

    /* JADX INFO: renamed from: k */
    long f17967k;

    /* JADX INFO: renamed from: l */
    long f17968l;

    /* JADX INFO: renamed from: m */
    InterfaceRunnableC5127b f17969m;

    /* JADX INFO: renamed from: n */
    InterfaceRunnableC5127b f17970n;

    /* JADX INFO: renamed from: o */
    C5238d f17971o;

    /* JADX INFO: renamed from: p */
    Boolean f17972p;

    /* JADX INFO: renamed from: q */
    int f17973q;

    /* JADX INFO: renamed from: r */
    String f17974r;

    /* JADX INFO: renamed from: s */
    boolean f17975s;

    public C5239e(C4652bx c4652bx, int i) {
        this.f17959c = c4652bx;
        this.f17973q = i;
        this.f17961e = c4652bx.m9576G();
        this.f17974r = this.f17961e + "_" + hashCode();
    }

    /* JADX INFO: renamed from: a */
    public final String m14846a() {
        return this.f17974r;
    }

    /* JADX INFO: renamed from: a */
    public final void m14850a(C5238d c5238d) {
        this.f17971o = c5238d;
        this.f17958b = c5238d.f17951d;
        this.f17960d = c5238d.f17955h;
        this.f17962f = c5238d.f17954g;
    }

    /* JADX INFO: renamed from: a */
    public final void m14849a(InterfaceC5237c interfaceC5237c) {
        this.f17964h = interfaceC5237c;
    }

    /* JADX INFO: renamed from: a */
    public final void m14848a(C4652bx c4652bx) {
        boolean z;
        C4655c c4655cM10037a;
        BaseAd baseAdM7642b;
        ATBaseAdAdapter aTBaseAdAdapterM7641a;
        C4674p c4674pM14715a;
        String strM10363b;
        String strM10361a;
        List<C4655c> listM7796a;
        boolean z2 = true;
        this.f17975s = true;
        C4605ad c4605adM9612Y = this.f17959c.m9612Y();
        if (c4605adM9612Y != null && c4605adM9612Y.m8874o()) {
            if (this.f17964h != null) {
                C5228b c5228b = new C5228b();
                c5228b.f17931c = 0;
                c5228b.f17933e = 0L;
                c5228b.f17932d = ErrorCode.getErrorCode(ErrorCode.biddingResultHasShow, "", "Bidding result has been used");
                c5228b.f17936h = 1;
                m14847a((ATBaseAdAdapter) null, c5228b);
                return;
            }
            return;
        }
        if (this.f17959c.m9827w() && this.f17959c.m9612Y() != null && !TextUtils.isEmpty(this.f17971o.f17950c)) {
            this.f17959c.m9612Y().m8860b(this.f17971o.f17950c);
        }
        C4653by c4653byM7792a = C4520a.m7776a().m7792a(this.f17958b, this.f17959c);
        if (c4653byM7792a != null) {
            C4668j c4668jM9836a = c4653byM7792a.m9836a(this.f17959c.m9612Y());
            int iM10040d = c4668jM9836a.m10040d();
            if (this.f17959c.m9823v() == 1) {
                c4655cM10037a = c4668jM9836a.m10041e();
            } else {
                c4655cM10037a = c4668jM9836a.m10037a();
            }
            if (c4655cM10037a != null && ((listM7796a = C4520a.m7776a().m7796a(this.f17958b)) == null || !listM7796a.contains(c4655cM10037a))) {
                C5160f.m14180b("adsource upstatus error", "cache no found in list", C4569s.m8182b().m8338r());
                c4655cM10037a = null;
            }
            z = this.f17959c.m9823v() != 1 ? !(!c4668jM9836a.m10039c() || c4655cM10037a == null || (C5197k.m14479a(this.f17959c, c4652bx) < 0 && iM10040d < this.f17959c.m9641aG())) : c4655cM10037a != null;
        } else {
            z = false;
            c4655cM10037a = null;
        }
        if (z) {
            InterfaceC5237c interfaceC5237c = this.f17964h;
            if (interfaceC5237c != null) {
                interfaceC5237c.mo8725a(c4655cM10037a.m9859e().getTrackingInfo(), c4655cM10037a.m9859e());
            }
            m14822a(c4655cM10037a.m9859e(), this.f17959c, c4655cM10037a);
            return;
        }
        if (c4605adM9612Y == null || !c4605adM9612Y.f12470t) {
            z2 = false;
            baseAdM7642b = null;
            aTBaseAdAdapterM7641a = null;
        } else {
            C4511c c4511c = c4605adM9612Y.f12469s;
            if (c4511c != null) {
                aTBaseAdAdapterM7641a = c4511c.m7641a();
                baseAdM7642b = c4511c.m7642b();
            } else {
                baseAdM7642b = null;
                aTBaseAdAdapterM7641a = null;
            }
            c4605adM9612Y.f12469s = null;
        }
        if (aTBaseAdAdapterM7641a != null || z2) {
            c4674pM14715a = null;
        } else {
            c4674pM14715a = C5206t.m14715a(this.f17959c);
            aTBaseAdAdapterM7641a = c4674pM14715a != null ? c4674pM14715a.f13479a : null;
        }
        if (aTBaseAdAdapterM7641a == null) {
            if (this.f17964h != null) {
                C5228b c5228b2 = new C5228b();
                c5228b2.f17931c = 0;
                c5228b2.f17933e = z2 ? this.f17959c.m9828x() : 0L;
                if (z2) {
                    strM10363b = "";
                } else {
                    strM10363b = this.f17959c.m9820u() + " does not exist!";
                }
                if (c4674pM14715a != null) {
                    strM10363b = c4674pM14715a.m10363b(strM10363b);
                    strM10361a = c4674pM14715a.m10361a();
                } else {
                    strM10361a = null;
                }
                if (TextUtils.isEmpty(strM10361a)) {
                    c5228b2.f17932d = ErrorCode.getErrorCode(z2 ? ErrorCode.c2sBiddingCacheError : ErrorCode.adapterNotExistError, "", strM10363b);
                } else {
                    if (strM10361a.equals(ErrorCode.adapterBridgeVersionError)) {
                        c5228b2.f17931c = 39;
                    }
                    c5228b2.f17932d = ErrorCode.getErrorCode(strM10361a, "", strM10363b);
                }
                m14847a((ATBaseAdAdapter) null, c5228b2);
                return;
            }
            return;
        }
        C4672n c4672nM14330a = C5177ah.m14330a(aTBaseAdAdapterM7641a, this.f17960d, this.f17959c);
        this.f17960d = c4672nM14330a;
        c4672nM14330a.m10306m(C5178ai.m14347a(this.f17959c, (ATBaseAdAdapter) null));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f17967k = jElapsedRealtime;
        this.f17960d.m10181a(jElapsedRealtime);
        try {
            if (baseAdM7642b != null) {
                this.f17960d.m10193a(baseAdM7642b.getNetworkInfoMap());
            } else {
                this.f17960d.m10193a(aTBaseAdAdapterM7641a.getInternalNetworkInfoMap());
            }
        } catch (Exception unused) {
        }
        InterfaceC5237c interfaceC5237c2 = this.f17964h;
        if (interfaceC5237c2 != null) {
            interfaceC5237c2.mo8723a(aTBaseAdAdapterM7641a, String.valueOf(this.f17971o.f17952e.m15668ao()));
        }
        InterfaceC5237c interfaceC5237c3 = this.f17964h;
        if (interfaceC5237c3 != null) {
            interfaceC5237c3.mo8724a(this.f17960d);
        }
        long jM9592O = this.f17959c.m9592O();
        if (jM9592O != -1) {
            this.f17969m = m14839n();
            C5129d.m13894a().mo13889a(this.f17969m, jM9592O, false);
        }
        long jM9570D = this.f17959c.m9570D();
        if (jM9570D != -1) {
            this.f17970n = m14839n();
            C5129d.m13894a().mo13889a(this.f17970n, jM9570D, false);
        }
        Context context = this.f17971o.f17949b.get();
        if (context != null && (context instanceof Activity)) {
            aTBaseAdAdapterM7641a.refreshActivityContext((Activity) context);
        }
        if (z2) {
            InterfaceC5237c interfaceC5237c4 = this.f17964h;
            if (interfaceC5237c4 != null) {
                interfaceC5237c4.mo8725a(this.f17960d, aTBaseAdAdapterM7641a);
            }
            if (baseAdM7642b != null) {
                m14823a(aTBaseAdAdapterM7641a, baseAdM7642b);
                return;
            } else {
                m14823a(aTBaseAdAdapterM7641a, new BaseAd[0]);
                return;
            }
        }
        C4652bx c4652bx2 = this.f17959c;
        Map<String, Object> mapM14834i = m14834i();
        String strValueOf = String.valueOf(this.f17971o.f17952e.m15668ao());
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(aTBaseAdAdapterM7641a, c4652bx2, mapM14834i);
        if (TextUtils.equals(strValueOf, "2")) {
            C4569s.m8182b().m8293b(anonymousClass1);
        } else {
            C5182a.m14379a().m14381a(anonymousClass1);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14818a(long j) {
        if (j == -1) {
            return;
        }
        this.f17970n = m14839n();
        C5129d.m13894a().mo13889a(this.f17970n, j, false);
    }

    /* JADX INFO: renamed from: b */
    private void m14828b(long j) {
        if (j == -1) {
            return;
        }
        this.f17969m = m14839n();
        C5129d.m13894a().mo13889a(this.f17969m, j, false);
    }

    /* JADX INFO: renamed from: g */
    private void m14832g() {
        if (this.f17969m != null) {
            C5129d.m13894a().mo13887a(this.f17969m);
            this.f17969m = null;
        }
    }

    /* JADX INFO: renamed from: h */
    private void m14833h() {
        if (this.f17970n != null) {
            C5129d.m13894a().mo13887a(this.f17970n);
            this.f17970n = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14821a(ATBaseAdAdapter aTBaseAdAdapter, C4652bx c4652bx) {
        Map<String, Object> mapM14834i = m14834i();
        String strValueOf = String.valueOf(this.f17971o.f17952e.m15668ao());
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(aTBaseAdAdapter, c4652bx, mapM14834i);
        if (TextUtils.equals(strValueOf, "2")) {
            C4569s.m8182b().m8293b(anonymousClass1);
        } else {
            C5182a.m14379a().m14381a(anonymousClass1);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.w.e$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ATBaseAdAdapter f17976a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4652bx f17977b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f17978c;

        public AnonymousClass1(ATBaseAdAdapter aTBaseAdAdapter, C4652bx c4652bx, Map map) {
            this.f17976a = aTBaseAdAdapter;
            this.f17977b = c4652bx;
            this.f17978c = map;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context contextM14817a = C5239e.m14817a(C5239e.this);
            byte b = 0;
            if (contextM14817a == null) {
                if (C5239e.this.f17964h != null) {
                    C5228b c5228b = new C5228b();
                    c5228b.f17931c = 0;
                    c5228b.f17933e = SystemClock.elapsedRealtime() - C5239e.this.f17967k;
                    c5228b.f17932d = ErrorCode.getErrorCode(ErrorCode.adapterInnerError, "", "Request Context is null! Please check the Ad init Context.");
                    C5239e.this.m14847a(this.f17976a, c5228b);
                    return;
                }
                return;
            }
            C5239e.m14824a(C5239e.this, contextM14817a, this.f17977b, this.f17976a);
            try {
                Map<String, Object> mapM14835j = C5239e.this.m14835j();
                C5239e.this.f17963g = this.f17976a;
                C5065e.m13304a().m13311c();
                ATBaseAdAdapter aTBaseAdAdapter = this.f17976a;
                Map<String, Object> map = this.f17978c;
                C5239e c5239e = C5239e.this;
                aTBaseAdAdapter.internalLoad(contextM14817a, map, mapM14835j, new C5214a(c5239e.f17960d, c5239e.f17961e, this.f17978c, new a(c5239e, c5239e, this.f17976a, b)));
                C4672n trackingInfo = this.f17976a.getTrackingInfo();
                String internalNetworkPlacementId = this.f17976a.getInternalNetworkPlacementId();
                if (!TextUtils.isEmpty(internalNetworkPlacementId)) {
                    trackingInfo.m10306m(internalNetworkPlacementId);
                }
                InterfaceC5237c interfaceC5237c = C5239e.this.f17964h;
                if (interfaceC5237c != null) {
                    interfaceC5237c.mo8725a(trackingInfo, this.f17976a);
                }
            } catch (Throwable th) {
                C5228b c5228b2 = new C5228b();
                c5228b2.f17931c = 0;
                c5228b2.f17933e = SystemClock.elapsedRealtime() - C5239e.this.f17967k;
                c5228b2.f17932d = ErrorCode.getErrorCode(ErrorCode.adapterInnerError, "", th.getMessage());
                C5239e.this.m14847a(this.f17976a, c5228b2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14819a(Context context, C4652bx c4652bx, ATBaseAdAdapter aTBaseAdAdapter) {
        if (C5263b.m15097aQ()) {
            C4571u c4571uM8354a = C4571u.m8354a(C4569s.m8182b().m8317g());
            try {
                boolean zM8363b = c4571uM8354a.m8363b(c4652bx.m9795n());
                if (c4571uM8354a.m8364b(c4652bx.m9795n(), zM8363b) && aTBaseAdAdapter.internalSetUserDataConsent(context, zM8363b, ATSDK.isEUTraffic(this.f17971o.f17948a))) {
                    c4571uM8354a.m8359a(c4652bx.m9795n(), zM8363b);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m14820a(ATBaseAdAdapter aTBaseAdAdapter) {
        this.f17963g = aTBaseAdAdapter;
    }

    /* JADX INFO: renamed from: i */
    private Map<String, Object> m14834i() {
        C5238d c5238d = this.f17971o;
        C5273l c5273l = c5238d.f17952e;
        String str = c5238d.f17950c;
        if (c5273l == null) {
            return new HashMap();
        }
        C4672n c4672n = this.f17960d;
        Map<String, Object> mapM15627a = c5273l.m15627a(this.f17958b, str, this.f17959c, c4672n != null ? c4672n.m10177a() : null);
        int iM9795n = this.f17959c.m9795n();
        if (iM9795n == 2) {
            C5263b c5263bM15374b = C5265d.m15352a(this.f17971o.f17948a).m15374b(C4569s.m8182b().m8334p());
            if (c5263bM15374b != null) {
                mapM15627a.put("mediation_switch", Boolean.valueOf(c5263bM15374b.m15275n() == 1));
            }
            if (c5273l.m15728l() == 1) {
                mapM15627a.put("admob_show_with_pay_info", Integer.valueOf(c5273l.m15728l()));
            } else {
                mapM15627a.put("admob_show_with_pay_info", Integer.valueOf(this.f17959c.m9642aH()));
            }
        } else if (iM9795n == 6) {
            JSONObject jSONObjectM14611a = C5201o.m14611a(this.f17971o.f17948a, str, this.f17958b, c5273l.m15668ao(), this.f17962f);
            if (c5273l.m15642aL() == 1) {
                mapM15627a.put("tp_info", jSONObjectM14611a.toString());
            }
        } else if (iM9795n == 22) {
            C5192f.m14454a(c5273l, mapM15627a, this.f17959c, this.f17971o.f17956i);
        } else if (iM9795n == 76) {
            mapM15627a.put("internal_vast_load_timeout", Long.valueOf(this.f17959c.m9570D()));
        }
        if (C5178ai.m14349a(this.f17959c) && this.f17971o.f17952e.m15639aI() == 1) {
            C4644bp c4644bpM7312a = C4439a.m7307a(this.f17971o.f17948a).m7312a(this.f17958b, this.f17971o.f17952e.m15668ao());
            mapM15627a.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.AD_LOAD_SEQ, Integer.valueOf(c4644bpM7312a != null ? c4644bpM7312a.f12852c : 0));
            synchronized (C5125t.m13864a().m13868a(this.f17958b)) {
                try {
                    String strM13869a = C5125t.m13864a().m13869a(this.f17958b, this.f17959c.m9795n());
                    if (!TextUtils.isEmpty(strM13869a)) {
                        mapM15627a.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.CONTENT, strM13869a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mapM15627a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public Map<String, Object> m14835j() {
        Map<String, Object> map = this.f17971o.f17953f;
        if (map == null) {
            return new HashMap(2);
        }
        if (this.f17959c.m9795n() != 2) {
            return map;
        }
        Object obj = map.get("admob_content_urls");
        String string = "";
        try {
            Object obj2 = map.get("admob_keywords");
            if (obj2 instanceof List) {
                string = obj2.toString();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (!(obj instanceof List) && TextUtils.isEmpty(string)) {
            return map;
        }
        C5160f.m14136a(this.f17958b, this.f17960d, "admob_content_urls", obj, string);
        return map;
    }

    /* JADX INFO: renamed from: k */
    private Context m14836k() {
        Context contextM8237O = this.f17971o.f17949b.get();
        if (!(contextM8237O instanceof Activity)) {
            contextM8237O = C4569s.m8182b().m8237O();
        }
        if (ATSDK.isNetworkLogDebug()) {
            Log.d(f17957a, "requestContext = ".concat(String.valueOf(contextM8237O)));
        }
        return contextM8237O;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m14851b() {
        if (m14837l()) {
            return;
        }
        this.f17972p = Boolean.FALSE;
        this.f17966j = true;
        C5228b c5228b = new C5228b();
        c5228b.f17931c = 0;
        c5228b.f17933e = SystemClock.elapsedRealtime() - this.f17967k;
        c5228b.f17932d = ErrorCode.getErrorCode("2001", "", "");
        m14847a(this.f17963g, c5228b);
    }

    /* JADX INFO: renamed from: l */
    private boolean m14837l() {
        return !this.f17975s || this.f17966j || m14843r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public synchronized void m14838m() {
        if (m14837l()) {
            return;
        }
        this.f17965i = true;
        InterfaceC5237c interfaceC5237c = this.f17964h;
        if (interfaceC5237c != null) {
            interfaceC5237c.mo8726a(this.f17974r);
        }
    }

    /* JADX INFO: renamed from: n */
    private InterfaceRunnableC5127b m14839n() {
        return new InterfaceRunnableC5127b() { // from class: com.anythink.core.common.w.e.2
            @Override // java.lang.Runnable
            public final void run() {
                C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.core.common.w.e.2.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C5239e.this.m14838m();
                    }
                });
            }
        };
    }

    /* JADX INFO: renamed from: o */
    private void m14840o() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - this.f17967k;
        this.f17968l = j;
        C4672n c4672n = this.f17960d;
        if (c4672n != null) {
            c4672n.m10327r(j);
            this.f17960d.m10300l(jElapsedRealtime);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public synchronized void m14841p() {
        m14832g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m14823a(ATBaseAdAdapter aTBaseAdAdapter, BaseAd... baseAdArr) {
        try {
            if (m14837l()) {
                return;
            }
            C4652bx unitGroupInfo = aTBaseAdAdapter.getUnitGroupInfo();
            long jM9828x = unitGroupInfo.m9830y() == 2 ? unitGroupInfo.m9828x() : 0L;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f17960d.m10331s((jElapsedRealtime - this.f17967k) + jM9828x);
            this.f17960d.m10305m(jElapsedRealtime);
            C5177ah.m14335a(this.f17960d, aTBaseAdAdapter);
            m14832g();
            m14833h();
            this.f17963g = null;
            this.f17972p = Boolean.TRUE;
            if (this.f17965i) {
                this.f17960d.f13470u = 1;
            }
            InterfaceC5237c interfaceC5237c = this.f17964h;
            if (interfaceC5237c != null) {
                interfaceC5237c.mo8729a(this.f17974r, aTBaseAdAdapter, baseAdArr);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m14822a(ATBaseAdAdapter aTBaseAdAdapter, C4652bx c4652bx, C4655c c4655c) {
        try {
            if (m14837l()) {
                return;
            }
            m14832g();
            m14833h();
            this.f17963g = null;
            this.f17972p = Boolean.TRUE;
            if (this.f17965i) {
                this.f17960d.f13470u = 1;
            }
            InterfaceC5237c interfaceC5237c = this.f17964h;
            if (interfaceC5237c != null) {
                interfaceC5237c.mo8727a(this.f17974r, aTBaseAdAdapter, c4652bx, c4655c);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m14847a(final ATBaseAdAdapter aTBaseAdAdapter, C5228b c5228b) {
        try {
            if (m14837l()) {
                return;
            }
            m14832g();
            m14833h();
            if (aTBaseAdAdapter != null) {
                C4569s.m8182b().m8293b(new Runnable() { // from class: com.anythink.core.common.w.e.3
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            ATBaseAdAdapter aTBaseAdAdapter2 = aTBaseAdAdapter;
                            if (aTBaseAdAdapter2 != null) {
                                aTBaseAdAdapter2.internalDestroy();
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                    }
                });
            }
            this.f17963g = null;
            this.f17972p = Boolean.FALSE;
            boolean z = this.f17966j;
            if (!z) {
                if (this.f17965i) {
                    this.f17960d.f13470u = 1;
                }
            } else {
                this.f17960d.f13470u = 2;
            }
            if (!z) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C4543c.m8013a().m8017a(this.f17961e, jCurrentTimeMillis);
                C4543c.m8013a().m8018a(this.f17961e, jCurrentTimeMillis, c5228b.f17932d);
            }
            c5228b.f17934f = this.f17960d;
            c5228b.f17935g = this.f17959c;
            InterfaceC5237c interfaceC5237c = this.f17964h;
            if (interfaceC5237c != null) {
                interfaceC5237c.mo8728a(this.f17974r, aTBaseAdAdapter, c5228b);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: q */
    private void m14842q() {
        this.f17963g = null;
    }

    /* JADX INFO: renamed from: c */
    public final Boolean m14852c() {
        return this.f17972p;
    }

    /* JADX INFO: renamed from: r */
    private boolean m14843r() {
        return this.f17972p != null;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m14853d() {
        return (m14843r() && this.f17965i) ? false : true;
    }

    /* JADX INFO: renamed from: e */
    public final int m14854e() {
        return this.f17973q;
    }

    /* JADX INFO: renamed from: s */
    private long m14844s() {
        return this.f17967k;
    }

    /* JADX INFO: renamed from: t */
    private boolean m14845t() {
        return this.f17965i;
    }

    /* JADX INFO: renamed from: f */
    public final C4652bx m14855f() {
        return this.f17959c;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.w.e$a */
    public class a implements ATCustomLoadListener {

        /* JADX INFO: renamed from: a */
        ATBaseAdAdapter f17984a;

        /* JADX INFO: renamed from: b */
        C5239e f17985b;

        public /* synthetic */ a(C5239e c5239e, C5239e c5239e2, ATBaseAdAdapter aTBaseAdAdapter, byte b) {
            this(c5239e2, aTBaseAdAdapter);
        }

        private a(C5239e c5239e, ATBaseAdAdapter aTBaseAdAdapter) {
            this.f17985b = c5239e;
            this.f17984a = aTBaseAdAdapter;
        }

        @Override // com.anythink.core.api.ATCustomLoadListener
        public final void onAdDataLoaded() {
            C5239e.m14830d(C5239e.this);
            C5182a.m14379a().m14381a(new Runnable() { // from class: com.anythink.core.common.w.e.a.1
                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (a.this) {
                        try {
                            a aVar = a.this;
                            C5239e c5239e = aVar.f17985b;
                            if (c5239e != null && aVar.f17984a != null) {
                                c5239e.m14841p();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }

        @Override // com.anythink.core.api.ATCustomLoadListener
        public final void onAdCacheLoaded(final BaseAd... baseAdArr) {
            C5065e.m13304a().m13312d();
            C5182a.m14379a().m14381a(new Runnable() { // from class: com.anythink.core.common.w.e.a.2
                @Override // java.lang.Runnable
                public final void run() {
                    ATBaseAdAdapter aTBaseAdAdapter;
                    synchronized (a.this) {
                        try {
                            a aVar = a.this;
                            C5239e c5239e = aVar.f17985b;
                            if (c5239e != null && (aTBaseAdAdapter = aVar.f17984a) != null) {
                                c5239e.m14823a(aTBaseAdAdapter, baseAdArr);
                                a aVar2 = a.this;
                                aVar2.f17985b = null;
                                aVar2.f17984a = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }

        @Override // com.anythink.core.api.ATCustomLoadListener
        public final void onAdLoadError(final String str, final String str2) {
            C5065e.m13304a().m13312d();
            C5182a.m14379a().m14381a(new Runnable() { // from class: com.anythink.core.common.w.e.a.3
                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (a.this) {
                        try {
                            a aVar = a.this;
                            if (aVar.f17985b != null && aVar.f17984a != null) {
                                C5228b c5228b = new C5228b();
                                c5228b.f17931c = 0;
                                c5228b.f17932d = ErrorCode.getErrorCode(ErrorCode.noADError, str, str2);
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                a aVar2 = a.this;
                                c5228b.f17933e = jElapsedRealtime - C5239e.this.f17967k;
                                aVar2.f17985b.m14847a(aVar2.f17984a, c5228b);
                                a aVar3 = a.this;
                                aVar3.f17985b = null;
                                aVar3.f17984a = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Context m14817a(C5239e c5239e) {
        Context contextM8237O = c5239e.f17971o.f17949b.get();
        if (!(contextM8237O instanceof Activity)) {
            contextM8237O = C4569s.m8182b().m8237O();
        }
        if (ATSDK.isNetworkLogDebug()) {
            Log.d(f17957a, "requestContext = ".concat(String.valueOf(contextM8237O)));
        }
        return contextM8237O;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m14824a(C5239e c5239e, Context context, C4652bx c4652bx, ATBaseAdAdapter aTBaseAdAdapter) {
        if (C5263b.m15097aQ()) {
            C4571u c4571uM8354a = C4571u.m8354a(C4569s.m8182b().m8317g());
            try {
                boolean zM8363b = c4571uM8354a.m8363b(c4652bx.m9795n());
                if (c4571uM8354a.m8364b(c4652bx.m9795n(), zM8363b) && aTBaseAdAdapter.internalSetUserDataConsent(context, zM8363b, ATSDK.isEUTraffic(c5239e.f17971o.f17948a))) {
                    c4571uM8354a.m8359a(c4652bx.m9795n(), zM8363b);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m14830d(C5239e c5239e) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime - c5239e.f17967k;
        c5239e.f17968l = j;
        C4672n c4672n = c5239e.f17960d;
        if (c4672n != null) {
            c4672n.m10327r(j);
            c5239e.f17960d.m10300l(jElapsedRealtime);
        }
    }
}
