package com.unionpay;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.ali.user.mobile.eventbus.EventBusEnum;
import com.unionpay.utils.C23896f;
import com.unionpay.utils.C23897g;
import com.unionpay.utils.C23898h;
import com.unionpay.utils.C23901k;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class UPPayWapActivity extends Activity {

    /* JADX INFO: renamed from: a */
    private static String f75347a = "ex_mode";

    /* JADX INFO: renamed from: b */
    private WebView f75348b;

    /* JADX INFO: renamed from: c */
    private WebViewJavascriptBridge f75349c;

    /* JADX INFO: renamed from: d */
    private AlertDialog f75350d;

    /* JADX INFO: renamed from: e */
    private boolean f75351e = false;

    /* JADX INFO: renamed from: f */
    private String f75352f = "";

    /* JADX INFO: renamed from: g */
    private String f75353g;

    /* JADX INFO: renamed from: h */
    private View f75354h;

    /* JADX INFO: renamed from: i */
    private InterfaceC23844af f75355i;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m83168a(UPPayWapActivity uPPayWapActivity, boolean z) {
        View view = uPPayWapActivity.f75354h;
        if (view != null) {
            view.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m83169a(String str, String str2) {
        Intent intent = new Intent();
        intent.putExtra("pay_result", str);
        intent.putExtra("result_data", str2);
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String m83171b(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject("{\"code\":\"0\",\"msg\":\"success\"}");
            if (str != null) {
                jSONObject.put("code", str);
            }
            if (str2 != null) {
                jSONObject.put("msg", str2);
            }
            if (str3 != null) {
                jSONObject.put("value", str3);
            }
            return jSONObject.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static String m83172b(String str, String str2, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject("{\"code\":\"0\",\"msg\":\"success\"}");
            if (str != null) {
                jSONObject2.put("code", str);
            }
            if (str2 != null) {
                jSONObject2.put("msg", str2);
            }
            if (jSONObject != null) {
                jSONObject2.put("value", jSONObject);
            }
            return jSONObject2.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m83174d(UPPayWapActivity uPPayWapActivity) {
        AlertDialog.Builder builder = new AlertDialog.Builder(uPPayWapActivity);
        uPPayWapActivity.f75350d = builder.create();
        builder.setMessage(C23901k.m83307a().f75491a);
        builder.setTitle(C23901k.m83307a().f75494d);
        builder.setPositiveButton(C23901k.m83307a().f75492b, new DialogInterfaceOnClickListenerC23871r(uPPayWapActivity));
        builder.setNegativeButton(C23901k.m83307a().f75493c, new DialogInterfaceOnClickListenerC23872s(uPPayWapActivity));
        builder.create().show();
    }

    @Override // android.app.Activity
    public void finish() {
        try {
            super.finish();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1 && i2 == -1) {
            try {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    String str = "";
                    String string = extras.containsKey("pay_result") ? extras.getString("pay_result") : extras.containsKey("code") ? extras.getString("code") : "";
                    if (TextUtils.isEmpty(string)) {
                        string = "";
                    }
                    String string2 = extras.containsKey("data") ? extras.getString("data") : "";
                    if (!TextUtils.isEmpty(string2)) {
                        str = string2;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", string);
                    jSONObject.put("data", str);
                    InterfaceC23844af interfaceC23844af = this.f75355i;
                    if (interfaceC23844af != null) {
                        interfaceC23844af.mo83185a(m83172b("0", (String) null, jSONObject));
                    }
                } else {
                    InterfaceC23844af interfaceC23844af2 = this.f75355i;
                    if (interfaceC23844af2 != null) {
                        interfaceC23844af2.mo83185a(m83171b("1", "No pay result", (String) null));
                    }
                }
            } catch (Exception unused) {
                InterfaceC23844af interfaceC23844af3 = this.f75355i;
                if (interfaceC23844af3 != null) {
                    interfaceC23844af3.mo83185a(m83171b("1", "No pay result", (String) null));
                }
            }
            this.f75355i = null;
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        String stringExtra;
        View.OnClickListener viewOnClickListenerC23870q;
        super.onCreate(bundle);
        getWindow().addFlags(8192);
        try {
            try {
                if (!"949A1CC".equalsIgnoreCase(getIntent().getStringExtra("magic_data"))) {
                    finish();
                }
                this.f75351e = "link".equals(getIntent().getStringExtra("actionType"));
                String stringExtra2 = getIntent().getStringExtra(f75347a);
                this.f75352f = stringExtra2;
                if (TextUtils.isEmpty(stringExtra2)) {
                    this.f75352f = "00";
                }
                stringExtra = "";
                getWindow().requestFeature(1);
                RelativeLayout relativeLayout = new RelativeLayout(this);
                LinearLayout linearLayout = new LinearLayout(this);
                linearLayout.setOrientation(1);
                relativeLayout.addView(linearLayout, new RelativeLayout.LayoutParams(-1, -1));
                setContentView(relativeLayout);
                this.f75348b = new WebView(this);
                String stringExtra3 = getIntent().getStringExtra("actionType");
                this.f75353g = stringExtra3;
                if ("link".equals(stringExtra3)) {
                    stringExtra = getIntent().getStringExtra("wapurl");
                } else {
                    String stringExtra4 = getIntent().getStringExtra("waptype");
                    String stringExtra5 = getIntent().getStringExtra("wapurl");
                    if ("new_page".equals(stringExtra4)) {
                        stringExtra = stringExtra5 != null ? stringExtra5 : "";
                        viewOnClickListenerC23870q = new ViewOnClickListenerC23863j(this);
                    } else {
                        String stringExtra6 = getIntent().getStringExtra("paydata");
                        if (stringExtra6 != null) {
                            stringExtra = stringExtra5 + "?s=" + stringExtra6;
                        }
                        viewOnClickListenerC23870q = null;
                    }
                    ImageView imageView = new ImageView(this);
                    imageView.setBackgroundDrawable(C23897g.m83297a(C23898h.f75488b));
                    int iM83296a = C23896f.m83296a(this, 24.0f);
                    int iM83296a2 = C23896f.m83296a(this, 18.0f);
                    int iM83296a3 = C23896f.m83296a(this, 14.0f);
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM83296a, iM83296a);
                    layoutParams.addRule(9, -1);
                    layoutParams.addRule(10, -1);
                    layoutParams.setMargins(iM83296a2, iM83296a3, 0, 0);
                    relativeLayout.addView(imageView, layoutParams);
                    if (viewOnClickListenerC23870q == null) {
                        viewOnClickListenerC23870q = new ViewOnClickListenerC23870q(this);
                    }
                    imageView.setOnClickListener(viewOnClickListenerC23870q);
                    this.f75354h = imageView;
                }
                this.f75348b.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
                linearLayout.addView(this.f75348b);
                WebViewJavascriptBridge webViewJavascriptBridge = new WebViewJavascriptBridge(this, this.f75348b, null);
                this.f75349c = webViewJavascriptBridge;
                webViewJavascriptBridge.setAllowScheme(true);
                WebView webView = this.f75348b;
                if (webView != null) {
                    webView.loadUrl(stringExtra);
                }
                WebViewJavascriptBridge webViewJavascriptBridge2 = this.f75349c;
                if (webViewJavascriptBridge2 != null) {
                    webViewJavascriptBridge2.registerHandler("getDeviceInfo", new C23873t(this));
                    this.f75349c.registerHandler("saveData", new C23890u(this));
                    this.f75349c.registerHandler("getData", new C23904v(this));
                    this.f75349c.registerHandler("removeData", new C23905w(this));
                    this.f75349c.registerHandler("setPageBackEnable", new C23906x(this));
                    this.f75349c.registerHandler("payBySDK", new C23907y(this));
                    this.f75349c.registerHandler("payResult", new C23864k(this));
                    this.f75349c.registerHandler("closePage", new C23865l(this));
                    this.f75349c.registerHandler("openNewPage", new C23866m(this));
                    this.f75349c.registerHandler("checkBankSchemes", new C23867n(this));
                    this.f75349c.registerHandler("openBankApp", new C23868o(this));
                    this.f75349c.registerHandler("openScheme", new C23869p(this));
                }
            } catch (Exception unused) {
                finish();
            }
        } catch (Exception unused2) {
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.f75351e) {
            WebView webView = this.f75348b;
            if (webView != null && webView.canGoBack()) {
                this.f75348b.goBack();
                return true;
            }
            m83169a(EventBusEnum.ResultType.RESULT_CANCEL, (String) null);
        } else {
            onPause();
        }
        return true;
    }
}
