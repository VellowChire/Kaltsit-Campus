package com.ubix.ssp.p1504ad.p1509e.p1530u;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.taobao.android.dinamicx.DXError;
import com.ubix.ssp.p1504ad.p1509e.C23180l;
import com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23320k;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import java.util.HashMap;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.b */
/* JADX INFO: loaded from: classes7.dex */
public class ViewOnClickListenerC23263b extends AbstractViewOnClickListenerC23267f implements View.OnClickListener {

    /* JADX INFO: renamed from: g */
    private TextView f72613g;

    /* JADX INFO: renamed from: h */
    private TextView f72614h;

    /* JADX INFO: renamed from: i */
    private ImageView f72615i;

    /* JADX INFO: renamed from: j */
    private EditText f72616j;

    /* JADX INFO: renamed from: k */
    private View f72617k;

    /* JADX INFO: renamed from: l */
    private int f72618l;

    /* JADX INFO: renamed from: m */
    private int f72619m;

    /* JADX INFO: renamed from: n */
    private float f72620n;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.b$a */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (editable.length() > 0) {
                    ViewOnClickListenerC23263b.this.f72614h.setTextColor(-16777216);
                } else {
                    ViewOnClickListenerC23263b.this.f72614h.setTextColor(-8158333);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.b$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.u.b$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    ((InputMethodManager) ViewOnClickListenerC23263b.this.getContext().getSystemService("input_method")).toggleSoftInput(0, 2);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }

        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ViewOnClickListenerC23263b.this.m79822c();
            if (ViewOnClickListenerC23263b.this.f72616j != null) {
                ViewOnClickListenerC23263b.this.f72616j.requestFocus();
            }
            ViewOnClickListenerC23263b.this.postDelayed(new a(), 200L);
        }
    }

    public ViewOnClickListenerC23263b(Context context) {
        super(context);
        this.f72618l = C23326q.m80161a().m80174h(context);
        this.f72619m = C23326q.m80161a().m80169c(context);
        this.f72620n = C23326q.m80161a().m80168a(context);
    }

    /* JADX INFO: renamed from: a */
    private void m79819a(EditText editText) {
        if (editText != null) {
            try {
                ((InputMethodManager) getContext().getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 0);
                editText.clearFocus();
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m79822c() {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        this.f72615i = new ImageView(getContext());
        this.f72613g = new TextView(getContext());
        this.f72614h = new TextView(getContext());
        this.f72616j = new EditText(getContext());
        this.f72617k = new View(getContext());
        this.f72615i.setImageDrawable(C23180l.m79245a("ubix/ic_web_back.png"));
        this.f72615i.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.f72613g.setText("其他建议");
        this.f72614h.setText("提交");
        this.f72613g.setTextColor(-13421773);
        this.f72614h.setTextColor(-8158333);
        this.f72616j.setBackground(null);
        relativeLayout.setId(20000);
        this.f72615i.setId(20003);
        this.f72613g.setId(20001);
        this.f72614h.setId(20004);
        this.f72616j.setId(DXError.DXERROR_ROUTER_CREATE_VIEW_EXCEPTION);
        this.f72617k.setId(20002);
        this.f72617k.setBackgroundColor(-921103);
        this.f72616j.setTextColor(-16777216);
        this.f72616j.setGravity(GravityCompat.START);
        this.f72616j.setTextSize(12.0f);
        this.f72616j.setFilters(new InputFilter[]{new InputFilter.LengthFilter(200)});
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.f72618l, (int) (this.f72620n * 32.0f));
        int i = (int) (this.f72620n * 22.0f);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i, i);
        layoutParams2.addRule(9);
        layoutParams2.addRule(15);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11);
        layoutParams3.addRule(15);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(13);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, (((int) (((double) Math.min(this.f72618l, this.f72619m)) * 0.7d)) - ((int) (this.f72620n * 32.0f))) - 2);
        layoutParams5.addRule(3, 20002);
        int i2 = (int) (this.f72620n * 12.0f);
        layoutParams2.leftMargin = i2;
        layoutParams3.rightMargin = i2;
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-1, 2);
        layoutParams6.addRule(3, 20000);
        this.f72615i.setPadding(10, 10, 10, 10);
        this.f72614h.setPadding(10, 10, 10, 10);
        EditText editText = this.f72616j;
        float f = this.f72620n;
        int i3 = (int) (14.0f * f);
        int i4 = (int) (f * 4.0f);
        editText.setPadding(i3, i4, i3, i4);
        relativeLayout.addView(this.f72615i, layoutParams2);
        relativeLayout.addView(this.f72613g, layoutParams4);
        relativeLayout.addView(this.f72614h, layoutParams3);
        addView(relativeLayout, layoutParams);
        addView(this.f72617k, layoutParams6);
        addView(this.f72616j, layoutParams5);
        setBackgroundColor(-1);
        this.f72615i.setOnClickListener(this);
        this.f72614h.setOnClickListener(this);
        this.f72616j.addTextChangedListener(new a());
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f
    /* JADX INFO: renamed from: a */
    public void mo79815a(Dialog dialog, AbstractViewOnClickListenerC23267f.a aVar) {
        this.f72675d = dialog;
        this.f72676e = aVar;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f
    /* JADX INFO: renamed from: a */
    public void mo79816a(C23320k c23320k, AbstractViewOnClickListenerC23267f.a aVar) {
        this.f72674c = c23320k;
        this.f72676e = aVar;
    }

    public int getContentHeight() {
        return this.f72619m;
    }

    public int getContentWidth() {
        return this.f72618l;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        postDelayed(new b(), 50L);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == 20003) {
            C23320k c23320k = this.f72674c;
            if (c23320k != null && c23320k.m80119b()) {
                this.f72674c.m80116a();
            }
            Dialog dialog = this.f72675d;
            if (dialog != null && dialog.isShowing()) {
                this.f72675d.dismiss();
            }
            AbstractViewOnClickListenerC23267f.a aVar = this.f72676e;
            if (aVar != null) {
                aVar.mo78770a(null);
            }
            AbstractViewOnClickListenerC23267f.a aVar2 = this.f72676e;
            if (aVar2 != null) {
                aVar2.mo78773b(null);
                return;
            }
            return;
        }
        if (id == 20004 && !TextUtils.isEmpty(this.f72616j.getText().toString())) {
            m79819a(this.f72616j);
            C23320k c23320k2 = this.f72674c;
            if (c23320k2 != null && c23320k2.m80119b()) {
                this.f72674c.m80116a();
            }
            Dialog dialog2 = this.f72675d;
            if (dialog2 != null && dialog2.isShowing()) {
                this.f72675d.dismiss();
            }
            HashMap<String, String> map = new HashMap<>();
            map.put("dislikeId", "601210");
            map.put("dislikeContent", this.f72616j.getText().toString());
            AbstractViewOnClickListenerC23267f.a aVar3 = this.f72676e;
            if (aVar3 != null) {
                aVar3.mo78771a(this, map);
            }
            AbstractViewOnClickListenerC23267f.a aVar4 = this.f72676e;
            if (aVar4 != null) {
                aVar4.mo78773b(this);
            }
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        try {
            this.f72618l = C23326q.m80161a().m80174h(getContext());
            this.f72619m = C23326q.m80161a().m80169c(getContext());
            findViewById(20000).getLayoutParams().width = this.f72618l;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int i3 = this.f72618l;
        setMeasuredDimension(i3, (int) (((double) Math.min(i3, this.f72619m)) * 0.7d));
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1530u.AbstractViewOnClickListenerC23267f
    public void setData(Bundle bundle) {
    }
}
