package com.ubix.ssp.p1504ad.p1567h.p1568c;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubix.ssp.p1504ad.p1509e.C23170b;
import com.ubix.ssp.p1504ad.p1509e.C23172d;
import com.ubix.ssp.p1504ad.p1509e.p1515o.p1516a.C23200e;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.h.c.c */
/* JADX INFO: loaded from: classes7.dex */
public class C23425c extends AbstractViewOnClickListenerC23424b {

    /* JADX INFO: renamed from: v */
    int f73355v;

    /* JADX INFO: renamed from: w */
    int f73356w;

    /* JADX INFO: renamed from: x */
    int f73357x;

    /* JADX INFO: renamed from: y */
    private WindowManager f73358y;

    /* JADX INFO: renamed from: z */
    private boolean f73359z;

    public C23425c(Context context, Bundle bundle) {
        super(context, bundle);
        this.f73359z = false;
        this.f73357x = C23312c.m80006e(getContext());
        this.f73355v = C23326q.m80161a().m80174h(getContext().getApplicationContext());
        this.f73356w = C23326q.m80161a().m80169c(getContext().getApplicationContext()) - this.f73357x;
        this.f73348r = bundle.getInt("RENDER_MODE", 0);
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
            top2 = this.f73356w;
            i = this.f73340j * 3;
        } else {
            top2 = viewFindViewById.getTop();
            i = this.f73340j * 2;
        }
        return top2 - i;
    }

    @Override // com.ubix.ssp.p1504ad.p1567h.p1568c.AbstractViewOnClickListenerC23424b
    public int getRealTemplateId() {
        return 6004;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int appInfoTop;
        int i7;
        int i8;
        int iM80163b;
        C23200e c23200e;
        ImageView.ScaleType scaleType;
        C23170b c23170b;
        double d;
        int iM80160a;
        int measuredWidth;
        int measuredWidth2;
        int iM80160a2;
        double d2;
        double d3;
        double d4;
        int i9;
        C23172d c23172d;
        double d5;
        double d6;
        super.onLayout(z, i, i2, i3, i4);
        int i10 = this.f73331a;
        if (getResources().getConfiguration().orientation == 2) {
            i10 = this.f73332b;
        }
        int i11 = i10;
        int i12 = 0;
        int i13 = 0;
        while (i13 < getChildCount()) {
            View childAt = getChildAt(i13);
            int id = childAt.getId();
            boolean z2 = true;
            switch (id) {
                case 400001:
                    i5 = i12;
                    i6 = i13;
                    int i14 = this.f73350t;
                    if (i14 != 1) {
                        if (i14 == 2) {
                            int iM80163b2 = this.f73355v - C23326q.m80163b(24.0f);
                            int i15 = this.f73340j * 3;
                            childAt.layout(iM80163b2 - i15, i15, this.f73355v - i15, C23326q.m80163b(24.0f) + (this.f73340j * 3));
                        } else if (i14 == 3 || i14 == 4) {
                            int iM80163b3 = this.f73355v - C23326q.m80163b(40.0f);
                            appInfoTop = this.f73340j * 3;
                            i7 = iM80163b3 - appInfoTop;
                            i8 = this.f73355v - appInfoTop;
                            iM80163b = C23326q.m80163b(16.0f) + (this.f73340j * 3);
                        } else {
                            int i16 = this.f73355v;
                            int i17 = i3 - i;
                            int i18 = i4 - i2;
                            int iMin = Math.min(i17, i18 - this.f73357x) / 16;
                            int i19 = this.f73340j * 3;
                            childAt.layout(i16 - (iMin + i19), i19, this.f73355v - i19, (Math.min(i17, i18 - this.f73357x) / 16) + (this.f73340j * 3));
                        }
                        break;
                    }
                    i13 = i6 + 1;
                    i12 = i5;
                    break;
                case 400002:
                    i5 = i12;
                    i6 = i13;
                    i7 = this.f73340j * 3;
                    appInfoTop = getAppInfoTop() - (i11 / 28);
                    i8 = (this.f73340j * 3) + (i11 / 12);
                    iM80163b = getAppInfoTop();
                    break;
                case 400003:
                    i5 = i12;
                    i6 = i13;
                    View viewFindViewById = findViewById(400002);
                    childAt.layout(viewFindViewById.getRight() + this.f73340j, viewFindViewById.getTop() + ((viewFindViewById.getHeight() - childAt.getMeasuredHeight()) / 2), viewFindViewById.getRight() + childAt.getMeasuredWidth() + this.f73340j, viewFindViewById.getTop() + ((viewFindViewById.getHeight() + childAt.getMeasuredHeight()) / 2));
                    continue;
                    i13 = i6 + 1;
                    i12 = i5;
                    break;
                case 400004:
                    i5 = i12;
                    i6 = i13;
                    int i20 = this.f73348r;
                    if (i20 == 1) {
                        childAt.layout(i5, i5, i3, i4 - this.f73357x);
                        c23200e = (C23200e) childAt;
                        scaleType = ImageView.ScaleType.FIT_CENTER;
                    } else {
                        childAt.layout(i5, i5, i3, i4);
                        c23200e = (C23200e) childAt;
                        scaleType = i20 == 2 ? ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_XY;
                    }
                    c23200e.setScaleType(scaleType);
                    continue;
                    i13 = i6 + 1;
                    i12 = i5;
                    break;
                case 400005:
                    i6 = i13;
                    i5 = 0;
                    childAt.layout(0, 0, i3 - i, (i4 - i2) - this.f73357x);
                    continue;
                    i13 = i6 + 1;
                    i12 = i5;
                    break;
                default:
                    switch (id) {
                        case 910100:
                        case 910200:
                            i6 = i13;
                            int top2 = findViewById(400002) != null ? findViewById(400002).getTop() : i4;
                            if (findViewById(910301) != null) {
                                top2 = findViewById(910301).getTop();
                            } else {
                                z2 = false;
                            }
                            findViewById(400004);
                            int measuredHeight = top2 - childAt.getMeasuredHeight();
                            int i21 = (this.f73355v - this.f73331a) / 2;
                            if (getRealTemplateId() != 6003) {
                                int measuredWidth3 = ((this.f73331a - childAt.getMeasuredWidth()) / 2) + i21;
                                iM80160a = measuredHeight - (z2 ? C23326q.m80160a(40.0f) : 0);
                                measuredWidth = i21 + ((this.f73331a + childAt.getMeasuredWidth()) / 2);
                                if (!z2) {
                                    measuredWidth2 = measuredWidth3;
                                    childAt.layout(measuredWidth2, iM80160a, measuredWidth, top2 - iM80160a2);
                                    i5 = 0;
                                } else {
                                    iM80160a2 = C23326q.m80160a(40.0f);
                                    measuredWidth2 = measuredWidth3;
                                    childAt.layout(measuredWidth2, iM80160a, measuredWidth, top2 - iM80160a2);
                                    i5 = 0;
                                }
                            } else {
                                measuredWidth2 = ((this.f73331a - childAt.getMeasuredWidth()) / 2) + i21;
                                iM80160a = measuredHeight - (z2 ? C23326q.m80160a(20.0f) : 0);
                                measuredWidth = i21 + ((this.f73331a + childAt.getMeasuredWidth()) / 2);
                                iM80160a2 = z2 ? C23326q.m80160a(20.0f) : 0;
                                childAt.layout(measuredWidth2, iM80160a, measuredWidth, top2 - iM80160a2);
                                i5 = 0;
                            }
                            break;
                        case 910301:
                            try {
                                int iMin2 = Math.min((int) (((double) this.f73355v) * 0.8d * 0.212d), (int) (((double) C23326q.m80161a().m80169c(getContext())) * 0.15d));
                                int i22 = (int) ((this.f73345o * 25.0d) / 2.0d);
                                if (this.f73359z) {
                                    i6 = i13;
                                    try {
                                        childAt.layout(((int) (((double) this.f73355v) * 0.3d)) - i22, ((getAppInfoTop() - (i11 / 20)) - iMin2) - i22, ((int) (((double) this.f73355v) * 0.7d)) + i22, (getAppInfoTop() - (i11 / 20)) + i22);
                                        c23170b = (C23170b) childAt;
                                        d = ((double) this.f73355v) * 0.4d;
                                    } catch (Exception e) {
                                        e = e;
                                        e.printStackTrace();
                                    }
                                } else {
                                    i6 = i13;
                                    childAt.layout(((int) (((double) this.f73355v) * 0.1d)) - i22, ((getAppInfoTop() - (i11 / 20)) - iMin2) - i22, ((int) (((double) this.f73355v) * 0.9d)) + i22, (getAppInfoTop() - (i11 / 20)) + i22);
                                    c23170b = (C23170b) childAt;
                                    d = ((double) this.f73355v) * 0.8d;
                                }
                                int i23 = i22 * 2;
                                c23170b.m79148a(((int) d) + i23, iMin2 + i23);
                            } catch (Exception e2) {
                                e = e2;
                                i6 = i13;
                            }
                            i5 = 0;
                            break;
                        case 910401:
                            View viewFindViewById2 = findViewById(920101);
                            int height = viewFindViewById2 != null ? viewFindViewById2.getHeight() : i12;
                            if (C23312c.m80016h(getContext())) {
                                if (this.f73359z) {
                                    d5 = height;
                                    d6 = ((double) i4) * 0.5d;
                                } else {
                                    d5 = height;
                                    d6 = ((double) i4) * 0.4d;
                                }
                                childAt.layout(i12, i4 - ((int) (d5 + d6)), i3, i4);
                                c23172d = (C23172d) childAt;
                                i9 = (int) d6;
                            } else {
                                if (this.f73359z) {
                                    d2 = height;
                                    d3 = i4;
                                    d4 = 0.65d;
                                } else {
                                    d2 = height;
                                    d3 = i4;
                                    d4 = 0.45d;
                                }
                                i9 = (int) (d2 + (d3 * d4));
                                childAt.layout(i12, i4 - i9, i3, i4);
                                c23172d = (C23172d) childAt;
                            }
                            c23172d.m79158a(i3, i9);
                            i5 = i12;
                            i6 = i13;
                            continue;
                        case 920101:
                            int i24 = this.f73340j * 3;
                            int i25 = i4 - i2;
                            int measuredHeight2 = (i25 - this.f73357x) - childAt.getMeasuredHeight();
                            int i26 = this.f73340j * 3;
                            childAt.layout(i24, measuredHeight2 - i26, this.f73355v - i26, (i25 - this.f73357x) - i26);
                            childAt.getLayoutParams().width = this.f73355v - (this.f73340j * 6);
                            i5 = i12;
                            i6 = i13;
                            continue;
                        case 920301:
                            int i27 = this.f73340j * 3;
                            childAt.layout(i27, i27, C23326q.m80163b(20.0f) + (this.f73340j * 3), C23326q.m80163b(12.0f) + (this.f73340j * 3));
                            i5 = i12;
                            i6 = i13;
                            continue;
                        default:
                            i5 = i12;
                            i6 = i13;
                            continue;
                    }
                    i13 = i6 + 1;
                    i12 = i5;
                    break;
            }
            childAt.layout(i7, appInfoTop, i8, iM80163b);
            i13 = i6 + 1;
            i12 = i5;
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f73358y == null) {
            this.f73358y = (WindowManager) getContext().getSystemService(AtomString.ATOM_EXT_window);
        }
        int orientation = this.f73358y.getDefaultDisplay().getOrientation();
        m80620a(this.f73339i);
        if (orientation == 1 || orientation == 3) {
            this.f73359z = true;
        } else {
            this.f73359z = false;
        }
        this.f73355v = getWidth();
        this.f73356w = getHeight() - C23312c.m80006e(getContext());
    }
}
