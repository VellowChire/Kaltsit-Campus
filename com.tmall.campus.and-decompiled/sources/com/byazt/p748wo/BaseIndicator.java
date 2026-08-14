package com.byazt.p748wo;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.internal.view.SupportMenu;
import com.byazt.p661sr.C9998a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.mobile.auth.BuildConfig;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 856, BuildConfig.VERSION_CODE})
public abstract class BaseIndicator extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public int f47671a;

    /* JADX INFO: renamed from: dt */
    public List<View> f47672dt;

    /* JADX INFO: renamed from: fo */
    public float f47673fo;

    /* JADX INFO: renamed from: g */
    public int f47674g;

    /* JADX INFO: renamed from: i */
    public int f47675i;

    /* JADX INFO: renamed from: l */
    public String f47676l;

    /* JADX INFO: renamed from: mj */
    public int f47677mj;

    /* JADX INFO: renamed from: t */
    public int f47678t;

    /* JADX INFO: renamed from: vf */
    public Context f47679vf;

    /* JADX INFO: renamed from: w */
    public int f47680w;

    /* JADX INFO: renamed from: y */
    public boolean f47681y;

    /* JADX INFO: renamed from: z */
    public float f47682z;

    /* JADX INFO: renamed from: a */
    public abstract Drawable mo51094a(int i);

    public BaseIndicator(Context context) {
        super(context);
        this.f47675i = SupportMenu.CATEGORY_MASK;
        this.f47680w = -16776961;
        this.f47677mj = 5;
        this.f47671a = 40;
        this.f47678t = 20;
        this.f47676l = AtomString.ATOM_EXT_row;
        this.f47679vf = context;
        this.f47672dt = new ArrayList();
        setOrientation(0);
    }

    public void setIndicatorX(float f) {
        this.f47673fo = f;
    }

    public void setIndicatorY(float f) {
        this.f47682z = f;
    }

    public void setIndicatorDirection(String str) {
        this.f47676l = str;
        if (TextUtils.equals(str, AtomString.ATOM_EXT_column)) {
            setOrientation(1);
        } else {
            setOrientation(0);
        }
    }

    public void setIndicatorWidth(int i) {
        this.f47671a = i;
    }

    public void setIndicatorHeight(int i) {
        this.f47678t = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m51098vf(int i, int i2) {
        Iterator<View> it = this.f47672dt.iterator();
        while (it.hasNext()) {
            it.next().setBackground(mo51094a(this.f47680w));
        }
        if (i < 0 || i >= this.f47672dt.size()) {
            i = 0;
        }
        if (this.f47672dt.size() > 0) {
            this.f47672dt.get(i).setBackground(mo51094a(this.f47675i));
            this.f47674g = i2;
        }
    }

    public int getSize() {
        return this.f47672dt.size();
    }

    /* JADX INFO: renamed from: vf */
    public void m51096vf() {
        post(new Runnable() { // from class: com.byazt.wo.BaseIndicator.1
            @Override // java.lang.Runnable
            public void run() {
                BaseIndicator.this.m51092t();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public void m51092t() {
        FrameLayout frameLayout = (FrameLayout) getParent();
        if (frameLayout == null) {
            return;
        }
        float width = frameLayout.getWidth();
        float height = frameLayout.getHeight();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getLayoutParams();
        float width2 = getWidth();
        layoutParams.topMargin = (int) (((int) ((height * r5) / 100.0f)) - ((getHeight() * this.f47682z) / 100.0f));
        layoutParams.leftMargin = (int) (((int) ((width * r0) / 100.0f)) - ((width2 * this.f47673fo) / 100.0f));
        setLayoutParams(layoutParams);
    }

    public void setSelectedColor(int i) {
        this.f47675i = i;
    }

    public void setLoop(boolean z) {
        this.f47681y = z;
    }

    public void setUnSelectedColor(int i) {
        this.f47680w = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m51097vf(int i) {
        if (this instanceof DotIndicator) {
            this.f47678t = this.f47671a;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f47671a, this.f47678t);
        if (getOrientation() == 1) {
            int i2 = this.f47677mj;
            layoutParams.topMargin = i2;
            layoutParams.bottomMargin = i2;
        } else {
            int i3 = this.f47677mj;
            layoutParams.leftMargin = i3;
            layoutParams.rightMargin = i3;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.f47671a, this.f47678t);
        if (getOrientation() == 1) {
            int i4 = this.f47677mj;
            layoutParams2.topMargin = i4;
            layoutParams2.bottomMargin = i4;
        } else {
            int i5 = this.f47677mj;
            layoutParams2.leftMargin = i5;
            layoutParams2.rightMargin = i5;
        }
        int iM48293vf = C9998a.m48293vf(this.f47681y, this.f47674g, this.f47672dt.size());
        int iM48293vf2 = C9998a.m48293vf(this.f47681y, i, this.f47672dt.size());
        if (this.f47672dt.size() == 0) {
            iM48293vf2 = 0;
        }
        if (!this.f47672dt.isEmpty() && C9998a.m48294vf(iM48293vf, this.f47672dt) && C9998a.m48294vf(iM48293vf2, this.f47672dt)) {
            this.f47672dt.get(iM48293vf).setBackground(mo51094a(this.f47680w));
            this.f47672dt.get(iM48293vf).setLayoutParams(layoutParams2);
            this.f47672dt.get(iM48293vf2).setBackground(mo51094a(this.f47675i));
            this.f47672dt.get(iM48293vf2).setLayoutParams(layoutParams);
            this.f47674g = i;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m51095a() {
        View view = new View(getContext());
        view.setClickable(false);
        if (this instanceof DotIndicator) {
            this.f47678t = this.f47671a;
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.f47671a, this.f47678t);
        if (getOrientation() == 1) {
            int i = this.f47677mj;
            layoutParams.topMargin = i;
            layoutParams.bottomMargin = i;
        } else {
            int i2 = this.f47677mj;
            layoutParams.leftMargin = i2;
            layoutParams.rightMargin = i2;
        }
        addView(view, layoutParams);
        view.setBackground(mo51094a(this.f47680w));
        this.f47672dt.add(view);
    }
}
