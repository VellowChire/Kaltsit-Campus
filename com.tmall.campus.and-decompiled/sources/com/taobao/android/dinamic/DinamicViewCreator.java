package com.taobao.android.dinamic;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.property.DinamicProperty;
import com.taobao.android.dinamic.view.DLoopLinearLayout;
import com.taobao.android.dinamic.view.DinamicError;
import com.taobao.android.dinamic.view.ViewResult;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class DinamicViewCreator {
    public static View createView(String str, Context context, AttributeSet attributeSet, DinamicParams dinamicParams) {
        DinamicViewAdvancedConstructor viewConstructor = Dinamic.getViewConstructor(str);
        if (viewConstructor == null) {
            dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_VIEW_NOT_FOUND, str);
            return null;
        }
        View viewInitializeViewWithModule = viewConstructor.initializeViewWithModule(str, context, attributeSet, dinamicParams);
        if (viewInitializeViewWithModule == null) {
            dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_VIEW_NOT_FOUND, str);
            return null;
        }
        DinamicProperty dinamicPropertyHandleAttributeSet = viewConstructor.handleAttributeSet(attributeSet);
        viewConstructor.applyDefaultProperty(viewInitializeViewWithModule, dinamicPropertyHandleAttributeSet.fixedProperty, dinamicParams);
        if (!dinamicPropertyHandleAttributeSet.dinamicProperty.isEmpty() || !dinamicPropertyHandleAttributeSet.eventProperty.isEmpty()) {
            dinamicParams.getViewResult().getBindDataList().add(viewInitializeViewWithModule);
        }
        dinamicPropertyHandleAttributeSet.viewIdentify = str;
        viewInitializeViewWithModule.setTag(DinamicTagKey.PROPERTY_KEY, dinamicPropertyHandleAttributeSet);
        ArrayList<String> arrayList = new ArrayList<>(20);
        arrayList.addAll(dinamicPropertyHandleAttributeSet.fixedProperty.keySet());
        viewConstructor.bindDataImpl(viewInitializeViewWithModule, dinamicPropertyHandleAttributeSet.fixedProperty, arrayList, dinamicParams);
        return viewInitializeViewWithModule;
    }

    private static boolean rMatchViewType(View view, DinamicViewAdvancedConstructor dinamicViewAdvancedConstructor, Object[] objArr, Object[] objArr2) {
        Object objNewInstance;
        Class debugClass = dinamicViewAdvancedConstructor.getDebugClass();
        if (debugClass == DinamicViewAdvancedConstructor.class) {
            return true;
        }
        Class superclass = debugClass.getSuperclass();
        try {
            try {
                objNewInstance = superclass.newInstance();
                try {
                    return superclass.getDeclaredMethod("initializeViewWithModule", String.class, Context.class, AttributeSet.class, DinamicParams.class).invoke(objNewInstance, objArr).getClass().isInstance(view);
                } catch (NoSuchMethodException unused) {
                    try {
                        return superclass.getDeclaredMethod("initializeView", String.class, Context.class, AttributeSet.class).invoke(objNewInstance, objArr2).getClass().isInstance(view);
                    } catch (Exception unused2) {
                        return true;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        } catch (NoSuchMethodException unused3) {
            objNewInstance = null;
        }
    }

    public static View cloneView(Context context, View view, ViewResult viewResult, DinamicParams dinamicParams) {
        DinamicProperty viewProperty = DinamicViewUtils.getViewProperty(view);
        DinamicViewAdvancedConstructor viewConstructor = Dinamic.getViewConstructor(viewProperty.viewIdentify);
        if (viewConstructor == null) {
            dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_VIEW_NOT_FOUND, viewProperty.viewIdentify);
            return null;
        }
        View viewInitializeViewWithModule = viewConstructor.initializeViewWithModule(viewProperty.viewIdentify, context, null, dinamicParams);
        if (viewInitializeViewWithModule == null) {
            dinamicParams.getViewResult().getDinamicError().addErrorCodeWithInfo(DinamicError.ERROR_CODE_VIEW_NOT_FOUND, viewProperty.viewIdentify);
            return null;
        }
        if ((viewInitializeViewWithModule instanceof DLoopLinearLayout) && (view instanceof DLoopLinearLayout)) {
            ((DLoopLinearLayout) viewInitializeViewWithModule).setTemplateViews(((DLoopLinearLayout) view).cloneTemplateViews());
        }
        viewConstructor.applyDefaultProperty(viewInitializeViewWithModule);
        viewInitializeViewWithModule.setTag(DinamicTagKey.PROPERTY_KEY, viewProperty);
        if (!viewProperty.dinamicProperty.isEmpty() || !viewProperty.eventProperty.isEmpty()) {
            viewResult.getBindDataList().add(viewInitializeViewWithModule);
        }
        ArrayList<String> arrayList = new ArrayList<>(20);
        arrayList.addAll(viewProperty.fixedProperty.keySet());
        viewConstructor.bindDataImpl(viewInitializeViewWithModule, viewProperty.fixedProperty, arrayList, dinamicParams);
        return viewInitializeViewWithModule;
    }
}
