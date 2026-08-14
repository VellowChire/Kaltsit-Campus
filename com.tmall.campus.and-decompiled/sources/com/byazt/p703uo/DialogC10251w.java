package com.byazt.p703uo;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.ivl.C8456i;
import com.byazt.ivl.C8460w;
import com.byazt.p440im.TTProgressBar;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: renamed from: com.byazt.uo.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, 80})
public class DialogC10251w extends Dialog {

    /* JADX INFO: renamed from: a */
    public vf f46434a;

    /* JADX INFO: renamed from: c */
    public View f46435c;

    /* JADX INFO: renamed from: cz */
    public int f46436cz;

    /* JADX INFO: renamed from: dt */
    public ImageView f46437dt;

    /* JADX INFO: renamed from: fo */
    public View f46438fo;

    /* JADX INFO: renamed from: g */
    public Button f46439g;

    /* JADX INFO: renamed from: h */
    public String f46440h;

    /* JADX INFO: renamed from: i */
    public TextView f46441i;

    /* JADX INFO: renamed from: jq */
    public String f46442jq;

    /* JADX INFO: renamed from: ju */
    public String f46443ju;

    /* JADX INFO: renamed from: l */
    public Context f46444l;

    /* JADX INFO: renamed from: lg */
    public String f46445lg;

    /* JADX INFO: renamed from: mj */
    public Button f46446mj;

    /* JADX INFO: renamed from: qa */
    public String f46447qa;

    /* JADX INFO: renamed from: t */
    public View.OnClickListener f46448t;

    /* JADX INFO: renamed from: tn */
    public boolean f46449tn;

    /* JADX INFO: renamed from: vf */
    public TTProgressBar f46450vf;

    /* JADX INFO: renamed from: w */
    public TextView f46451w;

    /* JADX INFO: renamed from: y */
    public Button f46452y;

    /* JADX INFO: renamed from: z */
    public ViewGroup f46453z;

    /* JADX INFO: renamed from: com.byazt.uo.w$vf */
    public interface vf {
        /* JADX INFO: renamed from: a */
        void mo34074a();

        /* JADX INFO: renamed from: vf */
        void mo34075vf();
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
    }

    public DialogC10251w(Context context) {
        super(context);
        this.f46436cz = -1;
        this.f46449tn = false;
        getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.f46444l = context;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(false);
        View viewM38692dd = this.f46435c;
        if (viewM38692dd == null) {
            viewM38692dd = C8460w.m38692dd(this.f46444l);
        }
        setContentView(viewM38692dd);
        m50111i();
        m50110dt();
        m50112t();
    }

