package p007cj.mobile;

import android.view.View;
import com.taobao.android.weex_framework.MUSAppMonitor;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class _mt {

    /* JADX INFO: renamed from: _a */
    public static _mu f2021_a;

    /* JADX INFO: renamed from: cj.mobile._mt$_a */
    public class RunnableC1666_a implements Runnable {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ _oc f2022_a;

        /* JADX INFO: renamed from: _b */
        public final /* synthetic */ View f2023_b;

        public RunnableC1666_a(_oc _ocVar, View view) {
            this.f2022_a = _ocVar;
            this.f2023_b = view;
        }

        @Override // java.lang.Runnable
        public final void run() {
            View view;
            _mu _muVar;
            _oc _ocVar = this.f2022_a;
            if (_ocVar == null || (view = this.f2023_b) == null || (_muVar = _mt.f2021_a) == null) {
                return;
            }
            int[] iArr = new int[2];
            int width = view.getWidth();
            int height = view.getHeight();
            if (width == 0 && height == 0) {
                width = view.getMeasuredWidth();
                height = view.getMeasuredHeight();
            }
            iArr[0] = width;
            iArr[1] = height;
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            int i = iArr2[0];
            int i2 = iArr2[1];
            int i3 = iArr[0];
            int i4 = iArr[1];
            int i5 = (i3 / 4) + i;
            int i6 = ((i3 * 3) / 4) + i;
            int i7 = (i4 / 4) + i2;
            int i8 = ((i4 * 3) / 4) + i2;
            int iNextInt = _muVar.f2024_a.nextInt((i6 - i5) + 1) + i5;
            int iNextInt2 = _muVar.f2024_a.nextInt((i8 - i7) + 1) + i7;
            if (iNextInt <= 0 || iNextInt2 <= 0) {
                return;
            }
            _ocVar.f2244_i = iNextInt;
            _ocVar.f2245_j = iNextInt2;
            _ocVar.f2242_g = iNextInt;
            _ocVar.f2243_h = iNextInt2;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m975_a(View view, View view2, View view3) {
        _mu _muVar = f2021_a;
        if (_muVar != null) {
            _muVar.m981_a(view, view2, view3);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m976_a(View view, C1522_f c1522_f) {
        if (f2021_a == null || view == null || c1522_f == null) {
            return;
        }
        _de.m560_a(c1522_f);
        try {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width == 0 && height == 0) {
                view.measure(0, 0);
                width = view.getMeasuredWidth();
                height = view.getMeasuredHeight();
            }
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            HashMap map = new HashMap();
            map.put("__HW_W__", String.valueOf(width));
            map.put("__HW_H__", String.valueOf(height));
            map.put("__HW_SLOT_SCREEN_X__", String.valueOf(i));
            map.put("__HW_SLOT_SCREEN_Y__", String.valueOf(i2));
            map.put("__HW_SHOW_TIME__", MUSAppMonitor.AvailErrorCode.TEMPLATE_ERROR);
            map.put("__HW_MAX_SHOW_RATIO__", "100");
            map.put("__HW_EVENT_TIME__", String.valueOf(System.currentTimeMillis()));
            map.putAll(C1587_i.m762_a(c1522_f.f910_s));
            if (c1522_f.f912_u == null) {
                c1522_f.f912_u = new _ll();
            }
            c1522_f.f912_u.f1801_a = map;
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m977_a(View view, C1522_f c1522_f, int i) {
        _mu _muVar = f2021_a;
        if (_muVar != null) {
            _muVar.m982_a(view, c1522_f, i);
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m978_a(_oc _ocVar, View view) {
        if (view != null) {
            try {
                view.post(new RunnableC1666_a(_ocVar, view));
            } catch (Exception unused) {
            }
        }
    }
}
