package com.baidu.oauth.sdkbqt.auth;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.JsPromptResult;
import android.webkit.WebView;
import android.widget.AbsoluteLayout;
import android.widget.ProgressBar;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.baidu.oauth.sdkbqt.callback.AbstractC5865b;
import com.baidu.oauth.sdkbqt.p233a.C5831c;
import com.baidu.oauth.sdkbqt.p233a.C5832d;
import com.baidu.oauth.sdkbqt.p233a.C5835h;
import com.taobao.android.dinamicx.eventchain.DXAtomicFTData;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.ubixnow.ooooo.oO00OOOo;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5846i extends WebView {

    /* JADX INFO: renamed from: b */
    public static final String f21954b = "i";

    /* JADX INFO: renamed from: d */
    public Map<String, a> f21955d;

    /* JADX INFO: renamed from: e */
    public k f21956e;

    /* JADX INFO: renamed from: f */
    public i f21957f;

    /* JADX INFO: renamed from: g */
    public View f21958g;

    /* JADX INFO: renamed from: h */
    public View f21959h;

    /* JADX INFO: renamed from: i */
    public boolean f21960i;

    /* JADX INFO: renamed from: j */
    public boolean f21961j;

    /* JADX INFO: renamed from: k */
    public String f21962k;

    /* JADX INFO: renamed from: l */
    public ProgressBar f21963l;

    /* JADX INFO: renamed from: m */
    public long f21964m;

    /* JADX INFO: renamed from: n */
    public Handler f21965n;

    /* JADX INFO: renamed from: o */
    public j f21966o;

    /* JADX INFO: renamed from: p */
    public g f21967p;

    /* JADX INFO: renamed from: s */
    public AbstractC5865b f21968s;

    /* JADX INFO: renamed from: t */
    public c f21969t;

    /* JADX INFO: renamed from: u */
    public JsPromptResult f21970u;

    /* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.i$c */
    public static class c {

        /* JADX INFO: renamed from: a */
        public d f21976a;

        /* JADX INFO: renamed from: b */
        public String f21977b;
    }

    /* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.i$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo18821a(String str);
    }

    /* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.i$g */
    public interface g {
        /* JADX INFO: renamed from: a */
        void mo18825a();
    }

    /* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.i$k */
    public interface k {
        /* JADX INFO: renamed from: a */
        void mo18829a(String str);
    }

    /* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.i$j */
    public class j implements Runnable {

        /* JADX INFO: renamed from: b */
        public String f21984b;

        public j() {
        }

        public /* synthetic */ j(C5846i c5846i, HandlerC5847j handlerC5847j) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C5846i.this.getProgress() < 100) {
                Message message = new Message();
                message.what = 1;
                message.obj = this.f21984b;
                C5846i.this.f21965n.sendMessage(message);
                C5846i.this.f21965n.removeCallbacks(this);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m18828a(String str) {
            this.f21984b = str;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18799a(g gVar) {
        this.f21967p = gVar;
    }

    /* JADX INFO: renamed from: a */
    public void m18801a(AbstractC5865b abstractC5865b) {
        this.f21968s = abstractC5865b;
    }

    /* JADX INFO: renamed from: a */
    public void m18798a(c cVar) {
        this.f21969t = cVar;
    }

    public C5846i(Context context) {
        super(context);
        this.f21955d = new HashMap();
        HandlerC5847j handlerC5847j = null;
        this.f21957f = new i(this, handlerC5847j);
        this.f21965n = new HandlerC5847j(this);
        this.f21966o = new j(this, handlerC5847j);
        m18812e();
    }

    public C5846i(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f21955d = new HashMap();
        HandlerC5847j handlerC5847j = null;
        this.f21957f = new i(this, handlerC5847j);
        this.f21965n = new HandlerC5847j(this);
        this.f21966o = new j(this, handlerC5847j);
        m18812e();
    }

    public C5846i(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f21955d = new HashMap();
        HandlerC5847j handlerC5847j = null;
        this.f21957f = new i(this, handlerC5847j);
        this.f21965n = new HandlerC5847j(this);
        this.f21966o = new j(this, handlerC5847j);
        m18812e();
    }

    /* JADX INFO: renamed from: a */
    public final void m18795a(View view) {
        if (this.f21958g == null) {
            this.f21958g = view;
            view.setVisibility(4);
            addView(this.f21958g, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m18806b(View view) {
        if (this.f21959h == null) {
            this.f21959h = view;
            view.setVisibility(4);
            addView(this.f21959h, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18796a(ProgressBar progressBar) {
        if (this.f21963l != null) {
            return;
        }
        this.f21963l = progressBar;
        if (progressBar != null) {
            addView(progressBar);
        }
    }

    @SuppressLint({"AddJavascriptInterface"})
    @TargetApi(11)
    /* JADX INFO: renamed from: e */
    public final void m18812e() {
        this.f21964m = 90000L;
        m18815g();
        this.f21961j = TextUtils.isEmpty(new C5837a().m18758a(getContext()));
        setWebViewClient(new C5857t(this));
        setWebChromeClient(new C5858u(this));
        m18813f();
    }

    /* JADX INFO: renamed from: f */
    public final void m18813f() {
        this.f21955d.put("sapi_action_check_method_support", new C5861x(this));
        this.f21955d.put(DXAtomicFTData.FT_ACTION_FINISH, new C5862y(this));
        this.f21955d.put(C3793d.f5690u, new C5863z(this));
        this.f21955d.put("action_set_title", new C5838aa(this));
        this.f21955d.put("sapi_goBack", new C5839ab(this));
        this.f21955d.put("oauth_sso_hash", new C5840ac(this));
        this.f21955d.put("authorized_response", new C5848k(this));
        this.f21955d.put("oauth_call_baidu", new C5850m(this));
    }

    /* JADX INFO: renamed from: a */
    public void m18804a(String str, Map<String, String> map) {
        new C5843c().m18768a(new C5851n(this, map, str));
    }

    /* JADX INFO: renamed from: a */
    public void m18802a(String str) {
        this.f21962k = str;
        new C5843c().m18768a(new C5852o(this));
    }

    /* JADX INFO: renamed from: b */
    public void m18807b(String str) {
        this.f21962k = str;
        loadUrl(m18794a(Boolean.FALSE));
    }

    /* JADX INFO: renamed from: c */
    public void m18809c(String str) {
        this.f21962k = str;
        loadUrl(m18794a(Boolean.TRUE));
    }

    /* JADX INFO: renamed from: d */
    public final String m18810d(String str) {
        HashMap map = new HashMap();
        map.put("response_type", "sso_auth_code");
        map.put("display", "mobile");
        try {
            map.put("sso_hash", URLEncoder.encode(str, "UTF-8"));
        } catch (UnsupportedEncodingException e2) {
            C5832d.m18732d(f21954b, "Failed to encode sso_hash", e2);
            map.put("sso_hash", str);
        }
        AuthInfo authInfo = BdOauthSdk.getAuthInfo();
        if (authInfo != null) {
            try {
                map.put("redirect_uri", URLEncoder.encode(authInfo.getRedirectUrl(), "UTF-8"));
            } catch (UnsupportedEncodingException e3) {
                C5832d.m18732d(f21954b, "Failed to encode redirect_uri", e3);
                map.put("redirect_uri", authInfo.getRedirectUrl());
            }
            map.put("scope", authInfo.getScope());
            map.put(oO00OOOo.OooO0o, authInfo.getAppKey());
            map.put("eh1_us1", authInfo.isUseSha1() ? "1" : "0");
            map.put("eh2_pg", authInfo.getPackageName());
            map.put("eh3_pgs", authInfo.getPackSign());
        }
        map.put("client", "android");
        map.put("clientfrom", "native");
        map.put("suppcheck", "1");
        map.put("state", this.f21962k);
        return C5831c.m18723a("L29hdXRoLzIuMC9hdXRob3JpemU=") + "?" + C5835h.m18736a((HashMap<String, String>) map);
    }

    /* JADX INFO: renamed from: a */
    public final String m18794a(Boolean bool) {
        HashMap map = new HashMap();
        if (bool.booleanValue()) {
            map.put("silentAuth", "1");
        }
        map.put("response_type", "code");
        map.put("display", "mobile");
        AuthInfo authInfo = BdOauthSdk.getAuthInfo();
        if (authInfo != null) {
            try {
                map.put("redirect_uri", URLEncoder.encode(authInfo.getRedirectUrl(), "UTF-8"));
            } catch (UnsupportedEncodingException e2) {
                C5832d.m18732d(f21954b, "Failed to encode redirect_uri", e2);
                map.put("redirect_uri", authInfo.getRedirectUrl());
            }
            map.put("scope", authInfo.getScope());
            map.put("eh2_pg", authInfo.getPackageName());
            map.put("eh3_pgs", authInfo.getPackSign());
            map.put("eh1_us1", authInfo.isUseSha1() ? "1" : "0");
        }
        map.put("login_type", "sms");
        map.put(oO00OOOo.OooO0o, authInfo.getAppKey());
        map.put("state", this.f21962k);
        return C5831c.m18723a("L29hdXRoLzIuMC9hdXRob3JpemU=") + "?" + C5835h.m18736a((HashMap<String, String>) map);
    }

    @Override // android.webkit.WebView
    public void reload() {
        String str = this.f21957f.f21981a;
        if (str != null) {
            loadUrl(str);
        } else {
            super.reload();
        }
        this.f21957f.m18826a();
    }

    /* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.i$i */
    public class i {

        /* JADX INFO: renamed from: a */
        public String f21981a;

        public i() {
            this.f21981a = null;
        }

        public /* synthetic */ i(C5846i c5846i, HandlerC5847j handlerC5847j) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public void m18826a() {
            this.f21981a = null;
        }
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    @TargetApi(7)
    /* JADX INFO: renamed from: g */
    public final void m18815g() {
        try {
            getSettings().setJavaScriptEnabled(true);
        } catch (NullPointerException e2) {
            C5832d.m18730a(e2);
        }
        getSettings().setUserAgentString(m18818j());
        getSettings().setDomStorageEnabled(true);
        setScrollBarStyle(0);
        getSettings().setSaveFormData(false);
        getSettings().setSavePassword(false);
        getSettings().setAllowFileAccess(false);
        getSettings().setAllowContentAccess(false);
        getSettings().setSavePassword(false);
        getSettings().setAllowFileAccessFromFileURLs(false);
        getSettings().setAllowUniversalAccessFromFileURLs(false);
    }

    @Override // android.view.View
    public boolean overScrollBy(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z) {
        View view = this.f21958g;
        if (view != null && view.getVisibility() == 0) {
            return false;
        }
        View view2 = this.f21959h;
        if (view2 == null || view2.getVisibility() != 0) {
            return super.overScrollBy(i2, i3, i4, i5, i6, i7, i8, i9, z);
        }
        return false;
    }

    @Override // android.view.View
    public void scrollTo(int i2, int i3) {
        View view;
        View view2 = this.f21958g;
        if ((view2 != null && view2.getVisibility() == 0) || ((view = this.f21959h) != null && view.getVisibility() == 0)) {
            super.scrollTo(0, 0);
        }
        super.scrollTo(i2, i3);
    }

    /* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.i$b */
    public enum b {
        ON_RESUME("webViewWillAppear"),
        ON_PAUSE("webViewWillDisappear");


        /* JADX INFO: renamed from: c */
        String f21975c;

        b(String str) {
            this.f21975c = str;
        }
    }

    @TargetApi(8)
    /* JADX INFO: renamed from: a */
    public void m18797a(b bVar) {
        if (getSettings().getBlockNetworkLoads()) {
            return;
        }
        loadUrl(m18811e(bVar.f21975c));
    }

    /* JADX INFO: renamed from: e */
    public final String m18811e(String str) {
        return String.format("javascript:(function(){if(window.Pass&&Pass.client&&Pass.client.%s){ Pass.client.%s()}}())", str, str);
    }

    /* JADX INFO: renamed from: a */
    public void m18800a(k kVar) {
        this.f21956e = kVar;
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        m18803a(str, new HashMap<>(0));
    }

    /* JADX INFO: renamed from: a */
    public void m18803a(String str, HashMap<String, String> map) {
        m18814f(str);
    }

    /* JADX INFO: renamed from: f */
    public final void m18814f(String str) {
        post(new RunnableC5853p(this, str));
        if (C5835h.m18742a(getContext()) || str.startsWith("javascript:")) {
            return;
        }
        m18817i();
    }

    /* JADX INFO: renamed from: b */
    public void m18805b() {
        View view;
        if (canGoBack()) {
            C5835h.m18740a((Activity) getContext());
            goBack();
        } else {
            m18808c();
        }
        View view2 = this.f21958g;
        if ((view2 == null || view2.getVisibility() != 0) && ((view = this.f21959h) == null || view.getVisibility() != 0)) {
            return;
        }
        m18808c();
    }

    /* JADX INFO: renamed from: c */
    public void m18808c() {
        if (this.f21967p != null) {
            post(new RunnableC5854q(this));
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m18816h() {
        stopLoading();
        post(new RunnableC5855r(this));
    }

    /* JADX INFO: renamed from: i */
    public final void m18817i() {
        post(new RunnableC5856s(this));
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i2, int i3, int i4, int i5) {
        ProgressBar progressBar = this.f21963l;
        if (progressBar != null) {
            AbsoluteLayout.LayoutParams layoutParams = (AbsoluteLayout.LayoutParams) progressBar.getLayoutParams();
            layoutParams.x = i2;
            layoutParams.y = i3;
            this.f21963l.setLayoutParams(layoutParams);
        }
        super.onScrollChanged(i2, i3, i4, i5);
    }

    /* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.i$a */
    public abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract String mo18763a(e eVar);

        public a() {
        }
    }

    /* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.i$e */
    public static class e {

        /* JADX INFO: renamed from: a */
        public String f21978a;

        /* JADX INFO: renamed from: b */
        public List<String> f21979b = new ArrayList();

        /* JADX INFO: renamed from: c */
        public String f21980c;

        /* JADX INFO: renamed from: a */
        public String m18823a() {
            return this.f21978a;
        }

        /* JADX INFO: renamed from: b */
        public List<String> m18824b() {
            return this.f21979b;
        }

        /* JADX INFO: renamed from: a */
        public static e m18822a(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str.toString());
                e eVar = new e();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("action");
                if (jSONObjectOptJSONObject != null) {
                    eVar.f21978a = jSONObjectOptJSONObject.optString("name");
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("params");
                    if (jSONArrayOptJSONArray != null) {
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            eVar.f21979b.add(jSONArrayOptJSONArray.optString(i));
                        }
                    }
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("callback");
                if (jSONObjectOptJSONObject2 != null) {
                    eVar.f21980c = jSONObjectOptJSONObject2.optString("name");
                }
                return eVar;
            } catch (JSONException e) {
                C5832d.m18730a(e);
                return null;
            }
        }
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        try {
            super.stopLoading();
        } catch (NullPointerException unused) {
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        super.destroy();
        this.f21960i = true;
        this.f21965n.removeCallbacks(this.f21966o);
    }

    /* JADX INFO: renamed from: j */
    public final String m18818j() {
        String userAgentString = getSettings().getUserAgentString();
        String str = Build.MODEL;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        String str2 = Build.VERSION.RELEASE;
        return userAgentString + TextNode.PADDING_TEXT + URLEncoder.encode("bdoa_2.0.6.10_Android_" + C5835h.m18747c(getContext()) + "_" + C5835h.m18744b(getContext()) + "_" + str + "_" + (TextUtils.isEmpty(str2) ? "" : str2));
    }

    /* JADX INFO: renamed from: a */
    public static String m18774a(Map<String, String> map, boolean z) {
        if (map == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (sb.length() > 0 || z) {
                sb.append("&");
            } else {
                sb.append("?");
            }
            if (value == null) {
                try {
                    sb.append(key);
                    sb.append("=");
                } catch (Exception e2) {
                    sb.append(key);
                    sb.append("=");
                    sb.append((Object) value);
                    e2.printStackTrace();
                }
            } else {
                sb.append(key);
                sb.append("=");
                sb.append(URLEncoder.encode(value.toString(), "UTF-8"));
            }
        }
        return sb.toString();
    }
}
