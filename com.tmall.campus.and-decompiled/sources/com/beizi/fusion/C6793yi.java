package com.beizi.fusion;

import android.net.Uri;
import android.text.TextUtils;
import com.beizi.fusion.AbstractC6776y1;
import com.beizi.fusion.C6484p5;
import com.beizi.fusion.C6512q5;
import com.beizi.fusion.C6539r5;
import com.beizi.fusion.C6619u1;
import com.beizi.fusion.C6647v1;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;

/* JADX INFO: renamed from: com.beizi.fusion.yi */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6793yi {
    /* JADX INFO: renamed from: a */
    private boolean m26166a(int i) {
        return i == 200;
    }

    /* JADX INFO: renamed from: a */
    public void m26169a(C6748x1 c6748x1, InterfaceC6692wi interfaceC6692wi, EnumC6691wh enumC6691wh) {
        String strM20097m;
        if (c6748x1 == null || interfaceC6692wi == null) {
            return;
        }
        try {
            String strM20085b = C6076b4.m20076j().m20085b();
            if (enumC6691wh == EnumC6691wh.REWARDEDVIDEO) {
                strM20097m = C6076b4.m20076j().m20096l();
                if (!TextUtils.isEmpty(strM20097m)) {
                    c6748x1.m25611a("5.0.0");
                    strM20085b = strM20097m;
                }
            } else if (enumC6691wh == EnumC6691wh.NATIVE) {
                strM20097m = C6076b4.m20076j().m20097m();
                if (!TextUtils.isEmpty(strM20097m)) {
                    c6748x1.m25611a("5.0.0");
                    strM20085b = strM20097m;
                }
            }
            AbstractC6440nh.m23343b("lance", "getRequestBaseUrl:" + strM20085b);
            HttpURLConnection httpURLConnectionM26164a = m26164a(new URL(strM20085b));
            byte[] bArrM26167a = m26167a(c6748x1);
            if (bArrM26167a == null) {
                interfaceC6692wi.mo22693a(4);
                return;
            }
            m26165a(httpURLConnectionM26164a, bArrM26167a);
            httpURLConnectionM26164a.connect();
            if (!m26166a(httpURLConnectionM26164a.getResponseCode())) {
                interfaceC6692wi.mo22693a(2);
                return;
            }
            InputStream inputStream = httpURLConnectionM26164a.getInputStream();
            String strM25999a = AbstractC6776y1.i.m25999a(inputStream);
            inputStream.close();
            if (TextUtils.isEmpty(strM25999a)) {
                interfaceC6692wi.mo22693a(3);
            } else {
                interfaceC6692wi.mo22694a(strM25999a);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public String m26170b(C6748x1 c6748x1) {
        C6076b4 c6076b4M20076j = C6076b4.m20076j();
        C6680w6 c6680w6M25227m = C6680w6.m25227m();
        boolean z = (c6748x1 == null || TextUtils.isEmpty(c6748x1.m25618c())) ? false : true;
        String strEncode = null;
        if (c6748x1 != null) {
            try {
                if (c6748x1.m25609a() == 2) {
                    strEncode = C6076b4.m20076j().f23171g;
                    if (!TextUtils.isEmpty(strEncode)) {
                        strEncode = Uri.encode(strEncode);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        C6484p5 c6484p5M23737a = new C6484p5.a().m23758u(c6680w6M25227m.m25230B()).m23741d(c6680w6M25227m.m25242h()).m23749l(c6680w6M25227m.m25251r()).m23744g(c6680w6M25227m.m25246l()).m23761x(c6680w6M25227m.m25249p()).m23745h("").m23752o(c6680w6M25227m.m25254u()).m23734a(EnumC6458o7.PLATFORM_ANDROID).m23733a(c6680w6M25227m.m25243i()).m23740c(c6680w6M25227m.m25241g()).m23748k(c6680w6M25227m.m25250q()).m23747j(c6680w6M25227m.m25248o()).m23754q(c6680w6M25227m.m25256w()).m23757t(c6680w6M25227m.m25229A()).m23746i(c6680w6M25227m.m25247n()).m23756s(c6680w6M25227m.m25258y()).m23735a(c6680w6M25227m.m25235a()).m23739b(c6680w6M25227m.m25234J()).m23751n(c6680w6M25227m.m25253t()).m23750m(c6680w6M25227m.m25252s()).m23762y(c6680w6M25227m.m25233F()).m23753p(c6680w6M25227m.m25255v()).m23742e(c6680w6M25227m.m25244j()).m23743f(c6680w6M25227m.m25245k()).m23755r(c6680w6M25227m.m25257x()).m23732a(C6076b4.m20076j().m20094h()).m23738b(c6680w6M25227m.m25236b()).m23759v(c6680w6M25227m.m25232D()).m23736a(z).m23760w(strEncode).m23737a();
        C6643up c6643upM24807a = C6643up.m24807a();
        c6643upM24807a.m24813g();
        C6539r5.a aVar = new C6539r5.a();
        aVar.m24087a(c6643upM24807a.m24812e());
        aVar.m24086a(c6643upM24807a.m24811c());
        aVar.m24089a(z);
        aVar.m24085a(c6643upM24807a.m24810b());
        if (!TextUtils.isEmpty(c6643upM24807a.f26655e) && !TextUtils.isEmpty(c6643upM24807a.f26656f)) {
            aVar.m24088a(new C6512q5.a().m23957a(c6643upM24807a.f26656f).m23959b(c6643upM24807a.f26655e).m23960c(c6643upM24807a.f26657g).m23956a(c6643upM24807a.f26658h).m23958a());
        }
        C6647v1.a aVarM24881a = new C6647v1.a().m24888d(c6680w6M25227m.m25231C()).m24879a(EnumC6541r7.SRC_APP).m24877a(EnumC6514q7.REQ_AD).m24886c(AbstractC6743wo.m25544a()).m24887c(c6076b4M20076j.m20087c()).m24876a(c6484p5M23737a).m24878a(aVar.m24090a()).m24885b(c6680w6M25227m.m25240f()).m24880a(c6680w6M25227m.m25238d()).m24875a(c6680w6M25227m.m25237c()).m24884b(c6680w6M25227m.m25239e()).m24881a(z);
        C6619u1.a aVar2 = new C6619u1.a();
        if (c6748x1 != null) {
            aVar2.m24705e(c6748x1.m25624g());
            aVar2.m24704d(c6748x1.m25623f());
            if (c6748x1.m25625h()) {
                aVar2.m24701b(1);
            } else {
                aVar2.m24701b(0);
            }
            aVar2.m24699a(c6748x1.m25622e());
            aVar2.m24697a(c6748x1.m25614b());
            aVar2.m24702b(c6748x1.m25618c());
            aVar2.m24698a(C6076b4.m20076j().m20092f());
            aVar2.m24703c(c6748x1.m25620d());
        }
        aVarM24881a.m24883a(aVar2.m24700a());
        C6647v1 c6647v1M24882a = aVarM24881a.m24882a();
        String strM21992b = AbstractC6270i2.m21992b(AbstractC6634ug.m24738a(), c6647v1M24882a.toString());
        AbstractC6440nh.m23343b("lance", "sdkRequest:" + c6647v1M24882a.toString());
        return strM21992b;
    }

    /* JADX INFO: renamed from: a */
    private byte[] m26167a(C6748x1 c6748x1) {
        String strM26170b = m26170b(c6748x1);
        if (TextUtils.isEmpty(strM26170b)) {
            return null;
        }
        return strM26170b.getBytes();
    }

    /* JADX INFO: renamed from: a */
    private HttpURLConnection m26164a(URL url) throws ProtocolException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(5000);
        httpURLConnection.setReadTimeout(5000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setDoInput(true);
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setRequestMethod("POST");
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: a */
    private void m26165a(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        httpURLConnection.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, C6076b4.m20076j().f23171g);
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        String strM23446a = AbstractC6449nq.m23446a();
        if (!TextUtils.isEmpty(strM23446a)) {
            httpURLConnection.setRequestProperty("Cookie", strM23446a);
        }
        httpURLConnection.setRequestProperty("Connect-Length", Integer.toString(bArr.length));
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.flush();
        outputStream.close();
    }

    /* JADX INFO: renamed from: a */
    public String m26168a(String str, boolean z) {
        C6680w6 c6680w6M25227m = C6680w6.m25227m();
        C6484p5 c6484p5M23737a = new C6484p5.a().m23758u(c6680w6M25227m.m25230B()).m23741d(c6680w6M25227m.m25242h()).m23749l(c6680w6M25227m.m25251r()).m23744g(c6680w6M25227m.m25246l()).m23761x(c6680w6M25227m.m25249p()).m23745h("").m23752o(c6680w6M25227m.m25254u()).m23734a(EnumC6458o7.PLATFORM_ANDROID).m23733a(c6680w6M25227m.m25243i()).m23740c(c6680w6M25227m.m25241g()).m23748k(c6680w6M25227m.m25250q()).m23747j(c6680w6M25227m.m25248o()).m23754q(c6680w6M25227m.m25256w()).m23757t(c6680w6M25227m.m25229A()).m23746i(c6680w6M25227m.m25247n()).m23756s(c6680w6M25227m.m25258y()).m23735a(c6680w6M25227m.m25235a()).m23739b(c6680w6M25227m.m25234J()).m23751n(c6680w6M25227m.m25253t()).m23750m(c6680w6M25227m.m25252s()).m23762y(c6680w6M25227m.m25233F()).m23753p(c6680w6M25227m.m25255v()).m23742e(c6680w6M25227m.m25244j()).m23743f(c6680w6M25227m.m25245k()).m23755r(c6680w6M25227m.m25257x()).m23732a(C6076b4.m20076j().m20094h()).m23738b(c6680w6M25227m.m25236b()).m23759v(c6680w6M25227m.m25232D()).m23737a();
        C6643up c6643upM24807a = C6643up.m24807a();
        c6643upM24807a.m24813g();
        C6539r5.a aVar = new C6539r5.a();
        aVar.m24087a(c6643upM24807a.m24812e());
        aVar.m24086a(c6643upM24807a.m24811c());
        aVar.m24085a(c6643upM24807a.m24810b());
        if (!TextUtils.isEmpty(c6643upM24807a.f26655e) && !TextUtils.isEmpty(c6643upM24807a.f26656f)) {
            aVar.m24088a(new C6512q5.a().m23957a(c6643upM24807a.f26656f).m23959b(c6643upM24807a.f26655e).m23960c(c6643upM24807a.f26657g).m23956a(c6643upM24807a.f26658h).m23958a());
        }
        C6647v1.a aVarM24884b = new C6647v1.a().m24888d(c6680w6M25227m.m25231C()).m24879a(EnumC6541r7.SRC_APP).m24877a(EnumC6514q7.REQ_AD).m24886c(AbstractC6743wo.m25544a()).m24876a(c6484p5M23737a).m24878a(aVar.m24090a()).m24885b(c6680w6M25227m.m25240f()).m24880a(c6680w6M25227m.m25238d()).m24875a(c6680w6M25227m.m25237c()).m24884b(c6680w6M25227m.m25239e());
        aVarM24884b.m24883a(new C6619u1.a().m24704d(str).m24701b(z ? 1 : 0).m24698a(C6076b4.m20076j().m20092f()).m24700a());
        C6647v1 c6647v1M24882a = aVarM24884b.m24882a();
        String strM21992b = AbstractC6270i2.m21992b(AbstractC6634ug.m24738a(), c6647v1M24882a.toString());
        AbstractC6440nh.m23343b("lance", "sdkRequest:" + c6647v1M24882a.toString());
        return strM21992b;
    }
}
