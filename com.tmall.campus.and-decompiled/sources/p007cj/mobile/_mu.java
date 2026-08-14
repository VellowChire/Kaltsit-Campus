package p007cj.mobile;

import android.view.MotionEvent;
import android.view.View;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import p007cj.mobile.adsdk.lib.utils.dev.ScreenUtils;
import p007cj.p008ad.p009ly.C1244R;

/* JADX INFO: loaded from: classes.dex */
public final class _mu {

    /* JADX INFO: renamed from: _a */
    public final Random f2024_a = new Random();

    /* JADX INFO: renamed from: cj.mobile._mu$_a */
    public class ViewOnTouchListenerC1667_a implements View.OnTouchListener {

        /* JADX INFO: renamed from: _a */
        public final /* synthetic */ View f2025_a;

        public ViewOnTouchListenerC1667_a(View view) {
            this.f2025_a = view;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action == 0) {
                _mu.m979_a(this.f2025_a, view, motionEvent);
                return false;
            }
            if (action != 1) {
                return false;
            }
            _mu.m980_b(this.f2025_a, view, motionEvent);
            return false;
        }
    }

    /* JADX INFO: renamed from: _a */
    public static void m979_a(View view, View view2, MotionEvent motionEvent) {
        Object tag = view2.getTag(C1244R.id.fw_native_view_tag);
        if (view == null || !(tag instanceof _oc)) {
            return;
        }
        view.getLocationOnScreen(new int[2]);
        float rawX = motionEvent.getRawX();
        int rawY = (int) (motionEvent.getRawY() - r0[1]);
        _oc _ocVar = (_oc) tag;
        _ocVar.f2236_a = (int) (rawX - r0[0]);
        _ocVar.f2237_b = rawY;
        _ocVar.f2238_c = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: _b */
    public static void m980_b(View view, View view2, MotionEvent motionEvent) {
        Object tag = view2.getTag(C1244R.id.fw_native_view_tag);
        if (view == null || !(tag instanceof _oc)) {
            return;
        }
        view.getLocationOnScreen(new int[2]);
        float rawX = motionEvent.getRawX();
        int rawY = (int) (motionEvent.getRawY() - r0[1]);
        _oc _ocVar = (_oc) tag;
        _ocVar.f2239_d = (int) (rawX - r0[0]);
        _ocVar.f2240_e = rawY;
        _ocVar.f2241_f = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: _a */
    public final void m981_a(View view, View view2, View view3) {
        if (view == null || view2 == null) {
            return;
        }
        view2.setTag(C1244R.id.fw_native_view_tag, new _oc(view3));
        view2.setOnTouchListener(new ViewOnTouchListenerC1667_a(view));
    }

    /* JADX INFO: renamed from: _a */
    public final void m982_a(View view, C1522_f c1522_f, int i) {
        String str;
        String str2;
        String str3;
        String strValueOf;
        Map<String, String> map;
        if (view == null || c1522_f == null) {
            return;
        }
        try {
            _ll _llVar = c1522_f.f912_u;
            if (_llVar == null || (map = _llVar.f1801_a) == null) {
                str = "0";
                str2 = str;
            } else {
                str = map.get("__HW_W__");
                str2 = c1522_f.f912_u.f1801_a.get("__HW_H__");
            }
            HashMap map2 = new HashMap();
            map2.put("__HW_W__", str);
            map2.put("__HW_H__", str2);
            map2.put("__HW_DENSITY__", String.valueOf(ScreenUtils.getDensity()));
            map2.put("\\$acw\\$", str);
            map2.put("\\$ach\\$", str2);
            Map<String, String> map3 = c1522_f.f911_t;
            if (map3 != null) {
                map2.put("iReportM", map3.get("iReportM"));
            }
            _ob _obVar = c1522_f.f913_v;
            if (_obVar != null) {
                map2.put("__MP_SPEED_ACC__", String.valueOf(_obVar.f2234_d));
                map2.put("__MP_DEGREE__", String.valueOf(_obVar.f2235_e));
            }
            if (i == 1 || i == 5 || i == 7) {
                map2.put("__HW_SLD__", "2");
                map2.put("\\$itm\\$", "2");
                if (_obVar != null) {
                    map2.put("__MP_X_MAX_ACC__", String.valueOf(_obVar.f2231_a));
                    map2.put("__MP_Y_MAX_ACC__", String.valueOf(_obVar.f2232_b));
                    map2.put("__MP_Z_MAX_ACC__", String.valueOf(_obVar.f2233_c));
                    map2.put("__HW_X_MAX_ACC__", String.valueOf(_obVar.f2231_a));
                    map2.put("__HW_Y_MAX_ACC__", String.valueOf(_obVar.f2232_b));
                    map2.put("__HW_Z_MAX_ACC__", String.valueOf(_obVar.f2233_c));
                    map2.put("\\$xma\\$", String.valueOf(_obVar.f2231_a));
                    map2.put("\\$yma\\$", String.valueOf(_obVar.f2232_b));
                    str3 = "\\$zma\\$";
                    strValueOf = String.valueOf(_obVar.f2233_c);
                    map2.put(str3, strValueOf);
                }
            } else {
                map2.put("__HW_SLD__", "0");
                map2.put("\\$itm\\$", "1");
                Object tag = view.getTag(C1244R.id.fw_native_view_tag);
                if (tag instanceof _oc) {
                    _oc _ocVar = (_oc) tag;
                    int i2 = _ocVar.f2242_g;
                    int i3 = -999;
                    if (i2 <= 0 && (i2 = _ocVar.f2236_a) == 0) {
                        i2 = -999;
                    }
                    map2.put("__HW_DOWN_X__", String.valueOf(i2));
                    int i4 = _ocVar.f2243_h;
                    if (i4 <= 0 && (i4 = _ocVar.f2237_b) == 0) {
                        i4 = -999;
                    }
                    map2.put("__HW_DOWN_Y__", String.valueOf(i4));
                    map2.put("__HW_DOWN_TIME__", String.valueOf(_ocVar.f2238_c));
                    int i5 = _ocVar.f2244_i;
                    if (i5 <= 0 && (i5 = _ocVar.f2239_d) == 0) {
                        i5 = -999;
                    }
                    map2.put("__HW_UP_X__", String.valueOf(i5));
                    int i6 = _ocVar.f2245_j;
                    if (i6 <= 0 && (i6 = _ocVar.f2240_e) == 0) {
                        i6 = -999;
                    }
                    map2.put("__HW_UP_Y__", String.valueOf(i6));
                    map2.put("__HW_UP_TIME__", String.valueOf(_ocVar.f2241_f));
                    int i7 = _ocVar.f2242_g;
                    if (i7 <= 0 && (i7 = _ocVar.f2236_a) == 0) {
                        i7 = -999;
                    }
                    map2.put("\\$dx\\$", String.valueOf(i7));
                    int i8 = _ocVar.f2243_h;
                    if (i8 <= 0 && (i8 = _ocVar.f2237_b) == 0) {
                        i8 = -999;
                    }
                    map2.put("\\$dy\\$", String.valueOf(i8));
                    int i9 = _ocVar.f2244_i;
                    if (i9 <= 0 && (i9 = _ocVar.f2239_d) == 0) {
                        i9 = -999;
                    }
                    map2.put("\\$ux\\$", String.valueOf(i9));
                    str3 = "\\$uy\\$";
                    int i10 = _ocVar.f2245_j;
                    if (i10 > 0) {
                        i3 = i10;
                    } else {
                        int i11 = _ocVar.f2240_e;
                        if (i11 != 0) {
                            i3 = i11;
                        }
                    }
                    strValueOf = String.valueOf(i3);
                    map2.put(str3, strValueOf);
                } else {
                    map2.put("__HW_DOWN_X__", "-999");
                    map2.put("__HW_DOWN_Y__", "-999");
                    map2.put("__HW_UP_X__", "-999");
                    map2.put("__HW_UP_Y__", "-999");
                }
            }
            map2.putAll(C1587_i.m762_a(c1522_f.f910_s));
            if (c1522_f.f912_u == null) {
                c1522_f.f912_u = new _ll();
            }
            c1522_f.f912_u.f1802_b = map2;
        } catch (Exception unused) {
        }
    }
}
