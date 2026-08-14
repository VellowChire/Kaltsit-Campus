package com.baidu.oauth.sdkbqt.p233a.p234a;

import android.content.Context;
import android.os.Looper;
import com.baidu.oauth.sdkbqt.auth.BdOauthSdk;
import com.baidu.oauth.sdkbqt.p233a.C5835h;
import com.baidu.passbqt.http.PassHttpClient;
import com.baidu.passbqt.http.PassHttpParamDTO;
import com.p1574uc.webview.base.cyclone.ZipError;
import java.net.HttpCookie;
import java.util.HashMap;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.a.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5825a {

    /* JADX INFO: renamed from: c */
    public boolean f21913c = true;

    /* JADX INFO: renamed from: a */
    public PassHttpClient f21911a = PassHttpClient.m18879a();

    /* JADX INFO: renamed from: b */
    public Context f21912b = BdOauthSdk.getAuthInfo().getContext();

    /* JADX INFO: renamed from: a */
    public void m18708a(String str, C5828g c5828g, C5827f c5827f) {
        m18710a(str, c5828g, null, null, c5827f);
    }

    /* JADX INFO: renamed from: a */
    public void m18710a(String str, C5828g c5828g, List<HttpCookie> list, String str2, C5827f c5827f) {
        m18709a(str, c5828g, null, list, str2, 0, c5827f);
    }

    /* JADX INFO: renamed from: a */
    public void m18709a(String str, C5828g c5828g, HashMap<String, String> map, List<HttpCookie> list, String str2, int i, C5827f c5827f) {
        c5827f.m18716a();
        if (m18711a(c5827f)) {
            this.f21911a.m18880a(this.f21912b, m18706a(str, c5828g, map, list, str2, i), new HandlerC5826d(this, Looper.getMainLooper(), c5827f.m18721c(), c5827f, str, c5828g, map, list, str2, i));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m18707a(C5827f c5827f, Throwable th, String str) {
        c5827f.m18719a(th, (th == null || !SSLPeerUnverifiedException.class.getSimpleName().equals(th.getClass().getSimpleName())) ? ZipError.MZ_ZIP_UNDEFINED_ERROR : ZipError.MZ_ZIP_FILE_TOO_LARGE, str);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m18711a(C5827f c5827f) {
        Context context = this.f21912b;
        if (context == null) {
            c5827f.m18719a((Throwable) null, ZipError.MZ_ZIP_UNSUPPORTED_FEATURE, "SDK未初始化");
            c5827f.m18720b();
            return false;
        }
        if (C5835h.m18742a(context)) {
            return true;
        }
        c5827f.m18719a((Throwable) null, ZipError.MZ_ZIP_FILE_TOO_LARGE, "网络异常");
        c5827f.m18720b();
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final PassHttpParamDTO m18706a(String str, C5828g c5828g, HashMap<String, String> map, List<HttpCookie> list, String str2, int i) {
        PassHttpParamDTO passHttpParamDTO = new PassHttpParamDTO();
        passHttpParamDTO.f22059a = str;
        passHttpParamDTO.f22062d = c5828g;
        passHttpParamDTO.f22066h = map;
        passHttpParamDTO.f22060b = list;
        passHttpParamDTO.f22061c = str2;
        passHttpParamDTO.f22063e = i;
        return passHttpParamDTO;
    }
}
