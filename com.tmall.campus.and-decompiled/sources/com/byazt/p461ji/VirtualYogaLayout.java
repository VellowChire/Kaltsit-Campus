package com.byazt.p461ji;

import android.view.View;
import android.view.ViewGroup;
import com.byazt.p461ji.YogaLayout;
import com.byazt.p583pg.AbstractC9458fo;
import com.byazt.p583pg.AbstractC9469z;
import com.byazt.p583pg.InterfaceC9464mj;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 255, 2421})
public class VirtualYogaLayout extends ViewGroup {

    /* JADX INFO: renamed from: a */
    public final Map<View, AbstractC9458fo> f37504a;

    /* JADX INFO: renamed from: t */
    public final AbstractC9458fo f37505t;

    /* JADX INFO: renamed from: vf */
    public final List<View> f37506vf;

    public AbstractC9458fo getYogaNode() {
        return this.f37505t;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof VirtualYogaLayout) {
            VirtualYogaLayout virtualYogaLayout = (VirtualYogaLayout) view;
            virtualYogaLayout.m39046vf(this);
            AbstractC9458fo yogaNode = virtualYogaLayout.getYogaNode();
            AbstractC9458fo abstractC9458fo = this.f37505t;
            abstractC9458fo.mo26437vf(yogaNode, abstractC9458fo.mo26431vf());
            return;
        }
        AbstractC9458fo abstractC9458foM45162vf = AbstractC9469z.m45162vf();
        YogaLayout.m39050vf(new YogaLayout.C8525vf(layoutParams), abstractC9458foM45162vf, view);
        abstractC9458foM45162vf.mo26445vf(view);
        abstractC9458foM45162vf.mo26441vf((InterfaceC9464mj) new YogaLayout.C8524a());
        AbstractC9458fo abstractC9458fo2 = this.f37505t;
        abstractC9458fo2.mo26437vf(abstractC9458foM45162vf, abstractC9458fo2.mo26431vf());
        m39045vf(view, abstractC9458foM45162vf);
    }

    /* JADX INFO: renamed from: vf */
    public void m39045vf(View view, AbstractC9458fo abstractC9458fo) {
        this.f37506vf.add(view);
        this.f37504a.put(view, abstractC9458fo);
    }

    /* JADX INFO: renamed from: vf */
    public void m39046vf(ViewGroup viewGroup) {
        if (viewGroup instanceof VirtualYogaLayout) {
            for (View view : this.f37506vf) {
                ((VirtualYogaLayout) viewGroup).m39045vf(view, this.f37504a.get(view));
            }
        } else if (viewGroup instanceof YogaLayout) {
            for (View view2 : this.f37506vf) {
                ((YogaLayout) viewGroup).m39056vf(view2, this.f37504a.get(view2));
            }
        } else {
            throw new RuntimeException("VirtualYogaLayout cannot transfer children to ViewGroup of type " + viewGroup.getClass().getCanonicalName() + ".  Must either be a VirtualYogaLayout or a YogaLayout.");
        }
        this.f37506vf.clear();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        throw new RuntimeException("Attempting to layout a VirtualYogaLayout");
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new YogaLayout.C8525vf(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new YogaLayout.C8525vf(layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof YogaLayout.C8525vf;
    }
}
