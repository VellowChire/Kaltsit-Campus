package com.byazt.p703uo;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.byazt.bxq.C7304a;
import com.byazt.bxq.UgenLottieView;
import com.byazt.ivl.C8454a;
import com.byazt.ivl.C8457mj;
import com.byazt.ivl.C8458t;
import com.byazt.kmn.C8661a;
import com.byazt.p440im.TTRatingBar2;
import com.byazt.p440im.TTRoundRectImageView;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.taobao.android.weex_framework.util.AtomString;
import java.text.DecimalFormat;
import java.util.Stack;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.byazt.uo.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, 15})
public class AlertDialogC10249t extends AlertDialog {

    /* JADX INFO: renamed from: a */
    public Stack<View> f46391a;

    /* JADX INFO: renamed from: c */
    public String f46392c;

    /* JADX INFO: renamed from: cp */
    public String f46393cp;

    /* JADX INFO: renamed from: cz */
    public Button f46394cz;

    /* JADX INFO: renamed from: dt */
    public TTRoundRectImageView f46395dt;

    /* JADX INFO: renamed from: e */
    public String f46396e;

    /* JADX INFO: renamed from: fo */
    public TTRatingBar2 f46397fo;

    /* JADX INFO: renamed from: g */
    public LinearLayout f46398g;

    /* JADX INFO: renamed from: gn */
    public View f46399gn;

    /* JADX INFO: renamed from: h */
    public TextView f46400h;

    /* JADX INFO: renamed from: i */
    public TextView f46401i;

    /* JADX INFO: renamed from: jq */
    public C7304a f46402jq;

    /* JADX INFO: renamed from: ju */
    public TextView f46403ju;

    /* JADX INFO: renamed from: l */
    public TextView f46404l;

    /* JADX INFO: renamed from: lg */
    public TextView f46405lg;

    /* JADX INFO: renamed from: mg */
    public RelativeLayout f46406mg;

    /* JADX INFO: renamed from: mj */
    public TextView f46407mj;

    /* JADX INFO: renamed from: n */
    public vf f46408n;

    /* JADX INFO: renamed from: ot */
    public String f46409ot;

    /* JADX INFO: renamed from: p */
    public String f46410p;

    /* JADX INFO: renamed from: pw */
    public String f46411pw;

    /* JADX INFO: renamed from: qa */
    public TextView f46412qa;

    /* JADX INFO: renamed from: r */
    public String f46413r;

    /* JADX INFO: renamed from: t */
    public ImageView f46414t;

    /* JADX INFO: renamed from: td */
    public JSONArray f46415td;

    /* JADX INFO: renamed from: tn */
    public String f46416tn;

    /* JADX INFO: renamed from: vf */
    public Context f46417vf;

    /* JADX INFO: renamed from: w */
    public TextView f46418w;

    /* JADX INFO: renamed from: ww */
    public String f46419ww;

    /* JADX INFO: renamed from: y */
    public LinearLayout f46420y;

    /* JADX INFO: renamed from: yz */
    public float f46421yz;

    /* JADX INFO: renamed from: z */
    public TextView f46422z;

    /* JADX INFO: renamed from: com.byazt.uo.t$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo50103a(Dialog dialog);

        /* JADX INFO: renamed from: dt */
        void mo50104dt(Dialog dialog);

        /* JADX INFO: renamed from: i */
        void mo50105i(Dialog dialog);

        /* JADX INFO: renamed from: t */
        void mo50106t(Dialog dialog);

        /* JADX INFO: renamed from: vf */
        void mo50107vf(Dialog dialog);

