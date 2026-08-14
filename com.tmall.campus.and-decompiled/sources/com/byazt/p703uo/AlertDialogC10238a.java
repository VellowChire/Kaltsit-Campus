package com.byazt.p703uo;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.ivl.C8457mj;
import com.byazt.ivl.C8458t;
import com.byazt.lrx.SSWebView;
import com.byazt.p271az.C7119w;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9416vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.xyy.C10864dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.uo.a */
/* JADX INFO: loaded from: classes4.dex */
@SuppressLint({"SetJavaScriptEnabled"})
@InterfaceC10114vf(m49241vf = {0, 1, 106, 63})
public class AlertDialogC10238a extends AlertDialog {

    /* JADX INFO: renamed from: a */
    public static volatile AtomicInteger f46250a = new AtomicInteger(0);

    /* JADX INFO: renamed from: dt */
    public Button f46251dt;

    /* JADX INFO: renamed from: fo */
    public String f46252fo;

    /* JADX INFO: renamed from: g */
    public vf f46253g;

    /* JADX INFO: renamed from: i */
    public ImageView f46254i;

    /* JADX INFO: renamed from: ju */
    public boolean f46255ju;

    /* JADX INFO: renamed from: l */
    public List<t> f46256l;

    /* JADX INFO: renamed from: mj */
    public SSWebView f46257mj;

    /* JADX INFO: renamed from: t */
    public Button f46258t;

    /* JADX INFO: renamed from: vf */
    public Context f46259vf;

    /* JADX INFO: renamed from: w */
    public ListView f46260w;

    /* JADX INFO: renamed from: y */
    public String f46261y;

    /* JADX INFO: renamed from: z */
    public HashMap<String, String> f46262z;

    /* JADX INFO: renamed from: com.byazt.uo.a$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo49969a(Dialog dialog);

        /* JADX INFO: renamed from: t */
        void mo49970t(Dialog dialog);

