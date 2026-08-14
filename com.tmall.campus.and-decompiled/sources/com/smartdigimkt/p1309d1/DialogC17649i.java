package com.smartdigimkt.p1309d1;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.Window;
import android.webkit.WebView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.p1302c1.AbstractC17588c;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1372n2.AbstractC18344z;
import com.smartdigimkt.p1372n2.C18341w;
import com.smartdigimkt.p1378o2.InterfaceC18397b;
import com.smartdigimkt.p1407t.InterfaceC18933m;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.web.BaseWebView;
import com.taobao.android.dinamic.DinamicConstant;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.d1.i */
/* JADX INFO: loaded from: classes6.dex */
public final class DialogC17649i extends Dialog {

    /* JADX INFO: renamed from: a */
    public final String f65448a;

    /* JADX INFO: renamed from: b */
    public AbstractC18074c f65449b;

    /* JADX INFO: renamed from: c */
    public C18016a f65450c;

    /* JADX INFO: renamed from: d */
    public InterfaceC18933m f65451d;

    /* JADX INFO: renamed from: e */
    public RelativeLayout f65452e;

    /* JADX INFO: renamed from: f */
    public EditText f65453f;

    /* JADX INFO: renamed from: g */
    public ImageView f65454g;

    /* JADX INFO: renamed from: h */
    public TextView f65455h;

    /* JADX INFO: renamed from: i */
    public TextView f65456i;

    /* JADX INFO: renamed from: j */
    public TextView f65457j;

    /* JADX INFO: renamed from: k */
    public TextView f65458k;

    /* JADX INFO: renamed from: l */
    public TextView f65459l;

    /* JADX INFO: renamed from: m */
    public TextView f65460m;

    /* JADX INFO: renamed from: n */
    public TextView f65461n;

    /* JADX INFO: renamed from: o */
    public TextView f65462o;

    /* JADX INFO: renamed from: p */
    public TextView f65463p;

    /* JADX INFO: renamed from: q */
    public TextView f65464q;

    /* JADX INFO: renamed from: r */
    public String f65465r;

    /* JADX INFO: renamed from: s */
    public TextView f65466s;

    /* JADX INFO: renamed from: t */
    public FrameLayout f65467t;

    /* JADX INFO: renamed from: u */
    public BaseWebView f65468u;

    /* JADX INFO: renamed from: v */
    public String f65469v;

    /* JADX INFO: renamed from: w */
    public boolean f65470w;

    /* JADX INFO: renamed from: x */
    public final ViewOnClickListenerC17641a f65471x;

