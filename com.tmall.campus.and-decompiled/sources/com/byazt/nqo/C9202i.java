package com.byazt.nqo;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.byazt.p433if.LottieAnimationView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.component.sdk.annotation.MainThread;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.nqo.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 892, 73})
public class C9202i {

    /* JADX INFO: renamed from: a */
    public static boolean f40914a = true;

    /* JADX INFO: renamed from: dt */
    public static boolean f40915dt;

    /* JADX INFO: renamed from: i */
    public static boolean f40918i;

    /* JADX INFO: renamed from: ju */
    public static final dt f40919ju;

    /* JADX INFO: renamed from: l */
    public static final vf f40920l;

    /* JADX INFO: renamed from: mj */
    public static boolean f40921mj;

    /* JADX INFO: renamed from: t */
    public static Method f40922t;

    /* JADX INFO: renamed from: vf */
    public static List<i> f40923vf;

    /* JADX INFO: renamed from: w */
    public static Method f40924w;

    /* JADX INFO: renamed from: y */
    public static boolean f40925y;

    /* JADX INFO: renamed from: g */
    public static final Rect f40917g = new Rect();

    /* JADX INFO: renamed from: fo */
    public static final Rect f40916fo = new Rect();

    /* JADX INFO: renamed from: z */
    public static final Rect f40926z = new Rect();

    /* JADX INFO: renamed from: com.byazt.nqo.i$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, 892, 1554})
    public static class dt {

        /* JADX INFO: renamed from: a */
        public boolean f40932a;

        /* JADX INFO: renamed from: dt */
        public boolean f40933dt;

        /* JADX INFO: renamed from: i */
        public boolean f40934i;

        /* JADX INFO: renamed from: t */
        public boolean f40935t;

        /* JADX INFO: renamed from: vf */
        public boolean f40936vf;

        /* JADX INFO: renamed from: w */
        public boolean f40937w;

