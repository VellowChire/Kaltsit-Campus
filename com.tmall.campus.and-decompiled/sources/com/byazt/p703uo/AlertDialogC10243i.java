package com.byazt.p703uo;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.ivl.C8457mj;
import com.byazt.ivl.C8458t;
import com.byazt.lrx.SSWebView;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.xyy.C10864dt;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.uo.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, 73})
public class AlertDialogC10243i extends AlertDialog {

    /* JADX INFO: renamed from: t */
    public static volatile AtomicInteger f46330t = new AtomicInteger(0);

    /* JADX INFO: renamed from: a */
    public String f46331a;

    /* JADX INFO: renamed from: dt */
    public SSWebView f46332dt;

    /* JADX INFO: renamed from: g */
    public vf f46333g;

    /* JADX INFO: renamed from: i */
    public Context f46334i;

    /* JADX INFO: renamed from: mj */
    public Button f46335mj;

    /* JADX INFO: renamed from: vf */
    public String f46336vf;

    /* JADX INFO: renamed from: w */
    public ImageView f46337w;

    /* JADX INFO: renamed from: y */
    public Button f46338y;

    /* JADX INFO: renamed from: com.byazt.uo.i$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo50021a(Dialog dialog);

        /* JADX INFO: renamed from: t */
        void mo50022t(Dialog dialog);

