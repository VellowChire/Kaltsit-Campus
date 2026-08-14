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

/* JADX INFO: renamed from: com.ubix.ssp.ad.h.c.g */
/* JADX INFO: loaded from: classes7.dex */
public class C23429g extends AbstractViewOnClickListenerC23424b {

    /* JADX INFO: renamed from: v */
    int f73374v;

    /* JADX INFO: renamed from: w */
    int f73375w;

    /* JADX INFO: renamed from: x */
    WindowManager f73376x;

    /* JADX INFO: renamed from: y */
    int f73377y;

    public C23429g(Context context, Bundle bundle) {
        super(context, bundle);
        this.f73377y = 6012;
        this.f73377y = bundle.getInt("TEMPLATE_ID");
        this.f73374v = C23326q.m80161a().m80174h(getContext());
        this.f73375w = C23326q.m80161a().m80169c(getContext()) - C23312c.m80006e(getContext());
    }

    @Override // com.ubix.ssp.p1504ad.p1567h.p1568c.AbstractViewOnClickListenerC23424b
    /* JADX INFO: renamed from: a */
    public boolean mo80613a(int i) {
        return super.mo80613a(i);
    }

    @Override // com.ubix.ssp.p1504ad.p1567h.p1568c.AbstractViewOnClickListenerC23424b
    public int getRealTemplateId() {
        return 6012;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0180 A[PHI: r3 r4 r5 r6
  0x0180: PHI (r3v44 float) = (r3v43 float), (r3v0 float) binds: [B:42:0x01a3, B:35:0x017e] A[DONT_GENERATE, DONT_INLINE]
  0x0180: PHI (r4v35 int) = (r4v32 int), (r4v36 int) binds: [B:42:0x01a3, B:35:0x017e] A[DONT_GENERATE, DONT_INLINE]
  0x0180: PHI (r5v28 int) = (r5v25 int), (r5v29 int) binds: [B:42:0x01a3, B:35:0x017e] A[DONT_GENERATE, DONT_INLINE]
  0x0180: PHI (r6v18 int) = (r6v15 int), (r6v22 int) binds: [B:42:0x01a3, B:35:0x017e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a6 A[PHI: r4 r5 r6
  0x01a6: PHI (r4v33 int) = (r4v32 int), (r4v36 int) binds: [B:42:0x01a3, B:35:0x017e] A[DONT_GENERATE, DONT_INLINE]
  0x01a6: PHI (r5v26 int) = (r5v25 int), (r5v29 int) binds: [B:42:0x01a3, B:35:0x017e] A[DONT_GENERATE, DONT_INLINE]
  0x01a6: PHI (r6v16 int) = (r6v15 int), (r6v22 int) binds: [B:42:0x01a3, B:35:0x017e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int right;
        int top2;
        int right2;
        int top3;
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
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt = getChildAt(i6);
            float f = 20.0f;
            switch (childAt.getId()) {
                case 400001:
                    right = findViewById(400004).getRight() - ((Math.min(this.f73374v, this.f73375w) / 16) + (this.f73340j * 3));
                    top2 = findViewById(400004).getTop() + (this.f73340j * 3);
                    right2 = findViewById(400004).getRight() - (this.f73340j * 3);
                    top3 = findViewById(400004).getTop() + (Math.min(this.f73374v, this.f73375w) / 16) + (this.f73340j * 3);
                    childAt.layout(right, top2, right2, top3);
                    break;
                case 400002:
                    right = findViewById(400004).getLeft() + (this.f73340j * 3);
                    top2 = getAppInfoTop() - (i5 / 28);
                    right2 = findViewById(400004).getLeft() + (this.f73340j * 3) + (i5 / 12);
                    top3 = getAppInfoTop();
                    childAt.layout(right, top2, right2, top3);
                    break;
                case 400003:
                    View viewFindViewById = findViewById(400002);
                    childAt.layout(viewFindViewById.getRight() + this.f73340j, viewFindViewById.getTop() + ((viewFindViewById.getHeight() - childAt.getMeasuredHeight()) / 2), viewFindViewById.getRight() + childAt.getMeasuredWidth() + this.f73340j, viewFindViewById.getTop() + ((viewFindViewById.getHeight() + childAt.getMeasuredHeight()) / 2));
                    break;
                case 400004:
                    int i7 = this.f73374v;
                    int i8 = this.f73331a;
                    int i9 = this.f73375w;
                    int i10 = this.f73332b;
                    childAt.layout((i7 - i8) / 2, (i9 - i10) / 2, (i7 + i8) / 2, (i9 + i10) / 2);
                    break;
                case 400005:
                    childAt.layout(0, 0, this.f73374v, this.f73375w);
                    break;
                case 400007:
                    int i11 = this.f73374v;
                    int iMin = (((this.f73331a + i11) / 2) - (Math.min(i11, this.f73375w) / 16)) - (this.f73340j * 3);
                    int appInfoTop = getAppInfoTop() - (Math.min(this.f73374v, this.f73375w) / 16);
                    int i12 = this.f73340j;
                    childAt.layout(iMin, appInfoTop - i12, ((this.f73374v + this.f73331a) / 2) - (i12 * 3), getAppInfoTop() - this.f73340j);
                    break;
                case 400008:
                    childAt.setVisibility(0);
                    int i72 = this.f73374v;
                    int i82 = this.f73331a;
                    int i92 = this.f73375w;
                    int i102 = this.f73332b;
                    childAt.layout((i72 - i82) / 2, (i92 - i102) / 2, (i72 + i82) / 2, (i92 + i102) / 2);
                    break;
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
                    int i13 = (this.f73374v - this.f73331a) / 2;
                    if (getRealTemplateId() == 6003) {
                        measuredWidth = ((this.f73331a - childAt.getMeasuredWidth()) / 2) + i13;
                        iM80160a = measuredHeight - (z2 ? C23326q.m80160a(20.0f) : 0);
                        measuredWidth2 = i13 + ((this.f73331a + childAt.getMeasuredWidth()) / 2);
                        iM80160a2 = z2 ? C23326q.m80160a(f) : 0;
                    } else {
                        measuredWidth = i13 + ((this.f73331a - childAt.getMeasuredWidth()) / 2);
                        f = 40.0f;
                        iM80160a = measuredHeight - (z2 ? C23326q.m80160a(40.0f) : 0);
                        measuredWidth2 = i13 + ((this.f73331a + childAt.getMeasuredWidth()) / 2);
                        if (z2) {
                        }
                    }
                    childAt.layout(measuredWidth, iM80160a, measuredWidth2, top4 - iM80160a2);
                    break;
                case 910301:
                    try {
                        int i14 = (int) ((this.f73345o * 25.0d) / 2.0d);
                        int i15 = this.f73331a;
                        int i16 = this.f73340j;
                        int i17 = (int) (((double) (i15 - (i16 * 6))) * 0.212d);
                        childAt.layout((((this.f73374v - i15) / 2) + (i16 * 3)) - i14, (((getAppInfoTop() - (i5 / 20)) - 50) - i17) - i14, (((this.f73374v + this.f73331a) / 2) - (this.f73340j * 3)) + i14, ((getAppInfoTop() - (i5 / 20)) - 50) + i14);
                        int i18 = i14 * 2;
                        ((C23170b) childAt).m79148a((this.f73331a - (this.f73340j * 6)) + i18, i17 + i18);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    break;
                case 920101:
                    childAt.layout(findViewById(400004).getLeft() + (this.f73340j * 3), (findViewById(400004).getBottom() - childAt.getMeasuredHeight()) - (this.f73340j * 3), findViewById(400004).getRight() - (this.f73340j * 3), findViewById(400004).getBottom() - (this.f73340j * 3));
                    childAt.getLayoutParams().width = this.f73331a - (this.f73340j * 6);
                    break;
                case 920301:
                    childAt.layout(findViewById(400004).getLeft() + (this.f73340j * 3), findViewById(400004).getTop() + (this.f73340j * 3), findViewById(400004).getLeft() + C23326q.m80163b(20.0f) + (this.f73340j * 3), findViewById(400004).getTop() + C23326q.m80163b(12.0f) + (this.f73340j * 3));
                    break;
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iM80173g;
        super.onSizeChanged(i, i2, i3, i4);
        if (this.f73376x == null) {
            this.f73376x = (WindowManager) getContext().getSystemService(AtomString.ATOM_EXT_window);
        }
        int orientation = this.f73376x.getDefaultDisplay().getOrientation();
        m80620a(this.f73339i);
        if (orientation == 1 || orientation == 3) {
            this.f73374v = C23326q.m80161a().m80172f(getContext());
            iM80173g = C23326q.m80161a().m80173g(getContext());
        } else {
            this.f73374v = C23326q.m80161a().m80174h(getContext());
            iM80173g = C23326q.m80161a().m80169c(getContext());
        }
        this.f73375w = iM80173g - C23312c.m80006e(getContext());
        View viewFindViewById = findViewById(400008);
        ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
        layoutParams.width = this.f73331a;
        layoutParams.height = this.f73332b;
        viewFindViewById.setLayoutParams(layoutParams);
    }
}