        /* JADX INFO: renamed from: vf */
        void mo49971vf(Dialog dialog);
    }

    public AlertDialogC10238a(Context context, String str) {
        super(context);
        this.f46256l = new ArrayList();
        this.f46255ju = false;
        this.f46259vf = context;
        this.f46252fo = str;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        C8457mj.m38672a(this);
        m49955a();
        if (!this.f46255ju) {
            m49943dt();
        } else {
            m49944i();
        }
        m49956t();
    }

    /* JADX INFO: renamed from: dt */
    private void m49943dt() {
        if (this.f46259vf == null) {
            this.f46259vf = C9390c.getContext();
        }
        if (this.f46259vf.getResources().getConfiguration().orientation == 1) {
            setContentView(m49946vf(1));
        } else {
            setContentView(m49946vf(0));
        }
    }

    /* JADX INFO: renamed from: i */
    private void m49944i() {
        if (this.f46259vf == null) {
            this.f46259vf = C9390c.getContext();
        }
        if (this.f46259vf.getResources().getConfiguration().orientation == 1) {
            setContentView(m49939a(1));
        } else {
            setContentView(m49939a(0));
        }
    }

    /* JADX INFO: renamed from: vf */
    private View m49946vf(int i) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout linearLayout = new LinearLayout(this.f46259vf);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(i);
        linearLayout.setBackgroundColor(0);
        linearLayout.setLayoutParams(layoutParams3);
        View view = new View(this.f46259vf);
        if (i == 0) {
            layoutParams = new LinearLayout.LayoutParams(0, -1);
        } else {
            layoutParams = new LinearLayout.LayoutParams(-1, 0);
        }
        layoutParams.weight = 0.38f;
        view.setLayoutParams(layoutParams);
        linearLayout.addView(view);
        LinearLayout linearLayout2 = new LinearLayout(this.f46259vf);
        if (i == 0) {
            layoutParams2 = new LinearLayout.LayoutParams(0, -1);
        } else {
            layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        }
        layoutParams2.weight = 0.62f;
        layoutParams2.gravity = 1;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(C11112ab.m54256t(this.f46259vf, 8.0f));
        linearLayout2.setBackground(gradientDrawable);
        linearLayout2.setOrientation(1);
        linearLayout2.setLayoutParams(layoutParams2);
        linearLayout.addView(linearLayout2);
        RelativeLayout relativeLayout = new RelativeLayout(this.f46259vf);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        return m49949vf(i, linearLayout, linearLayout2, relativeLayout);
    }

    /* JADX INFO: renamed from: vf */
    private LinearLayout m49949vf(int i, LinearLayout linearLayout, LinearLayout linearLayout2, RelativeLayout relativeLayout) {
        ImageView imageView = new ImageView(this.f46259vf);
        this.f46254i = imageView;
        imageView.setMaxHeight(C11112ab.m54256t(this.f46259vf, 46.0f));
        this.f46254i.setMaxWidth(C11112ab.m54256t(this.f46259vf, 46.0f));
        this.f46254i.setMinimumHeight(C11112ab.m54256t(this.f46259vf, 46.0f));
        this.f46254i.setMinimumWidth(C11112ab.m54256t(this.f46259vf, 46.0f));
        this.f46254i.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        C8458t c8458t = new C8458t(C11112ab.m54256t(this.f46259vf, 14.0f));
        c8458t.m38681vf(-16777216);
        c8458t.m38680vf(C11112ab.m54256t(this.f46259vf, 2.0f));
        this.f46254i.setImageDrawable(c8458t);
        relativeLayout.addView(this.f46254i);
        TextView textView = new TextView(this.f46259vf);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        textView.setGravity(17);
        layoutParams.addRule(15);
        textView.setTextAlignment(4);
        textView.setTextColor(Color.parseColor("#161823"));
        textView.setTextSize(17.0f);
        textView.setTypeface(null, 1);
        textView.setText("权限列表");
        textView.setLayoutParams(layoutParams);
        relativeLayout.addView(textView);
        linearLayout2.addView(relativeLayout);
        View view = new View(this.f46259vf);
        view.setId(View.generateViewId());
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, C11112ab.m54256t(this.f46259vf, 1.0f)));
        view.setBackgroundColor(Color.parseColor("#E8E8E8"));
        linearLayout2.addView(view);
        return m49948vf(i, linearLayout, m49952vf(linearLayout2, view));
    }

    /* JADX INFO: renamed from: vf */
    private LinearLayout m49952vf(LinearLayout linearLayout, View view) {
        LinearLayout linearLayout2 = new LinearLayout(this.f46259vf);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(3, view.getId());
        linearLayout2.setLayoutParams(layoutParams);
        linearLayout2.setOrientation(1);
        linearLayout.addView(linearLayout2);
        this.f46260w = new ListView(this.f46259vf);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 1.0f;
        layoutParams2.topMargin = C11112ab.m54256t(this.f46259vf, 20.0f);
        int iM54256t = C11112ab.m54256t(this.f46259vf, 16.0f);
        this.f46260w.setPadding(iM54256t, 0, iM54256t, 0);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setShape(2);
        gradientDrawable.setStroke(C11112ab.m54256t(this.f46259vf, 1.0f), Color.parseColor("#F0F0F0"));
        this.f46260w.setDivider(gradientDrawable);
        this.f46260w.setDividerHeight(C11112ab.m54256t(this.f46259vf, 24.0f));
        this.f46260w.setSelector(new ColorDrawable(0));
        this.f46260w.setLayoutParams(layoutParams2);
        linearLayout2.addView(this.f46260w);
        View view2 = new View(this.f46259vf);
        view2.setLayoutParams(new LinearLayout.LayoutParams(-1, C11112ab.m54256t(this.f46259vf, 1.0f)));
        view2.setBackgroundColor(Color.parseColor("#E8E8E8"));
        linearLayout2.addView(view2);
        return linearLayout2;
    }

    /* JADX INFO: renamed from: vf */
    private LinearLayout m49948vf(int i, LinearLayout linearLayout, LinearLayout linearLayout2) {
        LinearLayout linearLayout3 = new LinearLayout(this.f46259vf);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout3.setOrientation(0);
        int iM54256t = C11112ab.m54256t(this.f46259vf, 16.0f);
        linearLayout3.setPadding(iM54256t, iM54256t, iM54256t, iM54256t);
        linearLayout3.setLayoutParams(layoutParams);
        linearLayout2.addView(linearLayout3);
        this.f46251dt = new Button(this.f46259vf);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        int iM54256t2 = C11112ab.m54256t(this.f46259vf, 7.0f);
        layoutParams2.leftMargin = iM54256t2;
        layoutParams2.rightMargin = iM54256t2;
        layoutParams2.weight = 1.0f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(C11112ab.m54256t(this.f46259vf, 3.0f));
        gradientDrawable.setStroke(C11112ab.m54256t(this.f46259vf, 0.5f), Color.parseColor("#E0161823"));
        this.f46251dt.setBackground(gradientDrawable);
        int iM54256t3 = C11112ab.m54256t(this.f46259vf, 12.0f);
        this.f46251dt.setText("上一步");
        this.f46251dt.setPadding(0, iM54256t3, 0, iM54256t3);
        this.f46251dt.setTextColor(Color.parseColor("#A8161823"));
        this.f46251dt.setLayoutParams(layoutParams2);
        linearLayout3.addView(this.f46251dt);
        return m49947vf(iM54256t2, iM54256t3, linearLayout3, m49940a(i, linearLayout, linearLayout2));
    }

    /* JADX INFO: renamed from: vf */
    private LinearLayout m49947vf(int i, int i2, LinearLayout linearLayout, LinearLayout linearLayout2) {
        this.f46258t = new Button(this.f46259vf);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        layoutParams.weight = 1.0f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#F93F3F"));
        gradientDrawable.setCornerRadius(C11112ab.m54256t(this.f46259vf, 3.0f));
        this.f46258t.setBackground(gradientDrawable);
        this.f46258t.setText("立即下载");
        this.f46258t.setPadding(0, i2, 0, i2);
        this.f46258t.setTextColor(-1);
        this.f46258t.setLayoutParams(layoutParams);
        linearLayout.addView(this.f46258t);
        return linearLayout2;
    }

    /* JADX INFO: renamed from: a */
    private LinearLayout m49940a(int i, LinearLayout linearLayout, LinearLayout linearLayout2) {
        if (i == 0) {
            return linearLayout;
        }
        View view = new View(this.f46259vf);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, C11112ab.m54256t(this.f46259vf, 34.0f)));
        linearLayout2.addView(view);
        return linearLayout;
    }

    /* JADX INFO: renamed from: a */
    private View m49939a(int i) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout linearLayout = new LinearLayout(this.f46259vf);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(i);
        linearLayout.setBackgroundColor(0);
        linearLayout.setLayoutParams(layoutParams3);
        View view = new View(this.f46259vf);
        if (i == 0) {
            layoutParams = new LinearLayout.LayoutParams(0, -1);
        } else {
            layoutParams = new LinearLayout.LayoutParams(-1, 0);
        }
        layoutParams.weight = 0.38f;
        view.setLayoutParams(layoutParams);
        linearLayout.addView(view);
        RelativeLayout relativeLayout = new RelativeLayout(this.f46259vf);
        if (i == 0) {
            layoutParams2 = new LinearLayout.LayoutParams(0, -1);
        } else {
            layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        }
        layoutParams2.weight = 0.62f;
        layoutParams2.gravity = 1;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(C11112ab.m54256t(this.f46259vf, 8.0f));
        relativeLayout.setBackground(gradientDrawable);
        relativeLayout.setLayoutParams(layoutParams2);
        linearLayout.addView(relativeLayout);
        return m49950vf(i, linearLayout, relativeLayout);
    }

    /* JADX INFO: renamed from: vf */
    private LinearLayout m49950vf(int i, LinearLayout linearLayout, RelativeLayout relativeLayout) {
        RelativeLayout relativeLayout2 = new RelativeLayout(this.f46259vf);
        relativeLayout2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        ImageView imageView = new ImageView(this.f46259vf);
        this.f46254i = imageView;
        imageView.setMaxHeight(C11112ab.m54256t(this.f46259vf, 46.0f));
        this.f46254i.setMaxWidth(C11112ab.m54256t(this.f46259vf, 46.0f));
        this.f46254i.setMinimumHeight(C11112ab.m54256t(this.f46259vf, 46.0f));
        this.f46254i.setMinimumWidth(C11112ab.m54256t(this.f46259vf, 46.0f));
        this.f46254i.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        C8458t c8458t = new C8458t(C11112ab.m54256t(this.f46259vf, 14.0f));
        c8458t.m38681vf(-16777216);
        c8458t.m38680vf(C11112ab.m54256t(this.f46259vf, 2.0f));
        this.f46254i.setImageDrawable(c8458t);
        relativeLayout2.addView(this.f46254i);
        TextView textView = new TextView(this.f46259vf);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        textView.setGravity(17);
        layoutParams.addRule(15);
        textView.setTextAlignment(4);
        textView.setTextColor(Color.parseColor("#161823"));
        textView.setTextSize(17.0f);
        textView.setTypeface(null, 1);
        textView.setText("权限列表");
        textView.setLayoutParams(layoutParams);
        relativeLayout2.addView(textView);
        relativeLayout.addView(relativeLayout2);
        return m49941a(i, linearLayout, relativeLayout);
    }

    /* JADX INFO: renamed from: a */
    private LinearLayout m49941a(int i, LinearLayout linearLayout, RelativeLayout relativeLayout) {
        View view = new View(this.f46259vf);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, C11112ab.m54256t(this.f46259vf, 1.0f)));
        view.setBackgroundColor(Color.parseColor("#E8E8E8"));
        relativeLayout.addView(view);
        this.f46257mj = new SSWebView(this.f46259vf);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        layoutParams.weight = 1.0f;
        this.f46257mj.setLayoutParams(layoutParams);
        relativeLayout.addView(this.f46257mj);
        View view2 = new View(this.f46259vf);
        view2.setLayoutParams(new LinearLayout.LayoutParams(-1, C11112ab.m54256t(this.f46259vf, 1.0f)));
        view2.setBackgroundColor(Color.parseColor("#E8E8E8"));
        relativeLayout.addView(view2);
        return m49945t(i, linearLayout, relativeLayout);
    }

    /* JADX INFO: renamed from: t */
    private LinearLayout m49945t(int i, LinearLayout linearLayout, RelativeLayout relativeLayout) {
        LinearLayout linearLayout2 = new LinearLayout(this.f46259vf);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout2.setOrientation(0);
        int iM54256t = C11112ab.m54256t(this.f46259vf, 16.0f);
        linearLayout2.setPadding(iM54256t, iM54256t, iM54256t, iM54256t);
        linearLayout2.setLayoutParams(layoutParams);
        relativeLayout.addView(linearLayout2);
        this.f46251dt = new Button(this.f46259vf);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(0, -2);
        int iM54256t2 = C11112ab.m54256t(this.f46259vf, 7.0f);
        layoutParams2.leftMargin = iM54256t2;
        layoutParams2.rightMargin = iM54256t2;
        layoutParams2.weight = 1.0f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(C11112ab.m54256t(this.f46259vf, 3.0f));
        gradientDrawable.setStroke(C11112ab.m54256t(this.f46259vf, 0.5f), Color.parseColor("#E0161823"));
        this.f46251dt.setBackground(gradientDrawable);
        int iM54256t3 = C11112ab.m54256t(this.f46259vf, 12.0f);
        this.f46251dt.setText("上一步");
        this.f46251dt.setPadding(0, iM54256t3, 0, iM54256t3);
        this.f46251dt.setTextColor(Color.parseColor("#A8161823"));
        this.f46251dt.setLayoutParams(layoutParams2);
        linearLayout2.addView(this.f46251dt);
        return m49951vf(i, linearLayout, relativeLayout, linearLayout2, iM54256t2, iM54256t3);
    }

    /* JADX INFO: renamed from: vf */
    private LinearLayout m49951vf(int i, LinearLayout linearLayout, RelativeLayout relativeLayout, LinearLayout linearLayout2, int i2, int i3) {
        return m49947vf(i2, i3, linearLayout2, m49942dt(i, linearLayout, relativeLayout));
    }

    /* JADX INFO: renamed from: dt */
    private LinearLayout m49942dt(int i, LinearLayout linearLayout, RelativeLayout relativeLayout) {
        if (i == 0) {
            return linearLayout;
        }
        View view = new View(this.f46259vf);
        view.setLayoutParams(new LinearLayout.LayoutParams(-1, C11112ab.m54256t(this.f46259vf, 34.0f)));
        relativeLayout.addView(view);
        return linearLayout;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public void m49958vf() {
        this.f46257mj.setWebViewClient(new C10864dt(this.f46259vf, null, 0 == true ? 1 : 0) { // from class: com.byazt.uo.a.1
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
                this.f49439y = AlertDialogC10238a.f46250a;
                return super.mo49959vf(webView, webResourceRequest);
            }

            @Override // com.byazt.xyy.C10864dt
            /* JADX INFO: renamed from: vf */
            public boolean mo49960vf(WebView webView, String str) {
                this.f49439y = AlertDialogC10238a.f46250a;
                return super.mo49960vf(webView, str);
            }
        });
        this.f46257mj.setJavaScriptEnabled(true);
        this.f46257mj.setDisplayZoomControls(false);
        this.f46257mj.setCacheMode(2);
        this.f46257mj.loadUrl(this.f46261y);
    }

    /* JADX INFO: renamed from: a */
    public void m49955a() {
        if (TextUtils.isEmpty(this.f46252fo)) {
            m49954vf(this.f46262z);
            return;
        }
        try {
            C7119w c7119wM44818i = C9416vf.m44818i(new JSONObject(this.f46252fo));
            if (c7119wM44818i != null) {
                HashMap<String, String> mapM28942vf = c7119wM44818i.m28942vf();
                this.f46262z = mapM28942vf;
                if (!mapM28942vf.isEmpty()) {
                    this.f46255ju = false;
                    m49954vf(this.f46262z);
                } else if (!TextUtils.isEmpty(c7119wM44818i.m28924a())) {
                    this.f46261y = c7119wM44818i.m28924a();
                    this.f46255ju = true;
                } else {
                    m49954vf(this.f46262z);
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m49954vf(HashMap<String, String> map) {
        List<t> list = this.f46256l;
        if (list != null && list.size() > 0) {
            this.f46256l.clear();
        }
        if (this.f46256l == null) {
            this.f46256l = new ArrayList();
        }
        if (map == null || map.size() <= 0) {
            this.f46256l.add(new t("补充中，可于应用官网查看", ""));
            return;
        }
        for (String str : map.keySet()) {
            this.f46256l.add(new t(str, map.get(str)));
        }
    }

    /* JADX INFO: renamed from: t */
    public void m49956t() {
        if (this.f46255ju) {
            m49958vf();
        } else {
            SSWebView sSWebView = this.f46257mj;
            if (sSWebView != null) {
                sSWebView.setWebViewClient(new SSWebView.C8861vf());
            }
        }
        this.f46258t.setVisibility(0);
        this.f46258t.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AlertDialogC10238a.f46250a.set(0);
                if (AlertDialogC10238a.this.f46253g != null) {
                    AlertDialogC10238a.this.f46253g.mo49971vf(AlertDialogC10238a.this);
                }
            }
        });
        this.f46254i.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.a.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AlertDialogC10238a.f46250a.set(0);
                if (AlertDialogC10238a.this.f46253g != null) {
                    AlertDialogC10238a.this.f46253g.mo49969a(AlertDialogC10238a.this);
                }
            }
        });
        this.f46251dt.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.a.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                AlertDialogC10238a.f46250a.set(0);
                if (AlertDialogC10238a.this.f46253g != null) {
                    AlertDialogC10238a.this.f46253g.mo49970t(AlertDialogC10238a.this);
                }
            }
        });
        List<t> list = this.f46256l;
        if (list == null || list.size() <= 0) {
            return;
        }
        this.f46260w.setAdapter((ListAdapter) new a(this.f46259vf, 0, this.f46256l));
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
    }

    /* JADX INFO: renamed from: vf */
    public AlertDialogC10238a m49957vf(vf vfVar) {
        this.f46253g = vfVar;
        return this;
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        f46250a.set(0);
        vf vfVar = this.f46253g;
        if (vfVar != null) {
            vfVar.mo49969a(this);
        }
    }

    /* JADX INFO: renamed from: com.byazt.uo.a$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 106, 1085})
    public class t {

        /* JADX INFO: renamed from: a */
        public String f46272a;

        /* JADX INFO: renamed from: t */
        public String f46273t;

        public t(String str, String str2) {
            this.f46272a = str;
            this.f46273t = str2;
        }

        /* JADX INFO: renamed from: vf */
        public String m49968vf() {
            return this.f46272a;
        }

        /* JADX INFO: renamed from: a */
        public String m49967a() {
            return this.f46273t;
        }
    }

    /* JADX INFO: renamed from: com.byazt.uo.a$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 106, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_OPENED_TIME})
    public class a extends ArrayAdapter<t> {
        public a(Context context, int i, List<t> list) {
            super(context, i, list);
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            vf vfVar;
            View view2;
            t tVar = (t) getItem(i);
            if (view == null) {
                RelativeLayout relativeLayout = new RelativeLayout(AlertDialogC10238a.this.f46259vf);
                relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
                relativeLayout.setPadding(0, 0, 0, C11112ab.m54256t(AlertDialogC10238a.this.f46259vf, 17.0f));
                TextView textView = new TextView(AlertDialogC10238a.this.f46259vf);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                int iM54256t = C11112ab.m54256t(AlertDialogC10238a.this.f46259vf, 16.0f);
                layoutParams.leftMargin = iM54256t;
                layoutParams.rightMargin = iM54256t;
                textView.setGravity(16);
                textView.setId(View.generateViewId());
                textView.setTextColor(Color.parseColor("#161823"));
                textView.setTextSize(16.0f);
                textView.setTypeface(null, 1);
                textView.setPadding(0, C11112ab.m54256t(AlertDialogC10238a.this.f46259vf, 19.0f), 0, 0);
                textView.setLayoutParams(layoutParams);
                relativeLayout.addView(textView);
                ImageView imageView = new ImageView(AlertDialogC10238a.this.f46259vf);
                imageView.setId(View.generateViewId());
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iM54256t, iM54256t);
                layoutParams2.topMargin = C11112ab.m54256t(AlertDialogC10238a.this.f46259vf, 7.0f);
                layoutParams2.addRule(3, textView.getId());
                layoutParams2.addRule(5, textView.getId());
                C8819lg.m41041vf(AlertDialogC10238a.this.f46259vf, "tt_open_app_detail_list_item", (View) imageView, 320);
                imageView.setLayoutParams(layoutParams2);
                relativeLayout.addView(imageView);
                TextView textView2 = new TextView(AlertDialogC10238a.this.f46259vf);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams3.leftMargin = C11112ab.m54256t(AlertDialogC10238a.this.f46259vf, 8.0f);
                layoutParams3.topMargin = C11112ab.m54256t(AlertDialogC10238a.this.f46259vf, 6.0f);
                layoutParams3.addRule(3, textView.getId());
                layoutParams3.addRule(1, imageView.getId());
                textView2.setLayoutParams(layoutParams3);
                textView2.setTextColor(Color.parseColor("#161823"));
                textView2.setTextSize(13.0f);
                textView2.setAlpha(0.5f);
                textView2.setGravity(16);
                relativeLayout.addView(textView2);
                vfVar = new vf();
                vfVar.f46268a = textView;
                vfVar.f46270t = textView2;
                vfVar.f46269dt = imageView;
                relativeLayout.setTag(vfVar);
                view2 = relativeLayout;
            } else {
                vfVar = (vf) view.getTag();
                view2 = view;
            }
            vfVar.f46269dt.setVisibility(0);
            if ("补充中，可于应用官网查看".equals(tVar.m49968vf())) {
                vfVar.f46269dt.setVisibility(4);
            }
            vfVar.f46268a.setText(tVar.m49968vf());
            vfVar.f46270t.setText(tVar.m49967a());
            return view2;
        }

        /* JADX INFO: renamed from: com.byazt.uo.a$a$vf */
        @InterfaceC10114vf(m49241vf = {0, 1, 106, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_TOTAL_CACHED_LEN})
        public class vf {

            /* JADX INFO: renamed from: a */
            public TextView f46268a;

            /* JADX INFO: renamed from: dt */
            public ImageView f46269dt;

            /* JADX INFO: renamed from: t */
            public TextView f46270t;

            public vf() {
            }
        }
    }
}
