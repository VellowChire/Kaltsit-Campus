package com.smartdigimkt.p1425w;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.basead.C4463a;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.smartdigimkt.p1308d0.C17628a;
import com.smartdigimkt.p1308d0.C17632e;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1343i3.C18080i;
import com.smartdigimkt.p1361l3.C18190a;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.AbstractC19070p;
import com.smartdigimkt.p1419v.C19060g0;
import com.smartdigimkt.p1419v.C19079y;
import com.smartdigimkt.p1437y.AbstractC19210e;
import com.smartdigimkt.p1437y.AbstractC19213h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19251o;
import com.smartdigimkt.p1448z4.AbstractC19311f;
import com.smartdigimkt.sdk.api.IOfferClickHandler;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebLandPageActivity;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.w.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C19133g extends AbstractC19128b {

    /* JADX INFO: renamed from: h */
    public final boolean f70472h;

    /* JADX INFO: renamed from: i */
    public C19132f f70473i;

    /* JADX INFO: renamed from: j */
    public C17639l f70474j;

    /* JADX INFO: renamed from: k */
    public C19137k f70475k;

    public C19133g(C19127a c19127a) {
        C18016a c18016a;
        super(c19127a);
        this.f70474j = null;
        AbstractC18074c abstractC18074c = this.f70456c;
        if (abstractC18074c == null || (c18016a = this.f70457d) == null) {
            return;
        }
        AbstractC18075d abstractC18075d = c18016a.f66605r;
        boolean z = false;
        if (!(abstractC18074c instanceof C18073b) ? !(!(abstractC18074c instanceof C18190a) || ((C18190a) abstractC18074c).f67602r0 != 1) : !(!(abstractC18075d instanceof C18080i) || ((C18080i) abstractC18075d).f67016Y1 != 1)) {
            z = true;
        }
        this.f70472h = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0204  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C19145s m78078a(int i, String str) {
        C19131e c19131e;
        C19145s c19145s;
        C19145s c19145s2;
        C19131e c19131e2;
        C19131e c19131e3;
        boolean z;
        C17628a c17628a;
        C19145s c19145sM78076a;
        C19137k c19137k;
        int i2 = i;
        if (i2 == 2) {
            return new C19145s(true);
        }
        if (i2 == 1 && (c19137k = this.f70475k) != null) {
            C19145s c19145sM78082b = c19137k.m78082b();
            if (c19145sM78082b.f70499a) {
                return c19145sM78082b;
            }
            i2 = 3;
        }
        if ((!TextUtils.isEmpty(this.f70456c.f66785q) || !TextUtils.isEmpty(this.f70456c.f66779k)) && (c19131e = this.f70459f) != null && i2 == 3) {
            c19131e.mo77036a(false);
        }
        if (!TextUtils.isEmpty(this.f70456c.f66781m) && this.f70456c.f66783o == 4 && (c19145sM78076a = m78076a(this.f70474j)) != null) {
            return c19145sM78076a;
        }
        C17639l c17639l = this.f70474j;
        if (c17639l != null && (c17628a = c17639l.f65418g) != null && this.f70456c.f66783o == 4) {
            if (c17639l.f65421j) {
                C17795b c17795bM78226e = C19229g.m78213f().m78226e();
                boolean z2 = c17795bM78226e != null && c17795bM78226e.m76780a();
                C17628a c17628a2 = this.f70474j.f65418g;
                c17628a2.f65369j = z2 ? c17795bM78226e.checkDataFetchType(this.f70456c, this.f70457d) : c17628a2.f65369j;
            } else {
                c17628a.f65369j = 3;
            }
        }
        C19144r c19144r = this.f70458e;
        if (c19144r != null) {
            c19144r.m78084a();
        }
        String str2 = TextUtils.isEmpty(str) ? this.f70456c.f66778j : str;
        if (TextUtils.isEmpty(str2)) {
            C19131e c19131e4 = this.f70459f;
            if (c19131e4 != null) {
                c19131e4.mo77039c();
            }
            return new C19145s(false);
        }
        C18016a c18016a = this.f70457d;
        if (c18016a != null && AbstractC19210e.m78183a(str2, c18016a.f66605r)) {
            Log.d("sdm", "Offer click result FilterDeeplinkByScheme.");
            AbstractC19029h.m77912a(3, this.f70457d, this.f70456c);
            C19131e c19131e5 = this.f70459f;
            if (c19131e5 != null) {
                c19131e5.mo77039c();
            }
            return new C19145s(false);
        }
        int i3 = this.f70456c.f66783o;
        if (i3 == 1) {
            c19145s = new C19145s(true);
            boolean z3 = (str2 == null || str2.startsWith("http")) ? false : true;
            if (AbstractC19210e.m78176a(this.f70455b, this.f70457d, this.f70456c, str2).f70286a != 0 && !z3) {
                C18016a c18016a2 = this.f70457d;
                int i4 = c18016a2.f66605r.f66925s;
                if (i4 != 0 && i4 == 2) {
                    AbstractC18074c abstractC18074c = this.f70456c;
                    IOfferClickHandler iOfferClickHandler = this.f70460g;
                    Context context = this.f70455b;
                    Intent intent = new Intent();
                    intent.setClass(context, WebLandPageActivity.class);
                    intent.putExtra(C4463a.a.f10388c, abstractC18074c);
                    intent.putExtra(C4463a.a.f10390e, c18016a2);
                    intent.putExtra(C4463a.a.f10394i, str2);
                    intent.putExtra(C4463a.a.f10401p, -1);
                    intent.putExtra(C4463a.a.f10402q, true);
                    intent.putExtra("extra_need_limit_redirect", true);
                    if (iOfferClickHandler != null) {
                        intent.putExtra(C4463a.a.f10396k, iOfferClickHandler);
                    }
                    intent.addFlags(268435456);
                    context.startActivity(intent);
                } else {
                    AbstractC19311f.m78416a(str2);
                }
            }
        } else {
            if (i3 == 2) {
                if (i2 != 4) {
                    AbstractC19311f.m78416a(str2);
                    c19145s2 = new C19145s(true);
                    c19131e2 = this.f70459f;
                    if (c19131e2 != null) {
                    }
                    return c19145s2;
                }
                c19131e3 = this.f70459f;
                if (c19131e3 != null) {
                    z = true;
                    c19145s = new C19145s(z);
                }
                c19131e2 = this.f70459f;
                if (c19131e2 != null) {
                }
                return c19145s2;
            }
            if (i3 != 3) {
                if (i3 != 4) {
                    c19145s2 = i3 != 6 ? m78079b(str2) : m78079b(str2);
                } else {
                    C17639l c17639l2 = this.f70474j;
                    if (c17639l2 == null || !c17639l2.f65421j || TextUtils.isEmpty(str2)) {
                        AbstractC19311f.m78416a(str2);
                    } else if (!AbstractC19070p.m77976a(this.f70455b, this.f70457d, this.f70456c, m78075a(), str2, new C19060g0())) {
                        AbstractC19311f.m78416a(str2);
                    }
                    c19145s2 = new C19145s(true);
                }
                c19131e2 = this.f70459f;
                if (c19131e2 != null) {
                    c19131e2.mo77039c();
                }
                return c19145s2;
            }
            c19131e3 = this.f70459f;
            if (c19131e3 != null || c19131e3.mo77037a(str2, this.f70460g)) {
                z = true;
            } else {
                AbstractC18074c abstractC18074c2 = this.f70456c;
                C18016a c18016a3 = this.f70457d;
                IOfferClickHandler iOfferClickHandler2 = this.f70460g;
                boolean z4 = (i2 == 4 || i2 == 5) ? false : true;
                Context context2 = this.f70455b;
                Intent intent2 = new Intent();
                intent2.setClass(context2, WebLandPageActivity.class);
                intent2.putExtra(C4463a.a.f10388c, abstractC18074c2);
                intent2.putExtra(C4463a.a.f10390e, c18016a3);
                intent2.putExtra(C4463a.a.f10394i, str2);
                intent2.putExtra(C4463a.a.f10401p, -1);
                intent2.putExtra(C4463a.a.f10402q, z4);
                z = true;
                intent2.putExtra("extra_need_limit_redirect", true);
                if (iOfferClickHandler2 != null) {
                    intent2.putExtra(C4463a.a.f10396k, iOfferClickHandler2);
                }
                intent2.addFlags(268435456);
                context2.startActivity(intent2);
            }
            c19145s = new C19145s(z);
        }
        c19145s2 = c19145s;
        c19131e2 = this.f70459f;
        if (c19131e2 != null) {
        }
        return c19145s2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0160  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m78080b() {
        String strM78081c;
        C19132f c19132f;
        HttpURLConnection httpURLConnection;
        C19131e c19131e = this.f70459f;
        if (c19131e != null) {
            c19131e.mo77038b();
            this.f70459f.mo77035a();
        }
        C19144r c19144r = this.f70458e;
        if (c19144r != null) {
            this.f70474j = c19144r.f70495b;
        }
        String str = this.f70456c.f66780l;
        if (str == null) {
            str = "";
        }
        String str2 = this.f70457d.f66593f;
        if (str2 == null) {
            str2 = "";
        }
        String strM78191a = AbstractC19213h.m78191a(str.replaceAll("\\{req_id\\}", str2), this.f70474j, System.currentTimeMillis(), this.f70456c, true, null);
        AbstractC18074c abstractC18074c = this.f70456c;
        C17632e c17632e = (abstractC18074c != null && abstractC18074c.f66784p == 42 && abstractC18074c.f66783o == 4) ? new C17632e("", "") : new C17632e(strM78191a, "");
        C19079y c19079yM77982a = C19079y.m77982a();
        int iMo76847e = this.f70456c.mo76847e();
        String str3 = this.f70456c.f66765a;
        c19079yM77982a.f70325a.put(iMo76847e + str3, c17632e);
        String str4 = "";
        AbstractC18074c abstractC18074c2 = this.f70456c;
        int i = abstractC18074c2.f66783o;
        boolean z = false;
        if (i == 1) {
            if (!strM78191a.startsWith("http")) {
                return strM78191a;
            }
            C19132f c19132f2 = this.f70473i;
            if (c19132f2 != null && System.currentTimeMillis() - c19132f2.f70469a <= c19132f2.f70470b) {
                z = true;
            }
            if (this.f70472h) {
                str4 = this.f70456c.f66778j;
                if (z) {
                    str4 = this.f70473i.f70471c;
                }
            }
            if (!z) {
                String strM78081c2 = m78081c(strM78191a);
                if (TextUtils.isEmpty(str4)) {
                    str4 = strM78081c2;
                }
                if (!TextUtils.isEmpty(strM78081c2)) {
                    this.f70473i = m78077a(strM78081c2);
                }
            } else if (TextUtils.isEmpty(str4)) {
                str4 = this.f70473i.f70471c;
            }
            return TextUtils.isEmpty(str4) ? c17632e.f65396a : str4;
        }
        ?? r10 = 0;
        String queryParameter = null;
        c17632e = null;
        c17632e = null;
        C17632e c17632e2 = null;
        if (i == 2 || i == 3) {
            String strM78081c3 = "";
            if (abstractC18074c2.f66784p == 42 && !TextUtils.isEmpty(abstractC18074c2.f66779k)) {
                strM78081c3 = m78081c(strM78191a);
                try {
                    queryParameter = Uri.parse(strM78081c3).getQueryParameter("qz_gdt");
                } catch (Throwable unused) {
                }
                c17632e.f65397b = queryParameter;
                C19079y c19079yM77982a2 = C19079y.m77982a();
                int iMo76847e2 = this.f70456c.mo76847e();
                String str5 = this.f70456c.f66765a;
                c19079yM77982a2.f70325a.put(iMo76847e2 + str5, c17632e);
            }
            return TextUtils.isEmpty(strM78081c3) ? c17632e.f65396a : strM78081c3;
        }
        if (i != 4) {
            return c17632e.f65396a;
        }
        if (abstractC18074c2.f66784p == 42 && TextUtils.isEmpty(c17632e.f65396a)) {
            C18016a c18016a = this.f70457d;
            AbstractC18074c abstractC18074c3 = this.f70456c;
            try {
                try {
                    httpURLConnection = (HttpURLConnection) new URL(strM78191a).openConnection();
                    try {
                        httpURLConnection.setRequestMethod("GET");
                        httpURLConnection.setInstanceFollowRedirects(false);
                        httpURLConnection.setConnectTimeout(30000);
                        httpURLConnection.connect();
                        int responseCode = httpURLConnection.getResponseCode();
                        if (responseCode == 200) {
                            InputStream inputStream = httpURLConnection.getInputStream();
                            InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
                            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                            StringBuilder sb = new StringBuilder();
                            while (true) {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                            }
                            JSONObject jSONObjectOptJSONObject = new JSONObject(sb.toString()).optJSONObject("data");
                            C17632e c17632e3 = new C17632e(jSONObjectOptJSONObject.optString("dstlink"), jSONObjectOptJSONObject.optString("clickid"));
                            bufferedReader.close();
                            inputStreamReader.close();
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            httpURLConnection.disconnect();
                            c17632e2 = c17632e3;
                        } else {
                            AbstractC19029h.m77941b(c18016a, abstractC18074c3, abstractC18074c3.f66780l, strM78191a, responseCode + "", "");
                            httpURLConnection.disconnect();
                        }
                    } catch (Exception e) {
                        e = e;
                        AbstractC19029h.m77941b(c18016a, abstractC18074c3, abstractC18074c3.f66780l, strM78191a, "", e.getMessage());
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    r10 = abstractC18074c2;
                    if (r10 != 0) {
                        r10.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
                httpURLConnection = null;
            } catch (Throwable th2) {
                th = th2;
                if (r10 != 0) {
                }
                throw th;
            }
            if (c17632e2 != null) {
                c17632e.f65396a = c17632e2.f65396a;
                c17632e.f65397b = c17632e2.f65397b;
            }
        }
        C19132f c19132f3 = this.f70473i;
        if (c19132f3 == null || System.currentTimeMillis() - c19132f3.f70469a > c19132f3.f70470b) {
            strM78081c = m78081c(c17632e.f65396a);
            if (!TextUtils.isEmpty(strM78081c)) {
                synchronized (this) {
                    c19132f = new C19132f();
                    c19132f.f70471c = strM78081c;
                    c19132f.f70470b = this.f70457d.f66605r.f66837O;
                    c19132f.f70469a = System.currentTimeMillis();
                }
                this.f70473i = c19132f;
            }
        } else {
            strM78081c = this.f70473i.f70471c;
        }
        C19079y c19079yM77982a3 = C19079y.m77982a();
        int iMo76847e3 = this.f70456c.mo76847e();
        String str6 = this.f70456c.f66765a;
        c19079yM77982a3.f70325a.put(iMo76847e3 + str6, c17632e);
        if (TextUtils.isEmpty(strM78081c)) {
            return c17632e.f65396a;
        }
        this.f70474j.f65421j = true;
        return strM78081c;
    }

    /* JADX INFO: renamed from: c */
    public final String m78081c(String str) throws Throwable {
        String str2;
        HttpURLConnection httpURLConnection;
        boolean z = false;
        String headerField = str;
        for (int i = 0; i < 10; i++) {
            HttpURLConnection httpURLConnection2 = null;
            try {
                try {
                    httpURLConnection = (HttpURLConnection) new URL(headerField).openConnection();
                } catch (Exception e) {
                    e = e;
                    str2 = headerField;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.setInstanceFollowRedirects(false);
                AbstractC18075d abstractC18075d = this.f70457d.f66605r;
                if (abstractC18075d != null && AbstractC19070p.m77977a(abstractC18075d, 9)) {
                    String strM78292p = AbstractC19244h.m78292p();
                    if (!TextUtils.isEmpty(strM78292p)) {
                        httpURLConnection.addRequestProperty(RequestParamsUtils.USER_AGENT_KEY, strM78292p);
                    }
                }
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                    headerField = httpURLConnection.getHeaderField("Location");
                    if (!AbstractC19210e.m78185b(headerField)) {
                        if (!headerField.contains("." + AbstractC19251o.f71020g) && headerField.startsWith("http")) {
                            httpURLConnection.disconnect();
                            httpURLConnection.disconnect();
                        }
                    }
                    z = true;
                }
                if (z || responseCode == 200) {
                    httpURLConnection.disconnect();
                    return headerField;
                }
                AbstractC19029h.m77941b(this.f70457d, this.f70456c, str, headerField, responseCode + "", "");
                httpURLConnection.disconnect();
                return "";
            } catch (Exception e2) {
                e = e2;
                str2 = headerField;
                httpURLConnection2 = httpURLConnection;
                AbstractC19029h.m77941b(this.f70457d, this.f70456c, str, str2, "", e.getMessage());
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return "";
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection2 = httpURLConnection;
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                throw th;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public final synchronized C19132f m78077a(String str) {
        C19132f c19132f;
        c19132f = new C19132f();
        c19132f.f70471c = str;
        c19132f.f70470b = this.f70457d.f66605r.f66837O;
        c19132f.f70469a = System.currentTimeMillis();
        return c19132f;
    }

    /* JADX INFO: renamed from: b */
    public final C19145s m78079b(String str) {
        C18016a c18016a = this.f70457d;
        int i = c18016a.f66605r.f66925s;
        if (i != 0 && i == 2) {
            AbstractC18074c abstractC18074c = this.f70456c;
            IOfferClickHandler iOfferClickHandler = this.f70460g;
            Context context = this.f70455b;
            Intent intent = new Intent();
            intent.setClass(context, WebLandPageActivity.class);
            intent.putExtra(C4463a.a.f10388c, abstractC18074c);
            intent.putExtra(C4463a.a.f10390e, c18016a);
            intent.putExtra(C4463a.a.f10394i, str);
            intent.putExtra(C4463a.a.f10401p, -1);
            intent.putExtra(C4463a.a.f10402q, true);
            intent.putExtra("extra_need_limit_redirect", true);
            if (iOfferClickHandler != null) {
                intent.putExtra(C4463a.a.f10396k, iOfferClickHandler);
            }
            intent.addFlags(268435456);
            context.startActivity(intent);
        } else {
            AbstractC19311f.m78416a(str);
        }
        return new C19145s(true);
    }
}
