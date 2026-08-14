package com.smartdigimkt.sdk.basead.p1406ui.component;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1372n2.InterfaceC18331m;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1445z1.AbstractC19292a;
import com.smartdigimkt.p1445z1.C19295d;
import com.smartdigimkt.p1445z1.C19298g;
import com.smartdigimkt.p1445z1.C19300i;
import com.smartdigimkt.sdk.basead.p1406ui.ScanningAnimButton;

/* JADX INFO: loaded from: classes6.dex */
public class CTAButtonLayout extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public int f69618a;

    /* JADX INFO: renamed from: b */
    public AbstractC19292a f69619b;

    public CTAButtonLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public int mo77818a(AbstractC18074c abstractC18074c, C18016a c18016a, boolean z) {
        String strValueOf = String.valueOf(c18016a.f66589b);
        strValueOf.getClass();
        if (strValueOf.equals("1")) {
            return (z || c18016a.f66605r.f66888f1 != 2) ? 1 : 3;
        }
        if (strValueOf.equals("3")) {
            return (TextUtils.equals("2", c18016a.f66605r.f66937w) || !AbstractC19080z.m77995e(abstractC18074c, c18016a)) ? c18016a.f66605r.f66888f1 == 2 ? 3 : 1 : (z || c18016a.f66605r.f66888f1 != 2) ? 1 : 3;
        }
        return 1;
    }

    public void activateSubCloseButton() {
        AbstractC19292a abstractC19292a = this.f69619b;
        if (abstractC19292a != null) {
            abstractC19292a.mo78399c(this);
        }
    }

    public void changeMajorButtonBackground(Drawable drawable) {
        AbstractC19292a abstractC19292a = this.f69619b;
        if (abstractC19292a != null) {
            abstractC19292a.m78398a(drawable);
        }
    }

    public void changeMinorButtonStyle() {
        AbstractC19292a abstractC19292a = this.f69619b;
        if (abstractC19292a != null) {
            abstractC19292a.mo78400a(this);
        }
    }

    public View getMajorCTAButtonView() {
        AbstractC19292a abstractC19292a = this.f69619b;
        return abstractC19292a != null ? abstractC19292a.f71113a : this;
    }

    public String getMajorCTAText() {
        ScanningAnimButton scanningAnimButton;
        AbstractC19292a abstractC19292a = this.f69619b;
        if (abstractC19292a != null && (scanningAnimButton = abstractC19292a.f71113a) != null) {
            scanningAnimButton.getText().toString();
        }
        return "";
    }

    public View getSubCloseView() {
        AbstractC19292a abstractC19292a;
        if (this.f69618a != 3 || (abstractC19292a = this.f69619b) == null) {
            return null;
        }
        return abstractC19292a.f71114b;
    }

    public void initSetting(AbstractC18074c abstractC18074c, C18016a c18016a, boolean z, InterfaceC18331m interfaceC18331m) {
        int iMo77818a = mo77818a(abstractC18074c, c18016a, z);
        int i = this.f69618a;
        if (iMo77818a != i) {
            if (i != 0) {
                removeAllViews();
            }
            this.f69618a = iMo77818a;
            AbstractC19292a c19298g = iMo77818a != 2 ? iMo77818a != 3 ? new C19298g() : new C19295d() : new C19300i();
            this.f69619b = c19298g;
            c19298g.mo78402b(this);
        }
        AbstractC19292a abstractC19292a = this.f69619b;
        if (abstractC19292a != null) {
            abstractC19292a.mo78401a(this, abstractC18074c, c18016a, z, interfaceC18331m);
        }
    }

    public boolean needInterceptCloseViewShow() {
        return this.f69618a == 3;
    }

    public void setMajorCTAText(String str) {
        ScanningAnimButton scanningAnimButton;
        AbstractC19292a abstractC19292a = this.f69619b;
        if (abstractC19292a == null || (scanningAnimButton = abstractC19292a.f71113a) == null) {
            return;
        }
        scanningAnimButton.setText(str);
    }

    public CTAButtonLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CTAButtonLayout(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setOrientation(0);
        this.f69618a = 0;
    }
}
