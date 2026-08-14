package com.smartdigimkt.sdk.basead.webtemplet;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.WebSettings;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.anythink.core.common.p119f.C4591p;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1403s2.C18843e;
import com.smartdigimkt.p1403s2.C18845g;
import com.smartdigimkt.p1403s2.C18848j;
import com.smartdigimkt.p1403s2.C18850l;
import com.smartdigimkt.p1403s2.C18851m;
import com.smartdigimkt.p1403s2.C18852n;
import com.smartdigimkt.p1403s2.C18858t;
import com.smartdigimkt.p1403s2.C18859u;
import com.smartdigimkt.p1403s2.InterfaceC18841c;
import com.smartdigimkt.p1403s2.InterfaceC18849k;
import com.smartdigimkt.p1403s2.InterfaceC18856r;
import com.smartdigimkt.p1403s2.RunnableC18854p;
import com.smartdigimkt.p1403s2.RunnableC18855q;
import com.smartdigimkt.p1403s2.ViewTreeObserverOnPreDrawListenerC18853o;
import com.smartdigimkt.p1410t2.AbstractC18962f;
import com.smartdigimkt.p1410t2.InterfaceC18957a;
import com.smartdigimkt.p1411t3.C18969g;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1419v.C19050b0;
import com.smartdigimkt.p1428w2.C19172a;
import com.smartdigimkt.p1435x3.C19202e;
import com.smartdigimkt.p1437y.AbstractC19212g;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1448z4.AbstractC19310e;
import com.smartdigimkt.sdk.api.SDMSDK;
import com.smartdigimkt.sdk.basead.p1406ui.web.BaseWebView;
import com.smartdigimkt.sdk.basead.webtemplet.adformat.WTCommonJSBridgePlugin;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class WTWebView extends BaseWebView {

    /* JADX INFO: renamed from: B */
    public static final /* synthetic */ int f69897B = 0;

    /* JADX INFO: renamed from: A */
    public C18851m f69898A;

    /* JADX INFO: renamed from: c */
    public long f69899c;

    /* JADX INFO: renamed from: d */
    public C18852n f69900d;

    /* JADX INFO: renamed from: e */
    public AbstractC18074c f69901e;

    /* JADX INFO: renamed from: f */
    public C18016a f69902f;

    /* JADX INFO: renamed from: g */
    public boolean f69903g;

    /* JADX INFO: renamed from: h */
    public C18859u f69904h;

    /* JADX INFO: renamed from: i */
    public C18858t f69905i;

    /* JADX INFO: renamed from: j */
    public InterfaceC18841c f69906j;

    /* JADX INFO: renamed from: k */
    public Object f69907k;

    /* JADX INFO: renamed from: l */
    public C18843e f69908l;

    /* JADX INFO: renamed from: m */
    public InterfaceC18856r f69909m;

    /* JADX INFO: renamed from: n */
    public volatile boolean f69910n;

    /* JADX INFO: renamed from: o */
    public volatile boolean f69911o;

    /* JADX INFO: renamed from: p */
    public final Object f69912p;

    /* JADX INFO: renamed from: q */
    public boolean f69913q;

    /* JADX INFO: renamed from: r */
    public final List f69914r;

    /* JADX INFO: renamed from: s */
    public volatile boolean f69915s;

    /* JADX INFO: renamed from: t */
    public String f69916t;

    /* JADX INFO: renamed from: u */
    public long f69917u;

    /* JADX INFO: renamed from: v */
    public boolean f69918v;

    /* JADX INFO: renamed from: w */
    public long f69919w;

    /* JADX INFO: renamed from: x */
    public long f69920x;

    /* JADX INFO: renamed from: y */
    public long f69921y;

    /* JADX INFO: renamed from: z */
    public long f69922z;

    public WTWebView(Context context) {
        super(context);
        this.f69899c = C3774b.f5560a;
        this.f69910n = false;
        this.f69911o = false;
        this.f69912p = new Object();
        this.f69913q = false;
        this.f69914r = Collections.synchronizedList(new ArrayList());
        this.f69915s = false;
        this.f69916t = "";
        this.f69918v = false;
        this.f69919w = 0L;
        this.f69920x = 0L;
        this.f69921y = 0L;
        this.f69922z = 0L;
        this.f69898A = new C18851m(this);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.web.BaseWebView
    /* JADX INFO: renamed from: a */
    public final void mo77850a() {
        super.mo77850a();
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        requestFocus();
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(-1);
        settings.setAllowFileAccess(true);
        settings.setBuiltInZoomControls(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDomStorageEnabled(true);
        settings.setSupportZoom(false);
        settings.setSavePassword(false);
        settings.setDatabaseEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setTextZoom(100);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        try {
            settings.setSafeBrowsingEnabled(false);
        } catch (Throwable unused) {
        }
        settings.setMediaPlaybackRequiresUserGesture(false);
        try {
            settings.setAllowUniversalAccessFromFileURLs(false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            settings.setMixedContentMode(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            Method declaredMethod = WebSettings.class.getDeclaredMethod(AbstractC19240d.m78247a("c2V0TWl4ZWRDb250ZW50TW9kZQ=="), Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(settings, 0);
        } catch (Throwable unused2) {
        }
        settings.setDatabaseEnabled(true);
        String str = C19229g.m78213f().f70864J;
        settings.setDatabasePath(str);
        settings.setGeolocationEnabled(true);
        settings.setGeolocationDatabasePath(str);
        try {
            Method declaredMethod2 = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", Boolean.TYPE);
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(settings, Boolean.FALSE);
        } catch (Throwable unused3) {
        }
        try {
            Method declaredMethod3 = WebSettings.class.getDeclaredMethod(AbstractC19240d.m78247a("c2V0QWxsb3dVbml2ZXJzYWxBY2Nlc3NGcm9tRmlsZVVSTHM="), Boolean.TYPE);
            declaredMethod3.setAccessible(true);
            declaredMethod3.invoke(settings, Boolean.TRUE);
        } catch (Throwable unused4) {
        }
        C18858t c18858t = new C18858t();
        this.f69905i = c18858t;
        c18858t.f68856b = new C18845g(this);
        setWebChromeClient(this.f69905i);
        C18859u c18859u = new C18859u();
        this.f69904h = c18859u;
        c18859u.f68858b = new C18845g(this);
        setWebViewClient(this.f69904h);
        this.f69908l = new C18843e(this);
        setWebViewTransparent();
    }

    /* JADX INFO: renamed from: b */
    public final void m77860b() {
        InterfaceC18856r interfaceC18856r;
        synchronized (this.f69912p) {
            try {
                if (this.f69910n && this.f69911o && (interfaceC18856r = this.f69909m) != null) {
                    InterfaceC18849k interfaceC18849k = ((C18848j) interfaceC18856r).f68843a.f69893c;
                    if (interfaceC18849k != null) {
                        interfaceC18849k.mo76833a();
                    }
                    this.f69909m = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Object getJsCommunicationObject() {
        return this.f69907k;
    }

    public Object getJsObject(String str) {
        C18843e c18843e = this.f69908l;
        if (c18843e == null) {
            return null;
        }
        if (C18843e.f68833b == null) {
            C18843e.f68833b = new HashMap();
        }
        WTWebView wTWebView = c18843e.f68834a;
        Class cls = (Class) C18843e.f68833b.get(str);
        if (cls == null) {
            return null;
        }
        try {
            if (!WTCommonJSBridgePlugin.class.isAssignableFrom(cls)) {
                return null;
            }
            WTCommonJSBridgePlugin wTCommonJSBridgePlugin = (WTCommonJSBridgePlugin) cls.newInstance();
            wTCommonJSBridgePlugin.initialize(wTWebView);
            return wTCommonJSBridgePlugin;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void h5ShowException(String str) {
        String strOptString;
        if (this.f69900d != null) {
            C18969g.m77886a().mo77881a(this.f69900d);
            this.f69900d = null;
        }
        int iOptInt = 0;
        try {
            JSONObject jSONObject = new JSONObject(str);
            iOptInt = jSONObject.optInt("error_code", 0);
            strOptString = jSONObject.optString("error_message", "");
        } catch (Throwable unused) {
            strOptString = "unknown";
        }
        m77858a(iOptInt == -999 ? 3 : 2, iOptInt + SymbolExpUtil.SYMBOL_COMMA + strOptString);
        StringBuilder sb = new StringBuilder();
        sb.append(iOptInt);
        sb.append("");
        m77859a(sb.toString(), strOptString);
        InterfaceC18841c interfaceC18841c = this.f69906j;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77594a(this, iOptInt, strOptString, getUrl());
        }
    }

    public void initData(AbstractC18074c abstractC18074c, C18016a c18016a, boolean z) {
        AbstractC18075d abstractC18075d;
        this.f69901e = abstractC18074c;
        this.f69902f = c18016a;
        this.f69903g = z;
        if (c18016a == null || (abstractC18075d = c18016a.f66605r) == null) {
            return;
        }
        this.f69899c = abstractC18075d.f66812F1;
    }

    public boolean isPreload() {
        return this.f69903g;
    }

    public void jsCallInitSuccess() {
        this.f69920x = System.currentTimeMillis();
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        if (TextUtils.isEmpty(this.f69916t)) {
            this.f69916t = str;
            this.f69917u = System.currentTimeMillis();
            if (this.f69900d == null) {
                this.f69900d = new C18852n(this);
                C18969g c18969gM77886a = C18969g.m77886a();
                c18969gM77886a.f70062a.mo77882a(this.f69900d, this.f69899c);
            }
        }
        super.loadUrl(str);
    }

    public void notifyInnerAdEvent(int i, Map<String, Object> map) {
        if (this.f69915s) {
            C19202e.m78157a().m78163a(new RunnableC18855q(this, i, map), 0L, 2);
            return;
        }
        synchronized (this.f69914r) {
            this.f69914r.add(new C18850l(i, map));
        }
    }

    public void offerDataInject() {
        AbstractC18074c abstractC18074c;
        int i;
        this.f69921y = System.currentTimeMillis();
        String string = "";
        try {
            Context context = getContext();
            if (context == null) {
                context = C19229g.m78213f().m78225d();
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject(this.f69901e.f66770c0);
            if (SDMSDK.getInstance().isUseLocalLogo()) {
                String strM77857a = m77857a(context);
                if (!TextUtils.isEmpty(strM77857a) && !TextUtils.isEmpty(strM77857a)) {
                    try {
                        jSONObject2.put("tp_logo_u", strM77857a);
                        jSONObject2.put("a_c_u", strM77857a);
                        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("seatbid");
                        if (jSONArrayOptJSONArray != null) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                                if (jSONObjectOptJSONObject != null) {
                                    jSONObjectOptJSONObject.put("tp_logo_u", strM77857a);
                                    jSONObjectOptJSONObject.put("a_c_u", strM77857a);
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
            jSONObject.put(C4591p.a.f12165g, jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            String str = this.f69901e.f66774f;
            if (!TextUtils.isEmpty(str)) {
                if (this.f69901e.m77079c() > 0 || this.f69901e.m77076b() > 0) {
                    jSONObject3.put("image_width", this.f69901e.m77079c());
                    jSONObject3.put("image_height", this.f69901e.m77076b());
                } else {
                    C19202e.m78157a().getClass();
                    if (!C19202e.m78158b()) {
                        C19050b0.m77962a().getClass();
                        int[] iArrM78413a = AbstractC19310e.m78413a(C19050b0.m77963a(1, str));
                        if (iArrM78413a != null) {
                            jSONObject3.put("image_width", iArrM78413a[0]);
                            jSONObject3.put("image_height", iArrM78413a[1]);
                        }
                    }
                }
            }
            if (!TextUtils.isEmpty(this.f69901e.f66777i) && (i = (abstractC18074c = this.f69901e).f66749K) > 0 && abstractC18074c.f66750L > 0) {
                jSONObject3.put("video_width", i);
                jSONObject3.put("video_height", this.f69901e.f66750L);
            }
            jSONObject.put("material_info", jSONObject3);
            string = jSONObject.toString();
        } catch (Throwable unused2) {
        }
        C19172a.m78099a().m78101a(this, "offer_data_inject", string);
        this.f69922z = System.currentTimeMillis();
        this.f69915s = true;
        synchronized (this.f69914r) {
            try {
                if (!this.f69914r.isEmpty()) {
                    for (C18850l c18850l : this.f69914r) {
                        notifyInnerAdEvent(c18850l.f68844a, c18850l.f68845b);
                    }
                    this.f69914r.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.web.BaseWebView, android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f69913q) {
            return;
        }
        this.f69913q = true;
        notifyInnerAdEvent(301, null);
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        try {
            HashMap map = new HashMap();
            map.put("wt_view_width", Integer.valueOf(i));
            map.put("wt_view_height", Integer.valueOf(i2));
            notifyInnerAdEvent(305, map);
        } catch (Throwable unused) {
        }
    }

    public void prepare(InterfaceC18856r interfaceC18856r) {
        this.f69909m = interfaceC18856r;
        getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC18853o(this));
    }

    public void release() {
        try {
            if (this.f69900d != null) {
                C18969g.m77886a().mo77881a(this.f69900d);
                this.f69900d = null;
            }
            setVisibility(8);
            setDownloadListener(null);
            this.f69907k = null;
            if (this.f69898A != null) {
                this.f69898A = null;
            }
            if (this.f69906j != null) {
                this.f69906j = null;
            }
            destroy();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void renderSuccess() {
        if (this.f69900d != null) {
            C18969g.m77886a().mo77881a(this.f69900d);
            this.f69900d = null;
        }
        this.f69911o = true;
        InterfaceC18841c interfaceC18841c = this.f69906j;
        if (interfaceC18841c != null) {
            interfaceC18841c.mo77596b(this);
        }
        m77860b();
        m77858a(1, "");
        if (!this.f69901e.m77083h() || TextUtils.isEmpty(this.f69901e.f66776h)) {
            return;
        }
        HashMap map = new HashMap();
        map.put("cta_text", this.f69901e.f66776h);
        notifyInnerAdEvent(SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH, map);
    }

    public void sendEventDA(String str) {
        C19202e.m78157a().m78165c(new RunnableC18854p(this, str));
    }

    public void setJsCommunicationObject(Object obj) {
        this.f69907k = obj;
    }

    public void setWebViewListener(InterfaceC18841c interfaceC18841c) {
        this.f69906j = interfaceC18841c;
        C18858t c18858t = this.f69905i;
        if (c18858t != null) {
            c18858t.f68855a = this.f69898A;
        }
        C18859u c18859u = this.f69904h;
        if (c18859u != null) {
            c18859u.f68857a = this.f69898A;
        }
    }

    public void setWebViewTransparent() {
        setBackgroundColor(0);
        setBackgroundDrawable(null);
        setBackground(null);
    }

    public WTWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69899c = C3774b.f5560a;
        this.f69910n = false;
        this.f69911o = false;
        this.f69912p = new Object();
        this.f69913q = false;
        this.f69914r = Collections.synchronizedList(new ArrayList());
        this.f69915s = false;
        this.f69916t = "";
        this.f69918v = false;
        this.f69919w = 0L;
        this.f69920x = 0L;
        this.f69921y = 0L;
        this.f69922z = 0L;
        this.f69898A = new C18851m(this);
    }

    public WTWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69899c = C3774b.f5560a;
        this.f69910n = false;
        this.f69911o = false;
        this.f69912p = new Object();
        this.f69913q = false;
        this.f69914r = Collections.synchronizedList(new ArrayList());
        this.f69915s = false;
        this.f69916t = "";
        this.f69918v = false;
        this.f69919w = 0L;
        this.f69920x = 0L;
        this.f69921y = 0L;
        this.f69922z = 0L;
        this.f69898A = new C18851m(this);
    }

    /* JADX INFO: renamed from: a */
    public static String m77857a(Context context) {
        Bitmap bitmapDecodeResource;
        if (context == null) {
            return "";
        }
        try {
            int iM78322a = AbstractC19247k.m78322a(context, "myoffer_ad_logo_default", "drawable");
            if (iM78322a == 0 || (bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), iM78322a)) == null) {
                return "";
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                bitmapDecodeResource.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                bitmapDecodeResource.recycle();
                String strM78248a = AbstractC19240d.m78248a(byteArrayOutputStream.toByteArray());
                if (TextUtils.isEmpty(strM78248a)) {
                    return "";
                }
                return "data:image/png;base64," + strM78248a;
            } catch (Throwable th) {
                bitmapDecodeResource.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            th2.getMessage();
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m77859a(String str, String str2) {
        InterfaceC18957a interfaceC18957a;
        Object obj = this.f69907k;
        if (obj == null || !(obj instanceof AbstractC18962f) || (interfaceC18957a = ((AbstractC18962f) obj).f70045a) == null) {
            return;
        }
        interfaceC18957a.mo76838a(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77858a(int i, String str) {
        String str2;
        String strM78189a;
        String strM78189a2;
        String strM78189a3;
        String strM78189a4;
        try {
            if (!this.f69918v && !this.f69854a) {
                this.f69918v = true;
                AbstractC18074c abstractC18074c = this.f69901e;
                C18016a c18016a = this.f69902f;
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = this.f69917u;
                long j2 = jCurrentTimeMillis - j;
                long j3 = this.f69919w;
                long j4 = this.f69920x;
                long j5 = this.f69921y;
                long j6 = this.f69922z;
                String str3 = this.f69916t;
                if (abstractC18074c != null && c18016a != null) {
                    C18240c c18240c = new C18240c(String.valueOf(c18016a.f66589b), String.valueOf(c18016a.f66597j));
                    c18240c.f67763a = "1004762";
                    c18240c.m77297a(c18016a);
                    c18240c.f67774l = abstractC18074c.f66765a;
                    if (abstractC18074c instanceof C18073b) {
                        c18240c.f67775m = ((C18073b) abstractC18074c).f67010o0;
                    }
                    c18240c.f67776n = String.valueOf(i);
                    c18240c.f67777o = String.valueOf(j2);
                    AbstractC18075d abstractC18075d = abstractC18074c.f66791w;
                    if (abstractC18075d != null) {
                        str2 = abstractC18075d.f66936v1;
                    } else {
                        str2 = "";
                    }
                    c18240c.f67778p = str2;
                    if (abstractC18075d != null) {
                        strM78189a = AbstractC19212g.m78189a(new StringBuilder(), abstractC18074c.f66791w.f66933u1, "");
                    } else {
                        strM78189a = "";
                    }
                    c18240c.f67779q = strM78189a;
                    if (abstractC18074c.f66791w != null) {
                        strM78189a2 = AbstractC19212g.m78189a(new StringBuilder(), abstractC18074c.f66791w.f66945y1, "");
                    } else {
                        strM78189a2 = "";
                    }
                    c18240c.f67780r = strM78189a2;
                    if (abstractC18074c.f66791w != null) {
                        strM78189a3 = AbstractC19212g.m78189a(new StringBuilder(), abstractC18074c.f66791w.f66948z1, "");
                    } else {
                        strM78189a3 = "";
                    }
                    c18240c.f67781s = strM78189a3;
                    c18240c.f67782t = str;
                    c18240c.f67783u = String.valueOf(j3);
                    c18240c.f67784v = String.valueOf(j4);
                    c18240c.f67785w = String.valueOf(j5);
                    c18240c.f67786x = String.valueOf(j6);
                    c18240c.f67787y = String.valueOf(j);
                    c18240c.f67788z = str3;
                    if (abstractC18074c.f66791w != null) {
                        strM78189a4 = AbstractC19212g.m78189a(new StringBuilder(), abstractC18074c.f66791w.f66797A1, "");
                    } else {
                        strM78189a4 = "";
                    }
                    c18240c.f67743A = strM78189a4;
                    AbstractC19029h.m77931a(c18240c);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
