package com.alipay.sdk.p048m.p090x;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.webkit.JsPromptResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.alipay.sdk.p048m.p067j.C3713b;
import com.alipay.sdk.p048m.p067j.C3715d;
import com.alipay.sdk.p048m.p067j.EnumC3714c;
import com.alipay.sdk.p048m.p069k.C3718a;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.alipay.sdk.p048m.p087u.C3786n;
import com.alipay.sdk.p048m.p090x.C3794e;
import com.byazt.p545nl.PluginConstants;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.alipay.sdk.m.x.d */
/* JADX INFO: loaded from: classes2.dex */
public class C3793d extends AbstractC3792c implements C3794e.f, C3794e.g, C3794e.h {

    /* JADX INFO: renamed from: A */
    public static final String f5675A = "action";

    /* JADX INFO: renamed from: B */
    public static final String f5676B = "pushWindow";

    /* JADX INFO: renamed from: C */
    public static final String f5677C = "h5JsFuncCallback";

    /* JADX INFO: renamed from: D */
    public static final String f5678D = "sdkInfo";

    /* JADX INFO: renamed from: E */
    public static final String f5679E = "canUseTaoLogin";

    /* JADX INFO: renamed from: F */
    public static final String f5680F = "taoLogin";

    /* JADX INFO: renamed from: l */
    public static final String f5681l = "sdk_result_code:";

    /* JADX INFO: renamed from: m */
    public static final String f5682m = "alipayjsbridge://";

    /* JADX INFO: renamed from: n */
    public static final String f5683n = "onBack";

    /* JADX INFO: renamed from: o */
    public static final String f5684o = "setTitle";

    /* JADX INFO: renamed from: p */
    public static final String f5685p = "onRefresh";

    /* JADX INFO: renamed from: q */
    public static final String f5686q = "showBackButton";

    /* JADX INFO: renamed from: r */
    public static final String f5687r = "onExit";

    /* JADX INFO: renamed from: s */
    public static final String f5688s = "onLoadJs";

    /* JADX INFO: renamed from: t */
    public static final String f5689t = "callNativeFunc";

    /* JADX INFO: renamed from: u */
    public static final String f5690u = "back";

    /* JADX INFO: renamed from: v */
    public static final String f5691v = "title";

    /* JADX INFO: renamed from: w */
    public static final String f5692w = "refresh";

    /* JADX INFO: renamed from: x */
    public static final String f5693x = "backButton";

    /* JADX INFO: renamed from: y */
    public static final String f5694y = "refreshButton";

    /* JADX INFO: renamed from: z */
    public static final String f5695z = "exit";

    /* JADX INFO: renamed from: e */
    public boolean f5696e;

    /* JADX INFO: renamed from: f */
    public String f5697f;

    /* JADX INFO: renamed from: g */
    public boolean f5698g;

    /* JADX INFO: renamed from: h */
    public final C3770a f5699h;

    /* JADX INFO: renamed from: i */
    public boolean f5700i;

    /* JADX INFO: renamed from: j */
    public C3794e f5701j;

