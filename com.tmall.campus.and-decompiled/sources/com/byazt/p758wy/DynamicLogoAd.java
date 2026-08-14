package com.byazt.p758wy;

import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.byazt.p265ar.C7047y;
import com.byazt.p395gq.C8046dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p777xt.C10839z;
import com.byazt.p823zt.C11201y;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 1350})
public class DynamicLogoAd extends DynamicBaseWidgetImp {
    public DynamicLogoAd(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        TextView textView = new TextView(context);
        this.f48222lg = textView;
        textView.setTag(Integer.valueOf(getClickArea()));
        addView(this.f48222lg, getWidgetLayoutParams());
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.InterfaceC10624dt
    /* JADX INFO: renamed from: y */
    public boolean mo51708y() {
        super.mo51708y();
        this.f48222lg.setTextAlignment(this.f48221l.m27190y());
        ((TextView) this.f48222lg).setTextColor(this.f48221l.m27160mj());
        ((TextView) this.f48222lg).setTextSize(this.f48221l.m27148i());
        if (C8046dt.m36050vf()) {
            ((TextView) this.f48222lg).setIncludeFontPadding(false);
            ((TextView) this.f48222lg).setTextSize(Math.min(((C11201y.m54951a(C8046dt.getContext(), this.f48230y) - this.f48221l.m27124a()) - this.f48221l.m27182vf()) - 0.5f, this.f48221l.m27148i()));
            ((TextView) this.f48222lg).setText("AD");
            return true;
        }
        if (m51715g()) {
            if (C10839z.m52967a()) {
                ((TextView) this.f48222lg).setText(C10839z.m52973vf());
                return true;
            }
            ((TextView) this.f48222lg).setText(C10839z.m52974vf(this.f48221l.f28595a));
            return true;
        }
        ((TextView) this.f48222lg).setText("广告");
        return true;
    }

    /* JADX INFO: renamed from: g */
    private boolean m51715g() {
        if (C8046dt.m36050vf()) {
            return false;
        }
        return (!TextUtils.isEmpty(this.f48221l.f28595a) && this.f48221l.f28595a.contains("adx:")) || C10839z.m52967a();
    }
}
