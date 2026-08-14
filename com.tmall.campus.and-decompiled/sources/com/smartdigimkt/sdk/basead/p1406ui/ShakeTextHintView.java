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
public class ShakeTextHintView extends BaseShakeView {

    /* JADX INFO: renamed from: m */
    public TextView f69403m;

    public ShakeTextHintView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView
    /* JADX INFO: renamed from: a */
    public void mo77777a() {
        setOrientation(0);
        setGravity(17);
        LayoutInflater.from(getContext()).inflate(getLayoutId(), (ViewGroup) this, true);
        int iM78321a = AbstractC19247k.m78321a(getContext(), 4.0f);
        setPadding(iM78321a, iM78321a, iM78321a, iM78321a);
        int iM78322a = AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_shake_text_hint_img", "id");
        int iM78322a2 = AbstractC19247k.m78322a(C19229g.m78213f().m78225d(), "myoffer_shake_text_hint_title", "id");
        this.f69138a = (ImageView) findViewById(iM78322a);
        this.f69403m = (TextView) findViewById(iM78322a2);
    }

    public int getLayoutId() {
        return AbstractC19247k.m78322a(getContext(), "myoffer_shake_text_hint", DinamicConstant.DEFAULT_TEMPLATE_TYPE);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseShakeView
    public void setShakeSetting(AbstractC18075d abstractC18075d, int i) {
        super.setShakeSetting(abstractC18075d, i);
        if (this.f69403m != null) {
            if (TextUtils.isEmpty(this.f69144g)) {
                this.f69403m.setText(AbstractC19080z.m77983a(getContext(), i));
            } else {
                this.f69403m.setText(this.f69144g);
            }
        }
    }

    public ShakeTextHintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ShakeTextHintView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @RequiresApi(api = 21)
    public ShakeTextHintView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
