package com.byazt.p522mi;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p369fl.C7794mj;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p522mi.C8945dt;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 693, 1518})
public class FlexboxLayout extends ViewGroup implements InterfaceC8948vf {

    /* JADX INFO: renamed from: a */
    public int f39663a;

    /* JADX INFO: renamed from: cz */
    public InterfaceC7246dt f39664cz;

    /* JADX INFO: renamed from: dt */
    public int f39665dt;

    /* JADX INFO: renamed from: fo */
    public int f39666fo;

    /* JADX INFO: renamed from: g */
    public int f39667g;

    /* JADX INFO: renamed from: h */
    public SparseIntArray f39668h;

    /* JADX INFO: renamed from: i */
    public int f39669i;

    /* JADX INFO: renamed from: jq */
    public C8945dt.vf f39670jq;

    /* JADX INFO: renamed from: ju */
    public int[] f39671ju;

    /* JADX INFO: renamed from: l */
    public int f39672l;

    /* JADX INFO: renamed from: lg */
    public C8945dt f39673lg;

    /* JADX INFO: renamed from: mj */
    public Drawable f39674mj;

    /* JADX INFO: renamed from: qa */
    public List<C8947t> f39675qa;

    /* JADX INFO: renamed from: t */
    public int f39676t;

    /* JADX INFO: renamed from: vf */
    public int f39677vf;

    /* JADX INFO: renamed from: w */
    public int f39678w;

    /* JADX INFO: renamed from: y */
    public Drawable f39679y;

    /* JADX INFO: renamed from: z */
    public int f39680z;

    @Override // com.byazt.p522mi.InterfaceC8948vf
    /* JADX INFO: renamed from: vf */
    public int mo41845vf(View view) {
        return 0;
    }

