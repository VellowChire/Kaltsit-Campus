package com.taobao.android.dinamic.dinamic;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.taobao.android.dinamic.Dinamic;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamic.DinamicViewUtils;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dinamic.property.DAttrUtils;
import com.taobao.android.dinamic.property.DinamicEventHandlerWorker;
import com.taobao.android.dinamic.property.DinamicProperty;
import com.taobao.android.dinamic.property.ScreenTool;
import com.taobao.android.dinamic.view.DinamicError;
import com.taobao.android.dinamicx.DXDarkModeCenter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicViewAdvancedConstructor {
    private static final String TAG = "DinamicViewAdvancedConstructor";
    private boolean isInitialize = false;
    private boolean isNeedReflect;
    private boolean isRunSuperMethod;
    private List<MethodInfo> methodInfos;

    @Deprecated
    public void applyDefaultProperty(View view) {
    }

    public DinamicViewAdvancedConstructor() {
        DinamicSingleThreadExecutor.executor(new Runnable() { // from class: com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor.1
            @Override // java.lang.Runnable
            public void run() {
                DinamicViewAdvancedConstructor.this.initialize();
            }
        });
    }

    public View initializeView(String str, Context context, AttributeSet attributeSet) {
        return new View(context, attributeSet);
    }

    public View initializeViewWithModule(String str, Context context, AttributeSet attributeSet, DinamicParams dinamicParams) {
        return initializeView(str, context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initialize() {
        this.isNeedReflect = findSetAttributesMethod() == null;
        scanAllDinamicAttrMethods();
        this.isInitialize = true;
    }

    private Method findSetAttributesMethod() {
        try {
            return getClassLoader().loadClass(getClass().getName()).getDeclaredMethod("setAttributes", View.class, Map.class, ArrayList.class, DinamicParams.class);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    public void bindDataImpl(View view, Map<String, Object> map, ArrayList<String> arrayList, DinamicParams dinamicParams) {
        if (needBindData(view, map, dinamicParams)) {
            setAttributes(view, map, arrayList, dinamicParams);
        }
    }

    public void setAttributes(View view, Map<String, Object> map, ArrayList<String> arrayList, DinamicParams dinamicParams) {
        if (arrayList.contains("dBackgroundColor") || arrayList.contains(DAttrConstant.VIEW_CORNER_RADIUS) || arrayList.contains(DAttrConstant.VIEW_BORDER_COLOR) || arrayList.contains(DAttrConstant.VIEW_BORDER_WIDTH)) {
            setBackground(view, (String) map.get(DAttrConstant.VIEW_CORNER_RADIUS), (String) map.get(DAttrConstant.VIEW_BORDER_COLOR), (String) map.get(DAttrConstant.VIEW_BORDER_WIDTH), (String) map.get("dBackgroundColor"));
        }
        if (arrayList.contains(DAttrConstant.VIEW_ALPHA)) {
            setAlpha(view, (String) map.get(DAttrConstant.VIEW_ALPHA));
        }
        if (arrayList.contains(DAttrConstant.VIEW_ACCESSIBILITYTEXT)) {
            setAccessibilityText(view, (String) map.get(DAttrConstant.VIEW_ACCESSIBILITYTEXT));
        }
        if (arrayList.contains(DAttrConstant.VIEW_ACCESSIBILITYTEXT_HIDDEN)) {
            String str = (String) map.get(DAttrConstant.VIEW_ACCESSIBILITYTEXT_HIDDEN);
            if (!TextUtils.isEmpty(str)) {
                setAccessibilityHidden(view, Boolean.valueOf(str).booleanValue());
            } else {
                setAccessibilityHidden(view, true);
            }
        }
        if (arrayList.contains(DAttrConstant.VIEW_DISABLE_DARK_MODE)) {
            setForceDark(view, Boolean.valueOf((String) map.get(DAttrConstant.VIEW_DISABLE_DARK_MODE)).booleanValue());
        }
        if (!this.isInitialize) {
            initialize();
        }
        if (this.isNeedReflect) {
            HashMap map2 = new HashMap();
            for (String str2 : arrayList) {
                map2.put(str2, map.get(str2));
            }
            setSpecificAttributes(view, map2, dinamicParams);
        }
    }

    public void setForceDark(View view, boolean z) {
        if (z) {
            DXDarkModeCenter.disableForceDark(null, view);
        }
    }

    public void setAccessibilityHidden(View view, boolean z) {
        if (z) {
            view.setImportantForAccessibility(2);
        } else {
            view.setImportantForAccessibility(1);
        }
    }

    public final DinamicProperty handleAttributeSet(AttributeSet attributeSet) {
        DinamicProperty dinamicProperty = new DinamicProperty();
        int attributeCount = attributeSet.getAttributeCount();
        if (attributeCount <= 0) {
            return dinamicProperty;
        }
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = attributeSet.getAttributeName(i);
            String attributeValue = attributeSet.getAttributeValue(DinamicConstant.RES_AUTO_NAMESPACE, attributeName);
            if (attributeValue != null) {
                if (attributeName.startsWith(DAttrConstant.VIEW_EVENT_FLAG)) {
                    map3.put(attributeName, attributeValue);
                } else if (attributeValue.startsWith("$") || attributeValue.startsWith(DinamicConstant.DINAMIC_PREFIX_AT)) {
                    map2.put(attributeName, attributeValue);
                } else {
                    map.put(attributeName, attributeValue);
                }
            }
        }
        dinamicProperty.fixedProperty = map;
        dinamicProperty.dinamicProperty = Collections.unmodifiableMap(map2);
        dinamicProperty.eventProperty = Collections.unmodifiableMap(map3);
        return dinamicProperty;
    }

    public void applyDefaultProperty(View view, Map<String, Object> map, DinamicParams dinamicParams) {
        if (!map.containsKey("dBackgroundColor")) {
            view.setBackgroundColor(0);
        }
        if (!map.containsKey(DAttrConstant.VIEW_ALPHA)) {
            view.setAlpha(1.0f);
        }
        applyDefaultProperty(view);
    }

    public void setAlpha(View view, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                view.setAlpha(Float.valueOf(str).floatValue());
                return;
            } catch (NumberFormatException unused) {
                view.setAlpha(1.0f);
                return;
            }
        }
        view.setAlpha(1.0f);
    }

    public void setVisibility(View view, String str) {
        if (TextUtils.equals("visible", str)) {
            view.setVisibility(0);
            return;
        }
        if (TextUtils.equals(DAttrConstant.VISIBILITY_INVISIBLE, str)) {
            view.setVisibility(4);
        } else if (TextUtils.equals(DAttrConstant.VISIBILITY_GONE, str)) {
            view.setVisibility(8);
        } else {
            view.setVisibility(0);
        }
    }

    public void setAccessibilityText(View view, String str) {
        view.setContentDescription(str);
    }

    public void setBackground(View view, String str, String str2, String str3, String str4) {
        Drawable background = view.getBackground();
        if (background != null && (background instanceof GradientDrawable)) {
            GradientDrawable gradientDrawable = (GradientDrawable) background;
            int color = DAttrUtils.parseColor(str4, 0);
            if (!TextUtils.isEmpty(str4)) {
                gradientDrawable.setColor(color);
            }
            if (!TextUtils.isEmpty(str)) {
                gradientDrawable.setCornerRadius(ScreenTool.getPx(view.getContext(), str, 0));
            }
            if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
                return;
            }
            gradientDrawable.setStroke(ScreenTool.getPx(view.getContext(), str3, 0), DAttrUtils.parseColor(str2, color));
            return;
        }
        if (!TextUtils.isEmpty(str) || !TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
            int color2 = DAttrUtils.parseColor(str4, 0);
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            int px = ScreenTool.getPx(view.getContext(), str, 0);
            int color3 = DAttrUtils.parseColor(str2, color2);
            int px2 = ScreenTool.getPx(view.getContext(), str3, 0);
            gradientDrawable2.setCornerRadius(px);
            gradientDrawable2.setShape(0);
            gradientDrawable2.setColor(color2);
            if (px2 > 0) {
                gradientDrawable2.setStroke(px2, color3);
            }
            view.setBackground(gradientDrawable2);
            return;
        }
        view.setBackgroundColor(DAttrUtils.parseColor(str4, 0));
    }

    public ClassLoader getClassLoader() {
        return getClass().getClassLoader();
    }

    public Class getDebugClass() {
        try {
            return getClassLoader().loadClass(getClass().getName());
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static class MethodInfo {
        String[] attrSet;
        Method method;
        Class[] params;

        public MethodInfo(Method method, String[] strArr, Class[] clsArr) {
            this.method = method;
            this.attrSet = strArr;
            this.params = clsArr;
        }
    }

    private void scanAllDinamicAttrMethods() {
        try {
            this.methodInfos = new ArrayList();
            for (Method method : getClassLoader().loadClass(getClass().getName()).getMethods()) {
                if (method.isAnnotationPresent(DinamicAttr.class)) {
                    String[] strArrAttrSet = ((DinamicAttr) method.getAnnotation(DinamicAttr.class)).attrSet();
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (strArrAttrSet.length > 0 && parameterTypes.length > 0 && parameterTypes.length - strArrAttrSet.length == 1) {
                        this.methodInfos.add(new MethodInfo(method, strArrAttrSet, parameterTypes));
                    } else if (Dinamic.isDebugable()) {
                        DinamicLog.m78462d(Dinamic.TAG, "Senioronstructor scanAllDinamicAttrMethods function info error");
                    }
                }
            }
        } catch (Throwable th) {
            if (Dinamic.isDebugable()) {
                DinamicLog.m78468w(Dinamic.TAG, th, "Senioronstructor scanAllDinamicAttrMethods exception");
            }
        }
    }

    private MethodInfo findMethodForAttr(String str) {
        for (MethodInfo methodInfo : this.methodInfos) {
            for (String str2 : methodInfo.attrSet) {
                if (TextUtils.equals(str, str2)) {
                    return methodInfo;
                }
            }
        }
        return null;
    }

    public boolean needBindData(View view, Map<String, Object> map, DinamicParams dinamicParams) {
        if (map.containsKey(DAttrConstant.VIEW_VISIBILITY)) {
            Object obj = map.get(DAttrConstant.VIEW_VISIBILITY);
            if (obj instanceof String) {
                setVisibility(view, (String) obj);
            }
        }
        return view.getVisibility() != 8;
    }

    private void setSpecificAttributes(View view, Map<String, Object> map, DinamicParams dinamicParams) {
        Object dinamicContext;
        View view2 = view;
        List<MethodInfo> list = this.methodInfos;
        if (list == null || list.size() == 0) {
            return;
        }
        DinamicProperty viewProperty = DinamicViewUtils.getViewProperty(view);
        Map<String, Object> map2 = viewProperty.fixedProperty;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (TextUtils.equals((String) it.next(), entry.getKey())) {
                        break;
                    }
                } else {
                    MethodInfo methodInfoFindMethodForAttr = findMethodForAttr(entry.getKey());
                    if (methodInfoFindMethodForAttr != null) {
                        Method method = methodInfoFindMethodForAttr.method;
                        String[] strArr = methodInfoFindMethodForAttr.attrSet;
                        Class[] clsArr = methodInfoFindMethodForAttr.params;
                        if (strArr.length > 1) {
                            arrayList.addAll(Arrays.asList(strArr));
                        }
                        Object[] objArr = new Object[clsArr.length];
                        int i = 0;
                        if (!clsArr[0].isInstance(view2)) {
                            dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_VIEW_EXCEPTION, viewProperty.viewIdentify);
                            if (Dinamic.isDebugable()) {
                                DinamicLog.m78466i(Dinamic.TAG, "Senioronstructor first param class not match");
                            }
                        } else {
                            objArr[0] = view2;
                            while (i < strArr.length) {
                                if ("module".equals(strArr[i])) {
                                    dinamicContext = dinamicParams.getModule();
                                } else if (DAttrConstant.DINAMIC_CONTEXT.equals(strArr[i])) {
                                    dinamicContext = dinamicParams.getDinamicContext();
                                } else if (DAttrConstant.DINAMIC_PARAMS.equals(strArr[i])) {
                                    dinamicContext = dinamicParams;
                                } else if (map.containsKey(strArr[i])) {
                                    dinamicContext = map.get(strArr[i]);
                                } else {
                                    dinamicContext = map2.get(strArr[i]);
                                }
                                int i2 = i + 1;
                                if (clsArr[i2].isInstance(dinamicContext)) {
                                    objArr[i2] = dinamicContext;
                                } else {
                                    if (dinamicContext != null) {
                                        dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_VIEW_EXCEPTION, viewProperty.viewIdentify);
                                    }
                                    if (Dinamic.isDebugable()) {
                                        DinamicLog.m78466i(Dinamic.TAG, String.format("AdvancedConstructor %s value is null or not exist", strArr[i]));
                                    }
                                    objArr[i2] = null;
                                }
                                i = i2;
                            }
                            try {
                                method.invoke(this, objArr);
                            } catch (Exception e) {
                                dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_VIEW_EXCEPTION, viewProperty.viewIdentify);
                                if (Dinamic.isDebugable()) {
                                    DinamicLog.m78468w(Dinamic.TAG, e, "AdvancedConstructor method invoke exception");
                                }
                            }
                            view2 = view;
                        }
                    }
                }
            }
        }
    }

    public void setEvents(View view, DinamicParams dinamicParams) {
        new DinamicEventHandlerWorker().bindEventHandler(view, dinamicParams);
    }
}
