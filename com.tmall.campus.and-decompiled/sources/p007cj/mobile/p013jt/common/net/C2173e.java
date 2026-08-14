package p007cj.mobile.p013jt.common.net;

import com.kwad.sdk.api.core.RequestParamsUtils;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import p007cj.mobile.p013jt.common.utils.C2313f1;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;

/* JADX INFO: renamed from: cj.mobile.jt.common.net.e */
/* JADX INFO: loaded from: classes.dex */
public final class C2173e extends AbstractC2169a {

    /* JADX INFO: renamed from: c */
    public final String f3061c;

    /* JADX INFO: renamed from: d */
    public final int f3062d;

    public C2173e(String str) {
        this(str, 10000);
    }

    @Override // p007cj.mobile.p013jt.common.net.InterfaceC2180l
    /* JADX INFO: renamed from: a */
    public final HttpURLConnection mo1353a(boolean z) {
        try {
            URL url = new URL(this.f3061c);
            HttpURLConnection httpURLConnection = this.f3061c.startsWith("https") ? (HttpsURLConnection) url.openConnection() : (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(this.f3062d);
            httpURLConnection.setReadTimeout(this.f3062d);
            httpURLConnection.setRequestMethod("GET");
            try {
                m1349a(RequestParamsUtils.USER_AGENT_KEY, C2313f1.m1489f(JuTuiAdSdk.getAppContext()));
            } catch (Throwable unused) {
            }
            for (String str : this.f3056a.keySet()) {
                httpURLConnection.setRequestProperty(str, (String) this.f3056a.get(str));
            }
            httpURLConnection.setInstanceFollowRedirects(true);
            return z ? AbstractC2169a.m1347c(httpURLConnection) : httpURLConnection;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public C2173e(String str, int i) {
        this.f3061c = str;
        this.f3062d = i;
    }
}
