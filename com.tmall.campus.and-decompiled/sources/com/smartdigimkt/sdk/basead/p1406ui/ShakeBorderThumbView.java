package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.RequiresApi;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class ShakeBorderThumbView extends BaseShakeView {

    /* JADX INFO: renamed from: m */
    public TextView f69397m;

    public ShakeBorderThumbView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView
    /* JADX INFO: renamed from: a */
    public void mo77777a() {
        setOrientation(0);
        setGravity(17);
        setClipToPadding(false);
        setBackgroundResource(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_bg_shake_border_thumb", "drawable"));
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        int iM78321a = AbstractC19247k.m78321a(getContext(), 10.0f);
        int iM78321a2 = AbstractC19247k.m78321a(getContext(), 10.0f);
        int iM78321a3 = AbstractC19247k.m78321a(getContext(), 6.0f);
        setPadding(iM78321a, iM78321a3, iM78321a2, iM78321a3);
        this.f69138a = (ImageView) findViewById(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_splash_shake_border_img", "id"));
        this.f69397m = (TextView) findViewById(AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_splash_shake_hint_text", "id"));
    }

    public int getLayoutId() {
        return AbstractC19247k.m78322a(getContext(), "myoffer_shake_border_thumb", DinamicConstant.DEFAULT_TEMPLATE_TYPE);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView
    public void setShakeSetting(AbstractC18075d abstractC18075d, int i) {
        super.setShakeSetting(abstractC18075d, i);
        if (this.f69397m != null) {
            if (TextUtils.isEmpty(this.f69146i)) {
                this.f69397m.setText(AbstractC19080z.m77983a(getContext(), i));
            } else {
                this.f69397m.setText(this.f69146i);
            }
        }
    }

    public ShakeBorderThumbView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ShakeBorderThumbView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public ShakeBorderThumbView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