    public DialogC17649i(Context context, int i) {
        super(context, i);
        this.f65448a = DialogC17649i.class.getSimpleName();
        this.f65469v = "";
        this.f65470w = false;
        this.f65471x = new ViewOnClickListenerC17641a(this);
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Context context = getContext();
        setContentView(AbstractC19247k.m78322a(context, "myoffer_feedback", DinamicConstant.DEFAULT_TEMPLATE_TYPE));
        setCancelable(true);
        Window window = getWindow();
        if (window != null) {
            if (context.getResources().getDisplayMetrics().widthPixels > context.getResources().getDisplayMetrics().heightPixels) {
                window.setGravity(5);
                window.setLayout((int) ((context.getResources().getDisplayMetrics().density * 376.0f) + 0.5f), -1);
            } else {
                window.setGravity(80);
                window.setLayout(-1, -2);
            }
        }
        Context context2 = getContext();
        this.f65454g = (ImageView) findViewById(AbstractC19247k.m78322a(context2, "myoffer_feedback_iv_close", "id"));
        this.f65452e = (RelativeLayout) findViewById(AbstractC19247k.m78322a(context2, "myoffer_feedback_container", "id"));
        this.f65467t = (FrameLayout) findViewById(AbstractC19247k.m78322a(context2, "myoffer_feedback_privacy_web_container", "id"));
        this.f65453f = (EditText) findViewById(AbstractC19247k.m78322a(context2, "myoffer_feedback_et", "id"));
        this.f65455h = (TextView) findViewById(AbstractC19247k.m78322a(context2, "myoffer_feedback_tv_commit", "id"));
        this.f65456i = (TextView) findViewById(AbstractC19247k.m78322a(context2, "myoffer_feedback_tv_1", "id"));
        this.f65457j = (TextView) findViewById(AbstractC19247k.m78322a(context2, "myoffer_feedback_tv_2", "id"));
        this.f65458k = (TextView) findViewById(AbstractC19247k.m78322a(context2, "myoffer_feedback_tv_3", "id"));
        this.f65459l = (TextView) findViewById(AbstractC19247k.m78322a(context2, "myoffer_feedback_tv_4", "id"));
        this.f65460m = (TextView) findViewById(AbstractC19247k.m78322a(context2, "myoffer_feedback_tv_5", "id"));
        this.f65461n = (TextView) findViewById(AbstractC19247k.m78322a(context2, "myoffer_feedback_tv_6", "id"));
        this.f65462o = (TextView) findViewById(AbstractC19247k.m78322a(context2, "myoffer_feedback_tv_7", "id"));
        this.f65463p = (TextView) findViewById(AbstractC19247k.m78322a(context2, "myoffer_feedback_tv_8", "id"));
        this.f65464q = (TextView) findViewById(AbstractC19247k.m78322a(context2, "myoffer_feedback_tv_9", "id"));
        this.f65454g.setOnClickListener(new ViewOnClickListenerC17645e(this));
        this.f65456i.setOnClickListener(this.f65471x);
        this.f65457j.setOnClickListener(this.f65471x);
        this.f65458k.setOnClickListener(this.f65471x);
        this.f65459l.setOnClickListener(this.f65471x);
        this.f65460m.setOnClickListener(this.f65471x);
        this.f65461n.setOnClickListener(this.f65471x);
        this.f65462o.setOnClickListener(this.f65471x);
        this.f65463p.setOnClickListener(this.f65471x);
        this.f65464q.setOnClickListener(this.f65471x);
        this.f65453f.addTextChangedListener(new C17646f(this));
        this.f65455h.setOnClickListener(new ViewOnClickListenerC17647g(this));
        if (TextUtils.isEmpty(this.f65469v)) {
            this.f65452e.setVisibility(0);
            this.f65467t.setVisibility(8);
            AbstractC19029h.m77932a("", this.f65449b, this.f65450c);
        } else {
            this.f65452e.setVisibility(8);
            this.f65467t.setVisibility(0);
            BaseWebView baseWebView = new BaseWebView(context2);
            this.f65468u = baseWebView;
            baseWebView.setBackgroundColor(-1);
            AbstractC18344z.m77358a((WebView) this.f65468u, (InterfaceC18397b) new C17643c(this), false);
            this.f65468u.setWebChromeClient(new C18341w(new C17644d(this)));
            this.f65468u.loadUrl(this.f65469v);
            this.f65467t.addView(this.f65468u);
        }
        setOnDismissListener(new DialogInterfaceOnDismissListenerC17642b(this));
    }

    /* JADX INFO: renamed from: a */
    public static void m76611a(DialogC17649i dialogC17649i) {
        String str;
        String str2;
        AbstractC18074c abstractC18074c = dialogC17649i.f65449b;
        if (abstractC18074c == null) {
            str = "";
        } else {
            str = abstractC18074c.f66757S;
            if (TextUtils.isEmpty(str)) {
                String str3 = dialogC17649i.f65449b.f66770c0;
                if (!TextUtils.isEmpty(str3)) {
                    try {
                        JSONArray jSONArray = new JSONObject(str3).getJSONArray("seatbid");
                        if (jSONArray != null && jSONArray.length() > 0) {
                            String strOptString = jSONArray.optString(0);
                            if (!TextUtils.isEmpty(strOptString)) {
                                dialogC17649i.f65449b.f66757S = strOptString;
                                str = strOptString;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        BaseWebView baseWebView = dialogC17649i.f65468u;
        String strEncodeToString = Base64.encodeToString(str.getBytes(), 2);
        if (baseWebView == null || baseWebView.isDestroyed()) {
            return;
        }
        if (TextUtils.isEmpty(strEncodeToString)) {
            str2 = "javascript:window.HybridInteract.fireEvent('setData', '');";
        } else {
            str2 = "javascript:window.HybridInteract.fireEvent('setData','" + AbstractC17588c.m76566a(strEncodeToString) + "');";
        }
        try {
            baseWebView.loadUrl(str2);
        } catch (Throwable unused2) {
        }
    }
}
