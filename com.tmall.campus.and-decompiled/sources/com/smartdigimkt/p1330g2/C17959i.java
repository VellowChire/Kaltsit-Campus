package com.smartdigimkt.p1330g2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.sdk.basead.p1406ui.GuideToClickView;
import java.util.HashMap;

/* JADX INFO: renamed from: com.smartdigimkt.g2.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C17959i extends AbstractC17955f {

    /* JADX INFO: renamed from: i */
    public GuideToClickView f66476i;

    /* JADX INFO: renamed from: j */
    public boolean f66477j = false;

    /* JADX INFO: renamed from: k */
    public boolean f66478k = false;

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76937a(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, ViewGroup viewGroup, RelativeLayout relativeLayout, View view, int i, InterfaceC17953e interfaceC17953e) {
        super.mo76937a(context, abstractC18074c, c18016a, viewGroup, relativeLayout, view, i, interfaceC17953e);
        GuideToClickView guideToClickView = new GuideToClickView(this.f66463a);
        this.f66476i = guideToClickView;
        guideToClickView.setOnClickListener(new ViewOnClickListenerC17958h(this));
    }

    @Override // com.smartdigimkt.p1330g2.AbstractC17955f
    /* JADX INFO: renamed from: a */
    public final void mo76936a(int i, HashMap map) {
        GuideToClickView guideToClickView;
        GuideToClickView guideToClickView2;
        GuideToClickView guideToClickView3;
        if (i == 103) {
            Object obj = map.get("key_has_endcard_improve");
            if ((obj != null && (obj instanceof Boolean) && ((Boolean) obj).booleanValue()) || this.f66467e != 1 || this.f66477j || !this.f66478k || (guideToClickView = this.f66476i) == null || this.f66468f == null) {
                return;
            }
            AbstractC19107d.m78052a(guideToClickView);
            this.f66468f.addView(this.f66476i, new RelativeLayout.LayoutParams(-1, -1));
            return;
        }
        if (i == 113) {
            this.f66477j = true;
            GuideToClickView guideToClickView4 = this.f66476i;
            if (guideToClickView4 != null) {
                guideToClickView4.setVisibility(8);
                return;
            }
            return;
        }
        if (i != 116) {
            switch (i) {
                case 106:
                    if (this.f66467e == 3 && AbstractC19080z.m77991b(this.f66464b) && this.f66468f != null && (guideToClickView3 = this.f66476i) != null) {
                        AbstractC19107d.m78052a(guideToClickView3);
                        this.f66468f.addView(this.f66476i, new RelativeLayout.LayoutParams(-1, -1));
                        break;
                    }
                    break;
                case 107:
                case 108:
                    this.f66478k = true;
                    break;
            }
            return;
        }
        if (this.f66467e != 3 || AbstractC19080z.m77991b(this.f66464b) || this.f66468f == null || (guideToClickView2 = this.f66476i) == null) {
            return;
        }
        AbstractC19107d.m78052a(guideToClickView2);
        this.f66468f.addView(this.f66476i, new RelativeLayout.LayoutParams(-1, -1));
    }
}
