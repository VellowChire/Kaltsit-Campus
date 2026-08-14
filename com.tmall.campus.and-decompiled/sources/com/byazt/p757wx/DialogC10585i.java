package com.byazt.p757wx;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.byazt.p533my.C9031ju;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.wx.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 707, 73})
public class DialogC10585i extends Dialog {

    /* JADX INFO: renamed from: a */
    public InterfaceC10586t f48158a;

    /* JADX INFO: renamed from: dt */
    public boolean f48159dt;

    /* JADX INFO: renamed from: g */
    public String f48160g;

    /* JADX INFO: renamed from: i */
    public Activity f48161i;

    /* JADX INFO: renamed from: mj */
    public String f48162mj;

    /* JADX INFO: renamed from: t */
    public boolean f48163t;

    /* JADX INFO: renamed from: vf */
    public InterfaceC10584dt f48164vf;

    /* JADX INFO: renamed from: w */
    public String f48165w;

    /* JADX INFO: renamed from: y */
    public String f48166y;

    public DialogC10585i(@NonNull Activity activity, String str, String str2, String str3, String str4, boolean z, @NonNull InterfaceC10584dt interfaceC10584dt, InterfaceC10586t interfaceC10586t) {
        super(activity);
        this.f48161i = activity;
        this.f48164vf = interfaceC10584dt;
        this.f48165w = str;
        this.f48162mj = str2;
        this.f48166y = str3;
        this.f48160g = str4;
        this.f48158a = interfaceC10586t;
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        setCanceledOnTouchOutside(z);
        m51655vf(this.f48161i);
    }

    /* JADX INFO: renamed from: vf */
    private void m51655vf(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(context);
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(m51652vf(context, 290), -2);
        linearLayout2.setBackgroundColor(Color.parseColor("#ffffff"));
        linearLayout2.setLayoutParams(layoutParams2);
        linearLayout2.setBackground(m51653vf(context, "#ffffff", 4));
        linearLayout2.setOrientation(1);
        int iM51652vf = m51652vf(context, 16);
        TextView textView = new TextView(context);
        textView.setTextSize(2, 16.0f);
        textView.setText("是否在WiFi环境下恢复下载？");
        textView.setTextColor(Color.parseColor("#222222"));
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(iM51652vf, iM51652vf, iM51652vf, iM51652vf);
        textView.setLayoutParams(layoutParams3);
        if (!TextUtils.isEmpty(this.f48165w)) {
            textView.setText(this.f48165w);
        }
        linearLayout2.addView(textView);
        LinearLayout linearLayout3 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams4.topMargin = m51652vf(context, 26);
        layoutParams4.bottomMargin = iM51652vf;
        linearLayout3.setOrientation(0);
        linearLayout3.setLayoutParams(layoutParams4);
        TextView textView2 = new TextView(context);
        textView2.setLayoutParams(new LinearLayout.LayoutParams(m51652vf(context, 70), m51652vf(context, 33)));
        textView2.setText("管理");
        textView2.setTextColor(Color.parseColor("#CFCFCF"));
        textView2.setTextSize(2, 13.0f);
        textView2.setGravity(17);
        if (!TextUtils.isEmpty(this.f48160g)) {
            textView2.setText(this.f48160g);
            linearLayout3.addView(textView2);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.wx.i.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    DialogC10585i.this.delete();
                }
            });
        }
        LinearLayout linearLayout4 = new LinearLayout(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        linearLayout4.setOrientation(0);
        layoutParams5.rightMargin = m51652vf(context, 16);
        linearLayout4.setGravity(5);
        linearLayout4.setLayoutParams(layoutParams5);
        TextView textView3 = new TextView(context);
        textView3.setLayoutParams(new LinearLayout.LayoutParams(m51652vf(context, 70), m51652vf(context, 33)));
        textView3.setTextColor(Color.parseColor("#CFCFCF"));
        textView3.setText("不，谢谢");
        textView3.setTextSize(2, 13.0f);
        textView3.setGravity(17);
        if (!TextUtils.isEmpty(this.f48166y)) {
            textView3.setText(this.f48166y);
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.wx.i.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC10585i.this.m51649a();
            }
        });
        linearLayout4.addView(textView3);
        TextView textView4 = new TextView(context);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(m51652vf(context, 70), m51652vf(context, 33));
        layoutParams6.leftMargin = m51652vf(context, 8);
        layoutParams6.gravity = 5;
        textView4.setLayoutParams(layoutParams6);
        textView4.setTextColor(Color.parseColor("#ffffff"));
        textView4.setTextSize(2, 13.0f);
        textView4.setText("好的");
        textView4.setGravity(17);
        if (!TextUtils.isEmpty(this.f48162mj)) {
            textView4.setText(this.f48162mj);
        }
        textView4.setBackground(m51653vf(context, "#2A90D7", 2));
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.wx.i.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogC10585i.this.m51654vf();
            }
        });
        linearLayout4.addView(textView4);
        linearLayout3.addView(linearLayout4);
        linearLayout2.addView(linearLayout3);
        linearLayout.addView(linearLayout2);
        setContentView(linearLayout);
    }

    /* JADX INFO: renamed from: vf */
    private static GradientDrawable m51653vf(Context context, String str, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setCornerRadius(m51652vf(context, i));
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: vf */
    private static int m51652vf(Context context, int i) {
        return C9031ju.m42403vf(context, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m51654vf() {
        this.f48163t = true;
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void delete() {
        this.f48159dt = true;
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m51649a() {
        dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (!this.f48161i.isFinishing()) {
            this.f48161i.finish();
        }
        if (this.f48163t) {
            this.f48164vf.mo30844vf();
        } else if (this.f48159dt) {
            this.f48158a.delete();
        } else {
            this.f48164vf.mo30843a();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(@NonNull KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    /* JADX INFO: renamed from: com.byazt.wx.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 707, 304})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public String f48170a;

        /* JADX INFO: renamed from: dt */
        public String f48171dt;

        /* JADX INFO: renamed from: i */
        public String f48172i;

        /* JADX INFO: renamed from: mj */
        public InterfaceC10584dt f48173mj;

        /* JADX INFO: renamed from: t */
        public String f48174t;

        /* JADX INFO: renamed from: vf */
        public Activity f48175vf;

        /* JADX INFO: renamed from: w */
        public boolean f48176w;

        /* JADX INFO: renamed from: y */
        public InterfaceC10586t f48177y;

        public vf(Activity activity) {
            this.f48175vf = activity;
        }

        /* JADX INFO: renamed from: vf */
        public vf m51662vf(String str) {
            this.f48170a = str;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public vf m51657a(String str) {
            this.f48174t = str;
            return this;
        }

        /* JADX INFO: renamed from: t */
        public vf m51659t(String str) {
            this.f48171dt = str;
            return this;
        }

        /* JADX INFO: renamed from: dt */
        public vf m51658dt(String str) {
            this.f48172i = str;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m51663vf(boolean z) {
            this.f48176w = z;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m51660vf(InterfaceC10584dt interfaceC10584dt) {
            this.f48173mj = interfaceC10584dt;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public vf m51661vf(InterfaceC10586t interfaceC10586t) {
            this.f48177y = interfaceC10586t;
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public DialogC10585i m51664vf() {
            return new DialogC10585i(this.f48175vf, this.f48170a, this.f48174t, this.f48171dt, this.f48172i, this.f48176w, this.f48173mj, this.f48177y);
        }
    }
}
