package com.taobao.android.dinamicx;

import com.ali.p018ha.datahub.DataHub;
import com.taobao.android.dinamic.dinamic.AbsDinamicMonitor;
import com.taobao.android.dinamic.tempate.DinamicTemplate;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class PerformMonitor extends AbsDinamicMonitor {
    private static final String PAGE = "Dinamic";

    @Override // com.taobao.android.dinamic.dinamic.AbsDinamicMonitor
    public void trackBeforeCreateView(String str, DinamicTemplate dinamicTemplate) {
        if (dinamicTemplate == null) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("templateId", dinamicTemplate.name + "_" + dinamicTemplate.version);
        map.put("module", str);
        map.put("renderType", "createView");
        DataHub.getInstance().publish("Dinamic", map);
    }

    @Override // com.taobao.android.dinamic.dinamic.AbsDinamicMonitor
    public void trackBeforeBindData(String str, DinamicTemplate dinamicTemplate) {
        if (dinamicTemplate == null) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("templateId", dinamicTemplate.name + "_" + dinamicTemplate.version);
        map.put("module", str);
        map.put("renderType", "bindData");
        DataHub.getInstance().publish("Dinamic", map);
    }
}
