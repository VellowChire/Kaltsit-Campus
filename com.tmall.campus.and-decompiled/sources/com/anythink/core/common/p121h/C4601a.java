package com.anythink.core.common.p121h;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfo;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.basead.adx.api.ATAdxBidFloorInfo;
import com.anythink.core.common.C4600h;
import com.anythink.core.common.p115b.C4539c;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p144k.InterfaceC4819f;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5206t;
import com.anythink.core.common.p205w.C5243i;
import com.anythink.core.p109c.p112c.C4509a;
import com.anythink.core.p109c.p113d.C4514b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.h.a */
/* JADX INFO: loaded from: classes2.dex */
public class C4601a {

    /* JADX INFO: renamed from: a */
    public static final String f12345a = "a";

    /* JADX INFO: renamed from: A */
    public ATAdxBidFloorInfo f12346A;

    /* JADX INFO: renamed from: B */
    public String f12347B;

    /* JADX INFO: renamed from: C */
    public double f12348C;

    /* JADX INFO: renamed from: D */
    public int f12349D;

    /* JADX INFO: renamed from: F */
    public C4600h f12351F;

    /* JADX INFO: renamed from: I */
    public C4539c f12354I;

    /* JADX INFO: renamed from: b */
    public Context f12355b;

    /* JADX INFO: renamed from: c */
    public C4619ar f12356c;

    /* JADX INFO: renamed from: d */
    public String f12357d;

    /* JADX INFO: renamed from: e */
    public String f12358e;

    /* JADX INFO: renamed from: f */
    public int f12359f;

    /* JADX INFO: renamed from: g */
    public long f12360g;

    /* JADX INFO: renamed from: h */
    public long f12361h;

    /* JADX INFO: renamed from: i */
    public long f12362i;

    /* JADX INFO: renamed from: j */
    public List<C4652bx> f12363j;

    /* JADX INFO: renamed from: k */
    public List<C4652bx> f12364k;

    /* JADX INFO: renamed from: l */
    public String f12365l;

    /* JADX INFO: renamed from: m */
    public boolean f12366m;

    /* JADX INFO: renamed from: n */
    public C4659cd f12367n;

    /* JADX INFO: renamed from: o */
    public String f12368o;

    /* JADX INFO: renamed from: p */
    public String f12369p;

    /* JADX INFO: renamed from: q */
    public Map<String, Object> f12370q;

    /* JADX INFO: renamed from: r */
    public C4509a f12371r;

    /* JADX INFO: renamed from: s */
    public C4672n f12372s;

    /* JADX INFO: renamed from: u */
    public Map<String, Double> f12374u;

    /* JADX INFO: renamed from: v */
    public C4657cb f12375v;

    /* JADX INFO: renamed from: w */
    public C4646br f12376w;

    /* JADX INFO: renamed from: x */
    public C4604ac f12377x;

    /* JADX INFO: renamed from: y */
    public C5243i f12378y;

    /* JADX INFO: renamed from: t */
    public int f12373t = 2;

    /* JADX INFO: renamed from: z */
    public int f12379z = 0;

    /* JADX INFO: renamed from: E */
    public int f12350E = 2;

    /* JADX INFO: renamed from: G */
    public boolean f12352G = false;

    /* JADX INFO: renamed from: H */
    public long f12353H = -1;

    /* JADX INFO: renamed from: a */
    private boolean m8813a() {
        return this.f12352G;
    }

    /* JADX INFO: renamed from: b */
    private long m8814b() {
        return this.f12353H;
    }

