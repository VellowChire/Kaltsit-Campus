package com.taobao.android.ultron.utils;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ComponentUtils {

    public interface ReadComponentInfoListener {
        String read(IDMComponent iDMComponent);
    }

    public static List<String> getComponentInfo(List<IDMComponent> list, ReadComponentInfoListener readComponentInfoListener) {
        String str;
        if (list == null || readComponentInfoListener == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (IDMComponent iDMComponent : list) {
            if (iDMComponent != null && (str = readComponentInfoListener.read(iDMComponent)) != null) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    public static List<IDMComponent> getAllChildComponent(IDMComponent iDMComponent) {
        if (iDMComponent == null || iDMComponent.getChildren() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (IDMComponent iDMComponent2 : iDMComponent.getChildren()) {
            if (iDMComponent2 != null) {
                arrayList.add(iDMComponent2);
                List<IDMComponent> allChildComponent = getAllChildComponent(iDMComponent2);
                if (allChildComponent != null) {
                    arrayList.addAll(allChildComponent);
                }
            }
        }
        return arrayList;
    }

    public static boolean isComponentFieldsEqual(IDMComponent iDMComponent, IDMComponent iDMComponent2) {
        if (iDMComponent == null && iDMComponent2 == null) {
            return true;
        }
        if (iDMComponent != null && iDMComponent2 != null) {
            JSONObject fields = iDMComponent.getFields();
            JSONObject fields2 = iDMComponent2.getFields();
            if (fields == null && fields2 == null) {
                return true;
            }
            if (fields == null || fields2 == null || fields.size() != fields2.size()) {
                return false;
            }
            return fields.toJSONString().equals(fields2.toJSONString());
        }
        return false;
    }
}
