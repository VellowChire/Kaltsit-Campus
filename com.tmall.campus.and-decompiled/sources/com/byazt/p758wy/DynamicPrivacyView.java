package com.byazt.p758wy;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.p265ar.C7043mj;
import com.byazt.p265ar.C7047y;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 2107})
public class DynamicPrivacyView extends DynamicBaseWidgetImp {

    /* JADX INFO: renamed from: a */
    public TextView f48274a;

    /* JADX INFO: renamed from: c */
    public TextView f48275c;

    /* JADX INFO: renamed from: cp */
    public TextView f48276cp;

    /* JADX INFO: renamed from: ot */
    public TextView f48277ot;

    /* JADX INFO: renamed from: p */
    public LinearLayout f48278p;

    /* JADX INFO: renamed from: vf */
    public TextView f48279vf;

    public DynamicPrivacyView(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        this.f48279vf = new TextView(this.f48231z);
        this.f48274a = new TextView(this.f48231z);
        this.f48275c = new TextView(this.f48231z);
        this.f48278p = new LinearLayout(this.f48231z);
        this.f48277ot = new TextView(this.f48231z);
        this.f48276cp = new TextView(this.f48231z);
        this.f48279vf.setTag(9);
        this.f48274a.setTag(10);
        this.f48275c.setTag(12);
        this.f48278p.addView(this.f48275c);
        this.f48278p.addView(this.f48276cp);
        this.f48278p.addView(this.f48274a);
        this.f48278p.addView(this.f48277ot);
        this.f48278p.addView(this.f48279vf);
        addView(this.f48278p, getWidgetLayoutParams());
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget
    /* JADX INFO: renamed from: t */
    public boolean mo51688t() {
        this.f48279vf.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.f48279vf.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.f48274a.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.f48274a.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        this.f48275c.setOnTouchListener((View.OnTouchListener) getDynamicClickListener());
        this.f48275c.setOnClickListener((View.OnClickListener) getDynamicClickListener());
        return true;
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.f48223mj, this.f48230y);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        this.f48275c.setText("功能");
        this.f48274a.setText("权限");
        this.f48277ot.setText(" | ");
        this.f48276cp.setText(" | ");
        this.f48279vf.setText("隐私");
        C7043mj c7043mj = this.f48221l;
        if (c7043mj != null) {
            this.f48275c.setTextColor(c7043mj.m27160mj());
            this.f48275c.setTextSize(this.f48221l.m27148i());
            this.f48274a.setTextColor(this.f48221l.m27160mj());
            this.f48274a.setTextSize(this.f48221l.m27148i());
            this.f48277ot.setTextColor(this.f48221l.m27160mj());
            this.f48276cp.setTextColor(this.f48221l.m27160mj());
            this.f48279vf.setTextColor(this.f48221l.m27160mj());
            this.f48279vf.setTextSize(this.f48221l.m27148i());
            return false;
        }
        this.f48275c.setTextColor(-1);
        this.f48275c.setTextSize(12.0f);
        this.f48274a.setTextColor(-1);
        this.f48274a.setTextSize(12.0f);
        this.f48277ot.setTextColor(-1);
        this.f48276cp.setTextColor(-1);
        this.f48279vf.setTextColor(-1);
        this.f48279vf.setTextSize(12.0f);
        return false;
    }
}
