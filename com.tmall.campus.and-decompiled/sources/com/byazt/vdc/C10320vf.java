package com.byazt.vdc;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.byazt.ivl.C8456i;
import com.byazt.p271az.C7088k;
import com.byazt.p391gm.LayoutVideoDetail;
import com.byazt.p440im.TTProgressBar;
import com.byazt.p465jp.InterfaceC8550a;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.byazt.p749wp.C10493dt;
import com.byazt.p749wp.C10494i;
import com.byazt.p749wp.C10498w;
import java.util.EnumSet;

/* JADX INFO: renamed from: com.byazt.vdc.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 715, 16})
public class C10320vf extends C10493dt {
    public C10320vf(Context context, ViewGroup viewGroup, C7088k c7088k, String str, boolean z, boolean z2, boolean z3) {
        super(context, viewGroup, c7088k, str, z, z2, z3);
    }

    @Override // com.byazt.p749wp.C10493dt
    /* JADX INFO: renamed from: vf */
    public C10498w mo50427vf(Context context, EnumSet<InterfaceC8550a.vf> enumSet) {
        View layoutVideoDetail;
        if (this.f32607l) {
            layoutVideoDetail = m50426vf(context);
        } else {
            layoutVideoDetail = new LayoutVideoDetail(context);
        }
        View view = layoutVideoDetail;
        if (view == null) {
            return null;
        }
        if (this.f32607l) {
            return new C10498w(context, view, true, enumSet, this.f32618w, this, m33199s(), null);
        }
        return new C10494i(context, view, true, enumSet, this.f32618w, this, false);
    }

    /* JADX INFO: renamed from: vf */
    private View m50426vf(final Context context) {
        Resources resources = context.getResources();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        relativeLayout.setId(2114387714);
        relativeLayout.setBackgroundColor(-16777216);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        ViewGroup.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        relativeLayout2.setId(2114387900);
        relativeLayout2.setBackgroundColor(0);
        relativeLayout2.setGravity(17);
        relativeLayout2.setLayoutParams(layoutParams);
        relativeLayout.addView(relativeLayout2);
        final TTProgressBar tTProgressBar = new TTProgressBar(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()));
        tTProgressBar.setId(2114387631);
        layoutParams2.addRule(13, -1);
        tTProgressBar.setLayoutParams(layoutParams2);
        C8819lg.m41043vf(context, "tt_normalscreen_loading", new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.vdc.vf.1
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                tTProgressBar.setIndeterminateDrawable(C8456i.m38669vf(context, new BitmapDrawable(context.getResources(), bitmap), 0, 360, 0.5f, 0.5f));
            }
        }, 320);
        relativeLayout2.addView(tTProgressBar);
        return relativeLayout;
    }
}
