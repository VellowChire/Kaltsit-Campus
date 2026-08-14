package com.anythink.core.p109c;

import android.os.SystemClock;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATBidRequestInfo;
import com.anythink.core.api.ATBidRequestInfoListener;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.basead.adx.api.ATAdxBidFloorInfo;
import com.anythink.core.bridge.C4489a;
import com.anythink.core.common.p114a.C4522b;
import com.anythink.core.common.p116c.C4545b;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4601a;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4674p;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5206t;
import com.anythink.core.common.p202v.p204b.C5182a;
import com.anythink.core.p109c.p112c.C4509a;
import com.anythink.core.p109c.p113d.C4514b;
import com.anythink.core.p215e.C5273l;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.c.h */
/* JADX INFO: loaded from: classes2.dex */
public class C4519h {

    /* JADX INFO: renamed from: a */
    public static String f10940a = "h";

    /* JADX INFO: renamed from: b */
    C4601a f10941b;

    /* JADX INFO: renamed from: c */
    Map<String, Object> f10942c;

    /* JADX INFO: renamed from: d */
    a f10943d;

    /* JADX INFO: renamed from: e */
    String f10944e;

    /* JADX INFO: renamed from: f */
    long f10945f;

    /* JADX INFO: renamed from: g */
    boolean f10946g;

    /* JADX INFO: renamed from: h */
    boolean f10947h;

    /* JADX INFO: renamed from: com.anythink.core.c.h$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo7748a(C4509a c4509a);

        /* JADX INFO: renamed from: a */
        void mo7749a(C4652bx c4652bx, ATBaseAdAdapter aTBaseAdAdapter);

