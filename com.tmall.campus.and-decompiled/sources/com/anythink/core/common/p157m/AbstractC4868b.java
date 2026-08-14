package com.anythink.core.common.p157m;

import android.content.Context;
import android.text.TextUtils;
import com.anythink.core.api.AdError;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p157m.p158a.AbstractC4867k;
import com.anythink.core.common.p157m.p158a.C4862f;
import com.anythink.core.common.p157m.p158a.C4865i;
import com.anythink.core.common.p157m.p158a.C4866j;
import com.anythink.core.common.p157m.p158a.InterfaceC4858b;
import com.anythink.core.common.p157m.p158a.p159a.C4852a;
import com.anythink.core.common.p157m.p158a.p159a.C4853b;
import com.anythink.core.common.p157m.p158a.p159a.C4856e;
import com.anythink.core.common.p157m.p160b.C4869a;
import com.anythink.core.common.p157m.p160b.C4872d;
import com.anythink.core.common.p157m.p160b.C4874f;
import com.anythink.core.common.p157m.p160b.C4875g;
import com.anythink.core.common.p157m.p161c.InterfaceC4886i;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p191u.p192a.C5133a;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5200n;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.p204b.AbstractRunnableC5187f;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLException;
import mtopsdk.common.util.SymbolExpUtil;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.m.b */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4868b {

    /* JADX INFO: renamed from: a */
    private static final String f14934a = "http.loader";

    /* JADX INFO: renamed from: d */
    public static final int f14935d = 699;

    /* JADX INFO: renamed from: e */
    public static final int f14936e = 700;

    /* JADX INFO: renamed from: f */
    public static final int f14937f = 200;

    /* JADX INFO: renamed from: g */
    public static final String f14938g = "Content-Type";

    /* JADX INFO: renamed from: h */
    public static final String f14939h = "application/json";

    /* JADX INFO: renamed from: b */
    private final InterfaceC4886i f14940b = C4569s.m8182b().m8248Z();

    /* JADX INFO: renamed from: c */
    private C4872d f14941c;

    /* JADX INFO: renamed from: i */
    protected InterfaceC4915s f14942i;

    /* JADX INFO: renamed from: j */
    protected boolean f14943j;

    /* JADX INFO: renamed from: k */
    protected String f14944k;

    /* JADX INFO: renamed from: l */
    private InterfaceC4858b f14945l;

    /* JADX INFO: renamed from: m */
    private long f14946m;

    /* JADX INFO: renamed from: n */
    private boolean f14947n;

    /* JADX INFO: renamed from: o */
    private C4852a f14948o;

    /* JADX INFO: renamed from: x */
    private static void m11633x() {
    }

    /* JADX INFO: renamed from: y */
    private static void m11634y() {
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo7192a();

    /* JADX INFO: renamed from: a */
    public abstract Object mo7193a(Object obj);

    /* JADX INFO: renamed from: a */
    public abstract void mo7195a(AdError adError);

    /* JADX INFO: renamed from: a */
    public boolean mo11548a(int i) {
        return false;
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo7196b();

    /* JADX INFO: renamed from: c */
    public abstract Map<String, String> mo7197c();

    /* JADX INFO: renamed from: d */
    public abstract byte[] mo7198d();

    /* JADX INFO: renamed from: e */
    public abstract String mo7199e();

    /* JADX INFO: renamed from: f */
    public abstract Context mo7200f();

    /* JADX INFO: renamed from: g */
    public abstract String mo7201g();

    /* JADX INFO: renamed from: h */
    public abstract Map<String, Object> mo7202h();

    /* JADX INFO: renamed from: l */
    public abstract void mo7206l();

    /* JADX INFO: renamed from: m */
    public boolean mo7207m() {
        return false;
    }

    @Deprecated
    /* JADX INFO: renamed from: n */
    public int mo7208n() {
        return 0;
    }

    /* JADX INFO: renamed from: o */
    public C4872d mo7209o() {
        return null;
    }

    /* JADX INFO: renamed from: p */
    public boolean mo11549p() {
        return false;
    }

    /* JADX INFO: renamed from: r */
    public List<String> mo7590r() {
        return null;
    }

    /* JADX INFO: renamed from: s */
    public boolean mo11640s() {
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m11615a(AbstractC4868b abstractC4868b) {
        abstractC4868b.f14947n = false;
        return false;
    }

    /* JADX INFO: renamed from: a */
    public void mo7194a(int i, InterfaceC4915s interfaceC4915s) {
        this.f14943j = false;
        this.f14942i = interfaceC4915s;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        if (mo11549p()) {
            C5133a.m13904a().m13912a(anonymousClass1);
        } else {
            C5185d.m14395a().m14403a((AbstractRunnableC5187f) anonymousClass1, 10);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m11629t() {
        this.f14943j = true;
        InterfaceC4858b interfaceC4858b = this.f14945l;
        if (interfaceC4858b != null) {
            interfaceC4858b.mo11559a();
        }
    }

    /* JADX INFO: renamed from: q */
    public String mo11639q() {
        return "1.0";
    }

    /* JADX INFO: renamed from: i */
    public JSONObject mo7203i() {
        return C4902f.m11771a(mo7208n(), mo7590r());
    }

    /* JADX INFO: renamed from: j */
    public JSONObject mo7204j() {
        return C4902f.m11777b(mo7208n(), mo7590r());
    }

    /* JADX INFO: renamed from: k */
    public String mo7205k() {
        HashMap map = new HashMap();
        String strM14469a = C5196j.m14469a(mo7203i().toString());
        String strM14469a2 = C5196j.m14469a(mo7204j().toString());
        map.put(C4902f.f15113P, mo11639q());
        map.put("p", strM14469a);
        map.put(C4902f.f15121X, strM14469a2);
        ArrayList<String> arrayList = new ArrayList(map.size());
        arrayList.addAll(map.keySet());
        Collections.sort(arrayList);
        StringBuilder sb = new StringBuilder();
        for (String str : arrayList) {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(str);
            sb.append("=");
            sb.append(map.get(str));
        }
        map.put("sign", C5200n.m14601c(mo7201g() + sb.toString()));
        if (mo7202h() != null) {
            map.putAll(mo7202h());
        }
        Set<String> setKeySet = map.keySet();
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str2 : setKeySet) {
                jSONObject.put(str2, String.valueOf(map.get(str2)));
            }
            return jSONObject.toString();
        } catch (Exception unused) {
            return null;
        } catch (OutOfMemoryError unused2) {
            System.gc();
            return null;
        }
    }

    /* JADX INFO: renamed from: u */
    private String m11630u() {
        int iMo7192a = mo7192a();
        if ((iMo7192a != 1 && iMo7192a != 2) || iMo7192a == 2) {
            return "GET";
        }
        return "POST";
    }

    /* JADX INFO: renamed from: com.anythink.core.common.m.b$1, reason: invalid class name */
    public class AnonymousClass1 extends AbstractRunnableC5187f {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f14949a;

        public AnonymousClass1(int i) {
            this.f14949a = i;
        }

        @Override // com.anythink.core.common.p202v.p204b.AbstractRunnableC5187f
        /* JADX INFO: renamed from: a */
        public final void mo11641a() {
            C4874f c4874fMo11705a;
            try {
                AbstractC4868b abstractC4868b = AbstractC4868b.this;
                if (abstractC4868b.f14943j) {
                    abstractC4868b.m11638b(this.f14949a);
                    return;
                }
                AbstractC4868b.m11615a(abstractC4868b);
                C4569s.m8182b().m8244V();
                AbstractC4868b abstractC4868b2 = AbstractC4868b.this;
                abstractC4868b2.f14944k = abstractC4868b2.mo7196b();
                int iM15207aA = C5265d.m15349a().m15207aA();
                String strM11617b = AbstractC4868b.m11617b(AbstractC4868b.this);
                InterfaceC4915s interfaceC4915s = AbstractC4868b.this.f14942i;
                if (interfaceC4915s != null) {
                    interfaceC4915s.onLoadStart(this.f14949a);
                }
                if (AbstractC4868b.this.f14941c == null) {
                    AbstractC4868b abstractC4868b3 = AbstractC4868b.this;
                    abstractC4868b3.f14941c = abstractC4868b3.mo7209o();
                }
                if (AbstractC4868b.this.f14941c == null || AbstractC4868b.this.f14940b == null || (c4874fMo11705a = AbstractC4868b.this.f14940b.mo11705a(AbstractC4868b.this.f14941c)) == null || !c4874fMo11705a.m11698e()) {
                    InterfaceC4858b c4856e = AbstractC4868b.this.f14945l;
                    if (c4856e == null) {
                        if (AbstractC4868b.this.f14948o == null) {
                            AbstractC4868b.this.f14948o = new C4852a(AbstractC4868b.this.getClass().getName(), AbstractC4868b.this.f14944k);
                        }
                        C4862f.a aVarM11581a = new C4862f.a().m11581a(C5185d.m14395a().m14410c());
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        C4862f c4862fM11583a = aVarM11581a.m11582a(timeUnit).m11585c(timeUnit).m11584b(timeUnit).m11580a(AbstractC4868b.this.f14948o.m11551a(AbstractC4868b.this.f14941c)).m11579a(iM15207aA).m11583a();
                        c4856e = C5263b.m15102b(c4862fM11583a.f14901j) ? new C4856e(c4862fM11583a) : new C4853b(c4862fM11583a);
                        AbstractC4868b.this.f14945l = c4856e;
                    }
                    C4866j c4866jMo11558a = c4856e.mo11558a(new C4865i.a().m11592a(AbstractC4868b.this.f14944k).m11596b(strM11617b).m11597c(AbstractC4868b.m11628h(AbstractC4868b.this)).m11594a(AbstractC4868b.this.mo7198d()).m11593a(AbstractC4868b.m11627g(AbstractC4868b.this)).m11595a());
                    int i = c4866jMo11558a.f14923b;
                    if (i != 200 && i != 201 && i != 204 && !AbstractC4868b.this.mo11548a(i)) {
                        AbstractC4868b.m11621b(AbstractC4868b.this, c4866jMo11558a, this.f14949a);
                        return;
                    }
                    AbstractC4868b.m11614a(AbstractC4868b.this, c4866jMo11558a, this.f14949a);
                    return;
                }
                int iM11699f = c4874fMo11705a.m11699f();
                String strValueOf = String.valueOf(iM11699f);
                if (iM11699f == 200) {
                    AbstractC4868b.this.m11610a(this.f14949a, c4874fMo11705a.m11700g(), false);
                } else {
                    AbstractC4868b.this.m11637a(this.f14949a, iM11699f, "", ErrorCode.getErrorCode(ErrorCode.statuError, strValueOf, ""), false);
                }
            } catch (Throwable th) {
                AbstractC4868b.this.m11636a(0, 0, th.getMessage(), ErrorCode.getErrorCode(ErrorCode.httpStatuException, "0", th.getMessage()));
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m11623c(int i) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        if (mo11549p()) {
            C5133a.m13904a().m13912a(anonymousClass1);
        } else {
            C5185d.m14395a().m14403a((AbstractRunnableC5187f) anonymousClass1, 10);
        }
    }

    /* JADX INFO: renamed from: v */
    private Map<String, String> m11631v() {
        Map<String, String> mapMo7197c = mo7197c();
        if (mapMo7197c == null) {
            mapMo7197c = new HashMap<>();
        }
        if (C4569s.m8182b().m8303c("ua")) {
            mapMo7197c.put(RequestParamsUtils.USER_AGENT_KEY, C5201o.m14605a());
        }
        return mapMo7197c;
    }

    /* JADX INFO: renamed from: w */
    private String m11632w() {
        Map<String, String> mapMo7197c = mo7197c();
        if (mapMo7197c != null && mapMo7197c.containsKey("Content-Type")) {
            return mapMo7197c.get("Content-Type");
        }
        return "application/json";
    }

    /* JADX INFO: renamed from: a */
    public final void m11636a(int i, int i2, String str, AdError adError) {
        m11637a(i, i2, str, adError, true);
    }

    /* JADX INFO: renamed from: a */
    public final void m11637a(int i, int i2, String str, AdError adError, boolean z) {
        m11618b(i, i2, str, adError, z);
    }

    /* JADX INFO: renamed from: b */
    private void m11618b(int i, int i2, String str, AdError adError, boolean z) {
        if (this.f14947n) {
            return;
        }
        this.f14947n = true;
        InterfaceC4915s interfaceC4915s = this.f14942i;
        if (interfaceC4915s != null) {
            interfaceC4915s.onLoadError(i, str, adError);
        }
        if (z) {
            m11619b(i2, (Object) null);
        }
        mo7195a(adError);
        m11635z();
    }

    /* JADX INFO: renamed from: b */
    public final void m11638b(int i) {
        InterfaceC4915s interfaceC4915s = this.f14942i;
        if (interfaceC4915s != null) {
            interfaceC4915s.onLoadCanceled(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo7588a(int i, Object obj) {
        m11610a(i, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m11610a(int i, Object obj, boolean z) {
        if (this.f14947n) {
            return;
        }
        this.f14947n = true;
        InterfaceC4915s interfaceC4915s = this.f14942i;
        if (interfaceC4915s != null) {
            interfaceC4915s.onLoadFinish(i, obj);
        }
        if (z) {
            m11619b(200, obj);
            m11635z();
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m11616a(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes(SymbolExpUtil.CHARSET_UTF8));
            gZIPOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: b */
    private void m11619b(int i, Object obj) {
        C4872d c4872d;
        if (this.f14940b == null || (c4872d = this.f14941c) == null) {
            return;
        }
        String strM11686a = c4872d.m11686a();
        String strM11687b = this.f14941c.m11687b();
        C4874f c4874fM11688a = C4874f.m11688a();
        if (obj != null && (C4875g.f14988c.equals(strM11687b) || C4875g.f14989d.equals(strM11687b))) {
            c4874fM11688a.m11691a(obj);
        }
        long j = this.f14946m;
        if (j > 0) {
            c4874fM11688a.m11690a(j);
        }
        c4874fM11688a.m11689a(i);
        c4874fM11688a.m11692a(strM11686a);
        this.f14940b.mo11706a(c4874fM11688a, this.f14941c);
    }

    /* JADX INFO: renamed from: a */
    private void m11611a(C4866j c4866j) {
        Map<String, List<String>> map = c4866j.f14927f;
        if (map == null || map.isEmpty() || c4866j.f14923b != 699) {
            return;
        }
        try {
            List<String> list = map.get("Req-Next-Time");
            String str = (list == null || list.isEmpty()) ? "" : list.get(0);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.f14946m = Long.parseLong(str) * 1000;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11612a(C4866j c4866j, int i) {
        String strConcat;
        int i2;
        Throwable th = c4866j.f14925d;
        int i3 = c4866j.f14923b;
        String str = "";
        String message = th != null ? th.getMessage() : "";
        if (th instanceof UnknownHostException) {
            strConcat = "UnknownHostException: ".concat(String.valueOf(message));
            i2 = -1000;
        } else if (th instanceof ConnectException) {
            strConcat = "ConnectException: ".concat(String.valueOf(message));
            i2 = -1001;
        } else if (th instanceof SSLException) {
            strConcat = "SSLException: ".concat(String.valueOf(message));
            i2 = C4913q.f15301g;
        } else if (th instanceof SocketException) {
            strConcat = "SocketException: ".concat(String.valueOf(message));
            i2 = C4913q.f15302h;
        } else if (th instanceof SocketTimeoutException) {
            strConcat = "SocketTimeoutException: ".concat(String.valueOf(message));
            i2 = -1002;
        } else if (th instanceof ConnectTimeoutException) {
            strConcat = "ConnectTimeoutException: ".concat(String.valueOf(message));
            i2 = -1003;
        } else if (th instanceof IOException) {
            strConcat = "IOException: ".concat(String.valueOf(message));
            i2 = C4913q.f15303i;
        } else {
            if (th == null) {
                strConcat = c4866j.f14924c;
            } else if (!TextUtils.isEmpty(c4866j.f14924c)) {
                strConcat = "Msg: " + c4866j.f14924c + "Exception: " + th + ", Message: " + message;
            } else {
                strConcat = "Exception: " + th + ", Message: " + message;
            }
            i2 = -9998;
        }
        if (m11606A()) {
            strConcat = "cus-dns,".concat(String.valueOf(strConcat));
        }
        String str2 = strConcat;
        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.httpStatuException, String.valueOf(i2), str2);
        Map<String, List<String>> map = c4866j.f14927f;
        if (map != null && !map.isEmpty() && c4866j.f14923b == 699) {
            try {
                List<String> list = map.get("Req-Next-Time");
                if (list != null && !list.isEmpty()) {
                    str = list.get(0);
                }
                if (!TextUtils.isEmpty(str)) {
                    this.f14946m = Long.parseLong(str) * 1000;
                }
            } catch (Throwable unused) {
            }
        }
        m11618b(i, i3, str2, errorCode, true);
    }

    /* JADX INFO: renamed from: b */
    private void m11620b(C4866j c4866j, int i) {
        String strMo11563b;
        JSONObject jSONObject;
        int i2 = c4866j.f14923b;
        try {
            AbstractC4867k abstractC4867k = c4866j.f14926e;
            String strTrim = "";
            if (abstractC4867k == null) {
                strMo11563b = "";
            } else if (mo11640s()) {
                strMo11563b = abstractC4867k.mo11564c();
            } else {
                strMo11563b = abstractC4867k.mo11563b();
            }
            if (!mo11548a(i2) && (i2 == 201 || i2 == 204)) {
                mo7588a(i, mo7193a((Object) null));
                return;
            }
            if (mo7207m()) {
                if (!TextUtils.isEmpty(strMo11563b)) {
                    strTrim = strMo11563b.trim();
                    try {
                        jSONObject = new JSONObject(strTrim);
                    } catch (Throwable unused) {
                        jSONObject = new JSONObject();
                    }
                } else {
                    jSONObject = new JSONObject();
                }
                int iOptInt = jSONObject.optInt("code", 0);
                if (iOptInt == 0) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C4559i.e.f11384e);
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    mo7588a(i, mo7193a(jSONObjectOptJSONObject));
                    return;
                }
                m11636a(i, C4913q.f15306l, strTrim, ErrorCode.getErrorCode(ErrorCode.statuError, String.valueOf(iOptInt), strTrim));
                return;
            }
            mo7588a(i, mo7193a((Object) (strMo11563b != null ? strMo11563b.trim() : null)));
        } catch (Throwable th) {
            m11636a(i, i2, th.getMessage(), ErrorCode.getErrorCode(ErrorCode.httpStatuException, String.valueOf(i2), th.getMessage()));
        }
    }

    /* JADX INFO: renamed from: z */
    private void m11635z() {
        C4852a c4852a;
        if (!m11606A() || (c4852a = this.f14948o) == null) {
            return;
        }
        C5160f.m14130a(c4852a.m11552a());
    }

    /* JADX INFO: renamed from: A */
    private boolean m11606A() {
        C4852a c4852a = this.f14948o;
        C4869a c4869aM11552a = c4852a != null ? c4852a.m11552a() : null;
        return c4869aM11552a != null && c4869aM11552a.m11667o();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m11617b(AbstractC4868b abstractC4868b) {
        int iMo7192a = abstractC4868b.mo7192a();
        if ((iMo7192a != 1 && iMo7192a != 2) || iMo7192a == 2) {
            return "GET";
        }
        return "POST";
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ Map m11627g(AbstractC4868b abstractC4868b) {
        Map<String, String> mapMo7197c = abstractC4868b.mo7197c();
        if (mapMo7197c == null) {
            mapMo7197c = new HashMap<>();
        }
        if (C4569s.m8182b().m8303c("ua")) {
            mapMo7197c.put(RequestParamsUtils.USER_AGENT_KEY, C5201o.m14605a());
        }
        return mapMo7197c;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ String m11628h(AbstractC4868b abstractC4868b) {
        Map<String, String> mapMo7197c = abstractC4868b.mo7197c();
        if (mapMo7197c == null || !mapMo7197c.containsKey("Content-Type")) {
            return "application/json";
        }
        return mapMo7197c.get("Content-Type");
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m11614a(AbstractC4868b abstractC4868b, C4866j c4866j, int i) {
        String strMo11563b;
        JSONObject jSONObject;
        int i2 = c4866j.f14923b;
        try {
            AbstractC4867k abstractC4867k = c4866j.f14926e;
            String strTrim = "";
            if (abstractC4867k == null) {
                strMo11563b = "";
            } else if (abstractC4868b.mo11640s()) {
                strMo11563b = abstractC4867k.mo11564c();
            } else {
                strMo11563b = abstractC4867k.mo11563b();
            }
            if (!abstractC4868b.mo11548a(i2) && (i2 == 201 || i2 == 204)) {
                abstractC4868b.mo7588a(i, abstractC4868b.mo7193a((Object) null));
                return;
            }
            if (abstractC4868b.mo7207m()) {
                if (!TextUtils.isEmpty(strMo11563b)) {
                    strTrim = strMo11563b.trim();
                    try {
                        jSONObject = new JSONObject(strTrim);
                    } catch (Throwable unused) {
                        jSONObject = new JSONObject();
                    }
                } else {
                    jSONObject = new JSONObject();
                }
                int iOptInt = jSONObject.optInt("code", 0);
                if (iOptInt == 0) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C4559i.e.f11384e);
                    if (jSONObjectOptJSONObject == null) {
                        jSONObjectOptJSONObject = new JSONObject();
                    }
                    abstractC4868b.mo7588a(i, abstractC4868b.mo7193a(jSONObjectOptJSONObject));
                    return;
                }
                abstractC4868b.m11636a(i, C4913q.f15306l, strTrim, ErrorCode.getErrorCode(ErrorCode.statuError, String.valueOf(iOptInt), strTrim));
                return;
            }
            abstractC4868b.mo7588a(i, abstractC4868b.mo7193a((Object) (strMo11563b != null ? strMo11563b.trim() : null)));
        } catch (Throwable th) {
            abstractC4868b.m11636a(i, i2, th.getMessage(), ErrorCode.getErrorCode(ErrorCode.httpStatuException, String.valueOf(i2), th.getMessage()));
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m11621b(AbstractC4868b abstractC4868b, C4866j c4866j, int i) {
        String strConcat;
        int i2;
        Throwable th = c4866j.f14925d;
        int i3 = c4866j.f14923b;
        String str = "";
        String message = th != null ? th.getMessage() : "";
        if (th instanceof UnknownHostException) {
            strConcat = "UnknownHostException: ".concat(String.valueOf(message));
            i2 = -1000;
        } else if (th instanceof ConnectException) {
            strConcat = "ConnectException: ".concat(String.valueOf(message));
            i2 = -1001;
        } else if (th instanceof SSLException) {
            strConcat = "SSLException: ".concat(String.valueOf(message));
            i2 = C4913q.f15301g;
        } else if (th instanceof SocketException) {
            strConcat = "SocketException: ".concat(String.valueOf(message));
            i2 = C4913q.f15302h;
        } else if (th instanceof SocketTimeoutException) {
            strConcat = "SocketTimeoutException: ".concat(String.valueOf(message));
            i2 = -1002;
        } else if (th instanceof ConnectTimeoutException) {
            strConcat = "ConnectTimeoutException: ".concat(String.valueOf(message));
            i2 = -1003;
        } else if (th instanceof IOException) {
            strConcat = "IOException: ".concat(String.valueOf(message));
            i2 = C4913q.f15303i;
        } else {
            if (th == null) {
                strConcat = c4866j.f14924c;
            } else if (!TextUtils.isEmpty(c4866j.f14924c)) {
                strConcat = "Msg: " + c4866j.f14924c + "Exception: " + th + ", Message: " + message;
            } else {
                strConcat = "Exception: " + th + ", Message: " + message;
            }
            i2 = -9998;
        }
        if (abstractC4868b.m11606A()) {
            strConcat = "cus-dns,".concat(String.valueOf(strConcat));
        }
        String str2 = strConcat;
        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.httpStatuException, String.valueOf(i2), str2);
        Map<String, List<String>> map = c4866j.f14927f;
        if (map != null && !map.isEmpty() && c4866j.f14923b == 699) {
            try {
                List<String> list = map.get("Req-Next-Time");
                if (list != null && !list.isEmpty()) {
                    str = list.get(0);
                }
                if (!TextUtils.isEmpty(str)) {
                    abstractC4868b.f14946m = Long.parseLong(str) * 1000;
                }
            } catch (Throwable unused) {
            }
        }
        abstractC4868b.m11618b(i, i3, str2, errorCode, true);
    }
}
