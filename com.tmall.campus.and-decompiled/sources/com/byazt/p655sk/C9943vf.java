package com.byazt.p655sk;

import android.text.TextUtils;
import android.util.Base64;
import com.byazt.p254ad.C6962t;
import com.byazt.p254ad.C6963vf;
import com.byazt.p312cu.InterfaceC7429dt;
import com.byazt.p312cu.InterfaceC7430i;
import com.byazt.p312cu.InterfaceC7431t;
import com.byazt.p312cu.InterfaceC7432vf;
import com.byazt.p312cu.InterfaceC7433w;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7874dt;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p376ft.InterfaceC7882y;
import com.byazt.p530mv.C8998vf;
import com.byazt.p616qu.C9669vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.pto.C9521a;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import mtopsdk.network.util.Constants;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.byazt.sk.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1658, 16})
public class C9943vf implements InterfaceC7432vf<InterfaceC7873a> {

    /* JADX INFO: renamed from: a */
    public static final SimpleDateFormat f44776a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: dt */
    public InterfaceC7877i f44777dt;

    /* JADX INFO: renamed from: t */
    public final String f44778t = "x-pglcypher";

    /* JADX INFO: renamed from: vf */
    public final boolean f44779vf = m47988a();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public InterfaceC7877i m47993vf() {
        if (this.f44777dt == null) {
            this.f44777dt = C8998vf.m42104a(Common.csjStr).mo34799a();
        }
        return this.f44777dt;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m47989a(JSONObject jSONObject) {
        return jSONObject == null ? new byte[0] : jSONObject.toString().getBytes(StandardCharsets.UTF_8);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m47988a() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.byazt.p312cu.InterfaceC7432vf
    /* JADX INFO: renamed from: vf */
    public C9521a mo31338vf(List<InterfaceC7873a> list) {
        InterfaceC7882y interfaceC7882yMo34768l;
        C9521a c9521aM47995vf;
        String strM26578w;
        InterfaceC7874dt interfaceC7874dtMo34785dt = m47993vf().mo34785dt();
        if (interfaceC7874dtMo34785dt != null) {
            try {
                if (interfaceC7874dtMo34785dt.mo34762dt() && (interfaceC7882yMo34768l = interfaceC7874dtMo34785dt.mo34768l()) != null && list != null && !list.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    String str = "1streqid";
                    String strM26578w2 = "2ndreqid";
                    String str2 = "";
                    boolean z = false;
                    for (InterfaceC7873a interfaceC7873a : list) {
                        if (TextUtils.equals("show", C6963vf.m26562vf(interfaceC7873a, m47993vf()))) {
                            String strM26564vf = C6963vf.m26564vf(interfaceC7873a.mo34749mj(), this.f44777dt);
                            if (!z) {
                                strM26578w = C6963vf.m26578w(interfaceC7873a, this.f44777dt);
                            } else {
                                strM26578w2 = C6963vf.m26578w(interfaceC7873a, this.f44777dt);
                                strM26578w = strM26578w2;
                            }
                            str2 = strM26564vf;
                            str = strM26578w;
                            z = true;
                        }
                        arrayList.add(interfaceC7873a);
                    }
                    int iMo34847fo = interfaceC7882yMo34768l.mo34847fo();
                    if (!arrayList.isEmpty()) {
                        JSONObject jSONObjectMo34852vf = interfaceC7882yMo34768l.mo34852vf(m47999a(arrayList), this.f44779vf);
                        byte[] bArrMo34855vf = interfaceC7882yMo34768l.mo34855vf(jSONObjectMo34852vf, iMo34847fo);
                        if (bArrMo34855vf == null) {
                            JSONObject jSONObjectMo34853vf = interfaceC7882yMo34768l.mo34853vf(jSONObjectMo34852vf);
                            bArrMo34855vf = m47989a(jSONObjectMo34853vf);
                            c9521aM47995vf = m47995vf(bArrMo34855vf, m47990dt(jSONObjectMo34853vf), "application/json; charset=utf-8");
                        } else {
                            c9521aM47995vf = m47995vf(bArrMo34855vf, m47996vf(iMo34847fo), m47986a(iMo34847fo));
                        }
                        if (z) {
                            int length = bArrMo34855vf != null ? bArrMo34855vf.length : 0;
                            if (c9521aM47995vf != null) {
                                C6963vf.m26574vf(c9521aM47995vf.f42755vf, c9521aM47995vf.f42751a, c9521aM47995vf.f42754t, str + "|" + strM26578w2, length, str2);
                            }
                        }
                        return c9521aM47995vf;
                    }
                }
                return null;
            } catch (Throwable th) {
                C6962t.m26527t("NetApiImpl", "uploadEvent error" + th.getMessage(), m47993vf());
                return new C9521a(false, 509, th.getMessage(), false, "error");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public List<InterfaceC7873a> m47999a(List<InterfaceC7873a> list) {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC7873a interfaceC7873a : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObjectMo34749mj = interfaceC7873a.mo34749mj();
                String strOptString = jSONObjectMo34749mj.optString("label");
                if (TextUtils.isEmpty(strOptString)) {
                    strOptString = jSONObjectMo34749mj.optString("event");
                }
                jSONObject.putOpt("event", strOptString);
                long jOptLong = jSONObjectMo34749mj.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", Long.valueOf(jOptLong));
                jSONObject.putOpt(MUSConstants.DATETIME, f44776a.format(new Date(jOptLong)));
                JSONObject jSONObject2 = new JSONObject();
                if (jSONObjectMo34749mj.has("params") && jSONObjectMo34749mj.has("event")) {
                    jSONObject2 = jSONObjectMo34749mj.optJSONObject("params");
                } else {
                    Iterator<String> itKeys = jSONObjectMo34749mj.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!TextUtils.equals(next, "label")) {
                            jSONObject2.putOpt(next, jSONObjectMo34749mj.opt(next));
                        }
                    }
                }
                jSONObject.putOpt("params", jSONObject2);
                C9669vf c9669vf = new C9669vf(interfaceC7873a.mo34750t(), jSONObject);
                c9669vf.mo34753vf(interfaceC7873a.mo34745dt());
                c9669vf.mo34741a(interfaceC7873a.mo34748i());
                arrayList.add(c9669vf);
            } catch (Exception e) {
                C6962t.m26526t(e.getMessage(), m47993vf());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    private Map<String, String> m47996vf(int i) {
        HashMap map = new HashMap();
        if (i >= 4) {
            map.put(Constants.Protocol.CONTENT_ENCODING, "union_sdk_encode");
            map.put("x-pglcypher", String.valueOf(i));
        }
        map.put("Content-Type", m47986a(i));
        return map;
    }

    /* JADX INFO: renamed from: dt */
    private Map<String, String> m47990dt(JSONObject jSONObject) {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json; charset=utf-8");
        if (m47998w(jSONObject)) {
            map.put(Constants.Protocol.CONTENT_ENCODING, "union_sdk_encode");
        }
        return map;
    }

    /* JADX INFO: renamed from: vf */
    private C9521a m47995vf(byte[] bArr, Map<String, String> map, String str) {
        int iM47991i;
        boolean zM48000t;
        boolean z;
        int i;
        boolean z2;
        String str2;
        String str3 = "error";
        try {
            InterfaceC7874dt interfaceC7874dtMo34785dt = m47993vf().mo34785dt();
            InterfaceC7882y interfaceC7882yMo34768l = interfaceC7874dtMo34785dt.mo34768l();
            InterfaceC7433w interfaceC7433wMo34849i = interfaceC7882yMo34768l.mo34849i();
            interfaceC7433wMo34849i.mo31343vf(interfaceC7882yMo34768l.mo34856w());
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    interfaceC7433wMo34849i.mo31344vf(entry.getKey(), entry.getValue());
                }
            }
            interfaceC7433wMo34849i.mo31345vf(str, bArr);
            interfaceC7433wMo34849i.mo31344vf(RequestParamsUtils.USER_AGENT_KEY, interfaceC7874dtMo34785dt.mo34766i());
            InterfaceC7430i interfaceC7430iMo31341vf = interfaceC7433wMo34849i.mo31341vf();
            if (interfaceC7430iMo31341vf == null) {
                return new C9521a(false, 510, "RSP IS NULL", false, "error");
            }
            if (!interfaceC7430iMo31341vf.mo31335vf() || TextUtils.isEmpty(interfaceC7430iMo31341vf.mo31331a())) {
                iM47991i = 0;
                zM48000t = false;
            } else {
                JSONObject jSONObject = new JSONObject(interfaceC7430iMo31341vf.mo31331a());
                zM48000t = m48000t(jSONObject);
                iM47991i = m47991i(jSONObject);
            }
            int iMo31334t = interfaceC7430iMo31341vf.mo31334t();
            if (interfaceC7430iMo31341vf.mo31333i() != null) {
                str3 = interfaceC7430iMo31341vf.mo31333i().get("x-tt-logid");
            }
            boolean z3 = !zM48000t && iMo31334t == 200;
            String strMo31332dt = interfaceC7430iMo31341vf.mo31332dt();
            if (strMo31332dt == null || TextUtils.isEmpty(strMo31332dt)) {
                strMo31332dt = "DEFAULT OK";
            }
            if (iM47991i != 0) {
                str2 = "RSP FAIL";
                z2 = true;
                i = iM47991i;
                z = false;
            } else {
                z = zM48000t;
                i = iMo31334t;
                z2 = z3;
                str2 = strMo31332dt;
            }
            m47987a(bArr, map, str);
            return new C9521a(z, i, str2, z2, str3);
        } catch (Throwable th) {
            C6962t.m26527t("NetApiImpl", "uploadEvent error" + th.getMessage(), m47993vf());
            return new C9521a(false, 511, th.getMessage(), false, "error");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m47987a(byte[] bArr, Map<String, String> map, String str) {
        InterfaceC7877i interfaceC7877iM47993vf;
        InterfaceC7874dt interfaceC7874dtMo34785dt;
        InterfaceC7882y interfaceC7882yMo34768l;
        if (bArr == null || bArr.length == 0 || (interfaceC7877iM47993vf = m47993vf()) == null || (interfaceC7874dtMo34785dt = interfaceC7877iM47993vf.mo34785dt()) == null || (interfaceC7882yMo34768l = interfaceC7874dtMo34785dt.mo34768l()) == null || !interfaceC7882yMo34768l.mo34854vf()) {
            return;
        }
        InterfaceC7433w interfaceC7433wMo34849i = interfaceC7882yMo34768l.mo34849i();
        interfaceC7433wMo34849i.mo31343vf(interfaceC7882yMo34768l.mo34844a());
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                interfaceC7433wMo34849i.mo31344vf(entry.getKey(), entry.getValue());
            }
        }
        interfaceC7433wMo34849i.mo31345vf(str, bArr);
        interfaceC7433wMo34849i.mo31344vf(RequestParamsUtils.USER_AGENT_KEY, interfaceC7874dtMo34785dt.mo34766i());
        interfaceC7433wMo34849i.mo31342vf(new InterfaceC7431t() { // from class: com.byazt.sk.vf.1
            @Override // com.byazt.p312cu.InterfaceC7431t
            /* JADX INFO: renamed from: vf */
            public void mo31336vf(InterfaceC7429dt interfaceC7429dt, InterfaceC7430i interfaceC7430i) {
                if (interfaceC7430i == null || !interfaceC7430i.mo31335vf()) {
                    C9943vf.this.m47993vf();
                } else {
                    interfaceC7430i.mo31331a();
                    C9943vf.this.m47993vf();
                }
            }

            @Override // com.byazt.p312cu.InterfaceC7431t
            /* JADX INFO: renamed from: vf */
            public void mo31337vf(InterfaceC7429dt interfaceC7429dt, IOException iOException) {
                iOException.getMessage();
                C9943vf.this.m47993vf();
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public boolean m48000t(JSONObject jSONObject) {
        if (jSONObject == null) {
            return false;
        }
        try {
            return jSONObject.optString("message").equalsIgnoreCase("success");
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: t */
    private static PublicKey m47992t() throws Exception {
        return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAKtjHB7PDkflFl5bX4x/25mE9x2/C6kd\n8wVgzXFiC67Jx+meptu1hL54XgnPnI+AvxXhEgN/+DZUmrRPdvB+UZECAwEAAQ==".getBytes(Charset.forName("UTF-8")), 2)));
    }

    /* JADX INFO: renamed from: vf */
    private boolean m47997vf(String str, String str2) throws Exception {
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(m47992t().getEncoded()));
        Signature signature = Signature.getInstance("Sha1withRSA");
        signature.initVerify(publicKeyGeneratePublic);
        signature.update(str.getBytes());
        return signature.verify(Base64.decode(str2.getBytes(Charset.forName("UTF-8")), 2));
    }

    /* JADX INFO: renamed from: i */
    private int m47991i(JSONObject jSONObject) {
        int iIndexOf;
        if (jSONObject == null) {
            return 0;
        }
        try {
            String strOptString = jSONObject.optString("s_sig_ts");
            if (strOptString == null || (iIndexOf = strOptString.indexOf("_")) < 5) {
                return 512;
            }
            String strSubstring = strOptString.substring(0, iIndexOf);
            String strSubstring2 = strOptString.substring(iIndexOf + 1);
            JSONObject jSONObjectMo34848g = m47993vf().mo34785dt().mo34768l().mo34848g();
            String strOptString2 = "";
            if (jSONObjectMo34848g != null) {
                strOptString2 = jSONObjectMo34848g.optString("device_id");
            }
            if (m47997vf(strOptString2 + "_" + strSubstring, strSubstring2)) {
                return Math.abs((System.currentTimeMillis() / 1000) - Long.valueOf(strSubstring).longValue()) > 300 ? 513 : 0;
            }
            return 512;
        } catch (Throwable unused) {
            return 512;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.byazt.p312cu.InterfaceC7432vf
    /* JADX INFO: renamed from: vf */
    public C9521a mo31339vf(JSONObject jSONObject) {
        InterfaceC7882y interfaceC7882yMo34768l;
        int i;
        boolean z;
        String str;
        boolean z2;
        int i2;
        InterfaceC7430i interfaceC7430iMo31341vf;
        int i3;
        InterfaceC7874dt interfaceC7874dtMo34785dt = m47993vf().mo34785dt();
        if (interfaceC7874dtMo34785dt == null || !interfaceC7874dtMo34785dt.mo34762dt() || jSONObject == null || jSONObject.length() <= 0 || (interfaceC7882yMo34768l = interfaceC7874dtMo34785dt.mo34768l()) == null) {
            return null;
        }
        InterfaceC7433w interfaceC7433wMo34849i = interfaceC7882yMo34768l.mo34849i();
        interfaceC7433wMo34849i.mo31343vf(interfaceC7882yMo34768l.mo34850mj());
        int iMo34847fo = interfaceC7882yMo34768l.mo34847fo();
        byte[] bArrMo34845a = interfaceC7882yMo34768l.mo34845a(jSONObject, iMo34847fo);
        if (bArrMo34845a == null) {
            interfaceC7433wMo34849i.mo31340a(interfaceC7882yMo34768l.mo34853vf(jSONObject).toString());
        } else {
            interfaceC7433wMo34849i.mo31345vf(m47986a(iMo34847fo), bArrMo34845a);
            interfaceC7433wMo34849i.mo31344vf("x-pglcypher", String.valueOf(iMo34847fo));
        }
        interfaceC7433wMo34849i.mo31344vf(RequestParamsUtils.USER_AGENT_KEY, interfaceC7874dtMo34785dt.mo34766i());
        String strMo31332dt = "error unknown";
        int iMo31334t = 0;
        try {
            interfaceC7430iMo31341vf = interfaceC7433wMo34849i.mo31341vf();
        } catch (Throwable unused) {
            i = 0;
            z = false;
        }
        if (interfaceC7430iMo31341vf == null) {
            return new C9521a(false, 0, "error unknown", false, "ignore");
        }
        if (!interfaceC7430iMo31341vf.mo31335vf() || TextUtils.isEmpty(interfaceC7430iMo31341vf.mo31331a())) {
            i3 = 0;
            z = false;
        } else {
            JSONObject jSONObject2 = new JSONObject(interfaceC7430iMo31341vf.mo31331a());
            int iOptInt = jSONObject2.optInt("code", -1);
            strMo31332dt = jSONObject2.optString("data", "");
            z = true;
            i3 = iOptInt == 20000 ? 1 : 0;
            if (iOptInt != 60005) {
                z = false;
            }
        }
        try {
            iMo31334t = interfaceC7430iMo31341vf.mo31334t();
            if (!interfaceC7430iMo31341vf.mo31335vf()) {
                strMo31332dt = interfaceC7430iMo31341vf.mo31332dt();
            }
            str = strMo31332dt;
            i2 = iMo31334t;
            z2 = i3;
        } catch (Throwable unused2) {
            i = iMo31334t;
            iMo31334t = i3;
            str = strMo31332dt;
            z2 = iMo31334t;
            i2 = i;
        }
        return new C9521a(z2, i2, str, z, "ignore");
    }

    /* JADX INFO: renamed from: w */
    private boolean m47998w(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    /* JADX INFO: renamed from: a */
    private String m47986a(int i) {
        if (i >= 4) {
            return "application/octet-stream";
        }
        return "application/octet-stream;tt-data=a";
    }
}