    /* JADX INFO: renamed from: t */
    private void m50112t() {
        C11112ab.m54272vf(this.f46452y, new View.OnClickListener() { // from class: com.byazt.uo.w.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                vf vfVar = DialogC10251w.this.f46434a;
                if (vfVar != null) {
                    vfVar.mo34075vf();
                }
            }
        }, "positiveBn");
        C11112ab.m54272vf(this.f46446mj, new View.OnClickListener() { // from class: com.byazt.uo.w.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                vf vfVar = DialogC10251w.this.f46434a;
                if (vfVar != null) {
                    vfVar.mo34074a();
                }
            }
        }, "negtiveBn");
        C11112ab.m54272vf(this.f46439g, new View.OnClickListener() { // from class: com.byazt.uo.w.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                View.OnClickListener onClickListener = DialogC10251w.this.f46448t;
                if (onClickListener != null) {
                    onClickListener.onClick(view);
                }
            }
        }, "dialog_change_btn");
    }

    /* JADX INFO: renamed from: dt */
    private void m50110dt() {
        Button button;
        if (this.f46441i != null) {
            if (!TextUtils.isEmpty(this.f46440h)) {
                this.f46441i.setText(this.f46440h);
                this.f46441i.setVisibility(0);
            } else {
                this.f46441i.setVisibility(8);
            }
        }
        if (this.f46451w != null && !TextUtils.isEmpty(this.f46443ju)) {
            this.f46451w.setText(this.f46443ju);
        }
        if (this.f46452y != null) {
            if (!TextUtils.isEmpty(this.f46445lg)) {
                this.f46452y.setText(this.f46445lg);
            } else {
                this.f46452y.setText("确定");
            }
            int i = this.f46436cz;
            if (i != -1) {
                this.f46452y.setBackgroundColor(i);
            }
        }
        if (this.f46446mj != null) {
            if (!TextUtils.isEmpty(this.f46447qa)) {
                this.f46446mj.setText(this.f46447qa);
            } else {
                this.f46446mj.setText("取消");
            }
        }
        ImageView imageView = this.f46437dt;
        if (imageView != null) {
            String str = this.f46442jq;
            if (str != null) {
                C8819lg.m41042vf(this.f46444l, str, imageView, 320);
                this.f46437dt.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
        }
        View view = this.f46438fo;
        if (view == null || (button = this.f46446mj) == null) {
            return;
        }
        if (this.f46449tn) {
            view.setVisibility(8);
            this.f46446mj.setVisibility(8);
            return;
        }
        button.setVisibility(0);
        View view2 = this.f46438fo;
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        try {
            super.show();
            m50110dt();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private void m50111i() {
        this.f46446mj = (Button) findViewById(2114387829);
        this.f46452y = (Button) findViewById(2114387914);
        this.f46441i = (TextView) findViewById(2114387802);
        this.f46451w = (TextView) findViewById(2114387857);
        this.f46437dt = (ImageView) findViewById(2114387832);
        this.f46438fo = findViewById(2114387775);
        this.f46453z = (ViewGroup) findViewById(2114387849);
        this.f46439g = (Button) findViewById(2114387749);
    }

    /* JADX INFO: renamed from: vf */
    public DialogC10251w m50122vf(vf vfVar) {
        this.f46434a = vfVar;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public DialogC10251w m50120vf(View.OnClickListener onClickListener) {
        this.f46448t = onClickListener;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public DialogC10251w m50123vf(String str) {
        this.f46443ju = str;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public DialogC10251w m50114a(String str) {
        this.f46440h = str;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public DialogC10251w m50118t(String str) {
        this.f46445lg = str;
        return this;
    }

    /* JADX INFO: renamed from: dt */
    public DialogC10251w m50116dt(String str) {
        this.f46447qa = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public DialogC10251w m50119vf(int i) {
        this.f46436cz = i;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public DialogC10251w m50117i(String str) {
        this.f46442jq = str;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public DialogC10251w m50121vf(View view) {
        this.f46435c = view;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public void m50124vf() {
        if (this.f46453z == null) {
            return;
        }
        if (this.f46450vf == null) {
            try {
                this.f46450vf = new TTProgressBar(this.f46444l);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(240, 240);
                layoutParams.gravity = 17;
                this.f46450vf.setLayoutParams(layoutParams);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(Color.parseColor("#77000000"));
                gradientDrawable.setCornerRadius(C11112ab.m54256t(this.f46444l, 2.0f));
                this.f46450vf.setBackground(gradientDrawable);
                int iM54256t = C11112ab.m54256t(this.f46444l, 10.0f);
                this.f46450vf.setPadding(iM54256t, iM54256t, iM54256t, iM54256t);
                C8819lg.m41043vf(this.f46444l, "tt_normalscreen_loading", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.uo.w.4
                    @Override // com.byazt.p743wj.InterfaceC10458vf
                    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public void mo26956vf(Bitmap bitmap) {
                        DialogC10251w.this.f46450vf.setIndeterminateDrawable(C8456i.m38669vf(DialogC10251w.this.f46444l, new BitmapDrawable(DialogC10251w.this.f46444l.getResources(), bitmap), 0, 360, 0.5f, 0.5f));
                    }
                }, 320);
                this.f46453z.addView(this.f46450vf);
            } catch (Exception unused) {
            }
        }
        this.f46453z.setVisibility(0);
    }

    /* JADX INFO: renamed from: a */
    public void m50115a() {
        ViewGroup viewGroup = this.f46453z;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }
}
