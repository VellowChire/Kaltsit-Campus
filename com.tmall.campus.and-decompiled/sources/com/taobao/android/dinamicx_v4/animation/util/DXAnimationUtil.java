package com.taobao.android.dinamicx_v4.animation.util;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import com.taobao.android.dinamicx_v4.animation.DXAnimatedValue;
import com.taobao.android.dinamicx_v4.responsive.impl.PropertyInfo;
import com.taobao.android.dxv4common.model.node.DXV4Properties;
import com.taobao.android.dxv4common.model.node.IDXDynamicProperty;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class DXAnimationUtil {
    public static void changeWidgetNodeAnimationFlag(@NonNull DXAnimatedValue dXAnimatedValue, boolean z) {
        View target = dXAnimatedValue.getTarget();
        DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(target);
        if ((nodeFromTagWidgetNodeOnView instanceof DXWidgetNode) && nodeFromTagWidgetNodeOnView.getReferenceNode() != null) {
            Iterator it = dXAnimatedValue.getPropertyValues().iterator();
            while (it.hasNext()) {
                DXAnimationProperty dXAnimationProperty = DXAnimationProperty.get((String) ((Pair) it.next()).first);
                if (dXAnimationProperty != null) {
                    dXAnimationProperty.changeAnimationFlag(target, z);
                }
            }
        }
    }

    @NonNull
    public static Object transformPropertyTargetValue(@NonNull String str, @NonNull View view, @NonNull Object obj) {
        DXLongSparseArray<IDXDynamicProperty> dynamicPropertyMap;
        Long hashFromViewName;
        IDXDynamicProperty iDXDynamicProperty;
        try {
            DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(view);
            if (!(nodeFromTagWidgetNodeOnView instanceof DXWidgetNode) || nodeFromTagWidgetNodeOnView.getReferenceNode() == null) {
                return view;
            }
            DXV4Properties dxv4Properties = nodeFromTagWidgetNodeOnView.getDxv4Properties();
            if (dxv4Properties != null && (dynamicPropertyMap = dxv4Properties.getDynamicPropertyMap()) != null && (hashFromViewName = PropertyInfo.getHashFromViewName(str)) != null && (iDXDynamicProperty = dynamicPropertyMap.get(hashFromViewName.longValue())) != null && iDXDynamicProperty.getPropertyType() == 32 && (obj instanceof Number)) {
                return Float.valueOf(DXScreenTool.ap2px(DXScreenTool.getEngineByView(view), DinamicXEngine.getApplicationContext(), ((Number) obj).floatValue()));
            }
        } catch (Throwable unused) {
        }
        return obj;
    }
}
