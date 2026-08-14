package com.taobao.android.dinamicx.bindingx;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.android.bindingx.plugin.android.NativeBindingX;
import com.alibaba.android.bindingx.plugin.android.NativeCallback;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamicx.DXBaseClass;
import com.taobao.android.dinamicx.DXEngineContext;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.android.dinamicx.DXPublicConstant;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.bindingx.DXBindingXStateChangeEvent;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.util.JSONUtils;
import com.taobao.android.dinamicx.widget.DXTextViewWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DXBindingXManager extends DXBaseClass {
    NativeBindingX bindingX;
    DXBindingXScrollHandler scrollHandler;

    public DXBindingXManager(@NonNull DXEngineContext dXEngineContext) {
        super(dXEngineContext);
        DXBindingXNativeViewFinder dXBindingXNativeViewFinder = new DXBindingXNativeViewFinder();
        DXBindingXViewUpdateManager dXBindingXViewUpdateManager = new DXBindingXViewUpdateManager();
        DXBindingXScrollHandler dXBindingXScrollHandler = new DXBindingXScrollHandler();
        this.scrollHandler = dXBindingXScrollHandler;
        this.bindingX = NativeBindingX.create(dXBindingXNativeViewFinder, null, dXBindingXViewUpdateManager, dXBindingXScrollHandler);
    }

    public DXBindingXSpec parseBindingXSpec(DinamicXEngine dinamicXEngine, String str, JSONObject jSONObject, Map<String, Object> map) {
        JSONObject jSONObject2;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        if (jSONObject == null || (jSONObject2 = jSONObject.getJSONObject(str)) == null) {
            return null;
        }
        DXBindingXSpec dXBindingXSpec = new DXBindingXSpec();
        dXBindingXSpec.name = str;
        dXBindingXSpec.eventType = jSONObject2.getString("eventType");
        dXBindingXSpec.specOriginMap = jSONObject2;
        dXBindingXSpec.useConstantArgs = "true".equalsIgnoreCase(jSONObject2.getString(DXBindingXConstant.USE_CONSTANT_ARGS));
        if (map != null && map.containsKey(DXBindingXConstant.RESET_ON_STOP)) {
            string = (String) map.get(DXBindingXConstant.RESET_ON_STOP);
        } else {
            string = jSONObject2.getString(DXBindingXConstant.RESET_ON_STOP);
        }
        if (!TextUtils.isEmpty(string)) {
            dXBindingXSpec.resetOnStop = !string.equalsIgnoreCase("false");
        }
        if (map != null && map.containsKey(DXBindingXConstant.RESET_ON_FINISH)) {
            string2 = (String) map.get(DXBindingXConstant.RESET_ON_FINISH);
        } else {
            string2 = jSONObject2.getString(DXBindingXConstant.RESET_ON_FINISH);
        }
        if (!TextUtils.isEmpty(string2)) {
            dXBindingXSpec.resetOnFinish = !string2.equalsIgnoreCase("false");
        }
        if (!dXBindingXSpec.resetOnStop) {
            if (map != null && map.containsKey(DXBindingXConstant.UPDATE_FLATTEN_ONLY_ON_STOP)) {
                string5 = (String) map.get(DXBindingXConstant.UPDATE_FLATTEN_ONLY_ON_STOP);
            } else {
                string5 = jSONObject2.getString(DXBindingXConstant.UPDATE_FLATTEN_ONLY_ON_STOP);
            }
            if (!TextUtils.isEmpty(string5)) {
                dXBindingXSpec.updateFlattenOnlyOnStop = "true".equalsIgnoreCase(string5);
            }
        }
        if (!dXBindingXSpec.resetOnFinish) {
            if (map != null && map.containsKey(DXBindingXConstant.UPDATE_FLATTEN_ONLY_ON_FINISH)) {
                string4 = (String) map.get(DXBindingXConstant.UPDATE_FLATTEN_ONLY_ON_FINISH);
            } else {
                string4 = jSONObject2.getString(DXBindingXConstant.UPDATE_FLATTEN_ONLY_ON_FINISH);
            }
            if (!TextUtils.isEmpty(string4)) {
                dXBindingXSpec.updateFlattenOnlyOnFinish = "true".equalsIgnoreCase(string4);
            }
        }
        if (map != null && map.containsKey("repeat")) {
            string3 = (String) map.get("repeat");
        } else {
            string3 = jSONObject2.getString("repeat");
        }
        if (!TextUtils.isEmpty(string3)) {
            dXBindingXSpec.repeat = string3.equals("true");
        }
        dXBindingXSpec.propsJsonArray = jSONObject2.getJSONArray("props");
        dXBindingXSpec.exitExpression = jSONObject2.getJSONObject(DXBindingXConstant.EXIT_EXPRESSION);
        processTransformed(dinamicXEngine, dXBindingXSpec, map);
        return dXBindingXSpec;
    }

    private void processTransformed(DinamicXEngine dinamicXEngine, DXBindingXSpec dXBindingXSpec, Map<String, Object> map) {
        JSONArray jSONArray = dXBindingXSpec.propsJsonArray;
        if (jSONArray != null) {
            int size = jSONArray.size();
            for (int i = 0; i < size; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                transformPropAST(dinamicXEngine, jSONObject.getJSONObject("expression").getJSONObject(DXBindingXConstant.TRANSFORMED), map, needProcessDefaultAP(jSONObject));
            }
        }
        JSONObject jSONObject2 = dXBindingXSpec.exitExpression;
        if (jSONObject2 != null) {
            transformPropAST(dinamicXEngine, jSONObject2.getJSONObject(DXBindingXConstant.TRANSFORMED), map, false);
        }
        if (jSONArray != null) {
            for (int i2 = 0; i2 < jSONArray.size(); i2++) {
                JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                String string = jSONObject3.getString(DXBindingXConstant.ELEMENT);
                if (!TextUtils.isEmpty(string) && string.startsWith("$")) {
                    jSONObject3.put(DXBindingXConstant.ELEMENT, (Object) processElementDollar(map, string));
                }
            }
        }
    }

    private boolean needProcessDefaultAP(JSONObject jSONObject) {
        String string = jSONObject.getString(DXBindingXConstant.PROPERTY);
        return "transform.translate".equals(string) || "transform.translateX".equals(string) || "transform.translateY".equals(string) || "width".equals(string) || "height".equals(string);
    }

    private void processPropValue(DXWidgetNode dXWidgetNode, JSONObject jSONObject, int i, boolean z) {
        DXWidgetNode dXWidgetNodeQueryWTByUserId;
        DXWidgetNode dXWidgetNodeQueryWidgetNodeByUserId;
        ViewGroup.LayoutParams layoutParams;
        View nativeView;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        View nativeView2;
        ViewGroup.LayoutParams layoutParams4;
        View nativeView3;
        Drawable background;
        View nativeView4;
        View nativeView5;
        View nativeView6;
        View nativeView7;
        View nativeView8;
        View nativeView9;
        View nativeView10;
        View nativeView11;
        View nativeView12;
        View nativeView13;
        View nativeView14;
        String string = jSONObject.getString(DXBindingXConstant.PROPERTY);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        WeakReference weakReference = (WeakReference) jSONObject.get(DXBindingXConstant.ELEMENT_WIDGETNODE);
        if (weakReference == null || weakReference.get() == null) {
            String strSplitElement = splitElement(jSONObject.getString(DXBindingXConstant.ELEMENT));
            if ("this".equalsIgnoreCase(strSplitElement)) {
                dXWidgetNodeQueryWTByUserId = dXWidgetNode;
            } else {
                dXWidgetNodeQueryWTByUserId = !DXConfigCenter.useNewQueryNodeByIdBiztype(dXWidgetNode.getDXRuntimeContext()) ? dXWidgetNode.queryWTByUserId(strSplitElement) : null;
            }
            dXWidgetNodeQueryWidgetNodeByUserId = dXWidgetNodeQueryWTByUserId == null ? dXWidgetNode.queryWidgetNodeByUserId(strSplitElement) : dXWidgetNodeQueryWTByUserId;
            if (dXWidgetNodeQueryWidgetNodeByUserId == null) {
                return;
            } else {
                jSONObject.put(DXBindingXConstant.ELEMENT_WIDGETNODE, (Object) new WeakReference(dXWidgetNodeQueryWidgetNodeByUserId));
            }
        } else {
            dXWidgetNodeQueryWidgetNodeByUserId = (DXWidgetNode) weakReference.get();
        }
        if ("opacity".equals(string)) {
            if (i != 1) {
                if (i == 2 && (nativeView14 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView()) != null) {
                    nativeView14.setAlpha(dXWidgetNodeQueryWidgetNodeByUserId.getAlpha());
                    return;
                }
                return;
            }
            View nativeView15 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView();
            if (nativeView15 == null) {
                return;
            }
            if (!z) {
                dXWidgetNodeQueryWidgetNodeByUserId.setAlpha(nativeView15.getAlpha());
            }
            DXWidgetNode flatten = getFlatten(dXWidgetNodeQueryWidgetNodeByUserId);
            if (flatten != null) {
                flatten.setAlpha(nativeView15.getAlpha());
                return;
            }
            return;
        }
        if ("transform.translate".equals(string)) {
            if (i != 1) {
                if (i == 2 && (nativeView13 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView()) != null) {
                    nativeView13.setTranslationX(dXWidgetNodeQueryWidgetNodeByUserId.getTranslateX());
                    nativeView13.setTranslationY(dXWidgetNodeQueryWidgetNodeByUserId.getTranslateY());
                    return;
                }
                return;
            }
            View nativeView16 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView();
            if (nativeView16 == null) {
                return;
            }
            float translationX = nativeView16.getTranslationX();
            float translationY = nativeView16.getTranslationY();
            if (!z) {
                dXWidgetNodeQueryWidgetNodeByUserId.setTranslateX(translationX);
                dXWidgetNodeQueryWidgetNodeByUserId.setTranslateY(translationY);
            }
            DXWidgetNode flatten2 = getFlatten(dXWidgetNodeQueryWidgetNodeByUserId);
            if (flatten2 != null) {
                flatten2.setTranslateX(translationX);
                flatten2.setTranslateY(translationY);
                return;
            }
            return;
        }
        if ("transform.translateX".equals(string)) {
            if (i != 1) {
                if (i == 2 && (nativeView12 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView()) != null) {
                    nativeView12.setTranslationX(dXWidgetNodeQueryWidgetNodeByUserId.getTranslateX());
                    return;
                }
                return;
            }
            View nativeView17 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView();
            if (nativeView17 == null) {
                return;
            }
            float translationX2 = nativeView17.getTranslationX();
            if (!z) {
                dXWidgetNodeQueryWidgetNodeByUserId.setTranslateX(translationX2);
            }
            DXWidgetNode flatten3 = getFlatten(dXWidgetNodeQueryWidgetNodeByUserId);
            if (flatten3 != null) {
                flatten3.setTranslateX(translationX2);
                return;
            }
            return;
        }
        if ("transform.translateY".equals(string)) {
            if (i != 1) {
                if (i == 2 && (nativeView11 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView()) != null) {
                    nativeView11.setTranslationY(dXWidgetNodeQueryWidgetNodeByUserId.getTranslateY());
                    return;
                }
                return;
            }
            View nativeView18 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView();
            if (nativeView18 == null) {
                return;
            }
            float translationY2 = nativeView18.getTranslationY();
            if (!z) {
                dXWidgetNodeQueryWidgetNodeByUserId.setTranslateY(translationY2);
            }
            DXWidgetNode flatten4 = getFlatten(dXWidgetNodeQueryWidgetNodeByUserId);
            if (flatten4 != null) {
                flatten4.setTranslateY(translationY2);
                return;
            }
            return;
        }
        if ("transform.scale".equals(string)) {
            if (i != 1) {
                if (i == 2 && (nativeView10 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView()) != null) {
                    nativeView10.setScaleX(dXWidgetNodeQueryWidgetNodeByUserId.getScaleX());
                    nativeView10.setScaleY(dXWidgetNodeQueryWidgetNodeByUserId.getScaleY());
                    return;
                }
                return;
            }
            View nativeView19 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView();
            if (nativeView19 == null) {
                return;
            }
            float scaleX = nativeView19.getScaleX();
            float scaleY = nativeView19.getScaleY();
            if (!z) {
                dXWidgetNodeQueryWidgetNodeByUserId.setScaleX(scaleX);
                dXWidgetNodeQueryWidgetNodeByUserId.setScaleY(scaleY);
            }
            DXWidgetNode flatten5 = getFlatten(dXWidgetNodeQueryWidgetNodeByUserId);
            if (flatten5 != null) {
                flatten5.setScaleX(scaleX);
                flatten5.setScaleY(scaleY);
                return;
            }
            return;
        }
        if ("transform.scaleX".equals(string)) {
            if (i != 1) {
                if (i == 2 && (nativeView9 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView()) != null) {
                    nativeView9.setScaleX(dXWidgetNodeQueryWidgetNodeByUserId.getScaleX());
                    return;
                }
                return;
            }
            View nativeView20 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView();
            if (nativeView20 == null) {
                return;
            }
            float scaleX2 = nativeView20.getScaleX();
            if (!z) {
                dXWidgetNodeQueryWidgetNodeByUserId.setScaleX(scaleX2);
            }
            DXWidgetNode flatten6 = getFlatten(dXWidgetNodeQueryWidgetNodeByUserId);
            if (flatten6 != null) {
                flatten6.setScaleX(scaleX2);
                return;
            }
            return;
        }
        if ("transform.scaleY".equals(string)) {
            if (i != 1) {
                if (i == 2 && (nativeView8 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView()) != null) {
                    nativeView8.setScaleY(dXWidgetNodeQueryWidgetNodeByUserId.getScaleY());
                    return;
                }
                return;
            }
            View nativeView21 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView();
            if (nativeView21 == null) {
                return;
            }
            float scaleY2 = nativeView21.getScaleY();
            if (!z) {
                dXWidgetNodeQueryWidgetNodeByUserId.setScaleY(scaleY2);
            }
            DXWidgetNode flatten7 = getFlatten(dXWidgetNodeQueryWidgetNodeByUserId);
            if (flatten7 != null) {
                flatten7.setScaleY(scaleY2);
                return;
            }
            return;
        }
        if ("transform.rotateX".equals(string)) {
            if (i != 1) {
                if (i == 2 && (nativeView7 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView()) != null) {
                    nativeView7.setRotationX(dXWidgetNodeQueryWidgetNodeByUserId.getRotationX());
                    return;
                }
                return;
            }
            View nativeView22 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView();
            if (nativeView22 == null) {
                return;
            }
            float rotationX = nativeView22.getRotationX();
            if (!z) {
                dXWidgetNodeQueryWidgetNodeByUserId.setRotationX(rotationX);
            }
            DXWidgetNode flatten8 = getFlatten(dXWidgetNodeQueryWidgetNodeByUserId);
            if (flatten8 != null) {
                flatten8.setRotationX(rotationX);
                return;
            }
            return;
        }
        if ("transform.rotateY".equals(string)) {
            if (i != 1) {
                if (i == 2 && (nativeView6 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView()) != null) {
                    nativeView6.setRotationY(dXWidgetNodeQueryWidgetNodeByUserId.getRotationY());
                    return;
                }
                return;
            }
            View nativeView23 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView();
            if (nativeView23 == null) {
                return;
            }
            float rotationY = nativeView23.getRotationY();
            if (!z) {
                dXWidgetNodeQueryWidgetNodeByUserId.setRotationY(rotationY);
            }
            DXWidgetNode flatten9 = getFlatten(dXWidgetNodeQueryWidgetNodeByUserId);
            if (flatten9 != null) {
                flatten9.setRotationY(rotationY);
                return;
            }
            return;
        }
        if ("transform.rotateZ".equals(string)) {
            if (i != 1) {
                if (i == 2 && (nativeView5 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView()) != null) {
                    nativeView5.setRotation(dXWidgetNodeQueryWidgetNodeByUserId.getRotationZ());
                    return;
                }
                return;
            }
            View nativeView24 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView();
            if (nativeView24 == null) {
                return;
            }
            float rotation = nativeView24.getRotation();
            if (!z) {
                dXWidgetNodeQueryWidgetNodeByUserId.setRotationZ(rotation);
            }
            DXWidgetNode flatten10 = getFlatten(dXWidgetNodeQueryWidgetNodeByUserId);
            if (flatten10 != null) {
                flatten10.setRotationZ(rotation);
                return;
            }
            return;
        }
        if ("background-color".equals(string)) {
            if (i != 1) {
                if (i == 2 && (nativeView4 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView()) != null) {
                    nativeView4.setBackgroundColor(dXWidgetNodeQueryWidgetNodeByUserId.getBackGroundColor());
                    return;
                }
                return;
            }
            View nativeView25 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView();
            if (nativeView25 == null || (background = nativeView25.getBackground()) == null || !(background instanceof ColorDrawable)) {
                return;
            }
            if (!z) {
                dXWidgetNodeQueryWidgetNodeByUserId.setBackGroundColor(((ColorDrawable) background).getColor());
            }
            DXWidgetNode flatten11 = getFlatten(dXWidgetNodeQueryWidgetNodeByUserId);
            if (flatten11 == null) {
                return;
            }
            flatten11.setBackGroundColor(((ColorDrawable) background).getColor());
            return;
        }
        if ("color".equals(string)) {
            if (dXWidgetNodeQueryWidgetNodeByUserId instanceof DXTextViewWidgetNode) {
                if (i != 1) {
                    if (i == 2 && (nativeView3 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView()) != null && (nativeView3 instanceof TextView)) {
                        ((TextView) nativeView3).setTextColor(((DXTextViewWidgetNode) dXWidgetNodeQueryWidgetNodeByUserId).getTextColor());
                        return;
                    }
                    return;
                }
                View nativeView26 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView();
                if (nativeView26 == null || !(nativeView26 instanceof TextView)) {
                    return;
                }
                int currentTextColor = ((TextView) nativeView26).getCurrentTextColor();
                if (!z) {
                    ((DXTextViewWidgetNode) dXWidgetNodeQueryWidgetNodeByUserId).setTextColor(currentTextColor);
                }
                DXWidgetNode flatten12 = getFlatten(dXWidgetNodeQueryWidgetNodeByUserId);
                if (flatten12 == null || !(flatten12 instanceof DXTextViewWidgetNode)) {
                    return;
                }
                ((DXTextViewWidgetNode) flatten12).setTextColor(currentTextColor);
                return;
            }
            return;
        }
        if ("width".equals(string)) {
            if (i != 1) {
                if (i != 2 || (nativeView2 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView()) == null || (layoutParams4 = nativeView2.getLayoutParams()) == null) {
                    return;
                }
                layoutParams4.width = dXWidgetNodeQueryWidgetNodeByUserId.getMeasuredWidth();
                nativeView2.setLayoutParams(layoutParams4);
                return;
            }
            View nativeView27 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView();
            if (nativeView27 == null || (layoutParams3 = nativeView27.getLayoutParams()) == null) {
                return;
            }
            int i2 = layoutParams3.width;
            if (!z) {
                dXWidgetNodeQueryWidgetNodeByUserId.setMeasuredDimension(i2, dXWidgetNodeQueryWidgetNodeByUserId.getMeasuredHeight());
            }
            DXWidgetNode flatten13 = getFlatten(dXWidgetNodeQueryWidgetNodeByUserId);
            if (flatten13 != null) {
                flatten13.setMeasuredDimension(i2, flatten13.getMeasuredHeight());
                return;
            }
            return;
        }
        if ("height".equals(string)) {
            if (i != 1) {
                if (i != 2 || (nativeView = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView()) == null || (layoutParams2 = nativeView.getLayoutParams()) == null) {
                    return;
                }
                layoutParams2.height = dXWidgetNodeQueryWidgetNodeByUserId.getMeasuredHeight();
                nativeView.setLayoutParams(layoutParams2);
                return;
            }
            View nativeView28 = dXWidgetNodeQueryWidgetNodeByUserId.getDXRuntimeContext().getNativeView();
            if (nativeView28 == null || (layoutParams = nativeView28.getLayoutParams()) == null) {
                return;
            }
            int i3 = layoutParams.height;
            if (!z) {
                dXWidgetNodeQueryWidgetNodeByUserId.setMeasuredDimension(dXWidgetNodeQueryWidgetNodeByUserId.getMeasuredWidth(), i3);
            }
            DXWidgetNode flatten14 = getFlatten(dXWidgetNodeQueryWidgetNodeByUserId);
            if (flatten14 != null) {
                flatten14.setMeasuredDimension(flatten14.getMeasuredWidth(), i3);
            }
        }
    }

    private void transformPropAST(DinamicXEngine dinamicXEngine, JSONObject jSONObject, Map<String, Object> map, boolean z) {
        Object obj;
        if (jSONObject == null) {
            return;
        }
        String string = jSONObject.getString("type");
        Object objValueOf = jSONObject.get("value");
        if (objValueOf instanceof String) {
            String str = (String) objValueOf;
            if (str.startsWith("$")) {
                objValueOf = processDollar(map, str, string);
            }
        }
        if (z) {
            try {
                if (DXBindingXConstant.NUMERIC_LITERRAL.equals(string) && (objValueOf instanceof String)) {
                    String str2 = (String) objValueOf;
                    if (str2.endsWith("ap")) {
                        objValueOf = Integer.valueOf(DXScreenTool.ap2px(dinamicXEngine, DinamicXEngine.getApplicationContext(), Float.parseFloat(str2.substring(0, str2.length() - 2))));
                    } else if (((String) objValueOf).endsWith(DXBindingXConstant.f71227NP)) {
                        objValueOf = Integer.valueOf(DXScreenTool.dip2px(DinamicXEngine.getApplicationContext(), Float.parseFloat(str2.substring(0, str2.length() - 2))));
                    }
                }
                obj = objValueOf;
            } catch (Throwable th) {
                DXExceptionUtil.printStack(th);
                obj = 0;
            }
        } else {
            obj = objValueOf;
        }
        jSONObject.put("value", obj);
        JSONArray jSONArray = jSONObject.getJSONArray("children");
        if (jSONArray == null || jSONArray.size() <= 0) {
            return;
        }
        for (int i = 0; i < jSONArray.size(); i++) {
            transformPropAST(dinamicXEngine, jSONArray.getJSONObject(i), map, z);
        }
    }

    private Object processDollar(Map<String, Object> map, String str, String str2) {
        if (str.length() < 2) {
            return str;
        }
        String strSubstring = str.substring(1);
        if (map != null && map.containsKey(strSubstring)) {
            Object obj = map.get(strSubstring);
            if (!DXBindingXConstant.STRING_LITERRAL.equals(str2) || str.startsWith(DXBindingXConstant.SINGLE_QUOTE)) {
                return obj;
            }
            return DXBindingXConstant.SINGLE_QUOTE + obj + DXBindingXConstant.SINGLE_QUOTE;
        }
        return "";
    }

    @NonNull
    private String processElementDollar(Map<String, Object> map, String str) {
        Object obj;
        return (TextUtils.isEmpty(str) || map == null || (obj = map.get(str.substring(1))) == null) ? "" : obj.toString();
    }

    public static String splitElement(String str) {
        return (TextUtils.isEmpty(str) || !str.startsWith(DinamicConstant.DINAMIC_PREFIX_AT)) ? str : str.substring(1);
    }

    public void startAnimation(DXRootView dXRootView, DXWidgetNode dXWidgetNode, JSONArray jSONArray, Map<String, Object> map) {
        if (jSONArray == null || jSONArray.isEmpty()) {
            return;
        }
        for (int i = 0; i < jSONArray.size(); i++) {
            String string = jSONArray.getString(i);
            if (DinamicXEngine.isDebug()) {
                DXLog.logdBindingX("step2---> 开始启动" + string + "动画");
            }
            startAnimation(dXRootView, dXWidgetNode, string, map);
        }
    }

    private DXWidgetNode getFlatten(DXWidgetNode dXWidgetNode) {
        if (dXWidgetNode == null) {
            return null;
        }
        return dXWidgetNode.isFlatten() ? dXWidgetNode : dXWidgetNode.getReferenceNode();
    }

    public void startAnimation(DXRootView dXRootView, DXWidgetNode dXWidgetNode, String str, Map<String, Object> map) {
        DXBindingXSpec bindingXSpec;
        if (dXWidgetNode == null) {
            DXLog.logeBindingX("启动" + str + "动画失败 原因为animationWidget == null");
            return;
        }
        DXWidgetNode dXWidgetNodeQueryRootWidgetNode = dXWidgetNode.queryRootWidgetNode();
        if (dXRootView == null || this.bindingX == null || TextUtils.isEmpty(dXWidgetNodeQueryRootWidgetNode.getAnimation()) || dXWidgetNodeQueryRootWidgetNode.getDXRuntimeContext() == null || TextUtils.isEmpty(str)) {
            if (DinamicXEngine.isDebug()) {
                DXLog.logeBindingX("启动" + str + "动画失败 原因为rootView == null || animationWidget == null || bindingX == null\n                || TextUtils.isEmpty(rootWidget.getAnimation())\n                || rootWidget.getDXRuntimeContext() == null\n                || TextUtils.isEmpty(specName)");
                return;
            }
            return;
        }
        if (dXWidgetNode.containsExecutingAnimationSpec(str)) {
            if (DinamicXEngine.isDebug()) {
                DXLog.logeBindingX("启动" + str + "动画失败 原因为animationWidget.containsExecutingAnimationSpec(specName)");
                return;
            }
            return;
        }
        Map<String, DXBindingXSpec> bindingXSpecMap = dXWidgetNode.getBindingXSpecMap();
        DXBindingXSpec bindingXSpec2 = null;
        if (bindingXSpecMap == null || (bindingXSpec = bindingXSpecMap.get(str)) == null || (!bindingXSpec.useConstantArgs && map != null && !map.isEmpty())) {
            bindingXSpec = null;
        }
        if (bindingXSpec == null) {
            if (DXConfigCenter.isDeepCloneBindingxArgs()) {
                JSONObject animationObj = dXWidgetNodeQueryRootWidgetNode.getAnimationObj();
                if (animationObj != null) {
                    JSONObject jSONObject = new JSONObject();
                    JSONUtils.deepCloneJSONObject(animationObj, jSONObject);
                    bindingXSpec2 = parseBindingXSpec(dXWidgetNode.getEngine(), str, jSONObject, map);
                }
                bindingXSpec = bindingXSpec2;
            } else {
                bindingXSpec = parseBindingXSpec(dXWidgetNode.getEngine(), str, JSON.parseObject(dXWidgetNodeQueryRootWidgetNode.getAnimation()), map);
            }
        }
        if (bindingXSpec == null) {
            if (DinamicXEngine.isDebug()) {
                DXLog.logeBindingX("启动" + str + "动画失败 原因为对应的动画描述是空 请检查对应的bindingx.json是否有误");
                return;
            }
            return;
        }
        if (bindingXSpecMap == null) {
            HashMap map2 = new HashMap();
            map2.put(str, bindingXSpec);
            dXWidgetNode.setBindingXSpecMap(map2);
        } else {
            bindingXSpecMap.put(str, bindingXSpec);
        }
        if (bindingXSpec.token != null) {
            if (DinamicXEngine.isDebug()) {
                DXLog.logeBindingX("启动" + str + "动画失败  当前动画已经在运行");
                return;
            }
            return;
        }
        bindAnimation(dXRootView, bindingXSpec, dXWidgetNode);
    }

    public void bindAnimation(final DXRootView dXRootView, final DXBindingXSpec dXBindingXSpec, final DXWidgetNode dXWidgetNode) {
        View nativeView = dXWidgetNode.getDXRuntimeContext().getNativeView();
        if (nativeView != null) {
            nativeView.setTag(DXPublicConstant.TAG_ANIMATION_EXPANDED_WIDGET_ON_VIEW, dXWidgetNode);
        }
        if (DinamicXEngine.isDebug()) {
            DXLog.logdBindingX("step2.1 -->  开始进入启动动画 " + dXBindingXSpec.name + "的bindAnimation阶段");
        }
        Map<String, Object> mapBind = this.bindingX.bind(nativeView, dXBindingXSpec.specOriginMap, new NativeCallback() { // from class: com.taobao.android.dinamicx.bindingx.DXBindingXManager.1
            @Override // com.alibaba.android.bindingx.plugin.android.NativeCallback
            public void callback(Map<String, Object> map) {
                if (map == null) {
                    return;
                }
                String bizType = null;
                try {
                    if (DinamicXEngine.isDebug()) {
                        DXLog.print(map.toString());
                    }
                    String str = (String) map.get("state");
                    String str2 = (String) map.get("token");
                    if ("exit".equals(str)) {
                        if (DinamicXEngine.isDebug()) {
                            DXLog.logdBindingX("动画 " + dXBindingXSpec.name + "正常退出，收到bindingX  STATE_EXIT回调");
                        }
                        Map<String, Object> map2 = dXBindingXSpec.token;
                        if (map2 != null && ((String) map2.get("token")).equalsIgnoreCase(str2)) {
                            DXBindingXManager.this.updateToken(null, dXBindingXSpec);
                            DXBindingXSpec dXBindingXSpec2 = dXBindingXSpec;
                            if (dXBindingXSpec2.repeat && dXBindingXSpec2.eventType.equalsIgnoreCase(DXBindingXConstant.TIMING)) {
                                DXBindingXManager.this.bindAnimation(dXRootView, dXBindingXSpec, dXWidgetNode);
                                return;
                            }
                            DXBindingXSpec dXBindingXSpec3 = dXBindingXSpec;
                            if (dXBindingXSpec3.resetOnFinish) {
                                DXBindingXManager.this.syncWidgetViewProperty(dXWidgetNode, dXBindingXSpec3, 2, dXBindingXSpec3.updateFlattenOnlyOnFinish);
                            } else {
                                DXBindingXManager.this.syncWidgetViewProperty(dXWidgetNode, dXBindingXSpec3, 1, dXBindingXSpec3.updateFlattenOnlyOnFinish);
                            }
                            DXBindingXManager.this.removeSpec(dXRootView, dXWidgetNode, dXBindingXSpec);
                            DXBindingXManager.this.postEvent(dXWidgetNode, DXBindingXStateChangeEvent.DXVIEWWIDGETNODE_ONBINDINGXFINISH, dXBindingXSpec.name);
                            return;
                        }
                        return;
                    }
                    if ("start".equalsIgnoreCase(str)) {
                        if (DinamicXEngine.isDebug()) {
                            DXLog.logdBindingX("step3 -->  动画 " + dXBindingXSpec.name + "启动成功，收到bindingX  STATE_START回调");
                        }
                        if (dXBindingXSpec.eventType.equalsIgnoreCase(DXBindingXConstant.TIMING)) {
                            DXBindingXManager.this.postEvent(dXWidgetNode, DXBindingXStateChangeEvent.DXVIEWWIDGETNODE_ONBINDINGXSTART, dXBindingXSpec.name);
                            return;
                        }
                        return;
                    }
                    if ("end".equalsIgnoreCase(str)) {
                        if (DinamicXEngine.isDebug()) {
                            DXLog.logdBindingX("动画 " + dXBindingXSpec.name + "手动退出，收到bindingX  STATE_END回调");
                            return;
                        }
                        return;
                    }
                    if (DXBindingXConstant.STATE_SCROLL_START.equalsIgnoreCase(str)) {
                        DXBindingXManager.this.postEvent(dXWidgetNode, DXBindingXStateChangeEvent.DXVIEWWIDGETNODE_ONBINDINGXSTART, dXBindingXSpec.name);
                        return;
                    }
                    if (DXBindingXConstant.STATE_SCROLL_END.equalsIgnoreCase(str)) {
                        JSONObject jSONObject = dXBindingXSpec.exitExpression;
                        if (jSONObject == null || jSONObject.isEmpty()) {
                            DXBindingXSpec dXBindingXSpec4 = dXBindingXSpec;
                            if (dXBindingXSpec4.resetOnFinish) {
                                DXBindingXManager.this.syncWidgetViewProperty(dXWidgetNode, dXBindingXSpec4, 2, dXBindingXSpec4.updateFlattenOnlyOnFinish);
                            } else {
                                DXBindingXManager.this.syncWidgetViewProperty(dXWidgetNode, dXBindingXSpec4, 1, dXBindingXSpec4.updateFlattenOnlyOnFinish);
                            }
                        }
                        DXBindingXManager.this.postEvent(dXWidgetNode, DXBindingXStateChangeEvent.DXVIEWWIDGETNODE_ONBINDINGXSTOP, dXBindingXSpec.name);
                    }
                } catch (Throwable th) {
                    DXExceptionUtil.printStack(th);
                    DXWidgetNode dXWidgetNode2 = dXWidgetNode;
                    if (dXWidgetNode2 != null && dXWidgetNode2.getDXRuntimeContext() != null) {
                        bizType = dXWidgetNode.getDXRuntimeContext().getBizType();
                    }
                    if (TextUtils.isEmpty(bizType)) {
                        bizType = "dinamicx";
                    }
                    DXAppMonitor.trackerError(bizType, null, DXMonitorConstant.DX_MONITOR_BINDINGX, DXMonitorConstant.DX_BINDINGX_CRASH, DXError.BINDINGX_BINDINGX_CALL_BACK_CRASH, DXExceptionUtil.getStackTrace(th));
                }
            }
        });
        if (mapBind == null || mapBind.isEmpty()) {
            return;
        }
        updateToken(mapBind, dXBindingXSpec);
        putSpec(dXRootView, dXWidgetNode, dXBindingXSpec);
    }

    private void putSpec(DXRootView dXRootView, DXWidgetNode dXWidgetNode, DXBindingXSpec dXBindingXSpec) {
        if (dXRootView == null || dXWidgetNode == null || dXBindingXSpec == null) {
            return;
        }
        dXWidgetNode.putBindingXExecutingSpec(dXBindingXSpec);
        dXRootView._addAnimationWidget(dXWidgetNode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeSpec(DXRootView dXRootView, DXWidgetNode dXWidgetNode, DXBindingXSpec dXBindingXSpec) {
        if (dXRootView == null || dXWidgetNode == null || dXBindingXSpec == null) {
            return;
        }
        dXWidgetNode.removeBindingXSpec(dXBindingXSpec);
        if (dXWidgetNode.hasExecutingAnimationSpec()) {
            return;
        }
        dXRootView._removeAnimationWidget(dXWidgetNode);
    }

    public void postEvent(DXWidgetNode dXWidgetNode, long j, String str) {
        if (dXWidgetNode == null) {
            return;
        }
        dXWidgetNode.postEvent(new DXBindingXStateChangeEvent(j, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateToken(Map<String, Object> map, DXBindingXSpec dXBindingXSpec) {
        dXBindingXSpec.token = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void syncWidgetViewProperty(DXWidgetNode dXWidgetNode, DXBindingXSpec dXBindingXSpec, int i, boolean z) {
        JSONArray jSONArray = dXBindingXSpec.propsJsonArray;
        int size = jSONArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            processPropValue(dXWidgetNode, jSONArray.getJSONObject(i2), i, z);
        }
    }

    public void stopAnimation(DXRootView dXRootView, DXWidgetNode dXWidgetNode, JSONArray jSONArray) {
        Map<String, DXBindingXSpec> bindingXExecutingMap;
        if (this.bindingX == null || dXWidgetNode.getDXRuntimeContext() == null || dXRootView == null || !dXRootView._containAnimationWidget(dXWidgetNode) || (bindingXExecutingMap = dXWidgetNode.getBindingXExecutingMap()) == null || bindingXExecutingMap.isEmpty()) {
            return;
        }
        if (jSONArray != null && !jSONArray.isEmpty()) {
            for (int i = 0; i < jSONArray.size(); i++) {
                DXBindingXSpec dXBindingXSpec = bindingXExecutingMap.get(jSONArray.getString(i));
                if (dXBindingXSpec != null) {
                    unBindAnimation(dXRootView, dXWidgetNode, dXBindingXSpec, true, dXBindingXSpec.resetOnStop, dXBindingXSpec.updateFlattenOnlyOnStop);
                }
            }
            return;
        }
        for (DXBindingXSpec dXBindingXSpec2 : bindingXExecutingMap.values()) {
            if (dXBindingXSpec2 != null) {
                unBindAnimation(dXRootView, dXWidgetNode, dXBindingXSpec2, false, dXBindingXSpec2.resetOnStop, dXBindingXSpec2.updateFlattenOnlyOnStop);
            }
        }
        bindingXExecutingMap.clear();
        dXRootView._removeAnimationWidget(dXWidgetNode);
    }

    public void resetAnimationOnRootView(DXRootView dXRootView) {
        List<DXWidgetNode> list_getAnimationWidgets;
        if (dXRootView == null || (list_getAnimationWidgets = dXRootView._getAnimationWidgets()) == null || list_getAnimationWidgets.isEmpty()) {
            return;
        }
        for (DXWidgetNode dXWidgetNode : list_getAnimationWidgets) {
            Map<String, DXBindingXSpec> bindingXExecutingMap = dXWidgetNode.getBindingXExecutingMap();
            if (bindingXExecutingMap != null && bindingXExecutingMap.size() > 0) {
                Iterator<DXBindingXSpec> it = bindingXExecutingMap.values().iterator();
                while (it.hasNext()) {
                    unBindAnimation(dXRootView, dXWidgetNode, it.next(), false, true, false);
                }
                bindingXExecutingMap.clear();
            }
        }
        dXRootView._clearAnimationWidgets();
    }

    public void processDXMsg(DXRootView dXRootView, JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (this.bindingX == null || jSONObject == null || (jSONObject2 = jSONObject.getJSONObject("params")) == null) {
            return;
        }
        String string = jSONObject2.getString("action");
        if (DXMsgConstant.DX_MSG_ACTION_SCROLLING_BINDINGX.equalsIgnoreCase(string) || DXMsgConstant.DX_MSG_ACTION_SCROLL_BEGIN_BINDINGX.equalsIgnoreCase(string) || DXMsgConstant.DX_MSG_ACTION_SCROLL_END_BINDINGX.equalsIgnoreCase(string)) {
            processScrollAction(jSONObject2, string);
            return;
        }
        if (dXRootView == null) {
            DXLog.logeBindingX("processDXMsg timing动画，必须要有rootview");
            return;
        }
        JSONArray jSONArray = jSONObject2.getJSONArray(DXMsgConstant.DX_MSG_SPEC);
        if (DinamicXEngine.isDebug()) {
            DXLog.logdBindingX("step1--> 收到bindingx消息: " + getMsgInfo(string, jSONArray));
        }
        Object obj = jSONObject2.get(DXMsgConstant.DX_MSG_WIDGET);
        if (obj instanceof DXWidgetNode) {
            DXWidgetNode dXWidgetNode = (DXWidgetNode) obj;
            if (DXBindingXUtil.queryRootWidget(dXWidgetNode) != dXRootView.getExpandWidgetNode()) {
                if (DinamicXEngine.isDebug()) {
                    DXLog.logeBindingX("rootView 被复用 动画操作失败" + getMsgInfo(string, jSONArray));
                    return;
                }
                return;
            }
            JSONObject jSONObject3 = jSONObject2.getJSONObject("args");
            if ("start".equalsIgnoreCase(string)) {
                startAnimation(dXRootView, dXWidgetNode, jSONArray, jSONObject3);
            } else if (DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX.equalsIgnoreCase(string)) {
                stopAnimation(dXRootView, dXWidgetNode, jSONArray);
            }
        }
    }

    private String getMsgInfo(String str, JSONArray jSONArray) {
        StringBuilder sb = new StringBuilder();
        sb.append("msg :action: ");
        sb.append(str);
        sb.append("  spec: ");
        sb.append(jSONArray);
        return sb.toString() == null ? " spec is null" : JSON.toJSONString(jSONArray);
    }

    private void processScrollAction(JSONObject jSONObject, String str) {
        if (jSONObject == null || this.scrollHandler == null) {
            return;
        }
        String string = jSONObject.getString(DXMsgConstant.DX_MSG_SOURCE_ID);
        if (DinamicXEngine.isDebug()) {
            DXLog.logdBindingX("step1--> 收到scroller bindingx消息:  action " + str + " sourceId " + string);
        }
        int iIntValue = jSONObject.containsKey("offsetX") ? jSONObject.getInteger("offsetX").intValue() : 0;
        int iIntValue2 = jSONObject.containsKey("offsetY") ? jSONObject.getInteger("offsetY").intValue() : 0;
        JSONObject jSONObject2 = jSONObject.getJSONObject("args");
        if (DXMsgConstant.DX_MSG_ACTION_SCROLL_BEGIN_BINDINGX.equalsIgnoreCase(str)) {
            this.scrollHandler.postScrollStartMessage(string, iIntValue, iIntValue2, jSONObject2);
        } else if (DXMsgConstant.DX_MSG_ACTION_SCROLLING_BINDINGX.equalsIgnoreCase(str)) {
            this.scrollHandler.postScrollingMessage(string, iIntValue, iIntValue2, jSONObject2);
        } else if (DXMsgConstant.DX_MSG_ACTION_SCROLL_END_BINDINGX.equalsIgnoreCase(str)) {
            this.scrollHandler.postScrollEndMessage(string, iIntValue, iIntValue2, jSONObject2);
        }
    }

    public NativeBindingX getBindingX() {
        return this.bindingX;
    }

    public DXBindingXScrollHandler getScrollHandler() {
        return this.scrollHandler;
    }

    private void unBindAnimation(DXRootView dXRootView, DXWidgetNode dXWidgetNode, DXBindingXSpec dXBindingXSpec, boolean z, boolean z2, boolean z3) {
        Map<String, Object> map;
        if (dXBindingXSpec == null || (map = dXBindingXSpec.token) == null) {
            return;
        }
        this.bindingX.unbind(map);
        updateToken(null, dXBindingXSpec);
        if (z2) {
            syncWidgetViewProperty(dXWidgetNode, dXBindingXSpec, 2, z3);
        } else {
            syncWidgetViewProperty(dXWidgetNode, dXBindingXSpec, 1, z3);
        }
        if (z) {
            removeSpec(dXRootView, dXWidgetNode, dXBindingXSpec);
        }
        if (DXBindingXConstant.TIMING.equalsIgnoreCase(dXBindingXSpec.eventType)) {
            postEvent(dXWidgetNode, DXBindingXStateChangeEvent.DXVIEWWIDGETNODE_ONBINDINGXSTOP, dXBindingXSpec.name);
        }
    }
}
