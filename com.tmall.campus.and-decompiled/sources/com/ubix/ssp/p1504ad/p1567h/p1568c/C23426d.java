package com.ubix.ssp.p1504ad.p1567h.p1568c;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubix.ssp.p1504ad.p1509e.C23170b;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.h.c.d */
/* JADX INFO: loaded from: classes7.dex */
public class C23426d extends AbstractViewOnClickListenerC23424b {

    /* JADX INFO: renamed from: v */
    int f73360v;

    /* JADX INFO: renamed from: w */
    int f73361w;

    /* JADX INFO: renamed from: x */
    private WindowManager f73362x;

    /* JADX INFO: renamed from: y */
    private boolean f73363y;

    public C23426d(Context context, Bundle bundle) {
        super(context, bundle);
        this.f73363y = false;
        this.f73360v = C23326q.m80161a().m80174h(getContext());
        this.f73361w = C23326q.m80161a().m80169c(getContext()) - C23312c.m80006e(getContext());
    }

    @Override // com.ubix.ssp.p1504ad.p1567h.p1568c.AbstractViewOnClickListenerC23424b
    /* JADX INFO: renamed from: a */
    public boolean mo80613a(int i) {
        return super.mo80613a(i);
    }

    @Override // com.ubix.ssp.p1504ad.p1567h.p1568c.AbstractViewOnClickListenerC23424b
    public int getAppInfoTop() {
        int top2;
        int i;
        View viewFindViewById = findViewById(920101);
        if (viewFindViewById == null || viewFindViewById.getVisibility() == 8) {
            top2 = this.f73361w;
            i = this.f73340j * 3;
        } else {
            top2 = viewFindViewById.getTop();
            i = this.f73340j * 2;
        }
        return top2 - i;
    }

