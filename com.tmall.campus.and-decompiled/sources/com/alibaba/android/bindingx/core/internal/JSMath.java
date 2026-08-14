package com.alibaba.android.bindingx.core.internal;

import android.animation.ArgbEvaluator;
import android.graphics.Color;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.alibaba.android.bindingx.core.PlatformManager;
import com.alibaba.p035ha.bizerrorreporter.BizErrorBuilder;
import com.byazt.p428i.C8209z;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class JSMath {
    private static ArgbEvaluator sArgbEvaluator = new ArgbEvaluator();

    private JSMath() {
    }

    public static Object sin() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.1
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.sin(((Double) arrayList.get(0)).doubleValue()));
            }
        };
    }

    public static Object cos() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.2
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.cos(((Double) arrayList.get(0)).doubleValue()));
            }
        };
    }

    public static Object tan() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.3
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.tan(((Double) arrayList.get(0)).doubleValue()));
            }
        };
    }

    public static Object asin() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.4
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.asin(((Double) arrayList.get(0)).doubleValue()));
            }
        };
    }

    public static Object acos() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.5
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.acos(((Double) arrayList.get(0)).doubleValue()));
            }
        };
    }

    public static Object atan() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.6
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.atan(((Double) arrayList.get(0)).doubleValue()));
            }
        };
    }

    public static Object atan2() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.7
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.atan2(((Double) arrayList.get(0)).doubleValue(), ((Double) arrayList.get(1)).doubleValue()));
            }
        };
    }

    public static Object pow() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.8
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.pow(((Double) arrayList.get(0)).doubleValue(), ((Double) arrayList.get(1)).doubleValue()));
            }
        };
    }

    public static Object exp() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.9
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.exp(((Double) arrayList.get(0)).doubleValue()));
            }
        };
    }

    public static Object sqrt() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.10
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.sqrt(((Double) arrayList.get(0)).doubleValue()));
            }
        };
    }

    public static Object cbrt() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.11
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.cbrt(((Double) arrayList.get(0)).doubleValue()));
            }
        };
    }

    public static Object log() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.12
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.log(((Double) arrayList.get(0)).doubleValue()));
            }
        };
    }

    public static Object abs() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.13
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.abs(((Double) arrayList.get(0)).doubleValue()));
            }
        };
    }

    public static Object sign() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.14
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
                if (dDoubleValue > 0.0d) {
                    return 1;
                }
                if (dDoubleValue == 0.0d) {
                    return 0;
                }
                if (dDoubleValue < 0.0d) {
                    return -1;
                }
                return Double.valueOf(Double.NaN);
            }
        };
    }

    public static Object ceil() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.15
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.ceil(((Double) arrayList.get(0)).doubleValue()));
            }
        };
    }

    public static Object floor() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.16
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Double.valueOf(Math.floor(((Double) arrayList.get(0)).doubleValue()));
            }
        };
    }

    public static Object round() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.17
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                return Long.valueOf(Math.round(((Double) arrayList.get(0)).doubleValue()));
            }
        };
    }

    public static Object max() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.18
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                if (arrayList == null) {
                    return null;
                }
                if (arrayList.size() < 1) {
                    return null;
                }
                double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
                int size = arrayList.size();
                for (int i = 1; i < size; i++) {
                    double dDoubleValue2 = ((Double) arrayList.get(i)).doubleValue();
                    if (dDoubleValue2 > dDoubleValue) {
                        dDoubleValue = dDoubleValue2;
                    }
                }
                return Double.valueOf(dDoubleValue);
            }
        };
    }

    public static Object min() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.19
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) {
                if (arrayList == null) {
                    return null;
                }
                if (arrayList.size() < 1) {
                    return null;
                }
                double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
                int size = arrayList.size();
                for (int i = 1; i < size; i++) {
                    double dDoubleValue2 = ((Double) arrayList.get(i)).doubleValue();
                    if (dDoubleValue2 < dDoubleValue) {
                        dDoubleValue = dDoubleValue2;
                    }
                }
                return Double.valueOf(dDoubleValue);
            }
        };
    }

    /* JADX INFO: renamed from: PI */
    public static Object m1880PI() {
        return Double.valueOf(3.141592653589793d);
    }

    /* JADX INFO: renamed from: E */
    public static Object m1879E() {
        return Double.valueOf(2.718281828459045d);
    }

    public static Object rgb() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.20
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
                if (arrayList == null || arrayList.size() < 3) {
                    return null;
                }
                return Integer.valueOf(Color.rgb((int) ((Double) arrayList.get(0)).doubleValue(), (int) ((Double) arrayList.get(1)).doubleValue(), (int) ((Double) arrayList.get(2)).doubleValue()));
            }
        };
    }

    public static Object rgba() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.21
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
                if (arrayList == null || arrayList.size() < 4) {
                    return null;
                }
                return Integer.valueOf(Color.argb((int) (((Double) arrayList.get(3)).doubleValue() * 255.0d), (int) ((Double) arrayList.get(0)).doubleValue(), (int) ((Double) arrayList.get(1)).doubleValue(), (int) ((Double) arrayList.get(2)).doubleValue()));
            }
        };
    }

    public static Object evaluateColor() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.22
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
                int color = JSMath.parseColor((String) arrayList.get(0));
                int color2 = JSMath.parseColor((String) arrayList.get(1));
                return JSMath.sArgbEvaluator.evaluate((float) Math.min(1.0d, Math.max(0.0d, ((Double) arrayList.get(2)).doubleValue())), Integer.valueOf(color), Integer.valueOf(color2));
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int parseColor(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("Unknown color");
        }
        if (str.startsWith(DXBindingXConstant.SINGLE_QUOTE) || str.startsWith("\"")) {
            str = str.substring(1, str.length() - 1);
        }
        int color = Color.parseColor(str);
        return Color.argb(255, Color.red(color), Color.green(color), Color.blue(color));
    }

    public static Object asArray() {
        return new JSFunctionInterface() { // from class: com.alibaba.android.bindingx.core.internal.JSMath.23
            @Override // com.alibaba.android.bindingx.core.internal.JSFunctionInterface
            public Object execute(ArrayList<Object> arrayList) throws JSONException, NumberFormatException {
                return arrayList;
            }
        };
    }

    public static void applyXYToScope(Map<String, Object> map, double d, double d2, PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator) {
        map.put("x", Double.valueOf(iDeviceResolutionTranslator.nativeToWeb(d, new Object[0])));
        map.put("y", Double.valueOf(iDeviceResolutionTranslator.nativeToWeb(d2, new Object[0])));
        map.put("internal_x", Double.valueOf(d));
        map.put("internal_y", Double.valueOf(d2));
    }

    public static void applySpringValueToScope(Map<String, Object> map, double d, double d2) {
        map.put("p", Double.valueOf(d));
        map.put("v", Double.valueOf(d2));
    }

    public static void applyScaleFactorToScope(Map<String, Object> map, double d) {
        map.put("s", Double.valueOf(d));
    }

    public static void applyRotationInDegreesToScope(Map<String, Object> map, double d) {
        map.put(C13009t.f54750k, Double.valueOf(d));
    }

    public static void applyOrientationValuesToScope(Map<String, Object> map, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
        map.put("alpha", Double.valueOf(d));
        map.put(BizErrorBuilder._TARGET, Double.valueOf(d2));
        map.put("gamma", Double.valueOf(d3));
        map.put("dalpha", Double.valueOf(d - d4));
        map.put("dbeta", Double.valueOf(d2 - d5));
        map.put("dgamma", Double.valueOf(d3 - d6));
        map.put("x", Double.valueOf(d7));
        map.put("y", Double.valueOf(d8));
        map.put(C8209z.f35854vf, Double.valueOf(d9));
    }

    public static void applyTimingValuesToScope(Map<String, Object> map, double d) {
        map.put("t", Double.valueOf(d));
    }

    public static void applyScrollValuesToScope(Map<String, Object> map, double d, double d2, double d3, double d4, double d5, double d6, PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator) {
        map.put("x", Double.valueOf(iDeviceResolutionTranslator.nativeToWeb(d, new Object[0])));
        map.put("y", Double.valueOf(iDeviceResolutionTranslator.nativeToWeb(d2, new Object[0])));
        map.put("dx", Double.valueOf(iDeviceResolutionTranslator.nativeToWeb(d3, new Object[0])));
        map.put("dy", Double.valueOf(iDeviceResolutionTranslator.nativeToWeb(d4, new Object[0])));
        map.put("tdx", Double.valueOf(iDeviceResolutionTranslator.nativeToWeb(d5, new Object[0])));
        map.put("tdy", Double.valueOf(iDeviceResolutionTranslator.nativeToWeb(d6, new Object[0])));
        map.put("internal_x", Double.valueOf(d));
        map.put("internal_y", Double.valueOf(d2));
    }
}