    /* JADX INFO: renamed from: k */
    public C3795f f5702k;

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.d$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C3793d.this.f5673a.finish();
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.d$b */
    public class b extends e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C3794e f5704a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3794e c3794e) {
            super(null);
            this.f5704a = c3794e;
        }

        @Override // com.alipay.sdk.p048m.p090x.C3793d.e, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f5704a.m3126a();
            C3793d.this.f5698g = false;
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.d$c */
    public class c extends e {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C3794e f5706a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ String f5707b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C3794e c3794e, String str) {
            super(null);
            this.f5706a = c3794e;
            this.f5707b = str;
        }

        @Override // com.alipay.sdk.p048m.p090x.C3793d.e, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            C3793d.this.removeView(this.f5706a);
            C3793d.this.f5701j.m3128a(this.f5707b);
            C3793d.this.f5698g = false;
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.d$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Activity f5709a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ SslErrorHandler f5710b;

        /* JADX INFO: renamed from: com.alipay.sdk.m.x.d$d$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                d.this.f5710b.cancel();
                C3718a.m2606b(C3793d.this.f5699h, "net", C3719b.f5089A, "2");
                C3713b.m2577a(C3713b.m2575a());
                d.this.f5709a.finish();
            }
        }

        public d(Activity activity, SslErrorHandler sslErrorHandler) {
            this.f5709a = activity;
            this.f5710b = sslErrorHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3791b.m3082a(this.f5709a, "安全警告", "安全连接证书校验无效，将无法保证访问数据的安全性，请安装支付宝后重试。", "确定", new a(), null, null);
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.d$e */
    public static abstract class e implements Animation.AnimationListener {
        public e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.d$g */
    public static class g implements C3715d.a {

        /* JADX INFO: renamed from: a */
        public final f f5718a;

        /* JADX INFO: renamed from: b */
        public final String f5719b;

        public g(f fVar, String str) {
            this.f5718a = fVar;
            this.f5719b = str;
        }

        @Override // com.alipay.sdk.p048m.p067j.C3715d.a
        /* JADX INFO: renamed from: a */
        public void mo2591a(boolean z, JSONObject jSONObject, String str) {
            try {
                this.f5718a.m3113a(new JSONObject().put("success", z).put(AtomString.ATOM_EXT_random, this.f5719b).put("code", jSONObject).put("status", str));
            } catch (JSONException unused) {
            }
        }
    }

    public C3793d(Activity activity, C3770a c3770a, String str) {
        super(activity, str);
        this.f5696e = true;
        this.f5697f = "GET";
        this.f5698g = false;
        this.f5701j = null;
        this.f5702k = new C3795f();
        this.f5699h = c3770a;
        m3098g();
    }

    /* JADX INFO: renamed from: e */
    private synchronized boolean m3096e() {
        try {
            if (this.f5702k.m3134b()) {
                this.f5673a.finish();
            } else {
                this.f5698g = true;
                C3794e c3794e = this.f5701j;
                this.f5701j = this.f5702k.m3135c();
                TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
                translateAnimation.setDuration(400L);
                translateAnimation.setFillAfter(false);
                translateAnimation.setAnimationListener(new b(c3794e));
                c3794e.setAnimation(translateAnimation);
                removeView(c3794e);
                addView(this.f5701j);
            }
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    private synchronized void m3097f() {
        try {
            Activity activity = this.f5673a;
            C3794e c3794e = this.f5701j;
            if (activity != null && c3794e != null) {
                if (this.f5696e) {
                    activity.finish();
                } else {
                    c3794e.m3128a("javascript:window.AlipayJSBridge.callListener('h5BackAction');");
                }
            }
        } finally {
        }
    }

    /* JADX INFO: renamed from: g */
    private synchronized boolean m3098g() {
        try {
            C3794e c3794e = new C3794e(this.f5673a, this.f5699h, new C3794e.e(!m3086a(), !m3086a()));
            this.f5701j = c3794e;
            c3794e.setChromeProxy(this);
            this.f5701j.setWebClientProxy(this);
            this.f5701j.setWebEventProxy(this);
            addView(this.f5701j);
        } catch (Exception unused) {
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: h */
    private void m3099h() {
        C3794e c3794e = this.f5701j;
        if (c3794e != null) {
            c3794e.getWebView().loadUrl("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener('h5PageFinished');");
        }
    }

    /* JADX INFO: renamed from: i */
    private synchronized void m3100i() {
        try {
            WebView webView = this.f5701j.getWebView();
            if (webView.canGoBack()) {
                webView.goBack();
            } else {
                C3795f c3795f = this.f5702k;
                if (c3795f == null || c3795f.m3134b()) {
                    m3091a(false);
                } else {
                    m3096e();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.alipay.sdk.p048m.p090x.AbstractC3792c
    /* JADX INFO: renamed from: c */
    public synchronized void mo3088c() {
        this.f5701j.m3126a();
        this.f5702k.m3132a();
    }

    @Override // com.alipay.sdk.p048m.p090x.C3794e.g
    /* JADX INFO: renamed from: d */
    public synchronized boolean mo3111d(C3794e c3794e, String str) {
        C3718a.m2601a(this.f5699h, C3719b.f5131l, "h5ld", SystemClock.elapsedRealtime() + "|" + C3786n.m3053i(str));
        if (!TextUtils.isEmpty(str) && !str.endsWith(".apk")) {
            m3099h();
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public synchronized boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f5698g ? true : super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.alipay.sdk.p048m.p090x.AbstractC3792c
    /* JADX INFO: renamed from: b */
    public synchronized boolean mo3087b() {
        try {
            Activity activity = this.f5673a;
            if (activity == null) {
                return true;
            }
            if (!m3086a()) {
                if (!this.f5698g) {
                    m3097f();
                }
                return true;
            }
            C3794e c3794e = this.f5701j;
            if (c3794e != null && c3794e.getWebView() != null) {
                if (!c3794e.getWebView().canGoBack()) {
                    C3713b.m2577a(C3713b.m2575a());
                    activity.finish();
                } else if (m3110d()) {
                    EnumC3714c enumC3714cM2583b = EnumC3714c.m2583b(EnumC3714c.NETWORK_ERROR.m2587b());
                    C3713b.m2577a(C3713b.m2576a(enumC3714cM2583b.m2587b(), enumC3714cM2583b.m2584a(), ""));
                    activity.finish();
                }
                return true;
            }
            activity.finish();
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m3102a(String str, String str2, boolean z) {
        this.f5697f = str2;
        this.f5701j.getTitle().setText(str);
        this.f5696e = z;
    }

    @Override // com.alipay.sdk.p048m.p090x.C3794e.f
    /* JADX INFO: renamed from: c */
    public synchronized void mo3109c(C3794e c3794e, String str) {
        if (!str.startsWith("http") && !c3794e.getUrl().endsWith(str)) {
            this.f5701j.getTitle().setText(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m3110d() {
        return this.f5700i;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m3091a(boolean z) {
        C3713b.m2578a(z);
        this.f5673a.finish();
    }

    @Override // com.alipay.sdk.p048m.p090x.AbstractC3792c
    /* JADX INFO: renamed from: a */
    public synchronized void mo3084a(String str) {
        try {
            if ("POST".equals(this.f5697f)) {
                this.f5701j.m3129a(str, (byte[]) null);
            } else {
                this.f5701j.m3128a(str);
            }
            AbstractC3792c.m3083a(this.f5701j.getWebView());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.alipay.sdk.p048m.p090x.C3794e.f
    /* JADX INFO: renamed from: a */
    public synchronized boolean mo3106a(C3794e c3794e, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        try {
            if (str2.startsWith("<head>") && str2.contains(f5681l)) {
                this.f5673a.runOnUiThread(new a());
            }
            jsPromptResult.cancel();
        } catch (Throwable th) {
            throw th;
        }
        return true;
    }

    /* JADX INFO: renamed from: com.alipay.sdk.m.x.d$f */
    public static class f {

        /* JADX INFO: renamed from: a */
        public final WeakReference<C3794e> f5713a;

        /* JADX INFO: renamed from: b */
        public final String f5714b;

        /* JADX INFO: renamed from: c */
        public final String f5715c;

        /* JADX INFO: renamed from: d */
        public final JSONObject f5716d;

        /* JADX INFO: renamed from: e */
        public boolean f5717e = false;

        public f(C3794e c3794e, String str, String str2, JSONObject jSONObject) {
            this.f5713a = new WeakReference<>(c3794e);
            this.f5714b = str;
            this.f5715c = str2;
            this.f5716d = jSONObject;
        }

        /* JADX INFO: renamed from: a */
        public void m3113a(JSONObject jSONObject) {
            C3794e c3794e;
            if (this.f5717e || (c3794e = (C3794e) C3786n.m3004a(this.f5713a)) == null) {
                return;
            }
            this.f5717e = true;
            c3794e.m3128a(String.format("javascript:window.AlipayJSBridge.callBackFromNativeFunc('%s','%s');", m3112a(this.f5715c), m3112a(jSONObject.toString())));
        }

        /* JADX INFO: renamed from: a */
        public static String m3112a(String str) {
            return TextUtils.isEmpty(str) ? "" : str.replace(DXBindingXConstant.SINGLE_QUOTE, "");
        }
    }

    @Override // com.alipay.sdk.p048m.p090x.C3794e.g
    /* JADX INFO: renamed from: a */
    public synchronized boolean mo3105a(C3794e c3794e, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            Activity activity = this.f5673a;
            if (activity == null) {
                return true;
            }
            if (C3786n.m3022a(this.f5699h, str, activity)) {
                return true;
            }
            if (str.startsWith(f5682m)) {
                m3094b(str.substring(17));
            } else if (TextUtils.equals(str, C3721a.f5195q)) {
                m3091a(false);
            } else if (!str.startsWith("http://") && !str.startsWith("https://")) {
                try {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(str));
                    activity.startActivity(intent);
                } catch (Throwable th) {
                    C3718a.m2604a(this.f5699h, C3719b.f5131l, th);
                }
            } else {
                this.f5701j.m3128a(str);
            }
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    private synchronized boolean m3095b(String str, String str2) {
        C3794e c3794e = this.f5701j;
        try {
            C3794e c3794e2 = new C3794e(this.f5673a, this.f5699h, new C3794e.e(!m3086a(), !m3086a()));
            this.f5701j = c3794e2;
            c3794e2.setChromeProxy(this);
            this.f5701j.setWebClientProxy(this);
            this.f5701j.setWebEventProxy(this);
            if (!TextUtils.isEmpty(str2)) {
                this.f5701j.getTitle().setText(str2);
            }
            this.f5698g = true;
            this.f5702k.m3133a(c3794e);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new c(c3794e, str));
            this.f5701j.setAnimation(translateAnimation);
            addView(this.f5701j);
        } catch (Throwable unused) {
            return false;
        }
        return true;
    }

    @Override // com.alipay.sdk.p048m.p090x.C3794e.g
    /* JADX INFO: renamed from: a */
    public synchronized boolean mo3103a(C3794e c3794e, int i, String str, String str2) {
        this.f5700i = true;
        C3718a.m2606b(this.f5699h, "net", C3719b.f5157y, "onReceivedError:" + i + "|" + str2);
        c3794e.getRefreshButton().setVisibility(0);
        return false;
    }

    @Override // com.alipay.sdk.p048m.p090x.C3794e.g
    /* JADX INFO: renamed from: a */
    public synchronized boolean mo3104a(C3794e c3794e, SslErrorHandler sslErrorHandler, SslError sslError) {
        Activity activity = this.f5673a;
        if (activity == null) {
            return true;
        }
        C3718a.m2606b(this.f5699h, "net", C3719b.f5159z, "2-" + sslError);
        activity.runOnUiThread(new d(activity, sslErrorHandler));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x008c  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void m3090a(String str, String str2, String str3) {
        C3794e c3794e;
        JSONObject jSONObjectM3050h;
        f fVar;
        Context context;
        try {
            c3794e = this.f5701j;
        } catch (Throwable th) {
            C3718a.m2603a(this.f5699h, C3719b.f5131l, "jInfoErr", th, str);
        } finally {
        }
        if (c3794e == null) {
            return;
        }
        jSONObjectM3050h = C3786n.m3050h(str3);
        fVar = new f(c3794e, str, str2, jSONObjectM3050h);
        context = c3794e.getContext();
        switch (fVar.f5714b) {
            case "title":
                if (jSONObjectM3050h.has("title")) {
                    c3794e.getTitle().setText(jSONObjectM3050h.optString("title", ""));
                    break;
                }
                break;
            case "refresh":
                c3794e.getWebView().reload();
                break;
            case "back":
                m3100i();
                break;
            case "exit":
                C3713b.m2577a(jSONObjectM3050h.optString("result", null));
                m3091a(jSONObjectM3050h.optBoolean("success", false));
                break;
            case "backButton":
                c3794e.getBackButton().setVisibility(jSONObjectM3050h.optBoolean("show", true) ? 0 : 4);
                break;
            case "refreshButton":
                c3794e.getRefreshButton().setVisibility(jSONObjectM3050h.optBoolean("show", true) ? 0 : 4);
                break;
            case "pushWindow":
                m3095b(jSONObjectM3050h.optString("url"), jSONObjectM3050h.optString("title", ""));
                break;
            case "sdkInfo":
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(PluginConstants.KEY_SDK_VERSION, "15.8.17");
                jSONObject.put("app_name", this.f5699h.m2891b());
                jSONObject.put("app_version", this.f5699h.m2893c());
                fVar.m3113a(jSONObject);
                break;
            case "canUseTaoLogin":
                String url = c3794e.getUrl();
                if (!C3786n.m3021a(this.f5699h, url)) {
                    C3718a.m2606b(this.f5699h, C3719b.f5131l, "jsUrlErr", url);
                    break;
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    boolean zM2590a = C3715d.m2590a(this.f5699h, context);
                    jSONObject2.put("enabled", zM2590a);
                    C3718a.m2601a(this.f5699h, C3719b.f5131l, C3719b.f5148t0, String.valueOf(zM2590a));
                    fVar.m3113a(jSONObject2);
                    break;
                }
                break;
            case "taoLogin":
                String url2 = c3794e.getUrl();
                if (!C3786n.m3021a(this.f5699h, url2)) {
                    C3718a.m2606b(this.f5699h, C3719b.f5131l, "jsUrlErr", url2);
                    break;
                } else {
                    String strOptString = jSONObjectM3050h.optString(AtomString.ATOM_EXT_random);
                    JSONObject jSONObjectOptJSONObject = jSONObjectM3050h.optJSONObject(WeexContainerFragment.KEY_OPTIONS);
                    if (!TextUtils.isEmpty(AtomString.ATOM_EXT_random) && jSONObjectOptJSONObject != null) {
                        String strOptString2 = jSONObjectOptJSONObject.optString("url");
                        String strOptString3 = jSONObjectOptJSONObject.optString("action");
                        if (!TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3) && (context instanceof Activity)) {
                            C3715d.m2589a(this.f5699h, (Activity) context, 1010, strOptString2, strOptString3, new g(fVar, strOptString));
                        }
                    }
                    break;
                }
                break;
        }
    }

    @Override // com.alipay.sdk.p048m.p090x.C3794e.g
    /* JADX INFO: renamed from: b */
    public synchronized boolean mo3108b(C3794e c3794e, String str) {
        C3718a.m2601a(this.f5699h, C3719b.f5131l, "h5ldd", SystemClock.elapsedRealtime() + "|" + C3786n.m3053i(str));
        m3099h();
        c3794e.getRefreshButton().setVisibility(0);
        return true;
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m3094b(String str) {
        try {
            Map<String, String> mapM3029b = C3786n.m3029b(this.f5699h, str);
            if (str.startsWith(f5689t)) {
                m3090a(mapM3029b.get("func"), mapM3029b.get("cbId"), mapM3029b.get("data"));
            } else if (str.startsWith(f5683n)) {
                m3100i();
            } else if (str.startsWith(f5684o) && mapM3029b.containsKey("title")) {
                this.f5701j.getTitle().setText(mapM3029b.get("title"));
            } else if (str.startsWith(f5685p)) {
                this.f5701j.getWebView().reload();
            } else if (str.startsWith(f5686q) && mapM3029b.containsKey("bshow")) {
                this.f5701j.getBackButton().setVisibility(TextUtils.equals("true", mapM3029b.get("bshow")) ? 0 : 4);
            } else if (str.startsWith(f5687r)) {
                C3713b.m2577a(mapM3029b.get("result"));
                m3091a(TextUtils.equals("true", mapM3029b.get("bsucc")));
            } else if (str.startsWith(f5688s)) {
                this.f5701j.m3128a("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.alipay.sdk.p048m.p090x.C3794e.h
    /* JADX INFO: renamed from: b */
    public synchronized void mo3107b(C3794e c3794e) {
        m3097f();
    }

    @Override // com.alipay.sdk.p048m.p090x.C3794e.h
    /* JADX INFO: renamed from: a */
    public synchronized void mo3101a(C3794e c3794e) {
        c3794e.getWebView().reload();
        c3794e.getRefreshButton().setVisibility(4);
    }
}
