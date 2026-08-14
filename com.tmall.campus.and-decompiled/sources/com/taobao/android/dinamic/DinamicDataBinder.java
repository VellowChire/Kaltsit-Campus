package com.taobao.android.dinamic;

import android.view.View;
import com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor;
import com.taobao.android.dinamic.expression.DinamicExpression;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.property.DinamicProperty;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class DinamicDataBinder {
    public static void bindData(View view, DinamicParams dinamicParams) {
        DinamicProperty viewProperty = DinamicViewUtils.getViewProperty(view);
        Map<String, String> map = viewProperty.dinamicProperty;
        Map<String, String> map2 = viewProperty.eventProperty;
        DinamicViewAdvancedConstructor viewConstructor = Dinamic.getViewConstructor(viewProperty.viewIdentify);
        if (!map.isEmpty()) {
            HashMap map3 = new HashMap();
            ArrayList<String> arrayList = new ArrayList<>(10);
            for (String str : map.keySet()) {
                Object value = DinamicExpression.getValue(map.get(str), viewProperty.viewIdentify, dinamicParams);
                map3.put(str, value);
                if (value == null && Dinamic.isDebugable()) {
                    DinamicLog.m78466i(Dinamic.TAG, String.format("表达式 %s=%s 解析出来的结果为null", str, map.get(str)));
                }
            }
            arrayList.addAll(map3.keySet());
            map3.putAll(viewProperty.fixedProperty);
            viewConstructor.bindDataImpl(view, map3, arrayList, dinamicParams);
        }
        if (map2.isEmpty()) {
            return;
        }
        view.setTag(DinamicTagKey.SUBDATA, dinamicParams.getCurrentData());
        viewConstructor.setEvents(view, dinamicParams);
    }
}