        /* JADX INFO: renamed from: vf */
        void mo50023vf(Dialog dialog);
    }

    public AlertDialogC10243i(Context context, String str, String str2, String str3) {
        super(context);
        this.f46334i = context;
        this.f46336vf = str;
        this.f46331a = str3;
        if (TextUtils.isEmpty(str) || !(this.f46336vf.startsWith("https") || this.f46336vf.startsWith("http"))) {
            this.f46336vf = str2;
        }
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        C8457mj.m38672a(this);
        if (this.f46334i == null) {
            this.f46334i = C9390c.getContext();
        }
        m50020vf();
    }

    /* JADX INFO: renamed from: vf */
    private View m50017vf(int i) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout linearLayout = new LinearLayout(this.f46334i);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(i);
        linearLayout.setBackgroundColor(0);
        linearLayout.setLayoutParams(layoutParams3);
        View view = new View(this.f46334i);
        if (i == 0) {
            layoutParams = new LinearLayout.LayoutParams(0, -1);
        } else {
            layoutParams = new LinearLayout.LayoutParams(-1, 0);
        }
        layoutParams.weight = 0.38f;
        view.setLayoutParams(layoutParams);
        linearLayout.addView(view);
        LinearLayout linearLayout2 = new LinearLayout(this.f46334i);
        if (i == 0) {
            layoutParams2 = new LinearLayout.LayoutParams(0, -1);
        } else {
            layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        }
        layoutParams2.weight = 0.62f;
        layoutParams2.gravity = 1;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(C11112ab.m54256t(this.f46334i, 8.0f));
        linearLayout2.setBackground(gradientDrawable);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(layoutParams2);
        linearLayout.addView(linearLayout2);
        RelativeLayout relativeLayout = new RelativeLayout(this.f46334i);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(this.f46334i);
        this.f46337w = imageView;
        imageView.setMaxHeight(C11112ab.m54256t(this.f46334i, 46.0f));
        this.f46337w.setMaxWidth(C11112ab.m54256t(this.f46334i, 46.0f));
        this.f46337w.setMinimumHeight(C11112ab.m54256t(this.f46334i, 46.0f));
        this.f46337w.setMinimumWidth(C11112ab.m54256t(this.f46334i, 46.0f));
        this.f46337w.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        C8458t c8458t = new C8458t(C11112ab.m54256t(this.f46334i, 14.0f));
        c8458t.m38681vf(-16777216);
        c8458t.m38680vf(C11112ab.m54256t(this.f46334i, 2.0f));
        this.f46337w.setImageDrawable(c8458t);
        relativeLayout.addView(this.f46337w);
        TextView textView = new TextView(this.f46334i);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-1, -2);
        textView.setGravity(17);
        layoutParams4.addRule(15);
        textView.setTextAlignment(4);
        textView.setTextColor(Color.parseColor("#161823"));
        textView.setTextSize(17.0f);
        textView.setTypeface(null, 1);
        textView.setText(this.f46331a);
        textView.setLayoutParams(layoutParams4);
        relativeLayout.addView(textView);
        linearLayout2.addView(relativeLayout);
        View view2 = new View(this.f46334i);
        view2.setLayoutParams(new LinearLayout.LayoutParams(-1, C11112ab.m54256t(this.f46334i, 1.0f)));
        view2.setBackgroundColor(Color.parseColor("#E8E8E8"));
        linearLayout2.addView(view2);
        this.f46332dt = new SSWebView(this.f46334i);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams5.weight = 1.0f;
        this.f46332dt.setLayoutParams(layoutParams5);
        linearLayout2.addView(this.f46332dt);
        View view3 = new View(this.f46334i);
        view3.setLayoutParams(new LinearLayout.LayoutParams(-1, C11112ab.m54256t(this.f46334i, 1.0f)));
        view3.setBackgroundColor(Color.parseColor("#E8E8E8"));
        linearLayout2.addView(view3);
        LinearLayout linearLayout3 = new LinearLayout(this.f46334i);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, -2);
        linearLayout3.setOrientation(0);
        int iM54256t = C11112ab.m54256t(this.f46334i, 16.0f);
        linearLayout3.setPadding(iM54256t, iM54256t, iM54256t, iM54256t);
        linearLayout3.setLayoutParams(layoutParams6);
        linearLayout2.addView(linearLayout3);
        this.f46338y = new Button(this.f46334i);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(0, -2);
        int iM54256t2 = C11112ab.m54256t(this.f46334i, 7.0f);
        layoutParams7.leftMargin = iM54256t2;
        layoutParams7.rightMargin = iM54256t2;
        layoutParams7.weight = 1.0f;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(-1);
        gradientDrawable2.setCornerRadius(C11112ab.m54256t(this.f46334i, 3.0f));
        gradientDrawable2.setStroke(C11112ab.m54256t(this.f46334i, 0.5f), Color.parseColor("#E0161823"));
        this.f46338y.setBackground(gradientDrawable2);
        int iM54256t3 = C11112ab.m54256t(this.f46334i, 12.0f);
        this.f46338y.setText("上一步");
        this.f46338y.setPadding(0, iM54256t3, 0, iM54256t3);
        this.f46338y.setTextColor(Color.parseColor("#A8161823"));
        this.f46338y.setLayoutParams(layoutParams7);
        linearLayout3.addView(this.f46338y);
        this.f46335mj = new Button(this.f46334i);
        LinearLayout.LayoutParams layoutParams8 = new LinearLayout.LayoutParams(0, -2);
        layoutParams8.leftMargin = iM54256t2;
        layoutParams8.rightMargin = iM54256t2;
        layoutParams8.weight = 1.0f;
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setColor(Color.parseColor("#F93F3F"));
        gradientDrawable3.setCornerRadius(C11112ab.m54256t(this.f46334i, 3.0f));
        this.f46335mj.setBackground(gradientDrawable3);
        this.f46335mj.setText("立即下载");
        this.f46335mj.setPadding(0, iM54256t3, 0, iM54256t3);
        this.f46335mj.setTextColor(-1);
        this.f46335mj.setLayoutParams(layoutParams8);
        linearLayout3.addView(this.f46335mj);
        if (i == 0) {
            return linearLayout;
        }
        View view4 = new View(this.f46334i);
        view4.setLayoutParams(new LinearLayout.LayoutParams(-1, C11112ab.m54256t(this.f46334i, 34.0f)));
        linearLayout2.addView(view4);
        return linearLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public void m50020vf() {
        if (this.f46334i.getResources().getConfiguration().orientation == 1) {
            setContentView(m50017vf(1));
        } else {
            setContentView(m50017vf(0));
        }
        this.f46337w.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.i.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AlertDialogC10243i.f46330t.set(0);
                if (AlertDialogC10243i.this.f46333g != null) {
                    AlertDialogC10243i.this.f46333g.mo50021a(AlertDialogC10243i.this);
                }
            }
        });
        this.f46338y.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.i.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AlertDialogC10243i.f46330t.set(0);
                if (AlertDialogC10243i.this.f46333g != null) {
                    AlertDialogC10243i.this.f46333g.mo50022t(AlertDialogC10243i.this);
                }
            }
        });
        this.f46335mj.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.i.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AlertDialogC10243i.f46330t.set(0);
                if (AlertDialogC10243i.this.f46333g != null) {
                    AlertDialogC10243i.this.f46333g.mo50023vf(AlertDialogC10243i.this);
                }
            }
        });
        this.f46332dt.setWebViewClient(new C10864dt(this.f46334i, null, 0 == true ? 1 : 0) { // from class: com.byazt.uo.i.4
            @Override // com.byazt.xyy.C10864dt, android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (webView == null) {
                    return true;
                }
                try {
                    if (TextUtils.isEmpty(str)) {
                        return true;
                    }
                    String scheme = Uri.parse(str).getScheme();
                    if (TextUtils.isEmpty(scheme)) {
                        return true;
                    }
                    String lowerCase = scheme.toLowerCase(Locale.ROOT);
                    if (!lowerCase.contains("http") && !lowerCase.contains("https")) {
                        return true;
                    }
                    webView.loadUrl(str);
                    return true;
                } catch (Exception unused) {
                    return true;
                }
            }

            @Override // com.byazt.xyy.C10864dt
            /* JADX INFO: renamed from: vf */
            public boolean mo49959vf(WebView webView, WebResourceRequest webResourceRequest) {
                this.f49439y = AlertDialogC10243i.f46330t;
                return super.mo49959vf(webView, webResourceRequest);
            }

            @Override // com.byazt.xyy.C10864dt
            /* JADX INFO: renamed from: vf */
            public boolean mo49960vf(WebView webView, String str) {
                this.f49439y = AlertDialogC10243i.f46330t;
                return super.mo49960vf(webView, str);
            }
        });
        this.f46332dt.setJavaScriptEnabled(true);
        this.f46332dt.setDisplayZoomControls(false);
        this.f46332dt.setCacheMode(2);
        this.f46332dt.loadUrl(this.f46336vf);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        f46330t.set(0);
        vf vfVar = this.f46333g;
        if (vfVar != null) {
            vfVar.mo50021a(this);
        }
    }

    /* JADX INFO: renamed from: vf */
    public AlertDialogC10243i m50019vf(vf vfVar) {
        this.f46333g = vfVar;
        return this;
    }
}
