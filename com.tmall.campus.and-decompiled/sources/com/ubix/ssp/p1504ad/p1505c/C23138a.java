package com.ubix.ssp.p1504ad.p1505c;

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.ubix.ssp.p1504ad.AbstractC23137b;
import com.ubix.ssp.p1504ad.p1505c.p1506c.AbstractViewOnClickListenerC23142c;
import com.ubix.ssp.p1504ad.p1509e.C23173e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23319j;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23411a;
import com.ubix.ssp.p1504ad.p1565g.p1566h.InterfaceC23412b;

/* JADX INFO: renamed from: com.ubix.ssp.ad.c.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23138a extends AbstractC23137b {

    /* JADX INFO: renamed from: l */
    private int f71648l;

    /* JADX INFO: renamed from: m */
    private int f71649m;

    /* JADX INFO: renamed from: n */
    private int f71650n;

    /* JADX INFO: renamed from: o */
    private double f71651o;

    /* JADX INFO: renamed from: p */
    private boolean f71652p;

    /* JADX INFO: renamed from: q */
    private boolean f71653q;

    /* JADX INFO: renamed from: r */
    private InterfaceC23411a f71654r;

    /* JADX INFO: renamed from: s */
    protected AnimatorSet f71655s;

    /* JADX INFO: renamed from: t */
    private AbstractViewOnClickListenerC23142c f71656t;

    public C23138a(Context context) {
        super(context);
        this.f71648l = 4;
        this.f71651o = 3.0d;
        this.f71652p = true;
        this.f71653q = false;
        this.f71655s = new AnimatorSet();
    }

    /* JADX INFO: renamed from: o */
    private synchronized void m78827o() {
        if (isShown() && this.f71652p && this.f71653q) {
            this.f71652p = false;
            InterfaceC23411a interfaceC23411a = this.f71654r;
            if (interfaceC23411a != null) {
                interfaceC23411a.mo78845a(this.f71631b, this);
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78802a(Context context, Bundle bundle) {
        int i = bundle.getInt("AD_WIDTH");
        int i2 = bundle.getInt("AD_HEIGHT");
        bundle.getBoolean("IS_DOWNLOAD", false);
        bundle.putSerializable("CLICK_MAP", this.f71630a);
        double dM80168a = C23326q.m80161a().m80168a(context);
        this.f71651o = dM80168a;
        this.f71649m = (int) (((double) i) * dM80168a);
        this.f71650n = (int) (((double) i2) * dM80168a);
        this.f71648l = (int) (((double) this.f71648l) * dM80168a);
        AbstractViewOnClickListenerC23142c abstractViewOnClickListenerC23142cM78869a = AbstractViewOnClickListenerC23142c.m78869a(context, bundle);
        this.f71656t = abstractViewOnClickListenerC23142cM78869a;
        addView(abstractViewOnClickListenerC23142cM78869a);
        if (bundle.getInt("TEMPLATE_ID") != 99001) {
            setBackgroundColor(-1);
        }
        this.f71653q = false;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public void mo78809a(String str, String str2, String str3, String str4, String str5, String str6, long j) {
        boolean z;
        String strM80097a;
        String str7;
        String str8;
        super.mo78809a(str, str2, str3, str4, str5, str6, j);
        TextView textView = (TextView) findViewById(920101);
        if (textView == null) {
            return;
        }
        String str9 = "";
        if (j > 0) {
            strM80097a = C23319j.m80097a(j);
            z = true;
        } else {
            z = false;
            strM80097a = "";
        }
        Object[] objArr = new Object[6];
        objArr[0] = str;
        objArr[1] = str2;
        objArr[2] = str3;
        if (TextUtils.isEmpty(str5)) {
            str7 = "";
        } else {
            str7 = "丨备案号:" + str5;
        }
        objArr[3] = str7;
        if (TextUtils.isEmpty(str6)) {
            str8 = "";
        } else {
            str8 = "丨适用年龄:" + str6;
        }
        objArr[4] = str8;
        if (z) {
            str9 = "丨应用大小:" + strM80097a;
        }
        objArr[5] = str9;
        textView.setText(new C23173e(String.format("应用名称:%s丨应用版本:%s丨开发者:%s%s%s%s丨权限丨隐私丨功能介绍", objArr)).m79167a(this.f71654r));
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    /* JADX INFO: renamed from: a */
    public boolean mo78813a(Bundle bundle) {
        this.f71652p = true;
        this.f71653q = this.f71656t.mo78859a(bundle);
        return true;
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public InterfaceC23412b getInterface() {
        return this.f71654r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m78827o();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            View viewFindViewById = findViewById(500104);
            if (viewFindViewById != null) {
                viewFindViewById.animate().cancel();
                AnimatorSet animatorSet = this.f71655s;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        m78827o();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.f71649m <= 0) {
            this.f71649m = (int) (this.f71651o * 320.0d);
        }
        if (this.f71650n <= 0) {
            this.f71650n = (int) (((double) this.f71649m) / 6.4d);
        }
        setMeasuredDimension(this.f71649m, this.f71650n);
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b, android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (i == 0) {
            m78827o();
        }
    }

    @Override // com.ubix.ssp.p1504ad.AbstractC23137b
    public void setInnerListener(InterfaceC23412b interfaceC23412b) {
        InterfaceC23411a interfaceC23411a = (InterfaceC23411a) interfaceC23412b;
        this.f71654r = interfaceC23411a;
        this.f71656t.setInnerListener(interfaceC23411a);
    }
}