        private dt() {
        }
    }

    /* JADX INFO: renamed from: com.byazt.nqo.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 892, 304})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public int f40945a;

        /* JADX INFO: renamed from: vf */
        public float f40946vf;

        private vf() {
        }
    }

    static {
        f40920l = new vf();
        f40919ju = new dt();
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public static boolean m43358vf() {
        View view;
        List<i> list = f40923vf;
        if (list == null || list.isEmpty()) {
            return false;
        }
        for (i iVar : list) {
            if (iVar == null || (view = iVar.f40938a) == null || !view.isAttachedToWindow()) {
                return false;
            }
        }
        return true;
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public static void m43334a() {
        f40923vf = null;
        C9199dt.m43305t();
    }

    @MainThread
    /* JADX INFO: renamed from: t */
    public static List<i> m43342t() {
        return f40923vf;
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public static a m43348vf(Activity activity) {
        t tVarM43349vf;
        a aVar = new a();
        if (activity != null && activity.getWindow() != null) {
            View decorView = activity.getWindow().getDecorView();
            ViewGroup viewGroupM43346vf = m43346vf(decorView, decorView.getResources().getDisplayMetrics().widthPixels, decorView.getResources().getDisplayMetrics().heightPixels);
            if (viewGroupM43346vf != null) {
                aVar.f40931vf = viewGroupM43346vf.getClass().getName();
            }
            if (viewGroupM43346vf == null) {
                C9200fo.m43316a();
                return aVar;
            }
            List<i> listM43353vf = m43353vf(viewGroupM43346vf);
            aVar.f40928dt = listM43353vf;
            int iM43288a = C9199dt.m43288a();
            if (iM43288a >= 0 && iM43288a < listM43353vf.size()) {
                tVarM43349vf = new t(iM43288a, 100, "history click");
                C9200fo.m43322vf(tVarM43349vf.f40944vf);
            } else {
                tVarM43349vf = m43349vf(listM43353vf);
                C9200fo.m43323vf(tVarM43349vf.f40944vf, tVarM43349vf.f40942a, tVarM43349vf.f40943t);
            }
            int i2 = tVarM43349vf.f40944vf;
            aVar.f40927a = i2;
            aVar.f40930t = tVarM43349vf.f40942a;
            if (i2 >= 0 && i2 < listM43353vf.size()) {
                aVar.f40929i = listM43353vf.get(aVar.f40927a).m43361vf();
            }
            if (listM43353vf != null && !listM43353vf.isEmpty()) {
                C9199dt.m43305t();
                m43335a(viewGroupM43346vf, listM43353vf);
                C9199dt.m43308vf(tVarM43349vf.f40944vf);
                C9199dt.m43309vf(viewGroupM43346vf);
                f40923vf = listM43353vf;
                C9200fo.m43324vf(listM43353vf.size(), aVar.f40929i);
            } else {
                C9200fo.m43320t();
            }
        }
        return aVar;
    }

    @MainThread
    /* JADX INFO: renamed from: dt */
    public static int m43338dt() {
        View view;
        C9200fo.m43318dt();
        List<i> list = f40923vf;
        if (list == null || list.isEmpty()) {
            return -1;
        }
        for (i iVar : list) {
            if (iVar == null || (view = iVar.f40938a) == null || !view.isAttachedToWindow()) {
                C9200fo.m43319i();
                return -1;
            }
        }
        t tVarM43349vf = m43349vf(list);
        C9200fo.m43317a(tVarM43349vf.f40944vf, tVarM43349vf.f40942a, tVarM43349vf.f40943t);
        return tVarM43349vf.f40944vf;
    }

    /* JADX INFO: renamed from: com.byazt.nqo.i$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 892, 842})
    public static class a {

        /* JADX INFO: renamed from: dt */
        public List<i> f40928dt;

        /* JADX INFO: renamed from: vf */
        public String f40931vf = "";

        /* JADX INFO: renamed from: a */
        public int f40927a = -1;

        /* JADX INFO: renamed from: t */
        public int f40930t = 0;

        /* JADX INFO: renamed from: i */
        public String f40929i = "";

        public String toString() {
            return "Result{bottomBarClassName='" + this.f40931vf + DinamicTokenizer.TokenSQ + ", selectedIndex=" + this.f40927a + ", selectedConfidence=" + this.f40930t + ", tabInfos=" + this.f40928dt + ", selectedTabLabel='" + this.f40929i + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
        }
    }

    /* JADX INFO: renamed from: com.byazt.nqo.i$i */
    @InterfaceC10114vf(m49241vf = {0, 1, 892, 1022})
    public static class i {

        /* JADX INFO: renamed from: a */
        public final View f40938a;

        /* JADX INFO: renamed from: dt */
        public final Rect f40939dt;

        /* JADX INFO: renamed from: t */
        public String f40940t;

        /* JADX INFO: renamed from: vf */
        public final int f40941vf;

        public i(int i, View view, String str, Rect rect) {
            this.f40941vf = i;
            this.f40938a = view;
            this.f40940t = str;
            this.f40939dt = rect;
        }

        /* JADX INFO: renamed from: vf */
        public String m43361vf() {
            if (!C9202i.m43336a(this.f40940t)) {
                return this.f40940t + "_Tab_" + this.f40941vf;
            }
            View view = this.f40938a;
            if (view != null && view.isAttachedToWindow() && Thread.currentThread() == Looper.getMainLooper().getThread()) {
                String strM43332a = C9202i.m43332a(this.f40938a);
                if (!C9202i.m43336a(strM43332a)) {
                    this.f40940t = strM43332a;
                    return strM43332a + "_Tab_" + this.f40941vf;
                }
            }
            return "Tab_" + this.f40941vf;
        }

        public String toString() {
            return "TabInfo{index=" + this.f40941vf + ", tabRoot=" + this.f40938a + ", text='" + this.f40940t + DinamicTokenizer.TokenSQ + ", rect=" + this.f40939dt + DinamicTokenizer.TokenRBR;
        }
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    private static ViewGroup m43346vf(View view, int i2, int i3) {
        return m43347vf(view, i2, i3, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00e9  */
    @MainThread
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ViewGroup m43347vf(View view, int i2, int i3, boolean z) {
        if (!(view instanceof ViewGroup) || view.getVisibility() != 0) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        boolean zM43326vf = C9200fo.m43326vf();
        ArrayList arrayList = new ArrayList(viewGroup.getChildCount());
        for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
            View childAt = viewGroup.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() == 0 && childAt.getWidth() > 0 && childAt.getHeight() > 0) {
                arrayList.add(childAt);
            }
        }
        if (arrayList.size() >= 3 && arrayList.size() <= 6) {
            Rect rect = f40917g;
            rect.setEmpty();
            if (viewGroup.getGlobalVisibleRect(rect)) {
                if (rect.width() >= ((double) i2) * 0.9d) {
                    double d = i3;
                    if (rect.bottom >= 0.9d * d && rect.height() <= d * 0.2d) {
                        int iWidth = rect.width() / arrayList.size();
                        int i5 = iWidth / 2;
                        Iterator it = arrayList.iterator();
                        int iCenterX = -1;
                        while (true) {
                            if (it.hasNext()) {
                                View view2 = (View) it.next();
                                Rect rect2 = f40916fo;
                                rect2.setEmpty();
                                view2.getGlobalVisibleRect(rect2);
                                if (iCenterX != -1 && rect2.centerX() <= iCenterX) {
                                    break;
                                }
                                iCenterX = rect2.centerX();
                                if (Math.abs(rect2.width() - iWidth) > i5) {
                                    rect2.width();
                                    break;
                                }
                            } else {
                                Iterator it2 = arrayList.iterator();
                                while (it2.hasNext()) {
                                    if (((View) it2.next()) instanceof ViewGroup) {
                                        return viewGroup;
                                    }
                                }
                            }
                        }
                        if (zM43326vf && !z) {
                            arrayList.size();
                        }
                    } else if (zM43326vf && !z) {
                        arrayList.size();
                        rect.width();
                        rect.height();
                    }
                }
            }
        } else if (arrayList.size() > 6 && arrayList.size() <= 15) {
            Rect rect3 = f40917g;
            rect3.setEmpty();
            if (viewGroup.getGlobalVisibleRect(rect3) && rect3.width() >= ((double) i2) * 0.9d) {
                double d2 = i3;
                if (rect3.bottom >= 0.9d * d2 && rect3.height() <= d2 * 0.2d) {
                    ArrayList arrayList2 = new ArrayList(arrayList);
                    m43356vf(viewGroup, arrayList2);
                    int size = arrayList2.size();
                    if (size >= 3 && size <= 6) {
                        int iWidth2 = rect3.width();
                        int i6 = iWidth2 / size;
                        int i7 = i6 / 2;
                        int i8 = 0;
                        int iCenterX2 = -1;
                        while (true) {
                            if (i8 < size) {
                                View view3 = (View) arrayList2.get(i8);
                                Rect rect4 = f40916fo;
                                rect4.setEmpty();
                                view3.getGlobalVisibleRect(rect4);
                                if (iCenterX2 != -1 && rect4.centerX() <= iCenterX2 + (iWidth2 * 0.05f)) {
                                    break;
                                }
                                iCenterX2 = rect4.centerX();
                                if (Math.abs(rect4.width() - i6) > i7) {
                                    break;
                                }
                                i8++;
                            } else {
                                Iterator it3 = arrayList2.iterator();
                                while (it3.hasNext()) {
                                    if (((View) it3.next()) instanceof ViewGroup) {
                                        if (zM43326vf) {
                                            arrayList.size();
                                        }
                                        return viewGroup;
                                    }
                                }
                            }
                        }
                        if (zM43326vf && !z) {
                            arrayList.size();
                        }
                    }
                }
            }
        } else if (zM43326vf && !z) {
            arrayList.size();
            arrayList.size();
        }
        for (int i9 = 0; i9 < viewGroup.getChildCount(); i9++) {
            ViewGroup viewGroupM43347vf = m43347vf(viewGroup.getChildAt(i9), i2, i3, false);
            if (viewGroupM43347vf != null) {
                return viewGroupM43347vf;
            }
        }
        return null;
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    private static List<i> m43353vf(ViewGroup viewGroup) {
        List<View> listM43333a = m43333a(viewGroup);
        if (listM43333a.size() > 6) {
            m43356vf(viewGroup, listM43333a);
        }
        ArrayList arrayList = new ArrayList(listM43333a.size());
        for (int i2 = 0; i2 < listM43333a.size(); i2++) {
            View view = listM43333a.get(i2);
            Rect rect = f40926z;
            rect.setEmpty();
            view.getGlobalVisibleRect(rect);
            arrayList.add(new i(i2, view, m43332a(view), new Rect(rect)));
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013f  */
    @MainThread
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void m43356vf(ViewGroup viewGroup, List<View> list) {
        boolean z;
        if (list == null || list.size() < 3) {
            return;
        }
        Rect rect = f40917g;
        rect.setEmpty();
        if (viewGroup.getGlobalVisibleRect(rect)) {
            int iWidth = rect.width();
            int iHeight = rect.height();
            if (iWidth == 0 || iHeight == 0) {
                return;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                View view = list.get(size);
                Rect rect2 = f40916fo;
                rect2.setEmpty();
                view.getGlobalVisibleRect(rect2);
                int iWidth2 = rect2.width();
                int iHeight2 = rect2.height();
                float f = iWidth2;
                float f2 = iWidth;
                if (f >= 0.92f * f2 && iHeight2 >= iHeight * 0.6f) {
                    list.remove(size);
                } else if (f > 0.03f * f2) {
                    float f3 = iHeight2;
                    float f4 = iHeight;
                    if (f3 <= 0.12f * f4) {
                        list.remove(size);
                    } else if (f < f2 * 0.07f || f3 < f4 * 0.35f) {
                        list.remove(size);
                    }
                }
            }
            int size2 = list.size();
            int i2 = 0;
            while (true) {
                int i3 = size2 - 1;
                if (i2 >= i3) {
                    break;
                }
                int i4 = 0;
                while (i4 < i3 - i2) {
                    View view2 = list.get(i4);
                    Rect rect3 = f40916fo;
                    rect3.setEmpty();
                    view2.getGlobalVisibleRect(rect3);
                    int iCenterX = rect3.centerX();
                    int i5 = i4 + 1;
                    View view3 = list.get(i5);
                    rect3.setEmpty();
                    view3.getGlobalVisibleRect(rect3);
                    if (iCenterX > rect3.centerX()) {
                        list.set(i4, view3);
                        list.set(i5, view2);
                    }
                    i4 = i5;
                }
                i2++;
            }
            for (int size3 = list.size() - 1; size3 > 0; size3--) {
                View view4 = list.get(size3);
                int i6 = size3 - 1;
                View view5 = list.get(i6);
                Rect rect4 = new Rect();
                view4.getGlobalVisibleRect(rect4);
                Rect rect5 = new Rect();
                view5.getGlobalVisibleRect(rect5);
                boolean z2 = ((float) Math.abs(rect4.centerX() - rect5.centerX())) <= ((float) iWidth) * 0.06f;
                if (z2 || !Rect.intersects(rect4, rect5)) {
                    z = false;
                } else {
                    new Rect(rect4).intersect(rect5);
                    if (r8.width() * r8.height() >= Math.min(rect4.width() * rect4.height(), rect5.width() * rect5.height()) * 0.35f) {
                        z = true;
                    }
                }
                if (z2 || z) {
                    if (rect4.width() * rect4.height() >= rect5.width() * rect5.height()) {
                        list.remove(i6);
                    } else {
                        list.remove(size3);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static String m43332a(View view) {
        return m43351vf(view, "");
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    private static String m43351vf(View view, String str) {
        CharSequence text;
        if (view != null && view.getVisibility() == 0) {
            if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null) {
                String strTrim = text.toString().trim();
                if (!strTrim.isEmpty() && strTrim.length() <= 8 && (str.isEmpty() || strTrim.length() < str.length())) {
                    str = strTrim;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    str = m43351vf(viewGroup.getChildAt(i2), str);
                }
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static boolean m43336a(String str) {
        return TextUtils.isEmpty(str) || str.trim().length() == 0;
    }

    /* JADX INFO: renamed from: com.byazt.nqo.i$t */
    @InterfaceC10114vf(m49241vf = {0, 1, 892, 1329})
    public static class t {

        /* JADX INFO: renamed from: a */
        public int f40942a;

        /* JADX INFO: renamed from: t */
        public String f40943t;

        /* JADX INFO: renamed from: vf */
        public int f40944vf;

        public t(int i, int i2, String str) {
            this.f40944vf = i;
            this.f40942a = i2;
            this.f40943t = str;
        }
    }

    /* JADX INFO: renamed from: t */
    private static boolean m43343t(String str) {
        if (str == null) {
            return false;
        }
        return str.contains(m43352vf(new byte[]{-36, -82, -80, -33, 125, -121})) || str.contains(m43352vf(new byte[]{-33, -118, -100, -37, -82, 119})) || str.contains(m43352vf(new byte[]{-35, -100, -123, -37, 126, -97})) || str.contains(m43352vf(new byte[]{-34, -85, -112, -33, -120, -89})) || str.contains(m43352vf(new byte[]{-36, -123, -122, -35, -124, -90})) || str.contains(m43352vf(new byte[]{-35, -80, -104, -37, -126, 123})) || str.contains(m43352vf(new byte[]{-36, -86, -79, -37, -128, -98})) || str.contains(m43352vf(new byte[]{-38, -79, -79, -37, -128, -105})) || str.contains(m43352vf(new byte[]{-34, -85, -112}));
    }

    /* JADX INFO: renamed from: vf */
    private static String m43352vf(byte[] bArr) {
        try {
            byte[] bArr2 = new byte[bArr.length];
            for (int i2 = 0; i2 < bArr.length; i2++) {
                bArr2[i2] = (byte) (bArr[i2] + 10);
            }
            return new String(bArr2, "UTF-8");
        } catch (Throwable unused) {
            return "";
        }
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    private static t m43349vf(List<i> list) {
        HashMap map;
        if (list == null || list.isEmpty()) {
            return new t(-1, 0, "no tabs");
        }
        boolean zM43326vf = C9200fo.m43326vf();
        int size = list.size();
        int[] iArr = new int[size];
        if (zM43326vf) {
            map = new HashMap(size);
            for (int i2 = 0; i2 < size; i2++) {
                map.put(Integer.valueOf(i2), new ArrayList());
            }
        } else {
            map = null;
        }
        int[] iArr2 = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr2[i3] = m43331a(list.get(i3).f40938a, list.get(i3).f40940t);
        }
        int iM43345vf = m43345vf(iArr2);
        if (iM43345vf != -1) {
            iArr[iM43345vf] = iArr[iM43345vf] + 5;
            m43357vf(map, iM43345vf, "textColorOdd +5");
        }
        for (int i4 = 0; i4 < size; i4++) {
            i iVar = list.get(i4);
            boolean zM43343t = m43343t(iVar.f40940t);
            dt dtVarM43341t = m43341t(iVar.f40938a);
            if (dtVarM43341t.f40936vf) {
                int i5 = dtVarM43341t.f40932a ? 6 : 0;
                if (dtVarM43341t.f40935t) {
                    i5 += 4;
                }
                if (dtVarM43341t.f40933dt) {
                    i5++;
                }
                if (dtVarM43341t.f40934i) {
                    i5 += 2;
                }
                if (dtVarM43341t.f40937w) {
                    i5++;
                }
                iArr[i4] = iArr[i4] + i5;
                m43357vf(map, i4, "stateHit +".concat(String.valueOf(i5)));
            }
            if (m43339i(iVar.f40938a)) {
                if (zM43343t) {
                    m43357vf(map, i4, "lottie ignored(marketing)");
                } else {
                    iArr[i4] = iArr[i4] + 2;
                    m43357vf(map, i4, "lottieAnimating +2");
                }
            }
        }
        float[] fArr = new float[size];
        for (int i6 = 0; i6 < size; i6++) {
            fArr[i6] = m43337dt(list.get(i6).f40938a);
        }
        int iM43344vf = m43344vf(fArr, 0.15f);
        if (iM43344vf != -1) {
            if (m43343t(list.get(iM43344vf).f40940t)) {
                m43357vf(map, iM43344vf, "alphaOdd ignored(marketing)");
            } else {
                iArr[iM43344vf] = iArr[iM43344vf] + 2;
                m43357vf(map, iM43344vf, "alphaOdd +2");
            }
        }
        int iMax = Integer.MIN_VALUE;
        int i7 = Integer.MIN_VALUE;
        int i8 = -1;
        for (int i9 = 0; i9 < size; i9++) {
            int i10 = iArr[i9];
            if (i10 > i7) {
                i8 = i9;
                i7 = i10;
            }
        }
        if (i7 <= 0) {
            return new t(-1, 0, "no strong signals");
        }
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 != i8) {
                iMax = Math.max(iMax, iArr[i11]);
            }
        }
        return new t(i8, Math.max(0, i7 - iMax) + i7, (!zM43326vf || map == null) ? "" : String.valueOf(map.get(Integer.valueOf(i8))));
    }

    /* JADX INFO: renamed from: vf */
    private static void m43357vf(Map<Integer, List<String>> map, int i2, String str) {
        List<String> list;
        if (map == null || (list = map.get(Integer.valueOf(i2))) == null) {
            return;
        }
        list.add(str);
    }

    @MainThread
    /* JADX INFO: renamed from: t */
    private static dt m43341t(View view) {
        dt dtVar = f40919ju;
        dtVar.f40937w = false;
        dtVar.f40934i = false;
        dtVar.f40933dt = false;
        dtVar.f40935t = false;
        dtVar.f40932a = false;
        dtVar.f40936vf = false;
        m43354vf(view, dtVar);
        dtVar.f40936vf = dtVar.f40932a || dtVar.f40935t || dtVar.f40933dt || dtVar.f40934i || dtVar.f40937w;
        return dtVar;
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    private static void m43354vf(View view, dt dtVar) {
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        if (view.isSelected()) {
            dtVar.f40932a = true;
        }
        if (view.isActivated()) {
            dtVar.f40935t = true;
        }
        if (view.isPressed()) {
            dtVar.f40933dt = true;
        }
        if (view.isFocused()) {
            dtVar.f40934i = true;
        }
        if (m43340mj(view)) {
            dtVar.f40937w = true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                m43354vf(viewGroup.getChildAt(i2), dtVar);
            }
        }
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    private static int m43331a(View view, String str) {
        TextView textView;
        CharSequence text;
        if (view != null && view.getVisibility() == 0) {
            if ((view instanceof TextView) && (text = (textView = (TextView) view).getText()) != null) {
                String strTrim = text.toString().trim();
                if (!strTrim.isEmpty() && (str == null || str.isEmpty() || strTrim.equals(str))) {
                    return textView.getCurrentTextColor();
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    int iM43331a = m43331a(viewGroup.getChildAt(i2), str);
                    if (iM43331a != 0) {
                        return iM43331a;
                    }
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    private static int m43345vf(int[] iArr) {
        if (iArr != null && iArr.length >= 3) {
            HashMap map = new HashMap();
            for (int i2 : iArr) {
                if (i2 != 0) {
                    map.put(Integer.valueOf(i2), Integer.valueOf(((Integer) map.getOrDefault(Integer.valueOf(i2), 0)).intValue() + 1));
                }
            }
            int iIntValue = 0;
            int iIntValue2 = 0;
            for (Map.Entry entry : map.entrySet()) {
                if (((Integer) entry.getValue()).intValue() > iIntValue) {
                    iIntValue = ((Integer) entry.getValue()).intValue();
                    iIntValue2 = ((Integer) entry.getKey()).intValue();
                }
            }
            if (iIntValue >= iArr.length / 2) {
                int i3 = -1;
                int i4 = 0;
                for (int i5 = 0; i5 < iArr.length; i5++) {
                    int i6 = iArr[i5];
                    if (i6 != 0 && i6 != iIntValue2) {
                        i4++;
                        i3 = i5;
                    }
                }
                if (i4 == 1) {
                    return i3;
                }
            }
        }
        return -1;
    }

    @MainThread
    /* JADX INFO: renamed from: dt */
    private static float m43337dt(View view) {
        vf vfVar = f40920l;
        vfVar.f40946vf = 0.0f;
        vfVar.f40945a = 0;
        m43355vf(view, vfVar);
        int i2 = vfVar.f40945a;
        if (i2 == 0) {
            return 1.0f;
        }
        return vfVar.f40946vf / i2;
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    private static void m43355vf(View view, vf vfVar) {
        if (view == null || view.getVisibility() != 0) {
            return;
        }
        if (!(view instanceof ViewGroup)) {
            vfVar.f40946vf += view.getAlpha();
            vfVar.f40945a++;
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            m43355vf(viewGroup.getChildAt(i2), vfVar);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static int m43344vf(float[] fArr, float f) {
        if (fArr != null && fArr.length >= 3) {
            float f2 = 0.0f;
            float f3 = 0.0f;
            for (float f4 : fArr) {
                f3 += f4;
            }
            float length = f3 / fArr.length;
            int i2 = -1;
            for (int i3 = 0; i3 < fArr.length; i3++) {
                float fAbs = Math.abs(fArr[i3] - length);
                if (fAbs > f2) {
                    i2 = i3;
                    f2 = fAbs;
                }
            }
            if (f2 >= f) {
                return i2;
            }
        }
        return -1;
    }

    @MainThread
    /* JADX INFO: renamed from: i */
    private static boolean m43339i(View view) {
        if (view != null && view.getVisibility() == 0) {
            if (m43360w(view)) {
                return true;
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    if (m43339i(viewGroup.getChildAt(i2))) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    private static boolean m43360w(View view) {
        if (view == null || !view.getClass().getSimpleName().contains(LottieAnimationView.f36441vf)) {
            return false;
        }
        if (!f40921mj && !f40925y) {
            try {
                try {
                    Method method = view.getClass().getMethod("isAnimating", new Class[0]);
                    method.setAccessible(true);
                    f40924w = method;
                } catch (Throwable unused) {
                    f40925y = true;
                    f40924w = null;
                }
            } finally {
                f40921mj = true;
            }
        }
        Method method2 = f40924w;
        if (method2 != null && !f40925y) {
            try {
                Object objInvoke = method2.invoke(view, new Object[0]);
                if (objInvoke instanceof Boolean) {
                    if (((Boolean) objInvoke).booleanValue()) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable unused2) {
                f40925y = true;
                f40924w = null;
            }
        }
        return false;
    }

    @MainThread
    /* JADX INFO: renamed from: mj */
    private static boolean m43340mj(View view) {
        if (view != null && view.getVisibility() == 0) {
            if (f40914a) {
                try {
                    if (view.isHovered()) {
                        return true;
                    }
                } catch (NoSuchMethodError unused) {
                    f40914a = false;
                } catch (Throwable unused2) {
                }
            }
            if (!f40915dt && !f40918i) {
                try {
                    try {
                        Method method = View.class.getMethod("isHovered", new Class[0]);
                        method.setAccessible(true);
                        f40922t = method;
                    } catch (Throwable unused3) {
                        f40918i = true;
                        f40922t = null;
                    }
                } finally {
                    f40915dt = true;
                }
            }
            Method method2 = f40922t;
            if (method2 != null && !f40918i) {
                try {
                    Object objInvoke = method2.invoke(view, new Object[0]);
                    if (objInvoke instanceof Boolean) {
                        if (((Boolean) objInvoke).booleanValue()) {
                            return true;
                        }
                    }
                    return false;
                } catch (Throwable unused4) {
                    f40918i = true;
                    f40922t = null;
                }
            }
        }
        return false;
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    private static void m43335a(ViewGroup viewGroup, List<i> list) {
        for (i iVar : list) {
            C9199dt.m43310vf(iVar.f40938a, iVar);
        }
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    private static List<View> m43333a(ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList(viewGroup.getChildCount());
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt != null && childAt.getVisibility() == 0) {
                arrayList.add(childAt);
            }
        }
        return arrayList;
    }
}
