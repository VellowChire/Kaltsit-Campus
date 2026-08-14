package com.anythink.core.basead.p106ui.web;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieSyncManager;
import android.webkit.DownloadListener;
import android.webkit.GeolocationPermissions;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.anythink.core.api.IOfferClickHandler;
import com.anythink.core.basead.C4463a;
import com.anythink.core.basead.p104a.C4468e;
import com.anythink.core.basead.p105b.C4472c;
import com.anythink.core.basead.p106ui.p107a.C4474a;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4660ce;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.C5210x;
import com.luck.picture.lib.config.SelectMimeType;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class WebLandPageActivity extends Activity implements InterfaceC4487b {

    /* JADX INFO: renamed from: g */
    private static final int f10468g = 343452;

    /* JADX INFO: renamed from: B */
    private AbstractC4681w f10470B;

    /* JADX INFO: renamed from: C */
    private C4682x f10471C;

    /* JADX INFO: renamed from: D */
    private String f10472D;

    /* JADX INFO: renamed from: E */
    private IOfferClickHandler f10473E;

    /* JADX INFO: renamed from: F */
    private C4488c f10474F;

    /* JADX INFO: renamed from: G */
    private int f10475G;

    /* JADX INFO: renamed from: b */
    JSONArray f10479b;

    /* JADX INFO: renamed from: e */
    long f10482e;

    /* JADX INFO: renamed from: l */
    private WebProgressBarView f10488l;

    /* JADX INFO: renamed from: m */
    private WebView f10489m;

    /* JADX INFO: renamed from: n */
    private ImageView f10490n;

    /* JADX INFO: renamed from: o */
    private ImageView f10491o;

    /* JADX INFO: renamed from: p */
    private TextView f10492p;

    /* JADX INFO: renamed from: q */
    private ValueAnimator f10493q;

    /* JADX INFO: renamed from: r */
    private Random f10494r;

    /* JADX INFO: renamed from: s */
    private int f10495s;

    /* JADX INFO: renamed from: t */
    private long f10496t;

    /* JADX INFO: renamed from: u */
    private Map<String, JSONArray> f10497u;

    /* JADX INFO: renamed from: x */
    private WebLoadFailRefrshView f10500x;

    /* JADX INFO: renamed from: y */
    private RelativeLayout f10501y;

    /* JADX INFO: renamed from: h */
    private final int f10484h = 1;

    /* JADX INFO: renamed from: i */
    private final int f10485i = 2;

    /* JADX INFO: renamed from: j */
    private final int f10486j = 3;

    /* JADX INFO: renamed from: k */
    private final int f10487k = 0;

    /* JADX INFO: renamed from: a */
    int f10478a = 8;

    /* JADX INFO: renamed from: v */
    private String f10498v = "";

    /* JADX INFO: renamed from: w */
    private int f10499w = 0;

    /* JADX INFO: renamed from: z */
    private boolean f10502z = false;

    /* JADX INFO: renamed from: A */
    private boolean f10469A = true;

    /* JADX INFO: renamed from: H */
    private ValueCallback<Uri[]> f10476H = null;

    /* JADX INFO: renamed from: I */
    private final int f10477I = 512;

    /* JADX INFO: renamed from: c */
    int f10480c = 0;

    /* JADX INFO: renamed from: d */
    int f10481d = 0;

    /* JADX INFO: renamed from: f */
    final long f10483f = 2500;

    /* JADX INFO: renamed from: f */
    private static void m7500f() {
    }

    /* JADX INFO: renamed from: g */
    private static void m7503g() {
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ int m7502g(WebLandPageActivity webLandPageActivity) {
        webLandPageActivity.f10499w = 2;
        return 2;
    }

    /* JADX INFO: renamed from: o */
    private static /* synthetic */ boolean m7516o(WebLandPageActivity webLandPageActivity) {
        webLandPageActivity.f10502z = true;
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static void m7488a(Context context, C4472c c4472c) {
        Intent intent = new Intent();
        intent.setClass(context, WebLandPageActivity.class);
        intent.putExtra(C4463a.a.f10388c, c4472c.f10443c);
        intent.putExtra(C4463a.a.f10390e, c4472c.f10448h);
        intent.putExtra(C4463a.a.f10394i, c4472c.f10446f);
        intent.putExtra(C4463a.a.f10401p, c4472c.f10449i);
        intent.putExtra(C4463a.a.f10402q, c4472c.f10451k);
        IOfferClickHandler iOfferClickHandler = c4472c.f10447g;
        if (iOfferClickHandler != null) {
            intent.putExtra(C4463a.a.f10396k, iOfferClickHandler);
        }
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: a */
    public static void m7489a(Context context, String str) {
        C4472c c4472c = new C4472c();
        c4472c.f10446f = str;
        Intent intent = new Intent();
        intent.setClass(context, WebLandPageActivity.class);
        intent.putExtra(C4463a.a.f10388c, c4472c.f10443c);
        intent.putExtra(C4463a.a.f10390e, c4472c.f10448h);
        intent.putExtra(C4463a.a.f10394i, c4472c.f10446f);
        intent.putExtra(C4463a.a.f10401p, c4472c.f10449i);
        intent.putExtra(C4463a.a.f10402q, c4472c.f10451k);
        IOfferClickHandler iOfferClickHandler = c4472c.f10447g;
        if (iOfferClickHandler != null) {
            intent.putExtra(C4463a.a.f10396k, iOfferClickHandler);
        }
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    /* JADX INFO: renamed from: e */
    private void m7499e() {
        Intent intent = getIntent();
        if (intent != null) {
            try {
                Serializable serializableExtra = intent.getSerializableExtra(C4463a.a.f10388c);
                if (serializableExtra != null && (serializableExtra instanceof AbstractC4681w)) {
                    AbstractC4681w abstractC4681w = (AbstractC4681w) serializableExtra;
                    this.f10470B = abstractC4681w;
                    this.f10474F = new C4488c(abstractC4681w);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                Serializable serializableExtra2 = intent.getSerializableExtra(C4463a.a.f10390e);
                if (serializableExtra2 != null && (serializableExtra2 instanceof C4682x)) {
                    this.f10471C = (C4682x) serializableExtra2;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                Serializable serializableExtra3 = intent.getSerializableExtra(C4463a.a.f10396k);
                if (serializableExtra3 != null && (serializableExtra3 instanceof IOfferClickHandler)) {
                    this.f10473E = (IOfferClickHandler) serializableExtra3;
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
            try {
                this.f10472D = intent.getStringExtra(C4463a.a.f10394i);
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
            try {
                this.f10475G = intent.getIntExtra(C4463a.a.f10401p, -1);
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
            this.f10469A = true;
            try {
                this.f10469A = intent.getBooleanExtra(C4463a.a.f10402q, true);
            } catch (Throwable th6) {
                th6.printStackTrace();
            }
        }
    }

    @Override // com.anythink.core.basead.p106ui.web.InterfaceC4487b
    /* JADX INFO: renamed from: b */
    public final void mo7523b(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.equals(this.f10498v, str)) {
                this.f10499w = 1;
            }
            JSONArray jSONArray = this.f10497u.get(str);
            if (jSONArray != null) {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    jSONArray.put(0, sb.toString());
                    jSONArray.put(1, "");
                    this.f10497u.put(str, jSONArray);
                } catch (JSONException unused) {
                }
            }
        }
        WebLoadFailRefrshView webLoadFailRefrshView = this.f10500x;
        if (webLoadFailRefrshView != null) {
            C5180ak.m14359a((View) webLoadFailRefrshView);
        }
    }

    @Override // com.anythink.core.basead.p106ui.web.InterfaceC4487b
    /* JADX INFO: renamed from: a */
    public final void mo7519a(WebView webView, String str) {
        WebView webView2;
        WebLoadFailRefrshView webLoadFailRefrshView = this.f10500x;
        if (webLoadFailRefrshView != null && webLoadFailRefrshView.getParent() == null && (webView2 = this.f10489m) != null) {
            webView2.setVisibility(0);
        }
        webView.canGoBack();
        webView.canGoForward();
        if (!TextUtils.isEmpty(str) && this.f10499w != 3 && TextUtils.equals(this.f10498v, str) && !isFinishing()) {
            this.f10499w = 2;
            JSONArray jSONArray = this.f10497u.get(str);
            if (jSONArray != null) {
                try {
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    jSONArray.put(1, sb.toString());
                    this.f10497u.put(str, jSONArray);
                } catch (JSONException unused) {
                }
            }
        }
        C4488c c4488c = this.f10474F;
        if (c4488c != null) {
            c4488c.m7530a(webView, str);
        }
    }

    @Override // com.anythink.core.basead.p106ui.web.InterfaceC4487b
    /* JADX INFO: renamed from: c */
    public final void mo7524c(String str) {
        if (TextUtils.equals(this.f10498v, str)) {
            this.f10499w = 3;
        }
        WebLoadFailRefrshView webLoadFailRefrshView = this.f10500x;
        if (webLoadFailRefrshView != null) {
            C5180ak.m14359a((View) webLoadFailRefrshView);
        } else {
            WebLoadFailRefrshView webLoadFailRefrshView2 = new WebLoadFailRefrshView(this);
            this.f10500x = webLoadFailRefrshView2;
            WebView webView = this.f10489m;
            if (webView != null) {
                webLoadFailRefrshView2.setLayoutParams(webView.getLayoutParams());
            }
            this.f10500x.setOnRefreshListener(new View.OnClickListener() { // from class: com.anythink.core.basead.ui.web.WebLandPageActivity.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C5180ak.m14359a((View) WebLandPageActivity.this.f10500x);
                    if (WebLandPageActivity.this.f10489m != null) {
                        WebLandPageActivity.this.f10489m.reload();
                    }
                }
            });
        }
        WebView webView2 = this.f10489m;
        if (webView2 != null) {
            webView2.setVisibility(8);
        }
        this.f10501y.addView(this.f10500x);
    }

    @Override // com.anythink.core.basead.p106ui.web.InterfaceC4487b
    /* JADX INFO: renamed from: b */
    public final void mo7522b() {
        m7507i();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f10496t = SystemClock.elapsedRealtime();
        this.f10497u = new LinkedHashMap();
        setResult(-1);
        Intent intent = getIntent();
        if (intent != null) {
            try {
                Serializable serializableExtra = intent.getSerializableExtra(C4463a.a.f10388c);
                if (serializableExtra != null && (serializableExtra instanceof AbstractC4681w)) {
                    AbstractC4681w abstractC4681w = (AbstractC4681w) serializableExtra;
                    this.f10470B = abstractC4681w;
                    this.f10474F = new C4488c(abstractC4681w);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                Serializable serializableExtra2 = intent.getSerializableExtra(C4463a.a.f10390e);
                if (serializableExtra2 != null && (serializableExtra2 instanceof C4682x)) {
                    this.f10471C = (C4682x) serializableExtra2;
                }
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            try {
                Serializable serializableExtra3 = intent.getSerializableExtra(C4463a.a.f10396k);
                if (serializableExtra3 != null && (serializableExtra3 instanceof IOfferClickHandler)) {
                    this.f10473E = (IOfferClickHandler) serializableExtra3;
                }
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
            try {
                this.f10472D = intent.getStringExtra(C4463a.a.f10394i);
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
            try {
                this.f10475G = intent.getIntExtra(C4463a.a.f10401p, -1);
            } catch (Throwable th5) {
                th5.printStackTrace();
            }
            this.f10469A = true;
            try {
                this.f10469A = intent.getBooleanExtra(C4463a.a.f10402q, true);
            } catch (Throwable th6) {
                th6.printStackTrace();
            }
        }
        String strM10523s = this.f10472D;
        if (TextUtils.isEmpty(strM10523s)) {
            AbstractC4681w abstractC4681w2 = this.f10470B;
            strM10523s = abstractC4681w2 != null ? abstractC4681w2.m10523s() : "";
        }
        Context applicationContext = getApplicationContext();
        if (TextUtils.isEmpty(strM10523s)) {
            Toast.makeText(applicationContext, C5202p.m14641a(applicationContext, "basead_click_empty", "string"), 0).show();
            this.f10499w = 3;
            m7507i();
            return;
        }
        if (this.f10469A) {
            C4660ce c4660ceM7425a = C4468e.m7425a(applicationContext, strM10523s, this.f10470B);
            if (c4660ceM7425a.f13194m) {
                mo7520a(c4660ceM7425a);
                return;
            }
            mo7520a(c4660ceM7425a);
        }
        RelativeLayout relativeLayoutM7509j = m7509j();
        this.f10501y = relativeLayoutM7509j;
        if (relativeLayoutM7509j == null) {
            C4468e.m7438b(strM10523s);
            m7507i();
            return;
        }
        setContentView(relativeLayoutM7509j);
        this.f10490n.setOnClickListener(new ViewOnClickListenerC44816());
        this.f10491o.setOnClickListener(new ViewOnClickListenerC44827());
        CookieSyncManager.createInstance(this);
        CookieSyncManager.getInstance().startSync();
        C4474a.m7476a(this.f10489m, this, this);
        this.f10489m.setDownloadListener(new C44783());
        C4660ce c4660ceM7426a = C4468e.m7426a(strM10523s);
        this.f10478a = c4660ceM7426a.f13193l;
        this.f10489m.loadUrl(c4660ceM7426a.f13196o);
        mo7521a(this.f10489m.getUrl());
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
    }

    /* JADX INFO: renamed from: d */
    private void m7497d(String str) {
        C4474a.m7476a(this.f10489m, this, this);
        this.f10489m.setDownloadListener(new C44783());
        C4660ce c4660ceM7426a = C4468e.m7426a(str);
        this.f10478a = c4660ceM7426a.f13193l;
        this.f10489m.loadUrl(c4660ceM7426a.f13196o);
        mo7521a(this.f10489m.getUrl());
    }

    /* JADX INFO: renamed from: com.anythink.core.basead.ui.web.WebLandPageActivity$3 */
    public class C44783 implements DownloadListener {
        public C44783() {
        }

        @Override // android.webkit.DownloadListener
        public final void onDownloadStart(String str, String str2, String str3, String str4, long j) {
            C4569s.m8182b();
            if (WebLandPageActivity.this.f10470B != null && WebLandPageActivity.this.f10471C != null && !TextUtils.isEmpty(WebLandPageActivity.this.f10470B.m10525t())) {
                if (WebLandPageActivity.this.f10473E == null || !(WebLandPageActivity.this.f10473E instanceof IOfferClickHandler) || !WebLandPageActivity.this.f10473E.startDataFetchApp(WebLandPageActivity.this.getApplicationContext(), WebLandPageActivity.this.f10470B, WebLandPageActivity.this.f10471C, str)) {
                    if (WebLandPageActivity.m7501f(WebLandPageActivity.this)) {
                        WebLandPageActivity.m7490a(WebLandPageActivity.this, str, 7);
                        return;
                    } else {
                        WebLandPageActivity webLandPageActivity = WebLandPageActivity.this;
                        webLandPageActivity.f10481d = 2;
                        WebLandPageActivity.m7493b(webLandPageActivity, str, 7);
                    }
                } else {
                    WebLandPageActivity webLandPageActivity2 = WebLandPageActivity.this;
                    webLandPageActivity2.f10478a = 6;
                    webLandPageActivity2.f10481d = 1;
                }
            } else {
                if (WebLandPageActivity.m7501f(WebLandPageActivity.this)) {
                    WebLandPageActivity.m7490a(WebLandPageActivity.this, str, 11);
                    return;
                }
                WebLandPageActivity.m7493b(WebLandPageActivity.this, str, 11);
            }
            WebLandPageActivity.m7502g(WebLandPageActivity.this);
            WebLandPageActivity.this.m7507i();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m7491a(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(this, C5202p.m14641a(this, "system_dialog", "style"));
        builder.setMessage(getString(C5202p.m14641a(this, "web_download_file_confirm_title", "string"))).setCancelable(true).setPositiveButton(getString(C5202p.m14641a(this, "web_download_file_confirm", "string")), new DialogInterfaceOnClickListenerC44805(i, str)).setNegativeButton(getString(C5202p.m14641a(this, "web_download_file_cancel", "string")), new DialogInterfaceOnClickListenerC44794(str));
        builder.create().show();
    }

    /* JADX INFO: renamed from: com.anythink.core.basead.ui.web.WebLandPageActivity$5 */
    public class DialogInterfaceOnClickListenerC44805 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f10509a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f10510b;

        public DialogInterfaceOnClickListenerC44805(int i, String str) {
            this.f10509a = i;
            this.f10510b = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            int i2 = this.f10509a;
            if (i2 == 7) {
                WebLandPageActivity.this.f10481d = 2;
            }
            WebLandPageActivity.m7493b(WebLandPageActivity.this, this.f10510b, i2);
            WebLandPageActivity.m7502g(WebLandPageActivity.this);
            C5160f.m14102a(WebLandPageActivity.this.f10470B, WebLandPageActivity.this.f10471C, 3, WebLandPageActivity.this.f10482e > 0, 1, this.f10510b);
            WebLandPageActivity.this.m7507i();
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.basead.ui.web.WebLandPageActivity$4 */
    public class DialogInterfaceOnClickListenerC44794 implements DialogInterface.OnClickListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f10507a;

        public DialogInterfaceOnClickListenerC44794(String str) {
            this.f10507a = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            C5160f.m14102a(WebLandPageActivity.this.f10470B, WebLandPageActivity.this.f10471C, 3, WebLandPageActivity.this.f10482e > 0, 2, this.f10507a);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7494b(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5210x.m14757a(str);
        this.f10478a = i;
    }

    /* JADX INFO: renamed from: com.anythink.core.basead.ui.web.WebLandPageActivity$6 */
    public class ViewOnClickListenerC44816 implements View.OnClickListener {
        public ViewOnClickListenerC44816() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            if (WebLandPageActivity.this.f10489m != null && WebLandPageActivity.this.f10489m.canGoBack()) {
                WebLandPageActivity.this.f10489m.goBack();
            } else {
                WebLandPageActivity.this.finish();
            }
        }
    }

    /* JADX INFO: renamed from: h */
    private void m7504h() {
        this.f10490n.setOnClickListener(new ViewOnClickListenerC44816());
        this.f10491o.setOnClickListener(new ViewOnClickListenerC44827());
    }

    /* JADX INFO: renamed from: com.anythink.core.basead.ui.web.WebLandPageActivity$7 */
    public class ViewOnClickListenerC44827 implements View.OnClickListener {
        public ViewOnClickListenerC44827() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            WebLandPageActivity.this.finish();
        }
    }

    @Override // com.anythink.core.basead.p106ui.web.InterfaceC4487b
    /* JADX INFO: renamed from: a */
    public final WebProgressBarView mo7518a() {
        return this.f10488l;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        CookieSyncManager.getInstance().stopSync();
        WebView webView = this.f10489m;
        if (webView != null) {
            webView.setWebChromeClient(null);
            WebView webView2 = this.f10489m;
            if (isFinishing()) {
                webView2.stopLoading();
                webView2.loadUrl("");
            }
            webView2.onPause();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        CookieSyncManager.getInstance().startSync();
        WebView webView = this.f10489m;
        if (webView != null) {
            webView.setWebChromeClient(new WebChromeClient() { // from class: com.anythink.core.basead.ui.web.WebLandPageActivity.8
                @Override // android.webkit.WebChromeClient
                public final boolean onShowFileChooser(WebView webView2, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
                    try {
                        WebLandPageActivity.this.f10476H = valueCallback;
                        Intent intent = new Intent("android.intent.action.GET_CONTENT");
                        intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{SelectMimeType.SYSTEM_IMAGE, SelectMimeType.SYSTEM_VIDEO, SelectMimeType.SYSTEM_AUDIO});
                        intent.addCategory("android.intent.category.OPENABLE");
                        intent.setType("image/* video/* audio/*");
                        WebLandPageActivity.this.startActivityForResult(Intent.createChooser(intent, "File Chooser"), 512);
                        return true;
                    } catch (Throwable unused) {
                        return false;
                    }
                }

                @Override // android.webkit.WebChromeClient
                public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
                    C4474a.m7474a(WebLandPageActivity.this, str, callback);
                    super.onGeolocationPermissionsShowPrompt(str, callback);
                }

                @Override // android.webkit.WebChromeClient
                public final void onProgressChanged(WebView webView2, int i) {
                    if (WebLandPageActivity.this.f10488l != null) {
                        if (!WebLandPageActivity.this.f10493q.isRunning()) {
                            WebLandPageActivity.this.f10488l.setProgress(((i * 30) / 100) + 70);
                        }
                        if (i == 100) {
                            if (WebLandPageActivity.this.f10493q.isRunning()) {
                                WebLandPageActivity.this.f10493q.cancel();
                                WebLandPageActivity.this.f10488l.setProgress(100);
                            }
                            C4569s.m8182b().m8264a(new Runnable() { // from class: com.anythink.core.basead.ui.web.WebLandPageActivity.8.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    WebLandPageActivity.this.f10488l.setVisibility(8);
                                }
                            }, 200L);
                        }
                    }
                }

                @Override // android.webkit.WebChromeClient
                public final void onReceivedTitle(WebView webView2, String str) {
                    super.onReceivedTitle(webView2, str);
                    if (TextUtils.isEmpty(str) || WebLandPageActivity.this.f10492p == null || WebLandPageActivity.this.f10492p.getText().toString().length() != 0) {
                        return;
                    }
                    WebLandPageActivity.this.f10492p.setText(str);
                }
            });
            this.f10489m.onResume();
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        Uri[] uriArr;
        ClipData clipData;
        if (i == 512) {
            try {
                if (this.f10476H == null) {
                    return;
                }
                if (i2 != -1 || intent == null) {
                    uriArr = null;
                } else {
                    String dataString = intent.getDataString();
                    try {
                        clipData = intent.getClipData();
                    } catch (Throwable unused) {
                    }
                    if (clipData != null) {
                        uriArr = new Uri[clipData.getItemCount()];
                        for (int i3 = 0; i3 < clipData.getItemCount(); i3++) {
                            try {
                                uriArr[i3] = clipData.getItemAt(i3).getUri();
                            } catch (Throwable unused2) {
                            }
                        }
                    } else {
                        uriArr = null;
                    }
                    if (dataString != null) {
                        uriArr = new Uri[]{Uri.parse(dataString)};
                    }
                }
                this.f10476H.onReceiveValue(uriArr);
                this.f10476H = null;
            } catch (Throwable unused3) {
            }
            super.onActivityResult(i, i2, intent);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        AbstractC4683y abstractC4683y;
        C4682x c4682x = this.f10471C;
        if (c4682x != null && (abstractC4683y = c4682x.f13661t) != null && abstractC4683y.m10753g() == 1) {
            try {
                AlertDialog.Builder builder = new AlertDialog.Builder(this, C5202p.m14641a(this, "system_dialog", "style"));
                builder.setMessage(getString(C5202p.m14641a(this, "web_land_page_dialog_title", "string"))).setCancelable(true).setPositiveButton(getString(C5202p.m14641a(this, "web_land_page_dialog_stay", "string")), new DialogInterface.OnClickListener() { // from class: com.anythink.core.basead.ui.web.WebLandPageActivity.10
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                        C4682x c4682x2 = WebLandPageActivity.this.f10471C;
                        int iMo9201a = WebLandPageActivity.this.f10470B.mo9201a();
                        String strM10495i = WebLandPageActivity.this.f10470B.m10495i();
                        WebLandPageActivity webLandPageActivity = WebLandPageActivity.this;
                        C5160f.m14111a(c4682x2, iMo9201a, strM10495i, webLandPageActivity.f10479b, webLandPageActivity.f10498v, 0);
                    }
                }).setNegativeButton(getString(C5202p.m14641a(this, "web_land_page_dialog_yes", "string")), new DialogInterface.OnClickListener() { // from class: com.anythink.core.basead.ui.web.WebLandPageActivity.9
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface.dismiss();
                        C4682x c4682x2 = WebLandPageActivity.this.f10471C;
                        int iMo9201a = WebLandPageActivity.this.f10470B.mo9201a();
                        String strM10495i = WebLandPageActivity.this.f10470B.m10495i();
                        WebLandPageActivity webLandPageActivity = WebLandPageActivity.this;
                        C5160f.m14111a(c4682x2, iMo9201a, strM10495i, webLandPageActivity.f10479b, webLandPageActivity.f10498v, 1);
                        WebLandPageActivity.this.m7507i();
                    }
                });
                builder.create().show();
                return;
            } catch (Throwable unused) {
            }
        }
        m7507i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public void m7507i() {
        try {
            ((ViewGroup) getWindow().getDecorView()).removeAllViews();
        } catch (Throwable unused) {
        }
        super.finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        WebView webView = this.f10489m;
        if (webView != null && webView.canGoBack()) {
            this.f10489m.goBack();
        } else {
            super.onBackPressed();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        C4682x c4682x;
        super.onDestroy();
        ValueAnimator valueAnimator = this.f10493q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f10493q = null;
        }
        WebView webView = this.f10489m;
        if (webView != null) {
            webView.setDownloadListener(null);
            this.f10489m.destroy();
        }
        this.f10489m = null;
        AbstractC4681w abstractC4681w = this.f10470B;
        if (abstractC4681w == null || (c4682x = this.f10471C) == null) {
            return;
        }
        int iMo9201a = abstractC4681w.mo9201a();
        String strM10495i = this.f10470B.m10495i();
        Map<String, JSONArray> map = this.f10497u;
        int i = this.f10480c;
        int i2 = this.f10481d;
        int i3 = this.f10478a;
        String str = this.f10472D;
        int i4 = this.f10471C.f13643b;
        int i5 = this.f10475G;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f10496t;
        String str2 = this.f10498v;
        int i6 = this.f10499w;
        if (i6 == 0) {
            i6 = 1;
        }
        C5160f.m14110a(c4682x, iMo9201a, strM10495i, map, i, i2, i3, str, i4, i5, jElapsedRealtime, str2, i6, this.f10502z);
    }

    /* JADX INFO: renamed from: j */
    private RelativeLayout m7509j() {
        RelativeLayout relativeLayout = new RelativeLayout(this);
        relativeLayout.setBackgroundColor(-1);
        relativeLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setId(f10468g);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, C5202p.m14640a((Context) this, 55.0f));
        layoutParams.addRule(10);
        linearLayout.setGravity(16);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setBackgroundColor(Color.parseColor("#FFFFFF"));
        int iM14640a = C5202p.m14640a((Context) this, 16.0f);
        linearLayout.setPadding(iM14640a, 0, iM14640a, 0);
        relativeLayout.addView(linearLayout);
        this.f10490n = m7486a(getResources().getDrawable(C5202p.m14641a(this, "browser_left_icon", "drawable")));
        this.f10491o = m7486a(getResources().getDrawable(C5202p.m14641a(this, "browser_close_icon", "drawable")));
        linearLayout.addView(this.f10490n);
        linearLayout.addView(this.f10491o);
        TextView textView = new TextView(this);
        new LinearLayout.LayoutParams(0, -2, 1.0f);
        textView.setPadding(C5202p.m14640a((Context) this, 20.0f), 0, 0, C5202p.m14640a((Context) this, 2.0f));
        textView.setTextSize(1, 18.0f);
        textView.setTextColor(Color.parseColor("#666666"));
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        this.f10492p = textView;
        linearLayout.addView(textView);
        try {
            this.f10489m = new BaseWebView(getApplicationContext());
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.addRule(3, f10468g);
            this.f10489m.setLayoutParams(layoutParams2);
            relativeLayout.addView(this.f10489m);
            View view = new View(this);
            view.setBackgroundColor(-2434342);
            RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, C5202p.m14640a((Context) this, 1.0f));
            layoutParams3.addRule(3, f10468g);
            view.setLayoutParams(layoutParams3);
            relativeLayout.addView(view);
            WebProgressBarView webProgressBarView = new WebProgressBarView(this);
            this.f10488l = webProgressBarView;
            webProgressBarView.setProgress(0);
            RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, C5202p.m14640a((Context) this, 4.0f));
            layoutParams4.addRule(3, f10468g);
            relativeLayout.addView(this.f10488l, layoutParams4);
            Random random = new Random();
            this.f10494r = random;
            this.f10495s = random.nextInt(12) + 3;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 70);
            this.f10493q = valueAnimatorOfInt;
            valueAnimatorOfInt.setDuration(1000L);
            this.f10493q.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.anythink.core.basead.ui.web.WebLandPageActivity.2
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                    int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    if (WebLandPageActivity.this.f10488l == null || iIntValue % WebLandPageActivity.this.f10495s != 0) {
                        return;
                    }
                    WebLandPageActivity webLandPageActivity = WebLandPageActivity.this;
                    webLandPageActivity.f10495s = webLandPageActivity.f10494r.nextInt(12) + 3;
                    WebLandPageActivity.this.f10488l.setProgress(iIntValue);
                }
            });
            this.f10493q.start();
            return relativeLayout;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private ImageView m7486a(Drawable drawable) {
        ImageView imageView = new ImageView(this);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C5202p.m14640a((Context) this, 48.0f), C5202p.m14640a((Context) this, 48.0f));
        layoutParams.gravity = 16;
        layoutParams.rightMargin = C5202p.m14640a((Context) this, 6.0f);
        imageView.setLayoutParams(layoutParams);
        int iM14640a = C5202p.m14640a((Context) this, 16.0f);
        imageView.setPadding(iM14640a, iM14640a, iM14640a, iM14640a);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageDrawable(drawable);
        return imageView;
    }

    /* JADX INFO: renamed from: k */
    private TextView m7510k() {
        TextView textView = new TextView(this);
        new LinearLayout.LayoutParams(0, -2, 1.0f);
        textView.setPadding(C5202p.m14640a((Context) this, 20.0f), 0, 0, C5202p.m14640a((Context) this, 2.0f));
        textView.setTextSize(1, 18.0f);
        textView.setTextColor(Color.parseColor("#666666"));
        textView.setMaxLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        return textView;
    }

    @Override // com.anythink.core.basead.p106ui.web.InterfaceC4487b
    /* JADX INFO: renamed from: a */
    public final void mo7521a(String str) {
        if (this.f10479b == null) {
            this.f10479b = new JSONArray();
        }
        this.f10479b.put(str);
        if (this.f10497u.size() > 0) {
            JSONArray jSONArray = this.f10497u.get(this.f10498v);
            try {
                if (this.f10499w == 0 && jSONArray != null) {
                    if (TextUtils.isEmpty(jSONArray.getString(1))) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        jSONArray.put(1, sb.toString());
                    }
                    this.f10497u.put(this.f10498v, jSONArray);
                }
            } catch (Throwable unused) {
            }
        }
        JSONArray jSONArray2 = new JSONArray();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(System.currentTimeMillis());
        jSONArray2.put(sb2.toString());
        jSONArray2.put("");
        this.f10497u.put(str, jSONArray2);
        this.f10498v = str;
        this.f10499w = 0;
    }

    @Override // com.anythink.core.basead.p106ui.web.InterfaceC4487b
    /* JADX INFO: renamed from: a */
    public final void mo7520a(C4660ce c4660ce) {
        this.f10478a = c4660ce.f13193l;
        if (c4660ce.f13195n) {
            if (c4660ce.f13194m) {
                this.f10480c = 1;
                this.f10499w = 2;
                m7507i();
            } else {
                this.f10480c = 2;
                if (c4660ce.f13197p) {
                    C5160f.m14102a(this.f10470B, this.f10471C, 2, this.f10482e > 0, 0, c4660ce.f13196o);
                }
            }
        }
    }

    @Override // com.anythink.core.basead.p106ui.web.InterfaceC4487b
    /* JADX INFO: renamed from: c */
    public final boolean mo7525c() {
        return this.f10469A;
    }

    @Override // com.anythink.core.basead.p106ui.web.InterfaceC4487b
    /* JADX INFO: renamed from: d */
    public final AbstractC4681w mo7526d() {
        return this.f10470B;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f10482e = System.currentTimeMillis();
            this.f10469A = true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: l */
    private boolean m7513l() {
        return System.currentTimeMillis() - this.f10482e > 2500;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ boolean m7501f(WebLandPageActivity webLandPageActivity) {
        return System.currentTimeMillis() - webLandPageActivity.f10482e > 2500;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7490a(WebLandPageActivity webLandPageActivity, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        AlertDialog.Builder builder = new AlertDialog.Builder(webLandPageActivity, C5202p.m14641a(webLandPageActivity, "system_dialog", "style"));
        builder.setMessage(webLandPageActivity.getString(C5202p.m14641a(webLandPageActivity, "web_download_file_confirm_title", "string"))).setCancelable(true).setPositiveButton(webLandPageActivity.getString(C5202p.m14641a(webLandPageActivity, "web_download_file_confirm", "string")), webLandPageActivity.new DialogInterfaceOnClickListenerC44805(i, str)).setNegativeButton(webLandPageActivity.getString(C5202p.m14641a(webLandPageActivity, "web_download_file_cancel", "string")), webLandPageActivity.new DialogInterfaceOnClickListenerC44794(str));
        builder.create().show();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m7493b(WebLandPageActivity webLandPageActivity, String str, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C5210x.m14757a(str);
        webLandPageActivity.f10478a = i;
    }
}