        /* JADX INFO: renamed from: w */
        void mo50108w(Dialog dialog);
    }

    public AlertDialogC10249t(Context context) {
        super(context);
        this.f46391a = new Stack<>();
        this.f46417vf = context;
    }

    @Override // android.app.AlertDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        C8457mj.m38672a(this);
        mo50032vf();
        setCanceledOnTouchOutside(false);
        mo50029a();
    }

    /* JADX INFO: renamed from: vf */
    public void mo50032vf() {
        if (this.f46417vf == null) {
            this.f46417vf = C9390c.getContext();
        }
        if (this.f46417vf.getResources().getConfiguration().orientation == 1) {
            this.f46399gn = m50076vf(1);
        } else {
            this.f46399gn = m50076vf(0);
        }
        setContentView(this.f46399gn);
    }

    /* JADX INFO: renamed from: vf */
    private View m50076vf(int i) {
        int iM54256t;
        LinearLayout linearLayoutM50069a = m50069a(i);
        LinearLayout linearLayout = new LinearLayout(this.f46417vf);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        if (i == 0) {
            iM54256t = C11112ab.m54256t(this.f46417vf, 40.0f);
        } else {
            layoutParams.addRule(3, m50088w().getId());
            iM54256t = C11112ab.m54256t(this.f46417vf, 16.0f);
        }
        layoutParams.leftMargin = iM54256t;
        layoutParams.rightMargin = iM54256t;
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        this.f46406mg.addView(linearLayout);
        this.f46395dt = new TTRoundRectImageView(this.f46417vf);
        int iM54256t2 = C11112ab.m54256t(this.f46417vf, 64.0f);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(iM54256t2, iM54256t2);
        layoutParams2.gravity = 1;
        if (i == 0) {
            layoutParams2.topMargin = C11112ab.m54256t(this.f46417vf, 40.0f);
        } else {
            layoutParams2.topMargin = C11112ab.m54256t(this.f46417vf, 36.0f);
        }
        this.f46395dt.setMaxHeight(iM54256t2);
        this.f46395dt.setMaxWidth(iM54256t2);
        this.f46395dt.setMinimumHeight(iM54256t2);
        this.f46395dt.setMinimumWidth(iM54256t2);
        this.f46395dt.setLayoutParams(layoutParams2);
        linearLayout.addView(this.f46395dt);
        return m50082vf(i, linearLayoutM50069a, linearLayout, iM54256t);
    }

    /* JADX INFO: renamed from: vf */
    private LinearLayout m50082vf(int i, LinearLayout linearLayout, LinearLayout linearLayout2, int i2) {
        this.f46401i = new TextView(this.f46417vf);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 49;
        if (i == 0) {
            layoutParams.topMargin = C11112ab.m54256t(this.f46417vf, 16.0f);
            int iM54256t = C11112ab.m54256t(this.f46417vf, 25.0f);
            layoutParams.leftMargin = iM54256t;
            layoutParams.rightMargin = iM54256t;
        } else {
            layoutParams.topMargin = C11112ab.m54256t(this.f46417vf, 14.0f);
        }
        this.f46401i.setLayoutParams(layoutParams);
        TextView textView = this.f46401i;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        this.f46401i.setTextColor(Color.parseColor("#161823"));
        this.f46401i.setTextSize(18.0f);
        this.f46401i.setGravity(17);
        this.f46401i.setTypeface(null, 1);
        linearLayout2.addView(this.f46401i);
        this.f46418w = new TextView(this.f46417vf);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = C11112ab.m54256t(this.f46417vf, 5.0f);
        this.f46418w.setLayoutParams(layoutParams2);
        this.f46418w.setEllipsize(truncateAt);
        this.f46418w.setSingleLine(true);
        this.f46418w.setAlpha(0.5f);
        this.f46418w.setTextColor(Color.parseColor("#161823"));
        this.f46418w.setTextSize(14.0f);
        this.f46418w.setGravity(17);
        linearLayout2.addView(this.f46418w);
        return m50071a(i, linearLayout, linearLayout2, i2);
    }

    /* JADX INFO: renamed from: a */
    private LinearLayout m50071a(int i, LinearLayout linearLayout, LinearLayout linearLayout2, int i2) {
        this.f46420y = new LinearLayout(this.f46417vf);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 1;
        layoutParams.topMargin = C11112ab.m54256t(this.f46417vf, 10.0f);
        this.f46420y.setLayoutParams(layoutParams);
        this.f46420y.setOrientation(0);
        linearLayout2.addView(this.f46420y);
        this.f46398g = new LinearLayout(this.f46417vf);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 1;
        layoutParams2.topMargin = C11112ab.m54256t(this.f46417vf, 10.0f);
        if (i == 0) {
            layoutParams2.topMargin = C11112ab.m54256t(this.f46417vf, 16.0f);
        } else {
            layoutParams2.topMargin = C11112ab.m54256t(this.f46417vf, 10.0f);
        }
        this.f46398g.setLayoutParams(layoutParams2);
        this.f46398g.setOrientation(0);
        this.f46397fo = new TTRatingBar2(this.f46417vf, null);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 16;
        this.f46397fo.setLayoutParams(layoutParams3);
        this.f46398g.addView(this.f46397fo);
        this.f46422z = new TextView(this.f46417vf);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 16;
        layoutParams4.leftMargin = C11112ab.m54256t(this.f46417vf, 3.0f);
        this.f46422z.setTextSize(16.0f);
        this.f46422z.setTextColor(Color.parseColor("#161823"));
        this.f46422z.setLayoutParams(layoutParams4);
        this.f46398g.addView(this.f46422z);
        linearLayout2.addView(this.f46398g);
        return m50079vf(i, linearLayout, i2);
    }

    /* JADX INFO: renamed from: vf */
    private LinearLayout m50079vf(int i, LinearLayout linearLayout, int i2) {
        int iM52227bt = C9390c.m44357a().m52227bt();
        boolean zM52373rx = C9390c.m44357a().m52373rx();
        if (zM52373rx && iM52227bt == 1) {
            this.f46394cz = new ShakeButton(this.f46417vf);
        } else if (zM52373rx && iM52227bt == 2) {
            this.f46394cz = new ShineButton(this.f46417vf);
        } else {
            this.f46394cz = new Button(this.f46417vf);
        }
        this.f46394cz.setId(View.generateViewId());
        LinearLayout linearLayout2 = new LinearLayout(this.f46417vf);
        linearLayout2.setId(View.generateViewId());
        View view = new View(this.f46417vf);
        view.setId(View.generateViewId());
        TextView textView = new TextView(this.f46417vf);
        this.f46403ju = textView;
        textView.setId(View.generateViewId());
        if (i == 1) {
            m50085vf(i, this.f46406mg);
        } else {
            m50084vf(C11112ab.m54256t(this.f46417vf, 89.0f), i);
        }
        return m50080vf(i, linearLayout, i2, linearLayout2, view);
    }

    /* JADX INFO: renamed from: vf */
    private LinearLayout m50080vf(int i, LinearLayout linearLayout, int i2, LinearLayout linearLayout2, View view) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(2, linearLayout2.getId());
        if (i == 1) {
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
        } else {
            int iM54256t = C11112ab.m54256t(this.f46417vf, 16.0f);
            layoutParams.leftMargin = iM54256t;
            layoutParams.rightMargin = iM54256t;
        }
        layoutParams.topMargin = C11112ab.m54256t(this.f46417vf, 3.0f);
        this.f46403ju.setEllipsize(TextUtils.TruncateAt.END);
        this.f46403ju.setGravity(17);
        this.f46403ju.setTextColor(Color.parseColor("#4D161823"));
        if (i == 0) {
            this.f46403ju.setTextSize(10.0f);
        } else {
            this.f46403ju.setTextSize(12.0f);
        }
        this.f46403ju.setLayoutParams(layoutParams);
        this.f46406mg.addView(this.f46403ju);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.leftMargin = i2;
        layoutParams2.rightMargin = i2;
        if (i == 1) {
            layoutParams2.topMargin = C11112ab.m54256t(this.f46417vf, 9.0f);
        } else {
            layoutParams2.topMargin = C11112ab.m54256t(this.f46417vf, 2.0f);
            layoutParams2.bottomMargin = C11112ab.m54256t(this.f46417vf, 20.0f);
        }
        if (i == 1) {
            layoutParams2.addRule(2, view.getId());
        } else {
            layoutParams2.addRule(12);
            layoutParams2.addRule(14);
        }
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(layoutParams2);
        linearLayout2.setGravity(1);
        return m50070a(i, linearLayout, i2, linearLayout2, view);
    }

    /* JADX INFO: renamed from: a */
    private LinearLayout m50070a(int i, LinearLayout linearLayout, int i2, LinearLayout linearLayout2, View view) {
        if (i == 0) {
            m50085vf(i, (ViewGroup) linearLayout2);
            if (!TextUtils.isEmpty(this.f46410p)) {
                View imageView = new ImageView(this.f46417vf);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C11112ab.m54256t(this.f46417vf, 0.5f), C11112ab.m54256t(this.f46417vf, 9.0f));
                layoutParams.leftMargin = C11112ab.m54256t(this.f46417vf, 8.0f);
                layoutParams.gravity = 17;
                imageView.setLayoutParams(layoutParams);
                imageView.setBackgroundColor(Color.parseColor("#D8D8D8"));
                linearLayout2.addView(imageView);
            }
        }
        int iM54256t = C11112ab.m54256t(this.f46417vf, 8.0f);
        m50086vf(linearLayout2, iM54256t);
        m50072a(linearLayout2, iM54256t);
        return m50081vf(i, linearLayout, i2, linearLayout2, view, iM54256t);
    }

    /* JADX INFO: renamed from: vf */
    private void m50086vf(LinearLayout linearLayout, int i) {
        this.f46412qa = new TextView(this.f46417vf);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        this.f46412qa.setLayoutParams(layoutParams);
        this.f46412qa.setAlpha(0.75f);
        this.f46412qa.setTextColor(Color.parseColor("#66161823"));
        if (this.f46417vf.getResources().getConfiguration().orientation == 2) {
            this.f46412qa.setTextSize(10.0f);
        } else {
            this.f46412qa.setTextSize(12.0f);
        }
        this.f46412qa.setText("功能");
        linearLayout.addView(this.f46412qa);
    }

    /* JADX INFO: renamed from: a */
    private void m50072a(LinearLayout linearLayout, int i) {
        linearLayout.addView(m50073i());
        this.f46407mj = new TextView(this.f46417vf);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        this.f46407mj.setLayoutParams(layoutParams);
        this.f46407mj.setAlpha(0.75f);
        this.f46407mj.setTextColor(Color.parseColor("#66161823"));
        if (this.f46417vf.getResources().getConfiguration().orientation == 2) {
            this.f46407mj.setTextSize(10.0f);
        } else {
            this.f46407mj.setTextSize(12.0f);
        }
        this.f46407mj.setText("权限");
        linearLayout.addView(this.f46407mj);
    }

    /* JADX INFO: renamed from: i */
    private ImageView m50073i() {
        ImageView imageView = new ImageView(this.f46417vf);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C11112ab.m54256t(this.f46417vf, 0.5f), C11112ab.m54256t(this.f46417vf, 9.0f));
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        imageView.setBackgroundColor(Color.parseColor("#D8D8D8"));
        return imageView;
    }

    /* JADX INFO: renamed from: vf */
    private LinearLayout m50081vf(int i, LinearLayout linearLayout, int i2, LinearLayout linearLayout2, View view, int i3) {
        linearLayout2.addView(m50073i());
        this.f46400h = new TextView(this.f46417vf);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = i3;
        layoutParams.rightMargin = i3;
        this.f46400h.setLayoutParams(layoutParams);
        this.f46400h.setAlpha(0.75f);
        this.f46400h.setTextColor(Color.parseColor("#66161823"));
        if (this.f46417vf.getResources().getConfiguration().orientation == 2) {
            this.f46400h.setTextSize(10.0f);
        } else {
            this.f46400h.setTextSize(12.0f);
        }
        this.f46400h.setText("隐私");
        linearLayout2.addView(this.f46400h);
        if (!TextUtils.isEmpty(this.f46396e)) {
            linearLayout2.addView(m50073i());
            this.f46405lg = new TextView(this.f46417vf);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.leftMargin = i3;
            layoutParams2.rightMargin = i3;
            this.f46405lg.setLayoutParams(layoutParams2);
            this.f46405lg.setAlpha(0.75f);
            this.f46405lg.setTextColor(Color.parseColor("#66161823"));
            if (this.f46417vf.getResources().getConfiguration().orientation == 2) {
                this.f46405lg.setTextSize(10.0f);
            } else {
                this.f46405lg.setTextSize(12.0f);
            }
            this.f46405lg.setText("备案");
            linearLayout2.addView(this.f46405lg);
        }
        this.f46406mg.addView(linearLayout2);
        if (i == 0) {
            return linearLayout;
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, C11112ab.m54256t(this.f46417vf, 1.0f));
        layoutParams3.topMargin = C11112ab.m54256t(this.f46417vf, 12.0f);
        layoutParams3.addRule(2, this.f46394cz.getId());
        view.setLayoutParams(layoutParams3);
        view.setBackgroundColor(Color.parseColor("#E8E8E8"));
        this.f46406mg.addView(view);
        m50084vf(i2, i);
        return linearLayout;
    }

    /* JADX INFO: renamed from: a */
    private LinearLayout m50069a(int i) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        LinearLayout linearLayout = new LinearLayout(this.f46417vf);
        ViewGroup.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        linearLayout.setOrientation(i);
        linearLayout.setBackgroundColor(Color.parseColor("#99000000"));
        linearLayout.setLayoutParams(layoutParams3);
        View view = new View(this.f46417vf);
        if (i == 0) {
            layoutParams = new LinearLayout.LayoutParams(0, -1);
        } else {
            layoutParams = new LinearLayout.LayoutParams(-1, 0);
        }
        layoutParams.weight = 0.38f;
        view.setLayoutParams(layoutParams);
        linearLayout.addView(view);
        this.f46406mg = new RelativeLayout(this.f46417vf);
        if (i == 0) {
            layoutParams2 = new LinearLayout.LayoutParams(0, -1);
        } else {
            layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        }
        layoutParams2.weight = 0.62f;
        layoutParams2.gravity = 1;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(-1);
        gradientDrawable.setCornerRadius(C11112ab.m54256t(this.f46417vf, 8.0f));
        this.f46406mg.setBackground(gradientDrawable);
        this.f46406mg.setLayoutParams(layoutParams2);
        linearLayout.addView(this.f46406mg);
        return m50078vf(i, linearLayout);
    }

    /* JADX INFO: renamed from: vf */
    private LinearLayout m50078vf(int i, LinearLayout linearLayout) {
        if (i == 0) {
            this.f46414t = new ImageView(this.f46417vf);
            int iM54256t = C11112ab.m54256t(this.f46417vf, 28.0f);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iM54256t, iM54256t);
            int iM54256t2 = C11112ab.m54256t(this.f46417vf, 36.0f);
            layoutParams.topMargin = iM54256t2;
            layoutParams.rightMargin = iM54256t2;
            layoutParams.leftMargin = iM54256t2;
            layoutParams.bottomMargin = iM54256t2;
            layoutParams.addRule(10);
            layoutParams.addRule(21);
            layoutParams.addRule(11);
            this.f46414t.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            this.f46414t.setLayoutParams(layoutParams);
            this.f46414t.setMaxHeight(iM54256t);
            this.f46414t.setMaxWidth(iM54256t);
            this.f46414t.setMinimumHeight(iM54256t);
            this.f46414t.setMinimumWidth(iM54256t);
            C8454a c8454a = new C8454a(C11112ab.m54256t(this.f46417vf, 28.0f));
            c8454a.m38661vf(Color.parseColor("#66161823"));
            float fM54256t = C11112ab.m54256t(this.f46417vf, 2.0f);
            c8454a.m38660vf(fM54256t);
            C8458t c8458t = new C8458t(C11112ab.m54256t(this.f46417vf, 12.0f));
            c8458t.m38681vf(-1);
            c8458t.m38680vf(fM54256t);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c8454a, c8458t});
            layerDrawable.setLayerInset(0, 0, 0, 0, 0);
            int iM54256t3 = C11112ab.m54256t(this.f46417vf, 8.0f);
            layerDrawable.setLayerInset(1, iM54256t3, iM54256t3, iM54256t3, iM54256t3);
            this.f46414t.setImageDrawable(layerDrawable);
            this.f46406mg.addView(this.f46414t);
        }
        return linearLayout;
    }

    /* JADX INFO: renamed from: vf */
    private void m50085vf(int i, ViewGroup viewGroup) {
        this.f46404l = new TextView(this.f46417vf);
        if (i == 1) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(14);
            layoutParams.addRule(2, this.f46403ju.getId());
            int iM54256t = C11112ab.m54256t(this.f46417vf, 16.0f);
            layoutParams.leftMargin = iM54256t;
            layoutParams.rightMargin = iM54256t;
            layoutParams.topMargin = C11112ab.m54256t(this.f46417vf, 30.0f);
            this.f46404l.setLayoutParams(layoutParams);
            this.f46404l.setGravity(17);
        } else {
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = GravityCompat.START;
            this.f46404l.setLayoutParams(layoutParams2);
        }
        this.f46404l.setEllipsize(TextUtils.TruncateAt.END);
        this.f46404l.setTextColor(Color.parseColor("#57161823"));
        if (i == 0) {
            this.f46404l.setTextSize(10.0f);
        } else {
            this.f46404l.setTextSize(12.0f);
        }
        viewGroup.addView(this.f46404l);
    }

    /* JADX INFO: renamed from: vf */
    private void m50084vf(int i, int i2) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.leftMargin = i;
        layoutParams.rightMargin = i;
        if (i2 == 1) {
            layoutParams.topMargin = C11112ab.m54256t(this.f46417vf, 14.0f);
            layoutParams.bottomMargin = C11112ab.m54256t(this.f46417vf, 46.0f);
            layoutParams.addRule(12);
        } else {
            layoutParams.topMargin = C11112ab.m54256t(this.f46417vf, 10.0f);
            layoutParams.bottomMargin = C11112ab.m54256t(this.f46417vf, 24.0f);
            layoutParams.addRule(2, this.f46403ju.getId());
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(Color.parseColor("#F93F3F"));
        gradientDrawable.setCornerRadius(C11112ab.m54256t(this.f46417vf, 3.0f));
        this.f46394cz.setBackground(gradientDrawable);
        this.f46394cz.setGravity(17);
        this.f46394cz.setText("立即下载");
        int iM54256t = C11112ab.m54256t(this.f46417vf, 13.0f);
        this.f46394cz.setPadding(0, iM54256t, 0, iM54256t);
        this.f46394cz.setTextColor(-1);
        this.f46394cz.setLayoutParams(layoutParams);
        this.f46394cz.setTextSize(15.0f);
        this.f46406mg.addView(this.f46394cz);
        if (i2 != 1 || TextUtils.isEmpty(this.f46419ww)) {
            return;
        }
        int iM54256t2 = C11112ab.m54256t(this.f46417vf, 60.0f);
        C7304a c7304a = new C7304a(this.f46417vf);
        this.f46402jq = c7304a;
        c7304a.mo27549vf("src", this.f46419ww);
        this.f46402jq.mo27549vf("loop", "true");
        this.f46402jq.mo27549vf("autoPlay", "true");
        this.f46402jq.mo27549vf("width", String.valueOf(iM54256t2));
        this.f46402jq.mo27549vf("height", String.valueOf(iM54256t2));
        this.f46402jq.mo27549vf("scaleType", "fitXY");
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iM54256t2, iM54256t2);
        layoutParams2.addRule(11);
        layoutParams2.addRule(3, this.f46394cz.getId());
        layoutParams2.rightMargin = C11112ab.m54256t(this.f46417vf, 73.0f);
        layoutParams2.topMargin = -C11112ab.m54256t(this.f46417vf, 85.0f);
        this.f46402jq.mo36714vf(layoutParams2);
        UgenLottieView ugenLottieViewM36677g = this.f46402jq.m36677g();
        if (ugenLottieViewM36677g == null) {
            return;
        }
        this.f46402jq.mo27545a();
        this.f46406mg.addView(ugenLottieViewM36677g);
    }

    /* JADX INFO: renamed from: w */
    private View m50088w() {
        RelativeLayout relativeLayout = new RelativeLayout(this.f46417vf);
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        relativeLayout.setId(View.generateViewId());
        ImageView imageView = new ImageView(this.f46417vf);
        this.f46414t = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int iM54256t = C11112ab.m54256t(this.f46417vf, 46.0f);
        this.f46414t.setMaxHeight(iM54256t);
        this.f46414t.setMaxWidth(iM54256t);
        this.f46414t.setMinimumHeight(iM54256t);
        this.f46414t.setMinimumWidth(iM54256t);
        C8458t c8458t = new C8458t(C11112ab.m54256t(this.f46417vf, 14.0f));
        c8458t.m38681vf(-16777216);
        c8458t.m38680vf(C11112ab.m54256t(this.f46417vf, 2.0f));
        this.f46414t.setImageDrawable(c8458t);
        relativeLayout.addView(this.f46414t);
        TextView textView = new TextView(this.f46417vf);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        textView.setGravity(17);
        layoutParams.addRule(15);
        textView.setTextAlignment(4);
        textView.setTextColor(Color.parseColor("#161823"));
        textView.setTextSize(17.0f);
        textView.setTypeface(null, 1);
        textView.setText("应用详情");
        textView.setLayoutParams(layoutParams);
        relativeLayout.addView(textView);
        this.f46406mg.addView(relativeLayout);
        return m50077vf(relativeLayout);
    }

    /* JADX INFO: renamed from: vf */
    private View m50077vf(RelativeLayout relativeLayout) {
        View view = new View(this.f46417vf);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, C11112ab.m54256t(this.f46417vf, 1.0f));
        layoutParams.addRule(3, relativeLayout.getId());
        view.setLayoutParams(layoutParams);
        view.setBackgroundColor(Color.parseColor("#E8E8E8"));
        view.setId(View.generateViewId());
        this.f46406mg.addView(view);
        return view;
    }

    /* JADX INFO: renamed from: a */
    public void mo50029a() {
        if (this.f46417vf == null) {
            this.f46417vf = C9390c.getContext();
        }
        this.f46391a.clear();
        this.f46391a.push(this.f46395dt);
        this.f46391a.push(this.f46401i);
        this.f46391a.push(this.f46418w);
        this.f46391a.push(this.f46420y);
        this.f46391a.push(this.f46398g);
        m50074mj();
        this.f46412qa.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.t.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AlertDialogC10249t.this.f46408n == null) {
                    return;
                }
                AlertDialogC10249t.this.f46408n.mo50105i(AlertDialogC10249t.this);
            }
        });
        if (this.f46405lg != null && !TextUtils.isEmpty(this.f46396e)) {
            this.f46405lg.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.t.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (AlertDialogC10249t.this.f46408n != null) {
                        AlertDialogC10249t.this.f46408n.mo50108w(AlertDialogC10249t.this);
                    }
                }
            });
        }
        this.f46407mj.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.t.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AlertDialogC10249t.this.f46408n != null) {
                    AlertDialogC10249t.this.f46408n.mo50103a(AlertDialogC10249t.this);
                }
            }
        });
        this.f46414t.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.t.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AlertDialogC10249t.this.f46408n != null) {
                    AlertDialogC10249t.this.f46408n.mo50106t(AlertDialogC10249t.this);
                }
            }
        });
        this.f46400h.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.t.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AlertDialogC10249t.this.f46408n != null) {
                    AlertDialogC10249t.this.f46408n.mo50104dt(AlertDialogC10249t.this);
                }
            }
        });
        this.f46394cz.setOnClickListener(new View.OnClickListener() { // from class: com.byazt.uo.t.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (AlertDialogC10249t.this.f46408n != null) {
                    AlertDialogC10249t.this.f46408n.mo50107vf(AlertDialogC10249t.this);
                }
            }
        });
    }

    /* JADX INFO: renamed from: mj */
    private void m50074mj() {
        RelativeLayout relativeLayout;
        if (this.f46399gn == null || (relativeLayout = this.f46406mg) == null) {
            return;
        }
        final int childCount = relativeLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            this.f46406mg.getChildAt(i).setVisibility(4);
        }
        this.f46399gn.postDelayed(new Runnable() { // from class: com.byazt.uo.t.7
            @Override // java.lang.Runnable
            public void run() {
                AlertDialogC10249t.this.m50075t(childCount);
            }
        }, 10L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m50075t(int i) {
        try {
            Rect rect = new Rect();
            if (this.f46417vf.getResources().getConfiguration().orientation == 1) {
                this.f46404l.getGlobalVisibleRect(rect);
            } else {
                this.f46394cz.getGlobalVisibleRect(rect);
            }
            while (!this.f46391a.isEmpty()) {
                Rect rect2 = new Rect();
                View viewPop = this.f46391a.pop();
                if (viewPop != null && viewPop.getVisibility() != 8) {
                    viewPop.getGlobalVisibleRect(rect2);
                    if (rect2.top != 0 && rect.top >= rect2.bottom) {
                        break;
                    }
                    if (viewPop == this.f46401i) {
                        View viewPop2 = this.f46391a.pop();
                        if (viewPop2 != null) {
                            viewPop2.setVisibility(8);
                        }
                    } else {
                        viewPop.setVisibility(8);
                    }
                }
            }
            if (this.f46391a.isEmpty()) {
                m50089y();
            }
        } catch (Throwable unused) {
        }
        this.f46406mg.setVisibility(0);
        for (int i2 = 0; i2 < i; i2++) {
            this.f46406mg.getChildAt(i2).setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: y */
    private void m50089y() {
        RelativeLayout.LayoutParams layoutParams;
        Button button = this.f46394cz;
        if (button != null) {
            ViewGroup.LayoutParams layoutParams2 = button.getLayoutParams();
            if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                layoutParams3.bottomMargin = layoutParams3.topMargin;
                this.f46394cz.setLayoutParams(layoutParams3);
            } else if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams2;
                layoutParams4.bottomMargin = layoutParams4.topMargin;
                this.f46394cz.setLayoutParams(layoutParams4);
            }
        }
        C7304a c7304a = this.f46402jq;
        if (c7304a != null) {
            UgenLottieView ugenLottieViewM36677g = c7304a.m36677g();
            if (ugenLottieViewM36677g != null) {
                layoutParams = (RelativeLayout.LayoutParams) ugenLottieViewM36677g.getLayoutParams();
            } else {
                int iM54256t = C11112ab.m54256t(this.f46417vf, 60.0f);
                layoutParams = new RelativeLayout.LayoutParams(iM54256t, iM54256t);
            }
            layoutParams.topMargin = -C11112ab.m54256t(this.f46417vf, 53.0f);
            this.f46402jq.mo36714vf(layoutParams);
        }
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        vf vfVar = this.f46408n;
        if (vfVar != null) {
            vfVar.mo50106t(this);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        mo50031t();
    }

    /* JADX INFO: renamed from: t */
    public void mo50031t() {
        String str;
        String str2;
        int iM54235dt;
        if (this.f46417vf == null) {
            this.f46417vf = C9390c.getContext();
        }
        int i = this.f46417vf.getResources().getConfiguration().orientation;
        TextView textView = this.f46401i;
        if (textView != null) {
            textView.setText(this.f46416tn);
        } else {
            TTRoundRectImageView tTRoundRectImageView = this.f46395dt;
            if (tTRoundRectImageView != null) {
                tTRoundRectImageView.setVisibility(8);
            }
        }
        if (this.f46395dt != null && !TextUtils.isEmpty(this.f46392c)) {
            C8661a.m40084vf(this.f46392c).mo35633to(this.f46395dt);
        } else {
            TTRoundRectImageView tTRoundRectImageView2 = this.f46395dt;
            if (tTRoundRectImageView2 != null) {
                tTRoundRectImageView2.setVisibility(8);
            }
        }
        if (this.f46418w != null) {
            if (TextUtils.isEmpty(this.f46409ot)) {
                this.f46418w.setVisibility(8);
            } else {
                this.f46418w.setText(this.f46409ot);
            }
        }
        if (this.f46420y != null) {
            JSONArray jSONArray = this.f46415td;
            if (jSONArray == null || jSONArray.length() <= 0) {
                this.f46420y.setVisibility(8);
            } else {
                WindowManager windowManager = (WindowManager) this.f46417vf.getSystemService(AtomString.ATOM_EXT_window);
                Display defaultDisplay = windowManager != null ? windowManager.getDefaultDisplay() : null;
                if (defaultDisplay != null) {
                    int width = defaultDisplay.getWidth();
                    if (width > defaultDisplay.getHeight()) {
                        double dM54235dt = C11112ab.m54235dt(this.f46417vf, width);
                        iM54235dt = ((int) (dM54235dt - (0.38d * dM54235dt))) - 80;
                    } else {
                        iM54235dt = C11112ab.m54235dt(this.f46417vf, width) - 36;
                    }
                } else {
                    iM54235dt = 0;
                }
                int length = this.f46415td.length() <= 3 ? this.f46415td.length() : 3;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    String strOptString = this.f46415td.optString(i2);
                    if (!TextUtils.isEmpty(strOptString)) {
                        TextView textView2 = new TextView(this.f46417vf);
                        textView2.setText(strOptString);
                        textView2.setTextSize(12.0f);
                        textView2.setTextColor(Color.parseColor("#161823"));
                        textView2.setAlpha(0.75f);
                        textView2.setBackgroundColor(Color.parseColor("#0F161823"));
                        int iM54256t = C11112ab.m54256t(this.f46417vf, 6.0f);
                        textView2.setPadding(iM54256t, 0, iM54256t, 0);
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        int iM54256t2 = C11112ab.m54256t(this.f46417vf, 3.0f);
                        layoutParams.leftMargin = iM54256t2;
                        layoutParams.rightMargin = iM54256t2;
                        textView2.setLayoutParams(layoutParams);
                        textView2.getPaint().getTextBounds(strOptString, 0, strOptString.length(), new Rect());
                        iM54235dt -= C11112ab.m54235dt(this.f46417vf, r10.width()) + 20;
                        if (iM54235dt >= 0) {
                            this.f46420y.addView(textView2);
                        } else if (this.f46420y.getChildCount() <= 0) {
                            this.f46420y.setVisibility(8);
                        }
                    }
                    i2++;
                }
            }
        }
        if (this.f46397fo != null && this.f46422z != null) {
            float f = this.f46421yz;
            if (f <= 0.0f) {
                LinearLayout linearLayout = this.f46398g;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                this.f46397fo.setVisibility(8);
                this.f46422z.setVisibility(8);
            } else {
                if (f > 5.0f) {
                    f = 5.0f;
                }
                this.f46421yz = f;
                this.f46422z.setText(new DecimalFormat(".0").format(this.f46421yz));
                this.f46397fo.setRating(this.f46421yz);
                this.f46397fo.m38341vf(C11112ab.m54256t(this.f46417vf, 16.0f), C11112ab.m54256t(this.f46417vf, 15.0f));
                this.f46397fo.m38342vf(C11112ab.m54256t(this.f46417vf, 3.0f), 0, C11112ab.m54256t(this.f46417vf, 3.0f), 0);
                this.f46397fo.m38340vf();
            }
        }
        if (this.f46404l == null) {
            str = "";
        } else {
            if (TextUtils.isEmpty(this.f46393cp)) {
                str = String.format("版本号：%1$s", "暂无");
            } else {
                str = String.format("版本号：%1$s", this.f46393cp);
            }
            if (i == 2) {
                TextPaint paint = this.f46404l.getPaint();
                Rect rect = new Rect();
                paint.getTextBounds(str, 0, str.length(), rect);
                double dM54241g = C11112ab.m54241g(this.f46417vf);
                int iWidth = (((int) (dM54241g - (0.4d * dM54241g))) - rect.width()) - C11112ab.m54256t(this.f46417vf, 106.0f);
                TextView textView3 = this.f46400h;
                if (textView3 != null) {
                    TextPaint paint2 = textView3.getPaint();
                    String string = this.f46400h.getText().toString();
                    paint2.getTextBounds(string, 0, string.length(), rect);
                    iWidth -= rect.width();
                }
                TextView textView4 = this.f46407mj;
                if (textView4 != null) {
                    TextPaint paint3 = textView4.getPaint();
                    String string2 = this.f46407mj.getText().toString();
                    paint3.getTextBounds(string2, 0, string2.length(), rect);
                    iWidth -= rect.width();
                }
                TextView textView5 = this.f46412qa;
                if (textView5 != null) {
                    TextPaint paint4 = textView5.getPaint();
                    String string3 = this.f46412qa.getText().toString();
                    paint4.getTextBounds(string3, 0, string3.length(), rect);
                    iWidth -= rect.width();
                }
                if (this.f46405lg != null && !TextUtils.isEmpty(this.f46396e)) {
                    TextPaint paint5 = this.f46405lg.getPaint();
                    String string4 = this.f46405lg.getText().toString();
                    paint5.getTextBounds(string4, 0, TextUtils.isEmpty(string4) ? 0 : string4.length(), rect);
                    iWidth -= rect.width();
                }
                if (iWidth <= 0) {
                    ((LinearLayout.LayoutParams) this.f46404l.getLayoutParams()).weight = 1.0f;
                }
            }
            if (i == 1) {
                this.f46404l.setText(str);
            }
        }
        TextView textView6 = this.f46403ju;
        if (textView6 != null) {
            textView6.setSelected(true);
            if (TextUtils.isEmpty(this.f46411pw)) {
                str2 = String.format("开发者：%1$s", "补充中，可于应用官网查看");
            } else {
                str2 = String.format("开发者：%1$s", this.f46411pw);
            }
            if (i == 2) {
                str2 = str2 + "  " + str;
            }
            this.f46403ju.setText(str2);
        }
    }

    /* JADX INFO: renamed from: vf */
    public AlertDialogC10249t m50099vf(String str) {
        this.f46416tn = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public AlertDialogC10249t m50090a(String str) {
        this.f46392c = str;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public AlertDialogC10249t m50096t(String str) {
        this.f46419ww = str;
        return this;
    }

    /* JADX INFO: renamed from: dt */
    public AlertDialogC10249t m50091dt(String str) {
        this.f46409ot = str;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public AlertDialogC10249t m50094i(String str) {
        this.f46393cp = str;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public AlertDialogC10249t m50101w(String str) {
        this.f46410p = str;
        return this;
    }

    /* JADX INFO: renamed from: mj */
    public AlertDialogC10249t m50095mj(String str) {
        this.f46396e = str;
        return this;
    }

    /* JADX INFO: renamed from: y */
    public AlertDialogC10249t m50102y(String str) {
        this.f46411pw = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public AlertDialogC10249t m50100vf(JSONArray jSONArray) {
        this.f46415td = jSONArray;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public AlertDialogC10249t m50097vf(float f) {
        this.f46421yz = f;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public AlertDialogC10249t m50098vf(vf vfVar) {
        this.f46408n = vfVar;
        return this;
    }

    /* JADX INFO: renamed from: dt */
    public String m50092dt() {
        return this.f46413r;
    }

    /* JADX INFO: renamed from: g */
    public AlertDialogC10249t m50093g(String str) {
        this.f46413r = str;
        return this;
    }
}