    public FlexboxLayout(Context context) {
        super(context, null);
        this.f39678w = -1;
        this.f39673lg = new C8945dt(this);
        this.f39675qa = new ArrayList();
        this.f39670jq = new C8945dt.vf();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        InterfaceC7246dt interfaceC7246dt = this.f39664cz;
        if (interfaceC7246dt != null) {
            int[] iArrMo29955vf = interfaceC7246dt.mo29955vf(i, i2);
            m41834vf(iArrMo29955vf[0], iArrMo29955vf[1]);
        } else {
            m41834vf(i, i2);
        }
        InterfaceC7246dt interfaceC7246dt2 = this.f39664cz;
        if (interfaceC7246dt2 != null) {
            interfaceC7246dt2.mo29949t();
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41834vf(int i, int i2) {
        if (this.f39668h == null) {
            this.f39668h = new SparseIntArray(getChildCount());
        }
        if (this.f39673lg.m41909a(this.f39668h)) {
            this.f39671ju = this.f39673lg.m41919vf(this.f39668h);
        }
        int i3 = this.f39677vf;
        if (i3 == 0 || i3 == 1) {
            m41826a(i, i2);
        } else if (i3 == 2 || i3 == 3) {
            m41833t(i, i2);
        } else {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f39677vf);
        }
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    public int getFlexItemCount() {
        return getChildCount();
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    /* JADX INFO: renamed from: vf */
    public View mo41847vf(int i) {
        return getChildAt(i);
    }

    /* JADX INFO: renamed from: t */
    public View m41843t(int i) {
        if (i < 0) {
            return null;
        }
        int[] iArr = this.f39671ju;
        if (i >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i]);
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    /* JADX INFO: renamed from: a */
    public View mo41842a(int i) {
        return m41843t(i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.f39668h == null) {
            this.f39668h = new SparseIntArray(getChildCount());
        }
        this.f39671ju = this.f39673lg.m41920vf(view, i, layoutParams, this.f39668h);
        super.addView(view, i, layoutParams);
    }

    /* JADX INFO: renamed from: a */
    private void m41826a(int i, int i2) {
        this.f39675qa.clear();
        this.f39670jq.m41922vf();
        this.f39673lg.m41917vf(this.f39670jq, i, i2);
        this.f39675qa = this.f39670jq.f39700vf;
        this.f39673lg.m41913vf(i, i2);
        if (this.f39665dt == 3) {
            for (C8947t c8947t : this.f39675qa) {
                int iMax = Integer.MIN_VALUE;
                for (int i3 = 0; i3 < c8947t.f39731y; i3++) {
                    View viewM41843t = m41843t(c8947t.f39725lg + i3);
                    if (viewM41843t != null && viewM41843t.getVisibility() != 8) {
                        C8943vf c8943vf = (C8943vf) viewM41843t.getLayoutParams();
                        if (this.f39663a != 2) {
                            iMax = Math.max(iMax, viewM41843t.getMeasuredHeight() + Math.max(c8947t.f39724l - viewM41843t.getBaseline(), ((ViewGroup.MarginLayoutParams) c8943vf).topMargin) + ((ViewGroup.MarginLayoutParams) c8943vf).bottomMargin);
                        } else {
                            iMax = Math.max(iMax, viewM41843t.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) c8943vf).topMargin + Math.max((c8947t.f39724l - viewM41843t.getMeasuredHeight()) + viewM41843t.getBaseline(), ((ViewGroup.MarginLayoutParams) c8943vf).bottomMargin));
                        }
                    }
                }
                c8947t.f39726mj = iMax;
            }
        }
        this.f39673lg.m41907a(i, i2, getPaddingTop() + getPaddingBottom());
        this.f39673lg.m41911vf();
        m41835vf(this.f39677vf, i, i2, this.f39670jq.f39699a);
    }

    /* JADX INFO: renamed from: t */
    private void m41833t(int i, int i2) {
        this.f39675qa.clear();
        this.f39670jq.m41922vf();
        this.f39673lg.m41908a(this.f39670jq, i, i2);
        this.f39675qa = this.f39670jq.f39700vf;
        this.f39673lg.m41913vf(i, i2);
        this.f39673lg.m41907a(i, i2, getPaddingLeft() + getPaddingRight());
        this.f39673lg.m41911vf();
        m41835vf(this.f39677vf, i, i2, this.f39670jq.f39699a);
    }

    /* JADX INFO: renamed from: vf */
    private void m41835vf(int i, int i2, int i3, int i4) {
        int sumOfCrossSize;
        int largestMainSize;
        int iResolveSizeAndState;
        int iResolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else if (i == 2 || i == 3) {
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        } else {
            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(i)));
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = largestMainSize;
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            iResolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else if (mode == 1073741824) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            iResolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else {
            throw new IllegalStateException("Unknown width mode is set: ".concat(String.valueOf(mode)));
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            iResolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i3, i4);
        } else if (mode2 == 1073741824) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            iResolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else {
            throw new IllegalStateException("Unknown height mode is set: ".concat(String.valueOf(mode2)));
        }
        setMeasuredDimension(iResolveSizeAndState, iResolveSizeAndState2);
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    public int getLargestMainSize() {
        Iterator<C8947t> it = this.f39675qa.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().f39721i);
        }
        return iMax;
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    public int getSumOfCrossSize() {
        int i;
        int i2;
        int size = this.f39675qa.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            C8947t c8947t = this.f39675qa.get(i4);
            if (m41829dt(i4)) {
                if (mo41851vf()) {
                    i2 = this.f39680z;
                } else {
                    i2 = this.f39672l;
                }
                i3 += i2;
            }
            if (m41840w(i4)) {
                if (mo41851vf()) {
                    i = this.f39680z;
                } else {
                    i = this.f39672l;
                }
                i3 += i;
            }
            i3 += c8947t.f39726mj;
        }
        return i3;
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    /* JADX INFO: renamed from: vf */
    public boolean mo41851vf() {
        int i = this.f39677vf;
        return i == 0 || i == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        InterfaceC7246dt interfaceC7246dt = this.f39664cz;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29947dt();
        }
        int iM34319vf = C7794mj.m34319vf(this);
        int i5 = this.f39677vf;
        if (i5 == 0) {
            m41838vf(iM34319vf == 1, i, i2, i3, i4);
        } else if (i5 == 1) {
            m41838vf(iM34319vf != 1, i, i2, i3, i4);
        } else if (i5 == 2) {
            z2 = iM34319vf == 1;
            m41839vf(this.f39663a == 2 ? !z2 : z2, false, i, i2, i3, i4);
        } else if (i5 == 3) {
            z2 = iM34319vf == 1;
            m41839vf(this.f39663a == 2 ? !z2 : z2, true, i, i2, i3, i4);
        } else {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f39677vf);
        }
        InterfaceC7246dt interfaceC7246dt2 = this.f39664cz;
        if (interfaceC7246dt2 != null) {
            interfaceC7246dt2.mo29950vf(i, i2, i3, i4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f1  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m41838vf(boolean z, int i, int i2, int i3, int i4) {
        float measuredWidth;
        float f;
        float f2;
        int i5;
        int i6;
        int i7;
        int i8;
        char c;
        float f3;
        int i9;
        char c2;
        C8943vf c8943vf;
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int i10 = i3 - i;
        int paddingBottom = (i4 - i2) - getPaddingBottom();
        int paddingTop = getPaddingTop();
        int size = this.f39675qa.size();
        int i11 = 0;
        while (i11 < size) {
            C8947t c8947t = this.f39675qa.get(i11);
            if (m41829dt(i11)) {
                int i12 = this.f39680z;
                paddingBottom -= i12;
                paddingTop += i12;
            }
            int i13 = this.f39676t;
            char c3 = 4;
            int i14 = 1;
            if (i13 == 0) {
                measuredWidth = paddingLeft;
                f = i10 - paddingRight;
            } else if (i13 == 1) {
                int i15 = c8947t.f39721i;
                f = i15 - paddingLeft;
                measuredWidth = (i10 - i15) + paddingRight;
            } else if (i13 == 2) {
                int i16 = c8947t.f39721i;
                measuredWidth = paddingLeft + ((i10 - i16) / 2.0f);
                f = (i10 - paddingRight) - ((i10 - i16) / 2.0f);
            } else {
                if (i13 == 3) {
                    measuredWidth = paddingLeft;
                    f2 = (i10 - c8947t.f39721i) / (c8947t.m41935a() != 1 ? r10 - 1 : 1.0f);
                    f = i10 - paddingRight;
                } else if (i13 == 4) {
                    int iM41935a = c8947t.m41935a();
                    f2 = iM41935a != 0 ? (i10 - c8947t.f39721i) / iM41935a : 0.0f;
                    float f4 = f2 / 2.0f;
                    measuredWidth = paddingLeft + f4;
                    f = (i10 - paddingRight) - f4;
                } else if (i13 == 5) {
                    f2 = c8947t.m41935a() != 0 ? (i10 - c8947t.f39721i) / (r7 + 1) : 0.0f;
                    measuredWidth = paddingLeft + f2;
                    f = (i10 - paddingRight) - f2;
                } else {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.f39676t);
                }
                float fMax = Math.max(f2, 0.0f);
                i5 = 0;
                while (i5 < c8947t.f39731y) {
                    int i17 = c8947t.f39725lg + i5;
                    View viewM41843t = m41843t(i17);
                    if (viewM41843t == null) {
                        i6 = paddingLeft;
                        i7 = i14;
                        i8 = i5;
                        c = c3;
                    } else if (viewM41843t.getVisibility() != 8) {
                        C8943vf c8943vf2 = (C8943vf) viewM41843t.getLayoutParams();
                        float f5 = measuredWidth + ((ViewGroup.MarginLayoutParams) c8943vf2).leftMargin;
                        float f6 = f - ((ViewGroup.MarginLayoutParams) c8943vf2).rightMargin;
                        if (m41830dt(i17, i5)) {
                            int i18 = this.f39672l;
                            float f7 = i18;
                            f5 += f7;
                            i9 = i18;
                            f3 = f6 - f7;
                        } else {
                            f3 = f6;
                            i9 = 0;
                        }
                        if (i5 == c8947t.f39731y - i14) {
                            c2 = 4;
                            int i19 = (this.f39666fo & 4) > 0 ? this.f39672l : 0;
                            if (this.f39663a == 2) {
                                i6 = paddingLeft;
                                i7 = i14;
                                i8 = i5;
                                c8943vf = c8943vf2;
                                c = c2;
                                if (z) {
                                    this.f39673lg.m41915vf(viewM41843t, c8947t, Math.round(f3) - viewM41843t.getMeasuredWidth(), paddingTop, Math.round(f3), paddingTop + viewM41843t.getMeasuredHeight());
                                } else {
                                    this.f39673lg.m41915vf(viewM41843t, c8947t, Math.round(f5), paddingTop, Math.round(f5) + viewM41843t.getMeasuredWidth(), paddingTop + viewM41843t.getMeasuredHeight());
                                }
                            } else if (z) {
                                i7 = i14;
                                i8 = i5;
                                i6 = paddingLeft;
                                c8943vf = c8943vf2;
                                c = c2;
                                this.f39673lg.m41915vf(viewM41843t, c8947t, Math.round(f3) - viewM41843t.getMeasuredWidth(), paddingBottom - viewM41843t.getMeasuredHeight(), Math.round(f3), paddingBottom);
                            } else {
                                i6 = paddingLeft;
                                i7 = i14;
                                i8 = i5;
                                c8943vf = c8943vf2;
                                c = c2;
                                this.f39673lg.m41915vf(viewM41843t, c8947t, Math.round(f5), paddingBottom - viewM41843t.getMeasuredHeight(), Math.round(f5) + viewM41843t.getMeasuredWidth(), paddingBottom);
                            }
                            measuredWidth = f5 + viewM41843t.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) c8943vf).rightMargin;
                            float measuredWidth2 = f3 - ((viewM41843t.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) c8943vf).leftMargin);
                            if (!z) {
                                c8947t.m41937vf(viewM41843t, i19, 0, i9, 0);
                            } else {
                                c8947t.m41937vf(viewM41843t, i9, 0, i19, 0);
                            }
                            f = measuredWidth2;
                        } else {
                            c2 = 4;
                        }
                        if (this.f39663a == 2) {
                        }
                        measuredWidth = f5 + viewM41843t.getMeasuredWidth() + fMax + ((ViewGroup.MarginLayoutParams) c8943vf).rightMargin;
                        float measuredWidth22 = f3 - ((viewM41843t.getMeasuredWidth() + fMax) + ((ViewGroup.MarginLayoutParams) c8943vf).leftMargin);
                        if (!z) {
                        }
                        f = measuredWidth22;
                    } else {
                        i6 = paddingLeft;
                        i7 = i14;
                        i8 = i5;
                        c = 4;
                    }
                    i5 = i8 + 1;
                    c3 = c;
                    i14 = i7;
                    paddingLeft = i6;
                }
                int i20 = paddingLeft;
                int i21 = c8947t.f39726mj;
                paddingTop += i21;
                paddingBottom -= i21;
                i11++;
                paddingLeft = i20;
            }
            f2 = 0.0f;
            float fMax2 = Math.max(f2, 0.0f);
            i5 = 0;
            while (i5 < c8947t.f39731y) {
            }
            int i202 = paddingLeft;
            int i212 = c8947t.f39726mj;
            paddingTop += i212;
            paddingBottom -= i212;
            i11++;
            paddingLeft = i202;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01eb  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m41839vf(boolean z, boolean z2, int i, int i2, int i3, int i4) {
        float f;
        int i5;
        float f2;
        float f3;
        int i6;
        int i7;
        boolean z3;
        char c;
        float f4;
        float f5;
        int i8;
        char c2;
        C8943vf c8943vf;
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int paddingRight = getPaddingRight();
        int paddingLeft = getPaddingLeft();
        int i9 = i4 - i2;
        int i10 = (i3 - i) - paddingRight;
        int size = this.f39675qa.size();
        for (int i11 = 0; i11 < size; i11++) {
            C8947t c8947t = this.f39675qa.get(i11);
            if (m41829dt(i11)) {
                int i12 = this.f39672l;
                paddingLeft += i12;
                i10 -= i12;
            }
            int i13 = this.f39676t;
            char c3 = 4;
            boolean z4 = true;
            if (i13 == 0) {
                f = paddingTop;
                i5 = i9 - paddingBottom;
            } else if (i13 == 1) {
                int i14 = c8947t.f39721i;
                f = (i9 - i14) + paddingBottom;
                i5 = i14 - paddingTop;
            } else if (i13 == 2) {
                int i15 = c8947t.f39721i;
                f2 = (i9 - paddingBottom) - ((i9 - i15) / 2.0f);
                f = paddingTop + ((i9 - i15) / 2.0f);
                f3 = 0.0f;
                float fMax = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < c8947t.f39731y) {
                }
                int i16 = c8947t.f39726mj;
                paddingLeft += i16;
                i10 -= i16;
            } else {
                if (i13 == 3) {
                    f = paddingTop;
                    f3 = (i9 - c8947t.f39721i) / (c8947t.m41935a() != 1 ? r7 - 1 : 1.0f);
                    f2 = i9 - paddingBottom;
                } else if (i13 == 4) {
                    int iM41935a = c8947t.m41935a();
                    f3 = iM41935a != 0 ? (i9 - c8947t.f39721i) / iM41935a : 0.0f;
                    float f6 = f3 / 2.0f;
                    f = paddingTop + f6;
                    f2 = (i9 - paddingBottom) - f6;
                } else if (i13 == 5) {
                    f3 = c8947t.m41935a() != 0 ? (i9 - c8947t.f39721i) / (r10 + 1) : 0.0f;
                    f = paddingTop + f3;
                    f2 = (i9 - paddingBottom) - f3;
                } else {
                    throw new IllegalStateException("Invalid justifyContent is set: " + this.f39676t);
                }
                float fMax2 = Math.max(f3, 0.0f);
                i6 = 0;
                while (i6 < c8947t.f39731y) {
                    int i17 = c8947t.f39725lg + i6;
                    View viewM41843t = m41843t(i17);
                    if (viewM41843t == null) {
                        i7 = i6;
                        z3 = z4;
                        c = c3;
                    } else if (viewM41843t.getVisibility() != 8) {
                        C8943vf c8943vf2 = (C8943vf) viewM41843t.getLayoutParams();
                        float f7 = f + ((ViewGroup.MarginLayoutParams) c8943vf2).topMargin;
                        float f8 = f2 - ((ViewGroup.MarginLayoutParams) c8943vf2).bottomMargin;
                        if (m41830dt(i17, i6)) {
                            int i18 = this.f39680z;
                            float f9 = i18;
                            f4 = f7 + f9;
                            i8 = i18;
                            f5 = f8 - f9;
                        } else {
                            f4 = f7;
                            f5 = f8;
                            i8 = 0;
                        }
                        if (i6 == c8947t.f39731y - 1) {
                            c2 = 4;
                            int i19 = (this.f39667g & 4) > 0 ? this.f39680z : 0;
                            if (z) {
                                i7 = i6;
                                z3 = true;
                                c8943vf = c8943vf2;
                                c = c2;
                                if (z2) {
                                    this.f39673lg.m41916vf(viewM41843t, c8947t, false, paddingLeft, Math.round(f5) - viewM41843t.getMeasuredHeight(), paddingLeft + viewM41843t.getMeasuredWidth(), Math.round(f5));
                                } else {
                                    this.f39673lg.m41916vf(viewM41843t, c8947t, false, paddingLeft, Math.round(f4), paddingLeft + viewM41843t.getMeasuredWidth(), Math.round(f4) + viewM41843t.getMeasuredHeight());
                                }
                            } else if (z2) {
                                i7 = i6;
                                z3 = true;
                                c8943vf = c8943vf2;
                                c = c2;
                                this.f39673lg.m41916vf(viewM41843t, c8947t, true, i10 - viewM41843t.getMeasuredWidth(), Math.round(f5) - viewM41843t.getMeasuredHeight(), i10, Math.round(f5));
                            } else {
                                i7 = i6;
                                z3 = true;
                                c8943vf = c8943vf2;
                                c = c2;
                                this.f39673lg.m41916vf(viewM41843t, c8947t, true, i10 - viewM41843t.getMeasuredWidth(), Math.round(f4), i10, Math.round(f4) + viewM41843t.getMeasuredHeight());
                            }
                            C8943vf c8943vf3 = c8943vf;
                            float measuredHeight = f4 + viewM41843t.getMeasuredHeight() + fMax2 + ((ViewGroup.MarginLayoutParams) c8943vf3).bottomMargin;
                            float measuredHeight2 = f5 - ((viewM41843t.getMeasuredHeight() + fMax2) + ((ViewGroup.MarginLayoutParams) c8943vf3).topMargin);
                            if (!z2) {
                                c8947t.m41937vf(viewM41843t, 0, i19, 0, i8);
                            } else {
                                c8947t.m41937vf(viewM41843t, 0, i8, 0, i19);
                            }
                            f = measuredHeight;
                            f2 = measuredHeight2;
                        } else {
                            c2 = 4;
                        }
                        if (z) {
                        }
                        C8943vf c8943vf32 = c8943vf;
                        float measuredHeight3 = f4 + viewM41843t.getMeasuredHeight() + fMax2 + ((ViewGroup.MarginLayoutParams) c8943vf32).bottomMargin;
                        float measuredHeight22 = f5 - ((viewM41843t.getMeasuredHeight() + fMax2) + ((ViewGroup.MarginLayoutParams) c8943vf32).topMargin);
                        if (!z2) {
                        }
                        f = measuredHeight3;
                        f2 = measuredHeight22;
                    } else {
                        i7 = i6;
                        z3 = true;
                        c = 4;
                    }
                    i6 = i7 + 1;
                    z4 = z3;
                    c3 = c;
                }
                int i162 = c8947t.f39726mj;
                paddingLeft += i162;
                i10 -= i162;
            }
            f2 = i5;
            f3 = 0.0f;
            float fMax22 = Math.max(f3, 0.0f);
            i6 = 0;
            while (i6 < c8947t.f39731y) {
            }
            int i1622 = c8947t.f39726mj;
            paddingLeft += i1622;
            i10 -= i1622;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f39679y == null && this.f39674mj == null) {
            return;
        }
        if (this.f39667g == 0 && this.f39666fo == 0) {
            return;
        }
        int iM34319vf = C7794mj.m34319vf(this);
        int i = this.f39677vf;
        if (i == 0) {
            m41837vf(canvas, iM34319vf == 1, this.f39663a == 2);
            return;
        }
        if (i == 1) {
            m41837vf(canvas, iM34319vf != 1, this.f39663a == 2);
            return;
        }
        if (i == 2) {
            boolean z = iM34319vf == 1;
            if (this.f39663a == 2) {
                z = !z;
            }
            m41828a(canvas, z, false);
            return;
        }
        if (i != 3) {
            return;
        }
        boolean z2 = iM34319vf == 1;
        if (this.f39663a == 2) {
            z2 = !z2;
        }
        m41828a(canvas, z2, true);
    }

    /* JADX INFO: renamed from: vf */
    private void m41837vf(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f39675qa.size();
        for (int i3 = 0; i3 < size; i3++) {
            C8947t c8947t = this.f39675qa.get(i3);
            for (int i4 = 0; i4 < c8947t.f39731y; i4++) {
                int i5 = c8947t.f39725lg + i4;
                View viewM41843t = m41843t(i5);
                if (viewM41843t != null && viewM41843t.getVisibility() != 8) {
                    C8943vf c8943vf = (C8943vf) viewM41843t.getLayoutParams();
                    if (m41830dt(i5, i4)) {
                        if (z) {
                            left = viewM41843t.getRight() + ((ViewGroup.MarginLayoutParams) c8943vf).rightMargin;
                        } else {
                            left = (viewM41843t.getLeft() - ((ViewGroup.MarginLayoutParams) c8943vf).leftMargin) - this.f39672l;
                        }
                        m41836vf(canvas, left, c8947t.f39715a, c8947t.f39726mj);
                    }
                    if (i4 == c8947t.f39731y - 1 && (this.f39666fo & 4) > 0) {
                        if (z) {
                            right = (viewM41843t.getLeft() - ((ViewGroup.MarginLayoutParams) c8943vf).leftMargin) - this.f39672l;
                        } else {
                            right = viewM41843t.getRight() + ((ViewGroup.MarginLayoutParams) c8943vf).rightMargin;
                        }
                        m41836vf(canvas, right, c8947t.f39715a, c8947t.f39726mj);
                    }
                }
            }
            if (m41829dt(i3)) {
                if (z2) {
                    i2 = c8947t.f39717dt;
                } else {
                    i2 = c8947t.f39715a - this.f39680z;
                }
                m41827a(canvas, paddingLeft, i2, iMax);
            }
            if (m41840w(i3) && (this.f39667g & 4) > 0) {
                if (z2) {
                    i = c8947t.f39715a - this.f39680z;
                } else {
                    i = c8947t.f39717dt;
                }
                m41827a(canvas, paddingLeft, i, iMax);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m41828a(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int bottom;
        int top2;
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f39675qa.size();
        for (int i3 = 0; i3 < size; i3++) {
            C8947t c8947t = this.f39675qa.get(i3);
            for (int i4 = 0; i4 < c8947t.f39731y; i4++) {
                int i5 = c8947t.f39725lg + i4;
                View viewM41843t = m41843t(i5);
                if (viewM41843t != null && viewM41843t.getVisibility() != 8) {
                    C8943vf c8943vf = (C8943vf) viewM41843t.getLayoutParams();
                    if (m41830dt(i5, i4)) {
                        if (z2) {
                            top2 = viewM41843t.getBottom() + ((ViewGroup.MarginLayoutParams) c8943vf).bottomMargin;
                        } else {
                            top2 = (viewM41843t.getTop() - ((ViewGroup.MarginLayoutParams) c8943vf).topMargin) - this.f39680z;
                        }
                        m41827a(canvas, c8947t.f39729vf, top2, c8947t.f39726mj);
                    }
                    if (i4 == c8947t.f39731y - 1 && (this.f39667g & 4) > 0) {
                        if (z2) {
                            bottom = (viewM41843t.getTop() - ((ViewGroup.MarginLayoutParams) c8943vf).topMargin) - this.f39680z;
                        } else {
                            bottom = viewM41843t.getBottom() + ((ViewGroup.MarginLayoutParams) c8943vf).bottomMargin;
                        }
                        m41827a(canvas, c8947t.f39729vf, bottom, c8947t.f39726mj);
                    }
                }
            }
            if (m41829dt(i3)) {
                if (z) {
                    i2 = c8947t.f39728t;
                } else {
                    i2 = c8947t.f39729vf - this.f39672l;
                }
                m41836vf(canvas, i2, paddingTop, iMax);
            }
            if (m41840w(i3) && (this.f39666fo & 4) > 0) {
                if (z) {
                    i = c8947t.f39729vf - this.f39672l;
                } else {
                    i = c8947t.f39728t;
                }
                m41836vf(canvas, i, paddingTop, iMax);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41836vf(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f39679y;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.f39672l + i, i3 + i2);
        this.f39679y.draw(canvas);
    }

    /* JADX INFO: renamed from: a */
    private void m41827a(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.f39674mj;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.f39680z + i2);
        this.f39674mj.draw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C8943vf;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C8943vf) {
            return new C8943vf((C8943vf) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C8943vf((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C8943vf(layoutParams);
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    public int getFlexDirection() {
        return this.f39677vf;
    }

    public void setFlexDirection(int i) {
        if (this.f39677vf != i) {
            this.f39677vf = i;
            requestLayout();
        }
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    public int getFlexWrap() {
        return this.f39663a;
    }

    public void setFlexWrap(int i) {
        if (this.f39663a != i) {
            this.f39663a = i;
            requestLayout();
        }
    }

    public int getJustifyContent() {
        return this.f39676t;
    }

    public void setJustifyContent(int i) {
        if (this.f39676t != i) {
            this.f39676t = i;
            requestLayout();
        }
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    public int getAlignItems() {
        return this.f39665dt;
    }

    public void setAlignItems(int i) {
        if (this.f39665dt != i) {
            this.f39665dt = i;
            requestLayout();
        }
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    public int getAlignContent() {
        return this.f39669i;
    }

    public void setAlignContent(int i) {
        if (this.f39669i != i) {
            this.f39669i = i;
            requestLayout();
        }
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    public int getMaxLine() {
        return this.f39678w;
    }

    public void setMaxLine(int i) {
        if (this.f39678w != i) {
            this.f39678w = i;
            requestLayout();
        }
    }

    public List<C8947t> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f39675qa.size());
        for (C8947t c8947t : this.f39675qa) {
            if (c8947t.m41935a() != 0) {
                arrayList.add(c8947t);
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    /* JADX INFO: renamed from: vf */
    public int mo41846vf(View view, int i, int i2) {
        int i3;
        int i4;
        if (mo41851vf()) {
            i3 = m41830dt(i, i2) ? this.f39672l : 0;
            if ((this.f39666fo & 4) <= 0) {
                return i3;
            }
            i4 = this.f39672l;
        } else {
            i3 = m41830dt(i, i2) ? this.f39680z : 0;
            if ((this.f39667g & 4) <= 0) {
                return i3;
            }
            i4 = this.f39680z;
        }
        return i3 + i4;
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    /* JADX INFO: renamed from: vf */
    public void mo41850vf(C8947t c8947t) {
        if (mo41851vf()) {
            if ((this.f39666fo & 4) > 0) {
                int i = c8947t.f39721i;
                int i2 = this.f39672l;
                c8947t.f39721i = i + i2;
                c8947t.f39730w += i2;
                return;
            }
            return;
        }
        if ((this.f39667g & 4) > 0) {
            int i3 = c8947t.f39721i;
            int i4 = this.f39680z;
            c8947t.f39721i = i3 + i4;
            c8947t.f39730w += i4;
        }
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    /* JADX INFO: renamed from: vf */
    public int mo41844vf(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    /* JADX INFO: renamed from: a */
    public int mo41841a(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    /* JADX INFO: renamed from: vf */
    public void mo41848vf(View view, int i, int i2, C8947t c8947t) {
        if (m41830dt(i, i2)) {
            if (mo41851vf()) {
                int i3 = c8947t.f39721i;
                int i4 = this.f39672l;
                c8947t.f39721i = i3 + i4;
                c8947t.f39730w += i4;
                return;
            }
            int i5 = c8947t.f39721i;
            int i6 = this.f39680z;
            c8947t.f39721i = i5 + i6;
            c8947t.f39730w += i6;
        }
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    public void setFlexLines(List<C8947t> list) {
        this.f39675qa = list;
    }

    @Override // com.byazt.p522mi.InterfaceC8948vf
    public List<C8947t> getFlexLinesInternal() {
        return this.f39675qa;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.f39674mj;
    }

    public Drawable getDividerDrawableVertical() {
        return this.f39679y;
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.f39674mj) {
            return;
        }
        this.f39674mj = drawable;
        if (drawable != null) {
            this.f39680z = drawable.getIntrinsicHeight();
        } else {
            this.f39680z = 0;
        }
        m41825a();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.f39679y) {
            return;
        }
        this.f39679y = drawable;
        if (drawable != null) {
            this.f39672l = drawable.getIntrinsicWidth();
        } else {
            this.f39672l = 0;
        }
        m41825a();
        requestLayout();
    }

    public int getShowDividerVertical() {
        return this.f39666fo;
    }

    public int getShowDividerHorizontal() {
        return this.f39667g;
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerVertical(int i) {
        if (i != this.f39666fo) {
            this.f39666fo = i;
            requestLayout();
        }
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.f39667g) {
            this.f39667g = i;
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m41825a() {
        if (this.f39674mj == null && this.f39679y == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* JADX INFO: renamed from: dt */
    private boolean m41830dt(int i, int i2) {
        return m41832i(i, i2) ? mo41851vf() ? (this.f39666fo & 1) != 0 : (this.f39667g & 1) != 0 : mo41851vf() ? (this.f39666fo & 2) != 0 : (this.f39667g & 2) != 0;
    }

    /* JADX INFO: renamed from: i */
    private boolean m41832i(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View viewM41843t = m41843t(i - i3);
            if (viewM41843t != null && viewM41843t.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: dt */
    private boolean m41829dt(int i) {
        if (i >= 0 && i < this.f39675qa.size()) {
            if (m41831i(i)) {
                return mo41851vf() ? (this.f39667g & 1) != 0 : (this.f39666fo & 1) != 0;
            }
            if (mo41851vf()) {
                return (this.f39667g & 2) != 0;
            }
            if ((this.f39666fo & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    private boolean m41831i(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.f39675qa.get(i2).m41935a() > 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: w */
    private boolean m41840w(int i) {
        if (i >= 0 && i < this.f39675qa.size()) {
            for (int i2 = i + 1; i2 < this.f39675qa.size(); i2++) {
                if (this.f39675qa.get(i2).m41935a() > 0) {
                    return false;
                }
            }
            if (mo41851vf()) {
                return (this.f39667g & 4) != 0;
            }
            if ((this.f39666fo & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: com.byazt.mi.FlexboxLayout$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 693, 1550})
    public static class C8943vf extends ViewGroup.MarginLayoutParams implements InterfaceC8944a {
        public static final Parcelable.Creator<C8943vf> CREATOR = new Parcelable.Creator<C8943vf>() { // from class: com.byazt.mi.FlexboxLayout.vf.1
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public C8943vf createFromParcel(Parcel parcel) {
                return new C8943vf(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public C8943vf[] newArray(int i) {
                return new C8943vf[i];
            }
        };

        /* JADX INFO: renamed from: a */
        public float f39681a;

        /* JADX INFO: renamed from: dt */
        public int f39682dt;

        /* JADX INFO: renamed from: fo */
        public boolean f39683fo;

        /* JADX INFO: renamed from: g */
        public int f39684g;

        /* JADX INFO: renamed from: i */
        public float f39685i;

        /* JADX INFO: renamed from: mj */
        public int f39686mj;

        /* JADX INFO: renamed from: t */
        public float f39687t;

        /* JADX INFO: renamed from: vf */
        public int f39688vf;

        /* JADX INFO: renamed from: w */
        public int f39689w;

        /* JADX INFO: renamed from: y */
        public int f39690y;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public C8943vf(C8943vf c8943vf) {
            super((ViewGroup.MarginLayoutParams) c8943vf);
            this.f39688vf = 1;
            this.f39681a = 0.0f;
            this.f39687t = 0.0f;
            this.f39682dt = -1;
            this.f39685i = -1.0f;
            this.f39689w = -1;
            this.f39686mj = -1;
            this.f39690y = 16777215;
            this.f39684g = 16777215;
            this.f39688vf = c8943vf.f39688vf;
            this.f39681a = c8943vf.f39681a;
            this.f39687t = c8943vf.f39687t;
            this.f39682dt = c8943vf.f39682dt;
            this.f39685i = c8943vf.f39685i;
            this.f39689w = c8943vf.f39689w;
            this.f39686mj = c8943vf.f39686mj;
            this.f39690y = c8943vf.f39690y;
            this.f39684g = c8943vf.f39684g;
            this.f39683fo = c8943vf.f39683fo;
        }

        public C8943vf(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f39688vf = 1;
            this.f39681a = 0.0f;
            this.f39687t = 0.0f;
            this.f39682dt = -1;
            this.f39685i = -1.0f;
            this.f39689w = -1;
            this.f39686mj = -1;
            this.f39690y = 16777215;
            this.f39684g = 16777215;
        }

        public C8943vf(int i, int i2) {
            super(new ViewGroup.LayoutParams(i, i2));
            this.f39688vf = 1;
            this.f39681a = 0.0f;
            this.f39687t = 0.0f;
            this.f39682dt = -1;
            this.f39685i = -1.0f;
            this.f39689w = -1;
            this.f39686mj = -1;
            this.f39690y = 16777215;
            this.f39684g = 16777215;
        }

        public C8943vf(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f39688vf = 1;
            this.f39681a = 0.0f;
            this.f39687t = 0.0f;
            this.f39682dt = -1;
            this.f39685i = -1.0f;
            this.f39689w = -1;
            this.f39686mj = -1;
            this.f39690y = 16777215;
            this.f39684g = 16777215;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: vf */
        public int mo41869vf() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: a */
        public int mo41852a() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: t */
        public int mo41866t() {
            return this.f39688vf;
        }

        /* JADX INFO: renamed from: t */
        public void m41868t(int i) {
            this.f39688vf = i;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: dt */
        public float mo41855dt() {
            return this.f39681a;
        }

        /* JADX INFO: renamed from: vf */
        public void m41870vf(float f) {
            this.f39681a = f;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: i */
        public float mo41860i() {
            return this.f39687t;
        }

        /* JADX INFO: renamed from: a */
        public void m41853a(float f) {
            this.f39687t = f;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: w */
        public int mo41872w() {
            return this.f39682dt;
        }

        /* JADX INFO: renamed from: dt */
        public void m41856dt(int i) {
            this.f39682dt = i;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: mj */
        public int mo41864mj() {
            return this.f39689w;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: vf */
        public void mo41871vf(int i) {
            this.f39689w = i;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: y */
        public int mo41873y() {
            return this.f39686mj;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: a */
        public void mo41854a(int i) {
            this.f39686mj = i;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: g */
        public int mo41858g() {
            return this.f39690y;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: fo */
        public int mo41857fo() {
            return this.f39684g;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: z */
        public boolean mo41874z() {
            return this.f39683fo;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: l */
        public float mo41862l() {
            return this.f39685i;
        }

        /* JADX INFO: renamed from: t */
        public void m41867t(float f) {
            this.f39685i = f;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: ju */
        public int mo41861ju() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: h */
        public int mo41859h() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: lg */
        public int mo41863lg() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.byazt.p522mi.InterfaceC8944a
        /* JADX INFO: renamed from: qa */
        public int mo41865qa() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.f39688vf);
            parcel.writeFloat(this.f39681a);
            parcel.writeFloat(this.f39687t);
            parcel.writeInt(this.f39682dt);
            parcel.writeFloat(this.f39685i);
            parcel.writeInt(this.f39689w);
            parcel.writeInt(this.f39686mj);
            parcel.writeInt(this.f39690y);
            parcel.writeInt(this.f39684g);
            parcel.writeByte(this.f39683fo ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public C8943vf(Parcel parcel) {
            super(0, 0);
            this.f39688vf = 1;
            this.f39681a = 0.0f;
            this.f39687t = 0.0f;
            this.f39682dt = -1;
            this.f39685i = -1.0f;
            this.f39689w = -1;
            this.f39686mj = -1;
            this.f39690y = 16777215;
            this.f39684g = 16777215;
            this.f39688vf = parcel.readInt();
            this.f39681a = parcel.readFloat();
            this.f39687t = parcel.readFloat();
            this.f39682dt = parcel.readInt();
            this.f39685i = parcel.readFloat();
            this.f39689w = parcel.readInt();
            this.f39686mj = parcel.readInt();
            this.f39690y = parcel.readInt();
            this.f39684g = parcel.readInt();
            this.f39683fo = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m41849vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        this.f39664cz = abstractViewOnTouchListenerC8137t;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f39664cz;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f39664cz;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC7246dt interfaceC7246dt = this.f39664cz;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29954vf(z);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        InterfaceC7246dt interfaceC7246dt = this.f39664cz;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29945a(i, i2, i3, i4);
        }
    }
}