        /* JADX INFO: renamed from: b */
        void mo7750b(C4509a c4509a);
    }

    public C4519h(String str, C4601a c4601a, long j) {
        this.f10944e = str;
        this.f10941b = c4601a;
        this.f10942c = c4601a.f12370q;
        this.f10945f = j;
    }

    /* JADX INFO: renamed from: a */
    private void m7768a() {
        this.f10946g = true;
    }

    /* JADX INFO: renamed from: b */
    private void m7774b() {
        this.f10947h = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m7775a(final C4652bx c4652bx, a aVar) {
        this.f10943d = aVar;
        C4674p c4674pM14715a = C5206t.m14715a(c4652bx);
        final ATBaseAdAdapter aTBaseAdAdapter = c4674pM14715a != null ? c4674pM14715a.f13479a : null;
        if (aTBaseAdAdapter == null) {
            String strM10363b = ATBidRequestInfo.NO_ADAPTER_ERROR_TYPE;
            if (c4674pM14715a != null) {
                strM10363b = c4674pM14715a.m10363b(ATBidRequestInfo.NO_ADAPTER_ERROR_TYPE);
            }
            if (aVar != null) {
                aVar.mo7750b(new C4509a(c4652bx, strM10363b));
                return;
            }
            return;
        }
        C5182a.m14379a().m14381a(new Runnable() { // from class: com.anythink.core.c.h.1
            @Override // java.lang.Runnable
            public final void run() {
                C4519h.m7770a(C4519h.this, aTBaseAdAdapter, c4652bx);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m7769a(ATBaseAdAdapter aTBaseAdAdapter, C4652bx c4652bx) {
        try {
            C4619ar c4619ar = this.f10941b.f12356c;
            ATAdRequest aTAdRequestM9078b = c4619ar != null ? c4619ar.m9078b() : null;
            C5273l c5273lM9907a = this.f10941b.f12367n.m9907a();
            C4601a c4601a = this.f10941b;
            Map<String, Object> mapM15627a = c5273lM9907a.m15627a(c4601a.f12358e, c4601a.f12357d, c4652bx, aTAdRequestM9078b);
            C4672n c4672nM10210ag = this.f10941b.f12372s.m10210ag();
            C5177ah.m14337a(c4672nM10210ag, c4652bx, 0, false);
            C5201o.m14616a(mapM15627a, c4672nM10210ag);
            if (c4652bx.m9795n() == 66) {
                c4652bx.m9623a(aTBaseAdAdapter);
            }
            aTBaseAdAdapter.internalGetBidRequestInfo(this.f10941b.f12355b, mapM15627a, this.f10942c, new AnonymousClass2(c4652bx));
            a aVar = this.f10943d;
            if (aVar != null) {
                aVar.mo7749a(c4652bx, aTBaseAdAdapter);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            a aVar2 = this.f10943d;
            if (aVar2 != null) {
                aVar2.mo7750b(new C4509a(c4652bx, th.getMessage()));
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.c.h$2, reason: invalid class name */
    public class AnonymousClass2 implements ATBidRequestInfoListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4652bx f10951a;

        public AnonymousClass2(C4652bx c4652bx) {
            this.f10951a = c4652bx;
        }

        @Override // com.anythink.core.api.ATBidRequestInfoListener
        public final void onSuccess(ATBidRequestInfo aTBidRequestInfo) {
            C4519h.m7771a(C4519h.this, this.f10951a, aTBidRequestInfo);
        }

        @Override // com.anythink.core.api.ATBidRequestInfoListener
        public final void onFailed(String str) {
            a aVar = C4519h.this.f10943d;
            if (aVar != null) {
                aVar.mo7750b(new C4509a(this.f10951a, str));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008a A[Catch: all -> 0x0045, TryCatch #2 {all -> 0x0045, blocks: (B:3:0x0002, B:6:0x000a, B:13:0x0038, B:15:0x003f, B:18:0x0048, B:20:0x0052, B:22:0x0058, B:24:0x0062, B:26:0x0068, B:27:0x006a, B:29:0x007a, B:33:0x0084, B:35:0x008a, B:37:0x0095, B:58:0x00f4, B:60:0x00f9, B:30:0x007c, B:32:0x0080, B:71:0x0128, B:74:0x0140, B:76:0x015e, B:78:0x0162, B:79:0x0180, B:81:0x0184, B:12:0x0035, B:83:0x0188, B:85:0x018c, B:9:0x0026, B:43:0x00a2, B:45:0x00bd, B:46:0x00c3, B:48:0x00c9, B:51:0x00d9, B:53:0x00dd, B:54:0x00e4, B:56:0x00e8), top: B:97:0x0002, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f9 A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #2 {all -> 0x0045, blocks: (B:3:0x0002, B:6:0x000a, B:13:0x0038, B:15:0x003f, B:18:0x0048, B:20:0x0052, B:22:0x0058, B:24:0x0062, B:26:0x0068, B:27:0x006a, B:29:0x007a, B:33:0x0084, B:35:0x008a, B:37:0x0095, B:58:0x00f4, B:60:0x00f9, B:30:0x007c, B:32:0x0080, B:71:0x0128, B:74:0x0140, B:76:0x015e, B:78:0x0162, B:79:0x0180, B:81:0x0184, B:12:0x0035, B:83:0x0188, B:85:0x018c, B:9:0x0026, B:43:0x00a2, B:45:0x00bd, B:46:0x00c3, B:48:0x00c9, B:51:0x00d9, B:53:0x00dd, B:54:0x00e4, B:56:0x00e8), top: B:97:0x0002, inners: #1, #3 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m7772a(C4652bx c4652bx, ATBidRequestInfo aTBidRequestInfo) {
        ATAdxBidFloorInfo aTAdxBidFloorInfo;
        Map<String, Object> extraMap;
        if (aTBidRequestInfo != null) {
            try {
                JSONObject requestJSONObject = aTBidRequestInfo.toRequestJSONObject();
                if (requestJSONObject != null) {
                    String strValueOf = String.valueOf(this.f10941b.f12359f);
                    this.f10941b.f12367n.m9907a();
                    C4514b.m7683a(requestJSONObject, strValueOf, c4652bx, this.f10941b);
                    if (c4652bx.m9830y() == 3) {
                        try {
                            requestJSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.EXCLUDE_OFFER, C4569s.m8182b().m8326l());
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        if (this.f10941b.f12379z == 1) {
                            requestJSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.GET_OFFER, 2);
                        }
                        if (this.f10941b.f12372s.m10219ak() && (aTAdxBidFloorInfo = this.f10941b.f12346A) != null) {
                            double bidFloor = aTAdxBidFloorInfo.getBidFloor();
                            if (bidFloor > 0.0d) {
                                ATAdConst.CURRENCY currency = aTAdxBidFloorInfo.getCurrency();
                                if (currency == null) {
                                    currency = ATAdConst.CURRENCY.USD;
                                }
                                double dM15610L = this.f10941b.f12367n.m9907a().m15610L();
                                if (currency != ATAdConst.CURRENCY.RMB) {
                                    if (currency == ATAdConst.CURRENCY.RMB_CENT) {
                                        bidFloor /= 100.0d;
                                        bidFloor *= dM15610L;
                                    }
                                    extraMap = aTAdxBidFloorInfo.getExtraMap();
                                    if (extraMap == null) {
                                        Object obj = extraMap.get("extra_type");
                                        boolean z = false;
                                        if (obj instanceof Integer) {
                                            z = ((Integer) obj).intValue() == 1;
                                        }
                                        if (z) {
                                            try {
                                                requestJSONObject.put(C4522b.c.f10984b, bidFloor);
                                                Object obj2 = extraMap.get("extra_m_info");
                                                Object obj3 = extraMap.get("extra_tp_m_info");
                                                Object obj4 = extraMap.get("extra_l_s_p");
                                                if (obj2 instanceof JSONObject) {
                                                    JSONObject jSONObject = (JSONObject) obj2;
                                                    Iterator<String> itKeys = jSONObject.keys();
                                                    while (itKeys.hasNext()) {
                                                        String next = itKeys.next();
                                                        requestJSONObject.put(next, jSONObject.opt(next));
                                                    }
                                                }
                                                if (obj3 instanceof JSONArray) {
                                                    requestJSONObject.put(C4522b.c.f10985c, (JSONArray) obj3);
                                                }
                                                if (obj4 instanceof Double) {
                                                    requestJSONObject.put(C4522b.c.f10986d, ((Double) obj4).doubleValue());
                                                }
                                            } catch (Throwable th2) {
                                                th2.printStackTrace();
                                            }
                                        }
                                        if (!z) {
                                            requestJSONObject.put("c_bidfloor", bidFloor);
                                        }
                                    }
                                } else {
                                    bidFloor *= dM15610L;
                                    extraMap = aTAdxBidFloorInfo.getExtraMap();
                                    if (extraMap == null) {
                                    }
                                }
                            }
                        }
                        try {
                            Object objRemove = requestJSONObject.remove(C4489a.b.f10540k);
                            if (objRemove != null && (objRemove instanceof JSONArray[])) {
                                C4545b.m8025a().m8048a((JSONArray[]) objRemove);
                            }
                            Object objRemove2 = requestJSONObject.remove(C4489a.b.f10541l);
                            if (objRemove2 != null && (objRemove2 instanceof Map)) {
                                C4545b.m8025a().m8047a((Map<String, String>) objRemove2);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    if (c4652bx.m9795n() == 2) {
                        try {
                            requestJSONObject.put("admob_bid_type", c4652bx.m9655aU());
                            requestJSONObject.put("network_id", c4652bx.m9654aT());
                        } catch (Throwable unused2) {
                        }
                    }
                    C4509a c4509a = new C4509a(c4652bx, requestJSONObject);
                    c4509a.m7632a(this.f10945f, SystemClock.elapsedRealtime(), System.currentTimeMillis());
                    c4509a.m7633a(this.f10946g);
                    if (c4652bx.m9711bJ() && this.f10947h) {
                        C4517f c4517fM7755a = C4517f.m7755a();
                        String str = this.f10944e;
                        c4517fM7755a.f10937d.put(str + c4652bx.m9576G(), c4509a);
                    }
                    a aVar = this.f10943d;
                    if (aVar != null) {
                        aVar.mo7748a(c4509a);
                        return;
                    }
                    return;
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
                a aVar2 = this.f10943d;
                if (aVar2 != null) {
                    aVar2.mo7750b(new C4509a(c4652bx, th3.getMessage()));
                    return;
                }
                return;
            }
        }
        a aVar3 = this.f10943d;
        if (aVar3 != null) {
            aVar3.mo7750b(new C4509a(c4652bx, ATBidRequestInfo.RETURN_PARAMS_ERROR_TYPE));
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m7773a(JSONObject jSONObject, C4652bx c4652bx) {
        if (c4652bx == null || jSONObject == null || c4652bx.m9795n() != 2) {
            return;
        }
        try {
            jSONObject.put("admob_bid_type", c4652bx.m9655aU());
            jSONObject.put("network_id", c4652bx.m9654aT());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7770a(C4519h c4519h, ATBaseAdAdapter aTBaseAdAdapter, C4652bx c4652bx) {
        try {
            C4619ar c4619ar = c4519h.f10941b.f12356c;
            ATAdRequest aTAdRequestM9078b = c4619ar != null ? c4619ar.m9078b() : null;
            C5273l c5273lM9907a = c4519h.f10941b.f12367n.m9907a();
            C4601a c4601a = c4519h.f10941b;
            Map<String, Object> mapM15627a = c5273lM9907a.m15627a(c4601a.f12358e, c4601a.f12357d, c4652bx, aTAdRequestM9078b);
            C4672n c4672nM10210ag = c4519h.f10941b.f12372s.m10210ag();
            C5177ah.m14337a(c4672nM10210ag, c4652bx, 0, false);
            C5201o.m14616a(mapM15627a, c4672nM10210ag);
            if (c4652bx.m9795n() == 66) {
                c4652bx.m9623a(aTBaseAdAdapter);
            }
            aTBaseAdAdapter.internalGetBidRequestInfo(c4519h.f10941b.f12355b, mapM15627a, c4519h.f10942c, c4519h.new AnonymousClass2(c4652bx));
            a aVar = c4519h.f10943d;
            if (aVar != null) {
                aVar.mo7749a(c4652bx, aTBaseAdAdapter);
            }
        } catch (Throwable th) {
            th.printStackTrace();
            a aVar2 = c4519h.f10943d;
            if (aVar2 != null) {
                aVar2.mo7750b(new C4509a(c4652bx, th.getMessage()));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x008a A[Catch: all -> 0x0045, TryCatch #2 {all -> 0x0045, blocks: (B:3:0x0002, B:6:0x000a, B:13:0x0038, B:15:0x003f, B:18:0x0048, B:20:0x0052, B:22:0x0058, B:24:0x0062, B:26:0x0068, B:27:0x006a, B:29:0x007a, B:33:0x0084, B:35:0x008a, B:37:0x0095, B:58:0x00f4, B:60:0x00f9, B:30:0x007c, B:32:0x0080, B:71:0x0128, B:74:0x0140, B:76:0x015e, B:78:0x0162, B:79:0x0180, B:81:0x0184, B:12:0x0035, B:83:0x0188, B:85:0x018c, B:9:0x0026, B:43:0x00a2, B:45:0x00bd, B:46:0x00c3, B:48:0x00c9, B:51:0x00d9, B:53:0x00dd, B:54:0x00e4, B:56:0x00e8), top: B:97:0x0002, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f9 A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #2 {all -> 0x0045, blocks: (B:3:0x0002, B:6:0x000a, B:13:0x0038, B:15:0x003f, B:18:0x0048, B:20:0x0052, B:22:0x0058, B:24:0x0062, B:26:0x0068, B:27:0x006a, B:29:0x007a, B:33:0x0084, B:35:0x008a, B:37:0x0095, B:58:0x00f4, B:60:0x00f9, B:30:0x007c, B:32:0x0080, B:71:0x0128, B:74:0x0140, B:76:0x015e, B:78:0x0162, B:79:0x0180, B:81:0x0184, B:12:0x0035, B:83:0x0188, B:85:0x018c, B:9:0x0026, B:43:0x00a2, B:45:0x00bd, B:46:0x00c3, B:48:0x00c9, B:51:0x00d9, B:53:0x00dd, B:54:0x00e4, B:56:0x00e8), top: B:97:0x0002, inners: #1, #3 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m7771a(C4519h c4519h, C4652bx c4652bx, ATBidRequestInfo aTBidRequestInfo) {
        ATAdxBidFloorInfo aTAdxBidFloorInfo;
        Map<String, Object> extraMap;
        if (aTBidRequestInfo != null) {
            try {
                JSONObject requestJSONObject = aTBidRequestInfo.toRequestJSONObject();
                if (requestJSONObject != null) {
                    String strValueOf = String.valueOf(c4519h.f10941b.f12359f);
                    c4519h.f10941b.f12367n.m9907a();
                    C4514b.m7683a(requestJSONObject, strValueOf, c4652bx, c4519h.f10941b);
                    if (c4652bx.m9830y() == 3) {
                        try {
                            requestJSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.EXCLUDE_OFFER, C4569s.m8182b().m8326l());
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        if (c4519h.f10941b.f12379z == 1) {
                            requestJSONObject.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.GET_OFFER, 2);
                        }
                        if (c4519h.f10941b.f12372s.m10219ak() && (aTAdxBidFloorInfo = c4519h.f10941b.f12346A) != null) {
                            double bidFloor = aTAdxBidFloorInfo.getBidFloor();
                            if (bidFloor > 0.0d) {
                                ATAdConst.CURRENCY currency = aTAdxBidFloorInfo.getCurrency();
                                if (currency == null) {
                                    currency = ATAdConst.CURRENCY.USD;
                                }
                                double dM15610L = c4519h.f10941b.f12367n.m9907a().m15610L();
                                if (currency != ATAdConst.CURRENCY.RMB) {
                                    if (currency == ATAdConst.CURRENCY.RMB_CENT) {
                                        bidFloor /= 100.0d;
                                        bidFloor *= dM15610L;
                                    }
                                    extraMap = aTAdxBidFloorInfo.getExtraMap();
                                    if (extraMap == null) {
                                        Object obj = extraMap.get("extra_type");
                                        boolean z = false;
                                        if (obj instanceof Integer) {
                                            z = ((Integer) obj).intValue() == 1;
                                        }
                                        if (z) {
                                            try {
                                                requestJSONObject.put(C4522b.c.f10984b, bidFloor);
                                                Object obj2 = extraMap.get("extra_m_info");
                                                Object obj3 = extraMap.get("extra_tp_m_info");
                                                Object obj4 = extraMap.get("extra_l_s_p");
                                                if (obj2 instanceof JSONObject) {
                                                    JSONObject jSONObject = (JSONObject) obj2;
                                                    Iterator<String> itKeys = jSONObject.keys();
                                                    while (itKeys.hasNext()) {
                                                        String next = itKeys.next();
                                                        requestJSONObject.put(next, jSONObject.opt(next));
                                                    }
                                                }
                                                if (obj3 instanceof JSONArray) {
                                                    requestJSONObject.put(C4522b.c.f10985c, (JSONArray) obj3);
                                                }
                                                if (obj4 instanceof Double) {
                                                    requestJSONObject.put(C4522b.c.f10986d, ((Double) obj4).doubleValue());
                                                }
                                            } catch (Throwable th2) {
                                                th2.printStackTrace();
                                            }
                                        }
                                        if (!z) {
                                            requestJSONObject.put("c_bidfloor", bidFloor);
                                        }
                                    }
                                } else {
                                    bidFloor *= dM15610L;
                                    extraMap = aTAdxBidFloorInfo.getExtraMap();
                                    if (extraMap == null) {
                                    }
                                }
                            }
                        }
                        try {
                            Object objRemove = requestJSONObject.remove(C4489a.b.f10540k);
                            if (objRemove != null && (objRemove instanceof JSONArray[])) {
                                C4545b.m8025a().m8048a((JSONArray[]) objRemove);
                            }
                            Object objRemove2 = requestJSONObject.remove(C4489a.b.f10541l);
                            if (objRemove2 != null && (objRemove2 instanceof Map)) {
                                C4545b.m8025a().m8047a((Map<String, String>) objRemove2);
                            }
                        } catch (Throwable unused) {
                        }
                    }
                    if (c4652bx.m9795n() == 2) {
                        try {
                            requestJSONObject.put("admob_bid_type", c4652bx.m9655aU());
                            requestJSONObject.put("network_id", c4652bx.m9654aT());
                        } catch (Throwable unused2) {
                        }
                    }
                    C4509a c4509a = new C4509a(c4652bx, requestJSONObject);
                    c4509a.m7632a(c4519h.f10945f, SystemClock.elapsedRealtime(), System.currentTimeMillis());
                    c4509a.m7633a(c4519h.f10946g);
                    if (c4652bx.m9711bJ() && c4519h.f10947h) {
                        C4517f c4517fM7755a = C4517f.m7755a();
                        String str = c4519h.f10944e;
                        c4517fM7755a.f10937d.put(str + c4652bx.m9576G(), c4509a);
                    }
                    a aVar = c4519h.f10943d;
                    if (aVar != null) {
                        aVar.mo7748a(c4509a);
                        return;
                    }
                    return;
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
                a aVar2 = c4519h.f10943d;
                if (aVar2 != null) {
                    aVar2.mo7750b(new C4509a(c4652bx, th3.getMessage()));
                    return;
                }
                return;
            }
        }
        a aVar3 = c4519h.f10943d;
        if (aVar3 != null) {
            aVar3.mo7750b(new C4509a(c4652bx, ATBidRequestInfo.RETURN_PARAMS_ERROR_TYPE));
        }
    }
}
