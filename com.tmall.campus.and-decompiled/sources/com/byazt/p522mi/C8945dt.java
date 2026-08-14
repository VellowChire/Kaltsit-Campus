package com.byazt.p522mi;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import com.byazt.p369fl.C7793i;
import com.byazt.p369fl.C7797w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.mi.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 693, 71})
public class C8945dt {

    /* JADX INFO: renamed from: t */
    public static final /* synthetic */ boolean f39691t = true;

    /* JADX INFO: renamed from: a */
    public long[] f39692a;

    /* JADX INFO: renamed from: dt */
    public final InterfaceC8948vf f39693dt;

    /* JADX INFO: renamed from: i */
    public boolean[] f39694i;

    /* JADX INFO: renamed from: vf */
    public int[] f39695vf;

    /* JADX INFO: renamed from: w */
    public long[] f39696w;

    /* JADX INFO: renamed from: a */
    public int m41905a(long j) {
        return (int) (j >> 32);
    }

    /* JADX INFO: renamed from: a */
    public long m41906a(int i, int i2) {
        return (((long) i) & 4294967295L) | (((long) i2) << 32);
    }

    /* JADX INFO: renamed from: vf */
    public int m41910vf(long j) {
        return (int) j;
    }

    public C8945dt(InterfaceC8948vf interfaceC8948vf) {
        this.f39693dt = interfaceC8948vf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public int[] m41920vf(View view, int i, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f39693dt.getFlexItemCount();
        List<a> listM41881a = m41881a(flexItemCount);
        a aVar = new a();
        if (view != null && (layoutParams instanceof InterfaceC8944a)) {
            aVar.f39697a = ((InterfaceC8944a) layoutParams).mo41866t();
        } else {
            aVar.f39697a = 1;
        }
        if (i != -1 && i != flexItemCount && i < this.f39693dt.getFlexItemCount()) {
            aVar.f39698vf = i;
            while (i < flexItemCount) {
                listM41881a.get(i).f39698vf++;
                i++;
            }
        } else {
            aVar.f39698vf = flexItemCount;
        }
        listM41881a.add(aVar);
        return m41903vf(flexItemCount + 1, listM41881a, sparseIntArray);
    }

    /* JADX INFO: renamed from: vf */
    public int[] m41919vf(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f39693dt.getFlexItemCount();
        return m41903vf(flexItemCount, m41881a(flexItemCount), sparseIntArray);
    }

    /* JADX INFO: renamed from: a */
    private List<a> m41881a(int i) {
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            InterfaceC8944a interfaceC8944a = (InterfaceC8944a) this.f39693dt.mo41847vf(i2).getLayoutParams();
            a aVar = new a();
            aVar.f39697a = interfaceC8944a.mo41866t();
            aVar.f39698vf = i2;
            arrayList.add(aVar);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public boolean m41909a(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f39693dt.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i = 0; i < flexItemCount; i++) {
            View viewMo41847vf = this.f39693dt.mo41847vf(i);
            if (viewMo41847vf != null && ((InterfaceC8944a) viewMo41847vf.getLayoutParams()).mo41866t() != sparseIntArray.get(i)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private int[] m41903vf(int i, List<a> list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i];
        int i2 = 0;
        for (a aVar : list) {
            int i3 = aVar.f39698vf;
            iArr[i2] = i3;
            sparseIntArray.append(i3, aVar.f39697a);
            i2++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: vf */
    public void m41917vf(vf vfVar, int i, int i2) {
        m41918vf(vfVar, i, i2, Integer.MAX_VALUE, 0, -1, (List<C8947t>) null);
    }

    /* JADX INFO: renamed from: a */
    public void m41908a(vf vfVar, int i, int i2) {
        m41918vf(vfVar, i2, i, Integer.MAX_VALUE, 0, -1, (List<C8947t>) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: vf */
    public void m41918vf(vf vfVar, int i, int i2, int i3, int i4, int i5, List<C8947t> list) {
        int i6;
        vf vfVar2;
        int i7;
        int i8;
        int i9;
        List<C8947t> list2;
        int i10;
        View view;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = i;
        int i20 = i2;
        int i21 = i5;
        boolean zMo41851vf = this.f39693dt.mo41851vf();
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        List<C8947t> arrayList = list == null ? new ArrayList() : list;
        vfVar.f39700vf = arrayList;
        int i22 = i21 == -1 ? 1 : 0;
        int iM41893vf = m41893vf(zMo41851vf);
        int iM41880a = m41880a(zMo41851vf);
        int iM41888t = m41888t(zMo41851vf);
        int iM41885dt = m41885dt(zMo41851vf);
        C8947t c8947t = new C8947t();
        int i23 = i4;
        c8947t.f39725lg = i23;
        int i24 = iM41880a + iM41893vf;
        c8947t.f39721i = i24;
        int flexItemCount = this.f39693dt.getFlexItemCount();
        int i25 = i22;
        int i26 = Integer.MIN_VALUE;
        int i27 = 0;
        int iCombineMeasuredStates = 0;
        int i28 = 0;
        while (true) {
            if (i23 >= flexItemCount) {
                i6 = iCombineMeasuredStates;
                vfVar2 = vfVar;
                break;
            }
            View viewMo41842a = this.f39693dt.mo41842a(i23);
            if (viewMo41842a == null) {
                if (m41901vf(i23, flexItemCount, c8947t)) {
                    m41900vf(arrayList, c8947t, i23, i27);
                }
            } else if (viewMo41842a.getVisibility() == 8) {
                c8947t.f39719g++;
                c8947t.f39731y++;
                if (m41901vf(i23, flexItemCount, c8947t)) {
                    m41900vf(arrayList, c8947t, i23, i27);
                }
            } else {
                if (viewMo41842a instanceof CompoundButton) {
                    m41899vf((CompoundButton) viewMo41842a);
                }
                InterfaceC8944a interfaceC8944a = (InterfaceC8944a) viewMo41842a.getLayoutParams();
                int i29 = flexItemCount;
                if (interfaceC8944a.mo41872w() == 4) {
                    c8947t.f39720h.add(Integer.valueOf(i23));
                }
                int iM41892vf = m41892vf(interfaceC8944a, zMo41851vf);
                if (interfaceC8944a.mo41862l() != -1.0f && mode == 1073741824) {
                    iM41892vf = Math.round(size * interfaceC8944a.mo41862l());
                }
                if (zMo41851vf) {
                    int iMo41844vf = this.f39693dt.mo41844vf(i19, i24 + m41887t(interfaceC8944a, true) + m41884dt(interfaceC8944a, true), iM41892vf);
                    i7 = size;
                    i8 = mode;
                    int iMo41841a = this.f39693dt.mo41841a(i20, iM41888t + iM41885dt + m41886i(interfaceC8944a, true) + m41904w(interfaceC8944a, true) + i27, m41879a(interfaceC8944a, true));
                    viewMo41842a.measure(iMo41844vf, iMo41841a);
                    m41895vf(i23, iMo41844vf, iMo41841a, viewMo41842a);
                    i9 = iMo41844vf;
                } else {
                    i7 = size;
                    i8 = mode;
                    int iMo41844vf2 = this.f39693dt.mo41844vf(i20, iM41888t + iM41885dt + m41886i(interfaceC8944a, false) + m41904w(interfaceC8944a, false) + i27, m41879a(interfaceC8944a, false));
                    int iMo41841a2 = this.f39693dt.mo41841a(i19, m41887t(interfaceC8944a, false) + i24 + m41884dt(interfaceC8944a, false), iM41892vf);
                    viewMo41842a.measure(iMo41844vf2, iMo41841a2);
                    m41895vf(i23, iMo41844vf2, iMo41841a2, viewMo41842a);
                    i9 = iMo41841a2;
                }
                m41897vf(viewMo41842a, i23);
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, viewMo41842a.getMeasuredState());
                int i30 = i27;
                int i31 = i24;
                C8947t c8947t2 = c8947t;
                int i32 = i23;
                list2 = arrayList;
                int i33 = i9;
                if (m41902vf(viewMo41842a, i8, i7, c8947t.f39721i, m41884dt(interfaceC8944a, zMo41851vf) + m41891vf(viewMo41842a, zMo41851vf) + m41887t(interfaceC8944a, zMo41851vf), interfaceC8944a, i32, i28, arrayList.size())) {
                    i23 = i32;
                    if (c8947t2.m41935a() > 0) {
                        m41900vf(list2, c8947t2, i23 > 0 ? i23 - 1 : 0, i30);
                        i27 = c8947t2.f39726mj + i30;
                    } else {
                        i27 = i30;
                    }
                    if (zMo41851vf) {
                        if (interfaceC8944a.mo41852a() == -1) {
                            InterfaceC8948vf interfaceC8948vf = this.f39693dt;
                            i10 = i2;
                            i11 = -1;
                            view = viewMo41842a;
                            view.measure(i33, interfaceC8948vf.mo41841a(i10, interfaceC8948vf.getPaddingTop() + this.f39693dt.getPaddingBottom() + interfaceC8944a.mo41859h() + interfaceC8944a.mo41865qa() + i27, interfaceC8944a.mo41852a()));
                            m41897vf(view, i23);
                        } else {
                            i10 = i2;
                            view = viewMo41842a;
                            i11 = -1;
                        }
                    } else {
                        i10 = i2;
                        view = viewMo41842a;
                        i11 = -1;
                        if (interfaceC8944a.mo41869vf() == -1) {
                            InterfaceC8948vf interfaceC8948vf2 = this.f39693dt;
                            view.measure(interfaceC8948vf2.mo41844vf(i10, interfaceC8948vf2.getPaddingLeft() + this.f39693dt.getPaddingRight() + interfaceC8944a.mo41861ju() + interfaceC8944a.mo41863lg() + i27, interfaceC8944a.mo41869vf()), i33);
                            m41897vf(view, i23);
                        }
                    }
                    c8947t = new C8947t();
                    i13 = 1;
                    c8947t.f39731y = 1;
                    i12 = i31;
                    c8947t.f39721i = i12;
                    c8947t.f39725lg = i23;
                    i15 = Integer.MIN_VALUE;
                    i14 = 0;
                } else {
                    i10 = i2;
                    i23 = i32;
                    view = viewMo41842a;
                    i11 = -1;
                    c8947t = c8947t2;
                    i12 = i31;
                    i13 = 1;
                    c8947t.f39731y++;
                    i14 = i28 + 1;
                    i27 = i30;
                    i15 = i26;
                }
                c8947t.f39716cz = (c8947t.f39716cz ? 1 : 0) | (interfaceC8944a.mo41855dt() != 0.0f ? i13 : 0);
                c8947t.f39722jq = (c8947t.f39722jq ? 1 : 0) | (interfaceC8944a.mo41860i() != 0.0f ? i13 : 0);
                int[] iArr = this.f39695vf;
                if (iArr != null) {
                    iArr[i23] = list2.size();
                }
                c8947t.f39721i += m41891vf(view, zMo41851vf) + m41887t(interfaceC8944a, zMo41851vf) + m41884dt(interfaceC8944a, zMo41851vf);
                c8947t.f39718fo += interfaceC8944a.mo41855dt();
                c8947t.f39732z += interfaceC8944a.mo41860i();
                this.f39693dt.mo41848vf(view, i23, i14, c8947t);
                int iMax = Math.max(i15, m41878a(view, zMo41851vf) + m41886i(interfaceC8944a, zMo41851vf) + m41904w(interfaceC8944a, zMo41851vf) + this.f39693dt.mo41845vf(view));
                c8947t.f39726mj = Math.max(c8947t.f39726mj, iMax);
                if (zMo41851vf) {
                    if (this.f39693dt.getFlexWrap() != 2) {
                        c8947t.f39724l = Math.max(c8947t.f39724l, view.getBaseline() + interfaceC8944a.mo41859h());
                    } else {
                        c8947t.f39724l = Math.max(c8947t.f39724l, (view.getMeasuredHeight() - view.getBaseline()) + interfaceC8944a.mo41865qa());
                    }
                }
                i16 = i29;
                if (m41901vf(i23, i16, c8947t)) {
                    m41900vf(list2, c8947t, i23, i27);
                    i27 += c8947t.f39726mj;
                }
                i17 = i5;
                if (i17 == i11 || list2.size() <= 0 || list2.get(list2.size() - i13).f39727qa < i17 || i23 < i17 || i25 != 0) {
                    i18 = i3;
                } else {
                    i27 = -c8947t.m41936vf();
                    i18 = i3;
                    i25 = i13;
                }
                if (i27 > i18 && i25 != 0) {
                    vfVar2 = vfVar;
                    i6 = iCombineMeasuredStates;
                    break;
                }
                i28 = i14;
                i26 = iMax;
                i23++;
                i19 = i;
                flexItemCount = i16;
                i20 = i10;
                i24 = i12;
                arrayList = list2;
                size = i7;
                mode = i8;
                i21 = i17;
            }
            i7 = size;
            i8 = mode;
            i10 = i20;
            i17 = i21;
            i12 = i24;
            list2 = arrayList;
            i16 = flexItemCount;
            i23++;
            i19 = i;
            flexItemCount = i16;
            i20 = i10;
            i24 = i12;
            arrayList = list2;
            size = i7;
            mode = i8;
            i21 = i17;
        }
        vfVar2.f39699a = i6;
    }

    /* JADX INFO: renamed from: vf */
    private void m41899vf(CompoundButton compoundButton) {
        InterfaceC8944a interfaceC8944a = (InterfaceC8944a) compoundButton.getLayoutParams();
        int iMo41864mj = interfaceC8944a.mo41864mj();
        int iMo41873y = interfaceC8944a.mo41873y();
        Drawable drawableM34318vf = C7793i.m34318vf(compoundButton);
        int minimumWidth = drawableM34318vf == null ? 0 : drawableM34318vf.getMinimumWidth();
        int minimumHeight = drawableM34318vf != null ? drawableM34318vf.getMinimumHeight() : 0;
        if (iMo41864mj == -1) {
            iMo41864mj = minimumWidth;
        }
        interfaceC8944a.mo41871vf(iMo41864mj);
        if (iMo41873y == -1) {
            iMo41873y = minimumHeight;
        }
        interfaceC8944a.mo41854a(iMo41873y);
    }

    /* JADX INFO: renamed from: vf */
    private int m41893vf(boolean z) {
        if (z) {
            return this.f39693dt.getPaddingStart();
        }
        return this.f39693dt.getPaddingTop();
    }

    /* JADX INFO: renamed from: a */
    private int m41880a(boolean z) {
        if (z) {
            return this.f39693dt.getPaddingEnd();
        }
        return this.f39693dt.getPaddingBottom();
    }

    /* JADX INFO: renamed from: t */
    private int m41888t(boolean z) {
        if (z) {
            return this.f39693dt.getPaddingTop();
        }
        return this.f39693dt.getPaddingStart();
    }

    /* JADX INFO: renamed from: dt */
    private int m41885dt(boolean z) {
        if (z) {
            return this.f39693dt.getPaddingBottom();
        }
        return this.f39693dt.getPaddingEnd();
    }

    /* JADX INFO: renamed from: vf */
    private int m41891vf(View view, boolean z) {
        if (z) {
            return view.getMeasuredWidth();
        }
        return view.getMeasuredHeight();
    }

    /* JADX INFO: renamed from: a */
    private int m41878a(View view, boolean z) {
        if (z) {
            return view.getMeasuredHeight();
        }
        return view.getMeasuredWidth();
    }

    /* JADX INFO: renamed from: vf */
    private int m41892vf(InterfaceC8944a interfaceC8944a, boolean z) {
        if (z) {
            return interfaceC8944a.mo41869vf();
        }
        return interfaceC8944a.mo41852a();
    }

    /* JADX INFO: renamed from: a */
    private int m41879a(InterfaceC8944a interfaceC8944a, boolean z) {
        if (z) {
            return interfaceC8944a.mo41852a();
        }
        return interfaceC8944a.mo41869vf();
    }

    /* JADX INFO: renamed from: t */
    private int m41887t(InterfaceC8944a interfaceC8944a, boolean z) {
        if (z) {
            return interfaceC8944a.mo41861ju();
        }
        return interfaceC8944a.mo41859h();
    }

    /* JADX INFO: renamed from: dt */
    private int m41884dt(InterfaceC8944a interfaceC8944a, boolean z) {
        if (z) {
            return interfaceC8944a.mo41863lg();
        }
        return interfaceC8944a.mo41865qa();
    }

    /* JADX INFO: renamed from: i */
    private int m41886i(InterfaceC8944a interfaceC8944a, boolean z) {
        if (z) {
            return interfaceC8944a.mo41859h();
        }
        return interfaceC8944a.mo41861ju();
    }

    /* JADX INFO: renamed from: w */
    private int m41904w(InterfaceC8944a interfaceC8944a, boolean z) {
        if (z) {
            return interfaceC8944a.mo41865qa();
        }
        return interfaceC8944a.mo41863lg();
    }

    /* JADX INFO: renamed from: vf */
    private boolean m41902vf(View view, int i, int i2, int i3, int i4, InterfaceC8944a interfaceC8944a, int i5, int i6, int i7) {
        if (this.f39693dt.getFlexWrap() == 0) {
            return false;
        }
        if (interfaceC8944a.mo41874z()) {
            return true;
        }
        if (i == 0) {
            return false;
        }
        int maxLine = this.f39693dt.getMaxLine();
        if (maxLine != -1 && maxLine <= i7 + 1) {
            return false;
        }
        int iMo41846vf = this.f39693dt.mo41846vf(view, i5, i6);
        if (iMo41846vf > 0) {
            i4 += iMo41846vf;
        }
        return i2 < i3 + i4;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m41901vf(int i, int i2, C8947t c8947t) {
        return i == i2 - 1 && c8947t.m41935a() != 0;
    }

    /* JADX INFO: renamed from: vf */
    private void m41900vf(List<C8947t> list, C8947t c8947t, int i, int i2) {
        c8947t.f39723ju = i2;
        this.f39693dt.mo41850vf(c8947t);
        c8947t.f39727qa = i;
        list.add(c8947t);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m41897vf(View view, int i) {
        boolean z;
        InterfaceC8944a interfaceC8944a = (InterfaceC8944a) view.getLayoutParams();
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        boolean z2 = true;
        if (measuredWidth < interfaceC8944a.mo41864mj()) {
            measuredWidth = interfaceC8944a.mo41864mj();
        } else if (measuredWidth > interfaceC8944a.mo41858g()) {
            measuredWidth = interfaceC8944a.mo41858g();
        } else {
            z = false;
            if (measuredHeight >= interfaceC8944a.mo41873y()) {
                measuredHeight = interfaceC8944a.mo41873y();
            } else if (measuredHeight > interfaceC8944a.mo41857fo()) {
                measuredHeight = interfaceC8944a.mo41857fo();
            } else {
                z2 = z;
            }
            if (z2) {
                return;
            }
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            m41895vf(i, iMakeMeasureSpec, iMakeMeasureSpec2, view);
            return;
        }
        z = true;
        if (measuredHeight >= interfaceC8944a.mo41873y()) {
        }
        if (z2) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m41913vf(int i, int i2) {
        m41914vf(i, i2, 0);
    }

    /* JADX INFO: renamed from: vf */
    public void m41914vf(int i, int i2, int i3) {
        int size;
        int paddingLeft;
        int paddingRight;
        m41889t(this.f39693dt.getFlexItemCount());
        if (i3 >= this.f39693dt.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f39693dt.getFlexDirection();
        int flexDirection2 = this.f39693dt.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
            int largestMainSize = this.f39693dt.getLargestMainSize();
            if (mode != 1073741824) {
                size = Math.min(largestMainSize, size);
            }
            paddingLeft = this.f39693dt.getPaddingLeft();
            paddingRight = this.f39693dt.getPaddingRight();
        } else if (flexDirection2 == 2 || flexDirection2 == 3) {
            int mode2 = View.MeasureSpec.getMode(i2);
            size = View.MeasureSpec.getSize(i2);
            if (mode2 != 1073741824) {
                size = this.f39693dt.getLargestMainSize();
            }
            paddingLeft = this.f39693dt.getPaddingTop();
            paddingRight = this.f39693dt.getPaddingBottom();
        } else {
            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
        }
        int i4 = paddingLeft + paddingRight;
        int[] iArr = this.f39695vf;
        List<C8947t> flexLinesInternal = this.f39693dt.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        for (int i5 = iArr != null ? iArr[i3] : 0; i5 < size2; i5++) {
            C8947t c8947t = flexLinesInternal.get(i5);
            int i6 = c8947t.f39721i;
            if (i6 < size && c8947t.f39716cz) {
                m41896vf(i, i2, c8947t, size, i4, false);
            } else if (i6 > size && c8947t.f39722jq) {
                m41882a(i, i2, c8947t, size, i4, false);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    private void m41889t(int i) {
        boolean[] zArr = this.f39694i;
        if (zArr == null) {
            this.f39694i = new boolean[Math.max(i, 10)];
        } else if (zArr.length < i) {
            this.f39694i = new boolean[Math.max(zArr.length * 2, i)];
        } else {
            Arrays.fill(zArr, false);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41896vf(int i, int i2, C8947t c8947t, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int iMax;
        double d;
        int i7;
        double d2;
        float f = c8947t.f39718fo;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 < (i5 = c8947t.f39721i)) {
            return;
        }
        float f3 = (i3 - i5) / f;
        c8947t.f39721i = i4 + c8947t.f39730w;
        if (!z) {
            c8947t.f39726mj = Integer.MIN_VALUE;
        }
        int i8 = 0;
        boolean z2 = false;
        int i9 = 0;
        float f4 = 0.0f;
        while (i8 < c8947t.f39731y) {
            int i10 = c8947t.f39725lg + i8;
            View viewMo41842a = this.f39693dt.mo41842a(i10);
            if (viewMo41842a == null || viewMo41842a.getVisibility() == 8) {
                i6 = i5;
            } else {
                InterfaceC8944a interfaceC8944a = (InterfaceC8944a) viewMo41842a.getLayoutParams();
                int flexDirection = this.f39693dt.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    int i11 = i5;
                    int measuredWidth = viewMo41842a.getMeasuredWidth();
                    long[] jArr = this.f39696w;
                    if (jArr != null) {
                        measuredWidth = m41910vf(jArr[i10]);
                    }
                    int measuredHeight = viewMo41842a.getMeasuredHeight();
                    long[] jArr2 = this.f39696w;
                    i6 = i11;
                    if (jArr2 != null) {
                        measuredHeight = m41905a(jArr2[i10]);
                    }
                    if (!this.f39694i[i10] && interfaceC8944a.mo41855dt() > 0.0f) {
                        float fMo41855dt = measuredWidth + (interfaceC8944a.mo41855dt() * f3);
                        if (i8 == c8947t.f39731y - 1) {
                            fMo41855dt += f4;
                            f4 = 0.0f;
                        }
                        int iRound = Math.round(fMo41855dt);
                        if (iRound > interfaceC8944a.mo41858g()) {
                            iRound = interfaceC8944a.mo41858g();
                            this.f39694i[i10] = true;
                            c8947t.f39718fo -= interfaceC8944a.mo41855dt();
                            z2 = true;
                        } else {
                            f4 += fMo41855dt - iRound;
                            double d3 = f4;
                            if (d3 > 1.0d) {
                                iRound++;
                                d = d3 - 1.0d;
                            } else if (d3 < -1.0d) {
                                iRound--;
                                d = d3 + 1.0d;
                            }
                            f4 = (float) d;
                        }
                        int iM41877a = m41877a(i2, interfaceC8944a, c8947t.f39723ju);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewMo41842a.measure(iMakeMeasureSpec, iM41877a);
                        int measuredWidth2 = viewMo41842a.getMeasuredWidth();
                        int measuredHeight2 = viewMo41842a.getMeasuredHeight();
                        m41895vf(i10, iMakeMeasureSpec, iM41877a, viewMo41842a);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i9, measuredHeight + interfaceC8944a.mo41859h() + interfaceC8944a.mo41865qa() + this.f39693dt.mo41845vf(viewMo41842a));
                    c8947t.f39721i += measuredWidth + interfaceC8944a.mo41861ju() + interfaceC8944a.mo41863lg();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo41842a.getMeasuredHeight();
                    long[] jArr3 = this.f39696w;
                    if (jArr3 != null) {
                        measuredHeight3 = m41905a(jArr3[i10]);
                    }
                    int measuredWidth3 = viewMo41842a.getMeasuredWidth();
                    long[] jArr4 = this.f39696w;
                    if (jArr4 != null) {
                        measuredWidth3 = m41910vf(jArr4[i10]);
                    }
                    if (this.f39694i[i10] || interfaceC8944a.mo41855dt() <= f2) {
                        i7 = i5;
                    } else {
                        float fMo41855dt2 = measuredHeight3 + (interfaceC8944a.mo41855dt() * f3);
                        if (i8 == c8947t.f39731y - 1) {
                            fMo41855dt2 += f4;
                            f4 = f2;
                        }
                        int iRound2 = Math.round(fMo41855dt2);
                        if (iRound2 > interfaceC8944a.mo41857fo()) {
                            iRound2 = interfaceC8944a.mo41857fo();
                            this.f39694i[i10] = true;
                            c8947t.f39718fo -= interfaceC8944a.mo41855dt();
                            i7 = i5;
                            z2 = true;
                        } else {
                            f4 += fMo41855dt2 - iRound2;
                            i7 = i5;
                            double d4 = f4;
                            if (d4 > 1.0d) {
                                iRound2++;
                                d2 = d4 - 1.0d;
                            } else if (d4 < -1.0d) {
                                iRound2--;
                                d2 = d4 + 1.0d;
                            }
                            f4 = (float) d2;
                        }
                        int iM41890vf = m41890vf(i, interfaceC8944a, c8947t.f39723ju);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMo41842a.measure(iM41890vf, iMakeMeasureSpec2);
                        measuredWidth3 = viewMo41842a.getMeasuredWidth();
                        int measuredHeight4 = viewMo41842a.getMeasuredHeight();
                        m41895vf(i10, iM41890vf, iMakeMeasureSpec2, viewMo41842a);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i9, measuredWidth3 + interfaceC8944a.mo41861ju() + interfaceC8944a.mo41863lg() + this.f39693dt.mo41845vf(viewMo41842a));
                    c8947t.f39721i += measuredHeight3 + interfaceC8944a.mo41859h() + interfaceC8944a.mo41865qa();
                    i6 = i7;
                }
                c8947t.f39726mj = Math.max(c8947t.f39726mj, iMax);
                i9 = iMax;
            }
            i8++;
            i5 = i6;
            f2 = 0.0f;
        }
        int i12 = i5;
        if (!z2 || i12 == c8947t.f39721i) {
            return;
        }
        m41896vf(i, i2, c8947t, i3, i4, true);
    }

    /* JADX INFO: renamed from: a */
    private void m41882a(int i, int i2, C8947t c8947t, int i3, int i4, boolean z) {
        int i5;
        int i6;
        int iMax;
        int i7 = c8947t.f39721i;
        float f = c8947t.f39732z;
        float f2 = 0.0f;
        if (f <= 0.0f || i3 > i7) {
            return;
        }
        float f3 = (i7 - i3) / f;
        c8947t.f39721i = i4 + c8947t.f39730w;
        if (!z) {
            c8947t.f39726mj = Integer.MIN_VALUE;
        }
        int i8 = 0;
        boolean z2 = false;
        int i9 = 0;
        float f4 = 0.0f;
        while (i8 < c8947t.f39731y) {
            int i10 = c8947t.f39725lg + i8;
            View viewMo41842a = this.f39693dt.mo41842a(i10);
            if (viewMo41842a == null || viewMo41842a.getVisibility() == 8) {
                i5 = i7;
                i6 = i8;
            } else {
                InterfaceC8944a interfaceC8944a = (InterfaceC8944a) viewMo41842a.getLayoutParams();
                int flexDirection = this.f39693dt.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    i5 = i7;
                    int i11 = i8;
                    int measuredWidth = viewMo41842a.getMeasuredWidth();
                    long[] jArr = this.f39696w;
                    if (jArr != null) {
                        measuredWidth = m41910vf(jArr[i10]);
                    }
                    int measuredHeight = viewMo41842a.getMeasuredHeight();
                    long[] jArr2 = this.f39696w;
                    if (jArr2 != null) {
                        measuredHeight = m41905a(jArr2[i10]);
                    }
                    if (this.f39694i[i10] || interfaceC8944a.mo41860i() <= 0.0f) {
                        i6 = i11;
                    } else {
                        float fMo41860i = measuredWidth - (interfaceC8944a.mo41860i() * f3);
                        i6 = i11;
                        if (i6 == c8947t.f39731y - 1) {
                            fMo41860i += f4;
                            f4 = 0.0f;
                        }
                        int iRound = Math.round(fMo41860i);
                        if (iRound < interfaceC8944a.mo41864mj()) {
                            iRound = interfaceC8944a.mo41864mj();
                            this.f39694i[i10] = true;
                            c8947t.f39732z -= interfaceC8944a.mo41860i();
                            z2 = true;
                        } else {
                            f4 += fMo41860i - iRound;
                            double d = f4;
                            if (d > 1.0d) {
                                iRound++;
                                f4 -= 1.0f;
                            } else if (d < -1.0d) {
                                iRound--;
                                f4 += 1.0f;
                            }
                        }
                        int iM41877a = m41877a(i2, interfaceC8944a, c8947t.f39723ju);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, 1073741824);
                        viewMo41842a.measure(iMakeMeasureSpec, iM41877a);
                        int measuredWidth2 = viewMo41842a.getMeasuredWidth();
                        int measuredHeight2 = viewMo41842a.getMeasuredHeight();
                        m41895vf(i10, iMakeMeasureSpec, iM41877a, viewMo41842a);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i9, measuredHeight + interfaceC8944a.mo41859h() + interfaceC8944a.mo41865qa() + this.f39693dt.mo41845vf(viewMo41842a));
                    c8947t.f39721i += measuredWidth + interfaceC8944a.mo41861ju() + interfaceC8944a.mo41863lg();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo41842a.getMeasuredHeight();
                    long[] jArr3 = this.f39696w;
                    if (jArr3 != null) {
                        measuredHeight3 = m41905a(jArr3[i10]);
                    }
                    int measuredWidth3 = viewMo41842a.getMeasuredWidth();
                    long[] jArr4 = this.f39696w;
                    if (jArr4 != null) {
                        measuredWidth3 = m41910vf(jArr4[i10]);
                    }
                    if (this.f39694i[i10] || interfaceC8944a.mo41860i() <= f2) {
                        i5 = i7;
                        i6 = i8;
                    } else {
                        float fMo41860i2 = measuredHeight3 - (interfaceC8944a.mo41860i() * f3);
                        if (i8 == c8947t.f39731y - 1) {
                            fMo41860i2 += f4;
                            f4 = f2;
                        }
                        int iRound2 = Math.round(fMo41860i2);
                        if (iRound2 < interfaceC8944a.mo41873y()) {
                            iRound2 = interfaceC8944a.mo41873y();
                            this.f39694i[i10] = true;
                            c8947t.f39732z -= interfaceC8944a.mo41860i();
                            i5 = i7;
                            i6 = i8;
                            z2 = true;
                        } else {
                            f4 += fMo41860i2 - iRound2;
                            i5 = i7;
                            i6 = i8;
                            double d2 = f4;
                            if (d2 > 1.0d) {
                                iRound2++;
                                f4 -= 1.0f;
                            } else if (d2 < -1.0d) {
                                iRound2--;
                                f4 += 1.0f;
                            }
                        }
                        int iM41890vf = m41890vf(i, interfaceC8944a, c8947t.f39723ju);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, 1073741824);
                        viewMo41842a.measure(iM41890vf, iMakeMeasureSpec2);
                        measuredWidth3 = viewMo41842a.getMeasuredWidth();
                        int measuredHeight4 = viewMo41842a.getMeasuredHeight();
                        m41895vf(i10, iM41890vf, iMakeMeasureSpec2, viewMo41842a);
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i9, measuredWidth3 + interfaceC8944a.mo41861ju() + interfaceC8944a.mo41863lg() + this.f39693dt.mo41845vf(viewMo41842a));
                    c8947t.f39721i += measuredHeight3 + interfaceC8944a.mo41859h() + interfaceC8944a.mo41865qa();
                }
                c8947t.f39726mj = Math.max(c8947t.f39726mj, iMax);
                i9 = iMax;
            }
            i8 = i6 + 1;
            i7 = i5;
            f2 = 0.0f;
        }
        int i12 = i7;
        if (!z2 || i12 == c8947t.f39721i) {
            return;
        }
        m41882a(i, i2, c8947t, i3, i4, true);
    }

    /* JADX INFO: renamed from: vf */
    private int m41890vf(int i, InterfaceC8944a interfaceC8944a, int i2) {
        InterfaceC8948vf interfaceC8948vf = this.f39693dt;
        int iMo41844vf = interfaceC8948vf.mo41844vf(i, interfaceC8948vf.getPaddingLeft() + this.f39693dt.getPaddingRight() + interfaceC8944a.mo41861ju() + interfaceC8944a.mo41863lg() + i2, interfaceC8944a.mo41869vf());
        int size = View.MeasureSpec.getSize(iMo41844vf);
        if (size > interfaceC8944a.mo41858g()) {
            return View.MeasureSpec.makeMeasureSpec(interfaceC8944a.mo41858g(), View.MeasureSpec.getMode(iMo41844vf));
        }
        return size < interfaceC8944a.mo41864mj() ? View.MeasureSpec.makeMeasureSpec(interfaceC8944a.mo41864mj(), View.MeasureSpec.getMode(iMo41844vf)) : iMo41844vf;
    }

    /* JADX INFO: renamed from: a */
    private int m41877a(int i, InterfaceC8944a interfaceC8944a, int i2) {
        InterfaceC8948vf interfaceC8948vf = this.f39693dt;
        int iMo41841a = interfaceC8948vf.mo41841a(i, interfaceC8948vf.getPaddingTop() + this.f39693dt.getPaddingBottom() + interfaceC8944a.mo41859h() + interfaceC8944a.mo41865qa() + i2, interfaceC8944a.mo41852a());
        int size = View.MeasureSpec.getSize(iMo41841a);
        if (size > interfaceC8944a.mo41857fo()) {
            return View.MeasureSpec.makeMeasureSpec(interfaceC8944a.mo41857fo(), View.MeasureSpec.getMode(iMo41841a));
        }
        return size < interfaceC8944a.mo41873y() ? View.MeasureSpec.makeMeasureSpec(interfaceC8944a.mo41873y(), View.MeasureSpec.getMode(iMo41841a)) : iMo41841a;
    }

    /* JADX INFO: renamed from: a */
    public void m41907a(int i, int i2, int i3) {
        int mode;
        int size;
        int flexDirection = this.f39693dt.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i2);
            int size2 = View.MeasureSpec.getSize(i2);
            mode = mode2;
            size = size2;
        } else if (flexDirection == 2 || flexDirection == 3) {
            mode = View.MeasureSpec.getMode(i);
            size = View.MeasureSpec.getSize(i);
        } else {
            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
        }
        List<C8947t> flexLinesInternal = this.f39693dt.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.f39693dt.getSumOfCrossSize() + i3;
            int i4 = 0;
            if (flexLinesInternal.size() == 1) {
                flexLinesInternal.get(0).f39726mj = size - i3;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f39693dt.getAlignContent();
                if (alignContent == 1) {
                    int i5 = size - sumOfCrossSize;
                    C8947t c8947t = new C8947t();
                    c8947t.f39726mj = i5;
                    flexLinesInternal.add(0, c8947t);
                    return;
                }
                if (alignContent == 2) {
                    this.f39693dt.setFlexLines(m41894vf(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize < size) {
                        float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                        ArrayList arrayList = new ArrayList();
                        int size4 = flexLinesInternal.size();
                        float f = 0.0f;
                        while (i4 < size4) {
                            arrayList.add(flexLinesInternal.get(i4));
                            if (i4 != flexLinesInternal.size() - 1) {
                                C8947t c8947t2 = new C8947t();
                                if (i4 == flexLinesInternal.size() - 2) {
                                    c8947t2.f39726mj = Math.round(f + size3);
                                    f = 0.0f;
                                } else {
                                    c8947t2.f39726mj = Math.round(size3);
                                }
                                int i6 = c8947t2.f39726mj;
                                f += size3 - i6;
                                if (f > 1.0f) {
                                    c8947t2.f39726mj = i6 + 1;
                                    f -= 1.0f;
                                } else if (f < -1.0f) {
                                    c8947t2.f39726mj = i6 - 1;
                                    f += 1.0f;
                                }
                                arrayList.add(c8947t2);
                            }
                            i4++;
                        }
                        this.f39693dt.setFlexLines(arrayList);
                        return;
                    }
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.f39693dt.setFlexLines(m41894vf(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    C8947t c8947t3 = new C8947t();
                    c8947t3.f39726mj = size5;
                    for (C8947t c8947t4 : flexLinesInternal) {
                        arrayList2.add(c8947t3);
                        arrayList2.add(c8947t4);
                        arrayList2.add(c8947t3);
                    }
                    this.f39693dt.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f2 = 0.0f;
                    while (i4 < size7) {
                        C8947t c8947t5 = flexLinesInternal.get(i4);
                        float f3 = c8947t5.f39726mj + size6;
                        if (i4 == flexLinesInternal.size() - 1) {
                            f3 += f2;
                            f2 = 0.0f;
                        }
                        int iRound = Math.round(f3);
                        f2 += f3 - iRound;
                        if (f2 > 1.0f) {
                            iRound++;
                            f2 -= 1.0f;
                        } else if (f2 < -1.0f) {
                            iRound--;
                            f2 += 1.0f;
                        }
                        c8947t5.f39726mj = iRound;
                        i4++;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private List<C8947t> m41894vf(List<C8947t> list, int i, int i2) {
        int i3 = (i - i2) / 2;
        ArrayList arrayList = new ArrayList();
        C8947t c8947t = new C8947t();
        c8947t.f39726mj = i3;
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            if (i4 == 0) {
                arrayList.add(c8947t);
            }
            arrayList.add(list.get(i4));
            if (i4 == list.size() - 1) {
                arrayList.add(c8947t);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    public void m41911vf() {
        m41912vf(0);
    }

    /* JADX INFO: renamed from: vf */
    public void m41912vf(int i) {
        View viewMo41842a;
        if (i >= this.f39693dt.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f39693dt.getFlexDirection();
        if (this.f39693dt.getAlignItems() == 4) {
            int[] iArr = this.f39695vf;
            List<C8947t> flexLinesInternal = this.f39693dt.getFlexLinesInternal();
            int size = flexLinesInternal.size();
            for (int i2 = iArr != null ? iArr[i] : 0; i2 < size; i2++) {
                C8947t c8947t = flexLinesInternal.get(i2);
                int i3 = c8947t.f39731y;
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = c8947t.f39725lg + i4;
                    if (i4 < this.f39693dt.getFlexItemCount() && (viewMo41842a = this.f39693dt.mo41842a(i5)) != null && viewMo41842a.getVisibility() != 8) {
                        InterfaceC8944a interfaceC8944a = (InterfaceC8944a) viewMo41842a.getLayoutParams();
                        if (interfaceC8944a.mo41872w() == -1 || interfaceC8944a.mo41872w() == 4) {
                            if (flexDirection == 0 || flexDirection == 1) {
                                m41898vf(viewMo41842a, c8947t.f39726mj, i5);
                            } else if (flexDirection == 2 || flexDirection == 3) {
                                m41883a(viewMo41842a, c8947t.f39726mj, i5);
                            } else {
                                throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                            }
                        }
                    }
                }
            }
            return;
        }
        for (C8947t c8947t2 : this.f39693dt.getFlexLinesInternal()) {
            for (Integer num : c8947t2.f39720h) {
                View viewMo41842a2 = this.f39693dt.mo41842a(num.intValue());
                if (flexDirection == 0 || flexDirection == 1) {
                    m41898vf(viewMo41842a2, c8947t2.f39726mj, num.intValue());
                } else if (flexDirection == 2 || flexDirection == 3) {
                    m41883a(viewMo41842a2, c8947t2.f39726mj, num.intValue());
                } else {
                    throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(flexDirection)));
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41898vf(View view, int i, int i2) {
        int measuredWidth;
        InterfaceC8944a interfaceC8944a = (InterfaceC8944a) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - interfaceC8944a.mo41859h()) - interfaceC8944a.mo41865qa()) - this.f39693dt.mo41845vf(view), interfaceC8944a.mo41873y()), interfaceC8944a.mo41857fo());
        long[] jArr = this.f39696w;
        if (jArr != null) {
            measuredWidth = m41910vf(jArr[i2]);
        } else {
            measuredWidth = view.getMeasuredWidth();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        m41895vf(i2, iMakeMeasureSpec, iMakeMeasureSpec2, view);
    }

    /* JADX INFO: renamed from: a */
    private void m41883a(View view, int i, int i2) {
        int measuredHeight;
        InterfaceC8944a interfaceC8944a = (InterfaceC8944a) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i - interfaceC8944a.mo41861ju()) - interfaceC8944a.mo41863lg()) - this.f39693dt.mo41845vf(view), interfaceC8944a.mo41864mj()), interfaceC8944a.mo41858g());
        long[] jArr = this.f39696w;
        if (jArr != null) {
            measuredHeight = m41905a(jArr[i2]);
        } else {
            measuredHeight = view.getMeasuredHeight();
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, 1073741824);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        m41895vf(i2, iMakeMeasureSpec2, iMakeMeasureSpec, view);
    }

    /* JADX INFO: renamed from: vf */
    public void m41915vf(View view, C8947t c8947t, int i, int i2, int i3, int i4) {
        InterfaceC8944a interfaceC8944a = (InterfaceC8944a) view.getLayoutParams();
        int alignItems = this.f39693dt.getAlignItems();
        if (interfaceC8944a.mo41872w() != -1) {
            alignItems = interfaceC8944a.mo41872w();
        }
        int i5 = c8947t.f39726mj;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.f39693dt.getFlexWrap() != 2) {
                    int i6 = i2 + i5;
                    view.layout(i, (i6 - view.getMeasuredHeight()) - interfaceC8944a.mo41865qa(), i3, i6 - interfaceC8944a.mo41865qa());
                    return;
                } else {
                    view.layout(i, (i2 - i5) + view.getMeasuredHeight() + interfaceC8944a.mo41859h(), i3, (i4 - i5) + view.getMeasuredHeight() + interfaceC8944a.mo41859h());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i5 - view.getMeasuredHeight()) + interfaceC8944a.mo41859h()) - interfaceC8944a.mo41865qa()) / 2;
                if (this.f39693dt.getFlexWrap() != 2) {
                    int i7 = i2 + measuredHeight;
                    view.layout(i, i7, i3, view.getMeasuredHeight() + i7);
                    return;
                } else {
                    int i8 = i2 - measuredHeight;
                    view.layout(i, i8, i3, view.getMeasuredHeight() + i8);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.f39693dt.getFlexWrap() != 2) {
                    int iMax = Math.max(c8947t.f39724l - view.getBaseline(), interfaceC8944a.mo41859h());
                    view.layout(i, i2 + iMax, i3, i4 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((c8947t.f39724l - view.getMeasuredHeight()) + view.getBaseline(), interfaceC8944a.mo41865qa());
                    view.layout(i, i2 - iMax2, i3, i4 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.f39693dt.getFlexWrap() != 2) {
            view.layout(i, i2 + interfaceC8944a.mo41859h(), i3, i4 + interfaceC8944a.mo41859h());
        } else {
            view.layout(i, i2 - interfaceC8944a.mo41865qa(), i3, i4 - interfaceC8944a.mo41865qa());
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m41916vf(View view, C8947t c8947t, boolean z, int i, int i2, int i3, int i4) {
        InterfaceC8944a interfaceC8944a = (InterfaceC8944a) view.getLayoutParams();
        int alignItems = this.f39693dt.getAlignItems();
        if (interfaceC8944a.mo41872w() != -1) {
            alignItems = interfaceC8944a.mo41872w();
        }
        int i5 = c8947t.f39726mj;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (!z) {
                    view.layout(((i + i5) - view.getMeasuredWidth()) - interfaceC8944a.mo41863lg(), i2, ((i3 + i5) - view.getMeasuredWidth()) - interfaceC8944a.mo41863lg(), i4);
                    return;
                } else {
                    view.layout((i - i5) + view.getMeasuredWidth() + interfaceC8944a.mo41861ju(), i2, (i3 - i5) + view.getMeasuredWidth() + interfaceC8944a.mo41861ju(), i4);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i5 - view.getMeasuredWidth()) + C7797w.m34333vf(marginLayoutParams)) - C7797w.m34332a(marginLayoutParams)) / 2;
                if (!z) {
                    view.layout(i + measuredWidth, i2, i3 + measuredWidth, i4);
                    return;
                } else {
                    view.layout(i - measuredWidth, i2, i3 - measuredWidth, i4);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (!z) {
            view.layout(i + interfaceC8944a.mo41861ju(), i2, i3 + interfaceC8944a.mo41861ju(), i4);
        } else {
            view.layout(i - interfaceC8944a.mo41863lg(), i2, i3 - interfaceC8944a.mo41863lg(), i4);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m41895vf(int i, int i2, int i3, View view) {
        long[] jArr = this.f39692a;
        if (jArr != null) {
            jArr[i] = m41906a(i2, i3);
        }
        long[] jArr2 = this.f39696w;
        if (jArr2 != null) {
            jArr2[i] = m41906a(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: com.byazt.mi.dt$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 693, 494})
    public static class a implements Comparable<a> {

        /* JADX INFO: renamed from: a */
        public int f39697a;

        /* JADX INFO: renamed from: vf */
        public int f39698vf;

        private a() {
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            int i = this.f39697a;
            int i2 = aVar.f39697a;
            return i != i2 ? i - i2 : this.f39698vf - aVar.f39698vf;
        }

        public String toString() {
            return "Order{order=" + this.f39697a + ", index=" + this.f39698vf + DinamicTokenizer.TokenRBR;
        }
    }

    /* JADX INFO: renamed from: com.byazt.mi.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 693, 111})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public int f39699a;

        /* JADX INFO: renamed from: vf */
        public List<C8947t> f39700vf;

        /* JADX INFO: renamed from: vf */
        public void m41922vf() {
            this.f39700vf = null;
            this.f39699a = 0;
        }
    }
}