    /* JADX INFO: renamed from: c */
    private C4601a m8815c(List<C4652bx> list) {
        C4601a c4601a = new C4601a();
        c4601a.f12355b = this.f12355b;
        c4601a.f12357d = this.f12357d;
        c4601a.f12358e = this.f12358e;
        c4601a.f12359f = this.f12359f;
        c4601a.f12361h = this.f12361h;
        c4601a.f12367n = this.f12367n;
        long j = this.f12360g;
        if (j < 0) {
            c4601a.f12360g = 10000L;
        } else {
            c4601a.f12360g = j;
        }
        c4601a.f12366m = this.f12366m;
        c4601a.f12368o = this.f12368o;
        c4601a.f12369p = this.f12369p;
        c4601a.f12363j = list;
        c4601a.f12370q = this.f12370q;
        c4601a.f12362i = this.f12362i;
        c4601a.f12356c = this.f12356c;
        c4601a.f12372s = this.f12372s;
        c4601a.f12373t = this.f12373t;
        c4601a.f12374u = this.f12374u;
        c4601a.f12379z = this.f12379z;
        c4601a.f12378y = this.f12378y;
        c4601a.f12377x = this.f12377x;
        c4601a.f12346A = this.f12346A;
        c4601a.f12347B = this.f12347B;
        c4601a.f12348C = this.f12348C;
        c4601a.f12349D = this.f12349D;
        c4601a.f12350E = this.f12350E;
        c4601a.f12354I = this.f12354I;
        c4601a.f12353H = this.f12353H;
        return c4601a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e6 A[Catch: all -> 0x00ce, TryCatch #0 {all -> 0x00ce, blocks: (B:27:0x00b0, B:45:0x00e2, B:52:0x010d, B:54:0x0115, B:55:0x0118, B:46:0x00e6, B:48:0x00ea, B:49:0x00ee, B:51:0x010a, B:32:0x00c4, B:37:0x00d0), top: B:61:0x00b0 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0115 A[Catch: all -> 0x00ce, TryCatch #0 {all -> 0x00ce, blocks: (B:27:0x00b0, B:45:0x00e2, B:52:0x010d, B:54:0x0115, B:55:0x0118, B:46:0x00e6, B:48:0x00ea, B:49:0x00ee, B:51:0x010a, B:32:0x00c4, B:37:0x00d0), top: B:61:0x00b0 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C4601a m8818a(List<C4652bx> list, List<C4652bx> list2) {
        JSONObject innerBidToken;
        String strValueOf;
        int iHashCode;
        C4601a c4601aM8815c = m8815c(list);
        c4601aM8815c.f12365l = this.f12365l;
        if (list2 != null && list2.size() > 0) {
            Collections.sort(list2);
            List<C4652bx> listM14610a = C5201o.m14610a(list2, (InterfaceC4819f) null);
            byte b = 0;
            C4652bx c4652bx = listM14610a.get(0);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (C4652bx c4652bx2 : listM14610a) {
                if (c4652bx2.m9830y() == 7) {
                    arrayList.add(Integer.valueOf(Integer.parseInt(c4652bx2.m9576G())));
                    arrayList2.add(c4652bx2.m9576G());
                    linkedHashMap.put(c4652bx2.m9576G(), c4652bx2.f13090e);
                }
            }
            C4674p c4674pM14715a = C5206t.m14715a(c4652bx);
            ATBaseAdAdapter aTBaseAdAdapter = c4674pM14715a != null ? c4674pM14715a.f13479a : null;
            if (aTBaseAdAdapter == null) {
                if (c4674pM14715a != null) {
                    c4674pM14715a.m10363b(ATBidRequestInfo.NO_ADAPTER_ERROR_TYPE);
                }
                innerBidToken = null;
            } else {
                C4619ar c4619ar = this.f12356c;
                innerBidToken = aTBaseAdAdapter.getInnerBidToken(C4569s.m8182b().m8317g(), this.f12367n.m9907a().m15627a(this.f12358e, this.f12357d, c4652bx, c4619ar != null ? c4619ar.m9078b() : null), linkedHashMap);
            }
            if (innerBidToken != null) {
                String strValueOf2 = String.valueOf(c4601aM8815c.f12359f);
                this.f12367n.m9907a();
                C4514b.m7683a(innerBidToken, strValueOf2, c4652bx, c4601aM8815c);
                try {
                    strValueOf = String.valueOf(c4601aM8815c.f12359f);
                    iHashCode = strValueOf.hashCode();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                if (iHashCode != 50) {
                    b = (iHashCode == 52 && strValueOf.equals("4")) ? (byte) 1 : (byte) -1;
                    if (b != 0) {
                        C4619ar c4619ar2 = c4601aM8815c.f12356c;
                        String string = c4601aM8815c.f12367n.m9907a().m15627a(c4601aM8815c.f12358e, c4601aM8815c.f12357d, c4652bx, c4619ar2 != null ? c4619ar2.m9078b() : null).get("size").toString();
                        if (!TextUtils.isEmpty(string)) {
                            innerBidToken.put("size", string);
                        }
                    } else if (b == 1) {
                        innerBidToken.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.GET_OFFER, 2);
                    }
                    if (c4601aM8815c.f12379z == listM14610a.size()) {
                        innerBidToken.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.GET_OFFER, 2);
                    }
                    innerBidToken.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.DIRECTLY_AD_SOURCEIDS, new JSONArray(arrayList.toString()));
                    c4601aM8815c.f12364k = listM14610a;
                    c4601aM8815c.f12371r = new C4509a(c4652bx, innerBidToken);
                } else {
                    if (!strValueOf.equals("2")) {
                    }
                    if (b != 0) {
                    }
                    if (c4601aM8815c.f12379z == listM14610a.size()) {
                    }
                    innerBidToken.put(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.DIRECTLY_AD_SOURCEIDS, new JSONArray(arrayList.toString()));
                    c4601aM8815c.f12364k = listM14610a;
                    c4601aM8815c.f12371r = new C4509a(c4652bx, innerBidToken);
                }
            }
        }
        c4601aM8815c.f12375v = this.f12375v;
        c4601aM8815c.f12376w = this.f12376w;
        return c4601aM8815c;
    }

    /* JADX INFO: renamed from: a */
    public final C4601a m8817a(List<C4652bx> list) {
        return m8815c(list);
    }

    /* JADX INFO: renamed from: d */
    private C4601a m8816d(List<C4652bx> list) {
        C4601a c4601aM8815c = m8815c(list);
        c4601aM8815c.f12368o = this.f12368o;
        c4601aM8815c.f12361h = this.f12361h;
        return c4601aM8815c;
    }

    /* JADX INFO: renamed from: b */
    public final C4601a m8819b(List<C4652bx> list) {
        C4601a c4601aM8815c = m8815c(list);
        c4601aM8815c.f12369p = this.f12369p;
        return c4601aM8815c;
    }
}
