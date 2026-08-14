package com.ubix.ssp.p1504ad.p1567h.p1568c;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubix.ssp.p1504ad.p1509e.C23170b;
import com.ubix.ssp.p1504ad.p1509e.C23172d;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23312c;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23326q;

/* JADX INFO: renamed from: com.ubix.ssp.ad.h.c.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23423a extends AbstractViewOnClickListenerC23424b {

    /* JADX INFO: renamed from: v */
    int f73328v;

    /* JADX INFO: renamed from: w */
    int f73329w;

    /* JADX INFO: renamed from: x */
    WindowManager f73330x;

    public C23423a(Context context, Bundle bundle) {
        super(context, bundle);
        this.f73328v = C23326q.m80161a().m80174h(getContext());
        this.f73329w = C23326q.m80161a().m80169c(getContext()) - C23312c.m80006e(getContext());
    }

    @Override // com.ubix.ssp.p1504ad.p1567h.p1568c.AbstractViewOnClickListenerC23424b
    /* JADX INFO: renamed from: a */
    public boolean mo80613a(int i) {
        return super.mo80613a(i);
    }

    @Override // com.ubix.ssp.p1504ad.p1567h.p1568c.AbstractViewOnClickListenerC23424b
    public int getRealTemplateId() {
        return 6001;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01fc A[PHI: r8 r9 r10
  0x01fc: PHI (r8v28 int) = (r8v27 int), (r8v30 int) binds: [B:50:0x01f5, B:43:0x01d1] A[DONT_GENERATE, DONT_INLINE]
  0x01fc: PHI (r9v32 int) = (r9v31 int), (r9v34 int) binds: [B:50:0x01f5, B:43:0x01d1] A[DONT_GENERATE, DONT_INLINE]
  0x01fc: PHI (r10v25 int) = (r10v24 int), (r10v30 int) binds: [B:50:0x01f5, B:43:0x01d1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int right;
        int top2;
        int right2;
        int top3;
        int iMin;
        boolean z2;
        int measuredWidth;
        int iM80160a;
        int measuredWidth2;
        int iM80160a2;
        super.onLayout(z, i, i2, i3, i4);
        int i5 = this.f73331a;
        if (getResources().getConfiguration().orientation == 2) {
            i5 = this.f73332b;
        }
        int i6 = i5;
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            int id = childAt.getId();
            switch (id) {
                case 400001:
                    right = findViewById(400004).getRight() - ((Math.min(this.f73328v, this.f73329w) / 16) + (this.f73340j * 3));
                    top2 = findViewById(400004).getTop() + (this.f73340j * 3);
                    right2 = findViewById(400004).getRight() - (this.f73340j * 3);
                    top3 = findViewById(400004).getTop();
                    iMin = Math.min(this.f73328v, this.f73329w) / 16;
                    break;
                case 400002:
                    childAt.layout(findViewById(400004).getLeft() + (this.f73340j * 3), getAppInfoTop() - (i6 / 28), findViewById(400004).getLeft() + (this.f73340j * 3) + (i6 / 12), getAppInfoTop());
                    continue;
                    break;
                case 400003:
                    View viewFindViewById = findViewById(400002);
                    childAt.layout(viewFindViewById.getRight() + this.f73340j, viewFindViewById.getTop() + ((viewFindViewById.getHeight() - childAt.getMeasuredHeight()) / 2), viewFindViewById.getRight() + childAt.getMeasuredWidth() + this.f73340j, viewFindViewById.getTop() + ((viewFindViewById.getHeight() + childAt.getMeasuredHeight()) / 2));
                    continue;
                    break;
                case 400004:
                    int i8 = this.f73328v;
                    int i9 = this.f73331a;
                    int i10 = this.f73329w;
                    int i11 = this.f73332b;
                    childAt.layout((i8 - i9) / 2, (i10 - i11) / 2, (i8 + i9) / 2, (i10 + i11) / 2);
                    continue;
                    break;
                case 400005:
                    childAt.layout(0, 0, this.f73328v, this.f73329w);
                    continue;
                    break;
                default:
                    switch (id) {
                        case 910100:
                        case 910200:
                            int top4 = findViewById(400002) != null ? findViewById(400002).getTop() : i4;
                            if (findViewById(910301) != null) {
                                top4 = findViewById(910301).getTop();
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (findViewById(400004) != null) {
                                findViewById(400004).getBottom();
                            }
                            int measuredHeight = top4 - childAt.getMeasuredHeight();
                            int i12 = (this.f73328v - this.f73331a) / 2;
                            if (getRealTemplateId() == 6003) {
                                measuredWidth = ((this.f73331a - childAt.getMeasuredWidth()) / 2) + i12;
                                iM80160a = measuredHeight - (z2 ? C23326q.m80160a(20.0f) : 0);
                                measuredWidth2 = i12 + ((this.f73331a + childAt.getMeasuredWidth()) / 2);
                                iM80160a2 = z2 ? C23326q.m80160a(20.0f) : 0;
                                childAt.layout(measuredWidth, iM80160a, measuredWidth2, top4 - iM80160a2);
                                continue;
                            } else {
                                measuredWidth = ((this.f73331a - childAt.getMeasuredWidth()) / 2) + i12;
                                iM80160a = measuredHeight - (z2 ? C23326q.m80160a(40.0f) : 0);
                                measuredWidth2 = i12 + ((this.f73331a + childAt.getMeasuredWidth()) / 2);
                                if (z2) {
                                    iM80160a2 = C23326q.m80160a(40.0f);
                                }
                                childAt.layout(measuredWidth, iM80160a, measuredWidth2, top4 - iM80160a2);
                                continue;
                            }
                        case 910301:
                            try {
                                int i13 = (int) ((this.f73345o * 25.0d) / 2.0d);
                                int i14 = this.f73331a;
                                int i15 = this.f73340j;
                                int i16 = (int) (((double) (i14 - (i15 * 6))) * 0.212d);
                                childAt.layout((((this.f73328v - i14) / 2) + (i15 * 3)) - i13, (((getAppInfoTop() - (i6 / 20)) - 50) - i16) - i13, (((this.f73328v + this.f73331a) / 2) - (this.f73340j * 3)) + i13, ((getAppInfoTop() - (i6 / 20)) - 50) + i13);
                                int i17 = i13 * 2;
                                ((C23170b) childAt).m79148a((this.f73331a - (this.f73340j * 6)) + i17, i16 + i17);
                                continue;
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                            break;
                        case 910401:
                            View viewFindViewById2 = findViewById(920101);
                            int i18 = (int) ((this.f73345o * 25.0d) / 2.0d);
                            int i19 = (int) (((double) (this.f73331a - (this.f73340j * 6))) * 0.212d);
                            int height = viewFindViewById2 != null ? viewFindViewById2.getHeight() : 0;
                            int i20 = this.f73328v;
                            int i21 = this.f73331a;
                            int i22 = (this.f73329w + this.f73334d) / 2;
                            double d = ((double) (height + (i6 / 20) + 50 + (i18 * 2) + i19)) * 1.6d;
                            childAt.layout((i20 - i21) / 2, (int) (((double) i22) - d), (i20 + i21) / 2, i22);
                            ((C23172d) childAt).m79158a(this.f73331a, (int) d);
                            continue;
                            break;
                        case 920101:
                            childAt.layout(findViewById(400004).getLeft() + (this.f73340j * 3), (findViewById(400004).getBottom() - childAt.getMeasuredHeight()) - (this.f73340j * 3), findViewById(400004).getRight() - (this.f73340j * 3), findViewById(400004).getBottom() - (this.f73340j * 3));
                            childAt.getLayoutParams().width = this.f73331a - (this.f73340j * 6);
                            continue;
                            break;
                        case 920301:
                            right = findViewById(400004).getLeft() + (this.f73340j * 3);
                            top2 = findViewById(400004).getTop() + (this.f73340j * 3);
                            right2 = findViewById(400004).getLeft() + C23326q.m80163b(20.0f) + (this.f73340j * 3);
                            top3 = findViewById(400004).getTop();
                            iMin = C23326q.m80163b(12.0f);
                            break;
                        default:
                            break;
                    }
                    break;
            }
            childAt.layout(right, top2, right2, top3 + iMin + (this.f73340j * 3));
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iM80173g;
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f73330x == null) {
            this.f73330x = (WindowManager) getContext().getSystemService(AtomString.ATOM_EXT_window);
        }
        int orientation = this.f73330x.getDefaultDisplay().getOrientation();
        m80620a(this.f73339i);
        if (orientation == 1 || orientation == 3) {
            this.f73328v = C23326q.m80161a().m80172f(getContext());
            iM80173g = C23326q.m80161a().m80173g(getContext());
        } else {
            this.f73328v = C23326q.m80161a().m80174h(getContext());
            iM80173g = C23326q.m80161a().m80169c(getContext());
        }
        this.f73329w = iM80173g - C23312c.m80006e(getContext());
    }
}
