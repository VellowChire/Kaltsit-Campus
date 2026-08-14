package p007cj.mobile.p013jt.common.net;

import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.PrintWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import javax.net.ssl.HttpsURLConnection;
import p007cj.mobile.p013jt.common.utils.C2310e1;
import p007cj.mobile.p013jt.common.utils.C2313f1;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;

/* JADX INFO: renamed from: cj.mobile.jt.common.net.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2174f extends AbstractC2169a {

    /* JADX INFO: renamed from: c */
    public final int f3063c;

    /* JADX INFO: renamed from: d */
    public final String f3064d;

    public C2174f(String str) {
        this(str, 10000);
    }

    @Override // p007cj.mobile.p013jt.common.net.InterfaceC2180l
    /* JADX INFO: renamed from: a */
    public final HttpURLConnection mo1353a(boolean z) {
        try {
            URL url = new URL(this.f3064d);
            HttpURLConnection httpURLConnection = this.f3064d.startsWith("https") ? (HttpsURLConnection) url.openConnection() : (HttpURLConnection) url.openConnection();
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setConnectTimeout(this.f3063c);
            httpURLConnection.setReadTimeout(this.f3063c);
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setRequestMethod("POST");
            try {
                m1349a(RequestParamsUtils.USER_AGENT_KEY, C2313f1.m1489f(JuTuiAdSdk.getAppContext()));
            } catch (Throwable unused) {
            }
            for (String str : this.f3056a.keySet()) {
                httpURLConnection.setRequestProperty(str, (String) this.f3056a.get(str));
            }
            if (!this.f3057b.isEmpty()) {
                for (EnumC2170b enumC2170b : this.f3057b.keySet()) {
                    if (EnumC2170b.JSON == enumC2170b) {
                        m1354a(httpURLConnection, (String) this.f3057b.get(enumC2170b));
                    } else if (EnumC2170b.TEXT == enumC2170b) {
                        m1354a(httpURLConnection, (String) this.f3057b.get(enumC2170b));
                    }
                }
            }
            return z ? AbstractC2169a.m1347c(httpURLConnection) : httpURLConnection;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public C2174f(String str, int i) {
        this.f3064d = str;
        this.f3063c = i;
    }

    /* JADX INFO: renamed from: a */
    public static void m1354a(HttpURLConnection httpURLConnection, String str) {
        try {
            if (!C2310e1.m1476a(str)) {
                PrintWriter printWriter = new PrintWriter(httpURLConnection.getOutputStream());
                printWriter.print(str);
                printWriter.flush();
                try {
                    printWriter.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        } catch (Exception unused) {
        }
    }
}
