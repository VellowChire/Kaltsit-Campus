package com.alibaba.android.utils;

import android.content.Context;
import com.alibaba.android.widget.BundleLineComponent;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DataParse {
    public static List<IDMComponent> splitAndProcessComponent(List<IDMComponent> list, Context context) {
        if (list == null || context == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        for (IDMComponent iDMComponent : list) {
            if (iDMComponent != null && iDMComponent.getFields() != null) {
                addBundleLine(iDMComponent, arrayList);
            }
        }
        return arrayList;
    }

    public static void addBundleLine(IDMComponent iDMComponent, List<IDMComponent> list) {
        if (iDMComponent == null || list == null) {
            return;
        }
        String string = iDMComponent.getFields().getString(ProtocolConst.KEY_CORNER_TYPE);
        if (ProtocolConst.VAL_CORNER_TYPE_BOTH.equals(string) || "top".equals(string)) {
            list.add(new BundleLineComponent());
            list.add(iDMComponent);
        } else {
            list.add(iDMComponent);
        }
    }
}
