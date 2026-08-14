package com.byazt.lzt;

import android.text.TextUtils;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8156t;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p534mz.C9039a;
import com.byazt.p551nt.C9233ju;
import com.byazt.p551nt.C9238n;
import com.byazt.p551nt.C9239ot;
import com.byazt.p551nt.C9243t;
import com.byazt.p575oy.C9390c;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.C10287a;
import com.byazt.p720vi.C10338i;
import com.byazt.p791yk.C10919i;
import com.byazt.p791yk.C10922vf;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11143tn;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.util.Constants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.lzt.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2199, 63})
public class C8877a implements InterfaceC8878vf<C10922vf> {

    /* JADX INFO: renamed from: vf */
    public static final byte[] f39292vf = new byte[0];

    @Override // com.byazt.lzt.InterfaceC8878vf
    /* JADX INFO: renamed from: vf */
    public boolean mo41292vf() {
        InterfaceC9809i interfaceC9809iM43561w = C9238n.m43561w();
        return (C8155a.m36855a().m41473dt() || interfaceC9809iM43561w == null || !interfaceC9809iM43561w.getArmorLoadStatus()) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007c  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C10919i m41286vf(String str, byte[] bArr, boolean z) {
        String str2;
        boolean z2;
        String str3;
        C10338i c10338iM53991a = C9039a.m42502vf().m42503a().m53991a();
        c10338iM53991a.m50510vf(str);
        String strM36932y = C8157vf.m36867l().m36932y();
        if (!TextUtils.isEmpty(strM36932y)) {
            c10338iM53991a.m50504a("X-Tt-Env", strM36932y);
            c10338iM53991a.m50504a("x-use-ppe", "1");
        }
        if (!z) {
            str2 = "application/octet-stream;tt-data=a";
        } else {
            c10338iM53991a.m50504a("x-pglcypher", "4");
            c10338iM53991a.m50504a(Constants.Protocol.CONTENT_ENCODING, "union_sdk_encode");
            str2 = "application/octet-stream";
        }
        c10338iM53991a.m50504a(RequestParamsUtils.USER_AGENT_KEY, C10287a.f46706vf);
        c10338iM53991a.m50521vf(str2, bArr);
        C11065a c11065aMo50499vf = c10338iM53991a.mo50499vf();
        boolean z3 = true;
        if (c11065aMo50499vf != null) {
            try {
            } catch (JSONException e) {
                C8651a.m40003dt("uploadEvent", "ignore:" + e.toString());
                C8826qa.m41139vf(e);
            }
            z2 = m41287vf(new JSONObject(c11065aMo50499vf.m53978i()));
        }
        int iM53974a = c11065aMo50499vf != null ? c11065aMo50499vf.m53974a() : 0;
        if (z2 || iM53974a != 200) {
            if (c11065aMo50499vf == null) {
                str3 = "error unknown";
            } else {
                String strM53981t = c11065aMo50499vf.m53981t();
                if (z2) {
                    str3 = strM53981t;
                } else {
                    str3 = strM53981t + "::" + c11065aMo50499vf.m53978i();
                }
            }
            z3 = false;
        } else {
            str3 = "server say not success";
        }
        return new C10919i(z2, iM53974a, str3, z3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0070  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private C10919i m41285vf(String str, byte[] bArr) {
        boolean z;
        String str2;
        C10338i c10338iM53991a = C9039a.m42502vf().m42503a().m53991a();
        c10338iM53991a.m50510vf(str);
        String strM36932y = C8157vf.m36867l().m36932y();
        if (!TextUtils.isEmpty(strM36932y)) {
            c10338iM53991a.m50504a("X-Tt-Env", strM36932y);
            c10338iM53991a.m50504a("x-use-ppe", "1");
        }
        c10338iM53991a.m50504a(RequestParamsUtils.USER_AGENT_KEY, C10287a.f46706vf);
        c10338iM53991a.m50504a(Constants.Protocol.CONTENT_ENCODING, "union_sdk_encode");
        c10338iM53991a.m50521vf("application/json; charset=utf-8", bArr);
        C11065a c11065aMo50499vf = c10338iM53991a.mo50499vf();
        boolean z2 = true;
        if (c11065aMo50499vf != null) {
            try {
            } catch (JSONException e) {
                C8651a.m40003dt("uploadEvent", "ignore:" + e.toString());
                C8826qa.m41139vf(e);
            }
            z = m41287vf(new JSONObject(c11065aMo50499vf.m53978i()));
        }
        int iM53974a = c11065aMo50499vf != null ? c11065aMo50499vf.m53974a() : 0;
        if (z || iM53974a != 200) {
            if (c11065aMo50499vf == null) {
                str2 = "error unknown";
            } else {
                String strM53981t = c11065aMo50499vf.m53981t();
                if (z) {
                    str2 = strM53981t;
                } else {
                    str2 = strM53981t + "::" + c11065aMo50499vf.m53978i();
                }
            }
            z2 = false;
        } else {
            str2 = "server say not success";
        }
        return new C10919i(z, iM53974a, str2, z2);
    }

    @Override // com.byazt.lzt.InterfaceC8878vf
    /* JADX INFO: renamed from: vf */
    public C10919i mo41291vf(List<C10922vf> list) {
        if (list == null) {
            return null;
        }
        try {
            if (list.isEmpty()) {
                return null;
            }
            C8651a.m40000a(MediationConstant.TAG, "--==-- v3: " + list.size());
            boolean zMo41292vf = mo41292vf();
            byte[] bArrM41289vf = m41289vf(list, zMo41292vf);
            if (bArrM41289vf != null && bArrM41289vf.length > 0) {
                return m41286vf(C8156t.m36860a(), bArrM41289vf, zMo41292vf);
            }
            return m41285vf(C8156t.m36860a(), C9390c.m44357a().m52400us() == 1 ? f39292vf : m41283dt(list));
        } catch (Throwable th) {
            C8651a.m40003dt("ReportNetApiImpl", "uploadEvent error:");
            C8826qa.m41139vf(th);
            return new C10919i(false, 509, "service_busy", false);
        }
    }

    /* JADX INFO: renamed from: a */
    private byte[] m41282a(List<C10922vf> list) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONObject jSONObjectM41284t = m41284t(list);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        try {
            try {
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } catch (IOException e) {
                    C8826qa.m41139vf(e);
                }
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            gZIPOutputStream.write(jSONObjectM41284t.toString().getBytes());
            gZIPOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream2 = gZIPOutputStream;
            C8826qa.m41139vf(e);
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                try {
                    gZIPOutputStream2.close();
                } catch (IOException e4) {
                    C8826qa.m41139vf(e4);
                }
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: t */
    private JSONObject m41284t(List<C10922vf> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("http_user_agent", ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getUserAgent());
            jSONObject.put("client_ip", C11143tn.m54635vf());
            jSONObject.put(ProtocolConst.VAL_POSITION_HEADER, C9239ot.m43562a());
            JSONArray jSONArray = new JSONArray();
            Iterator<C10922vf> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().f49564a);
            }
            jSONObject.put("event_v3", jSONArray);
            jSONObject.put("magic_tag", "ss_app_log");
            jSONObject.put("_gen_time", System.currentTimeMillis());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private byte[] m41289vf(List<C10922vf> list, boolean z) throws Throwable {
        byte[] bArrM41282a = m41282a(list);
        InterfaceC9809i interfaceC9809iM43561w = C9238n.m43561w();
        if (bArrM41282a == null) {
            return null;
        }
        if (z) {
            return interfaceC9809iM43561w.encrypt(bArrM41282a);
        }
        return m41290vf(bArrM41282a, bArrM41282a.length);
    }

    /* JADX INFO: renamed from: dt */
    private byte[] m41283dt(List<C10922vf> list) {
        try {
            return m41288vf(C9243t.m43601vf(m41284t(list)).toString());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private byte[] m41288vf(String str) {
        try {
            return str == null ? new byte[0] : str.getBytes(SymbolExpUtil.CHARSET_UTF8);
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: vf */
    private byte[] m41290vf(byte[] bArr, int i) {
        if (bArr != null && i > 0) {
            try {
                if (bArr.length == i) {
                    return C9233ju.m43529vf(bArr, i);
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m41287vf(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.optInt("code") != 20000) {
                    return "success".equals(jSONObject.optString("message"));
                }
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