    @Override // com.ubix.ssp.p1504ad.p1567h.p1568c.AbstractViewOnClickListenerC23424b
    public int getRealTemplateId() {
        return 6014;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        C23170b c23170b;
        int i5;
        int i6;
        int i7;
        int i8;
        int iM80163b;
        int appInfoTop;
        int i9;
        int i10;
        int iM80163b2;
        int iM80160a;
        int measuredWidth;
        int measuredWidth2;
        int iM80160a2;
        super.onLayout(z, i, i2, i3, i4);
        int i11 = this.f73331a;
        if (getResources().getConfiguration().orientation == 2) {
            i11 = this.f73332b;
        }
        int i12 = i11;
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            boolean z2 = true;
            switch (childAt.getId()) {
                case 400001:
                    int i14 = this.f73350t;
                    if (i14 != 1) {
                        if (i14 == 2) {
                            int iM80163b3 = this.f73360v - C23326q.m80163b(24.0f);
                            i6 = this.f73340j * 3;
                            i7 = iM80163b3 - i6;
                            i8 = this.f73360v - i6;
                            iM80163b = C23326q.m80163b(24.0f);
                        } else if (i14 == 3 || i14 == 4) {
                            int iM80163b4 = this.f73360v - C23326q.m80163b(40.0f);
                            appInfoTop = this.f73340j * 3;
                            i9 = iM80163b4 - appInfoTop;
                            i10 = this.f73360v - appInfoTop;
                            iM80163b2 = C23326q.m80163b(16.0f) + (this.f73340j * 3);
                        } else {
                            int i15 = this.f73360v;
                            int iMin = Math.min(i15, this.f73361w) / 16;
                            i6 = this.f73340j * 3;
                            i7 = i15 - (iMin + i6);
                            int i16 = this.f73360v;
                            i8 = i16 - i6;
                            iM80163b = Math.min(i16, this.f73361w) / 16;
                        }
                        childAt.layout(i7, i6, i8, iM80163b + (this.f73340j * 3));
                        break;
                    }
                    break;
                case 400002:
                    i9 = this.f73340j * 3;
                    appInfoTop = getAppInfoTop() - (i12 / 28);
                    i10 = (this.f73340j * 3) + (i12 / 12);
                    iM80163b2 = getAppInfoTop();
                    break;
                case 400003:
                    View viewFindViewById = findViewById(400002);
                    childAt.layout(viewFindViewById.getRight() + this.f73340j, viewFindViewById.getTop() + ((viewFindViewById.getHeight() - childAt.getMeasuredHeight()) / 2), viewFindViewById.getRight() + childAt.getMeasuredWidth() + this.f73340j, viewFindViewById.getTop() + ((viewFindViewById.getHeight() + childAt.getMeasuredHeight()) / 2));
                    continue;
                    break;
                case 400004:
                    int i17 = i3 - i;
                    int i18 = this.f73331a;
                    int i19 = i4 - i2;
                    int i20 = this.f73332b;
                    childAt.layout((i17 - i18) / 2, (i19 - i20) / 2, (int) (((double) ((i17 + i18) / 2)) + this.f73345o), (i19 + i20) / 2);
                    continue;
                    break;
                case 400005:
                    childAt.layout(0, 0, this.f73360v, this.f73361w);
                    continue;
                    break;
                case 400007:
                    int i21 = this.f73360v;
                    int iMin2 = (i21 - (Math.min(i21, this.f73361w) / 16)) - (this.f73340j * 3);
                    int appInfoTop2 = getAppInfoTop() - (Math.min(this.f73360v, this.f73361w) / 16);
                    int i22 = this.f73340j;
                    childAt.layout(iMin2, appInfoTop2 - i22, this.f73360v - (i22 * 3), getAppInfoTop() - this.f73340j);
                    continue;
                    break;
                case 400008:
                    childAt.setVisibility(0);
                    int i23 = i3 - i;
                    int i24 = this.f73331a;
                    int i25 = i4 - i2;
                    int i26 = this.f73332b;
                    childAt.layout((i23 - i24) / 2, (i25 - i26) / 2, (i23 + i24) / 2, (i25 + i26) / 2);
                    ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                    layoutParams.width = this.f73331a;
                    layoutParams.height = this.f73332b;
                    continue;
                    break;
                case 910100:
                case 910200:
                    int top2 = findViewById(400002) != null ? findViewById(400002).getTop() : i4;
                    if (findViewById(910301) != null) {
                        top2 = findViewById(910301).getTop();
                    } else {
                        z2 = false;
                    }
                    findViewById(400004);
                    int measuredHeight = top2 - childAt.getMeasuredHeight();
                    int i27 = (this.f73360v - this.f73331a) / 2;
                    if (getRealTemplateId() == 6003) {
                        measuredWidth2 = ((this.f73331a - childAt.getMeasuredWidth()) / 2) + i27;
                        iM80160a = measuredHeight - (z2 ? C23326q.m80160a(20.0f) : 0);
                        measuredWidth = i27 + ((this.f73331a + childAt.getMeasuredWidth()) / 2);
                        iM80160a2 = z2 ? C23326q.m80160a(20.0f) : 0;
                        childAt.layout(measuredWidth2, iM80160a, measuredWidth, top2 - iM80160a2);
                        continue;
                    } else {
                        int measuredWidth3 = ((this.f73331a - childAt.getMeasuredWidth()) / 2) + i27;
                        iM80160a = measuredHeight - (z2 ? C23326q.m80160a(40.0f) : 0);
                        measuredWidth = i27 + ((this.f73331a + childAt.getMeasuredWidth()) / 2);
                        if (z2) {
                            iM80160a2 = C23326q.m80160a(40.0f);
                            measuredWidth2 = measuredWidth3;
                            childAt.layout(measuredWidth2, iM80160a, measuredWidth, top2 - iM80160a2);
                            continue;
                        } else {
                            measuredWidth2 = measuredWidth3;
                            childAt.layout(measuredWidth2, iM80160a, measuredWidth, top2 - iM80160a2);
                            continue;
                        }
                    }
                    break;
                case 910301:
                    try {
                        int iMin3 = Math.min((int) (((double) this.f73360v) * 0.8d * 0.212d), (int) (((double) C23326q.m80161a().m80169c(getContext())) * 0.15d));
                        int i28 = (int) ((this.f73345o * 25.0d) / 2.0d);
                        if (this.f73363y) {
                            childAt.layout(((int) (((double) this.f73360v) * 0.3d)) - i28, (((getAppInfoTop() - (i12 / 20)) - 50) - iMin3) - i28, ((int) (((double) this.f73360v) * 0.7d)) + i28, ((getAppInfoTop() - (i12 / 20)) - 50) + i28);
                            c23170b = (C23170b) childAt;
                            i5 = (int) (((double) this.f73360v) * 0.4d);
                        } else {
                            childAt.layout(((int) (((double) this.f73360v) * 0.1d)) - i28, (((getAppInfoTop() - (i12 / 20)) - 50) - iMin3) - i28, ((int) (((double) this.f73360v) * 0.9d)) + i28, ((getAppInfoTop() - (i12 / 20)) - 50) + i28);
                            c23170b = (C23170b) childAt;
                            i5 = (int) (((double) this.f73360v) * 0.8d);
                        }
                        int i29 = i28 * 2;
                        c23170b.m79148a(i5 + i29, iMin3 + i29);
                        continue;
                    } catch (Exception e) {
                        try {
                            e.printStackTrace();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                    break;
                case 920101:
                    int i30 = this.f73340j * 3;
                    int measuredHeight2 = this.f73361w - childAt.getMeasuredHeight();
                    int i31 = this.f73340j * 3;
                    childAt.layout(i30, measuredHeight2 - i31, this.f73360v - i31, this.f73361w - i31);
                    childAt.getLayoutParams().width = this.f73360v - (this.f73340j * 6);
                    continue;
                    break;
                case 920301:
                    int i32 = this.f73340j * 3;
                    childAt.layout(i32, i32, C23326q.m80163b(20.0f) + (this.f73340j * 3), C23326q.m80163b(12.0f) + (this.f73340j * 3));
                    continue;
                    break;
                default:
                    break;
            }
            childAt.layout(i9, appInfoTop, i10, iM80163b2);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f73362x == null) {
            this.f73362x = (WindowManager) getContext().getSystemService(AtomString.ATOM_EXT_window);
        }
        int orientation = this.f73362x.getDefaultDisplay().getOrientation();
        m80620a(this.f73339i);
        if (orientation == 1 || orientation == 3) {
            this.f73363y = true;
        } else {
            this.f73363y = false;
        }
        this.f73360v = getWidth();
        this.f73361w = getHeight() - C23312c.m80006e(getContext());
    }
}
