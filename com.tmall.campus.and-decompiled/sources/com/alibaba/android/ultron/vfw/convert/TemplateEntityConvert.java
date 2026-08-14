package com.alibaba.android.ultron.vfw.convert;

import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.ultron.common.model.DynamicTemplate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TemplateEntityConvert {
    @NonNull
    public static DXTemplateItem convertToDXTemplateItem(@NonNull DynamicTemplate dynamicTemplate) {
        long j;
        DXTemplateItem dXTemplateItem = new DXTemplateItem();
        if (dynamicTemplate == null) {
            return dXTemplateItem;
        }
        dXTemplateItem.name = dynamicTemplate.name;
        try {
            j = Long.parseLong(dynamicTemplate.version);
        } catch (NumberFormatException unused) {
            j = -1;
        }
        dXTemplateItem.version = j;
        dXTemplateItem.templateUrl = dynamicTemplate.url;
        return dXTemplateItem;
    }

    @NonNull
    public static DynamicTemplate convertToDynamicTemplate(DXTemplateItem dXTemplateItem) {
        DynamicTemplate dynamicTemplate = new DynamicTemplate();
        if (dXTemplateItem == null) {
            return dynamicTemplate;
        }
        dynamicTemplate.name = dXTemplateItem.name;
        dynamicTemplate.version = String.valueOf(dXTemplateItem.version);
        dynamicTemplate.url = dXTemplateItem.templateUrl;
        return dynamicTemplate;
    }

    @NonNull
    public static ArrayList<DynamicTemplate> convertToDynamicTemplateList(@NonNull List<DXTemplateItem> list) {
        ArrayList<DynamicTemplate> arrayList = new ArrayList<>();
        if (list != null && list.size() != 0) {
            Iterator<DXTemplateItem> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(convertToDynamicTemplate(it.next()));
            }
        }
        return arrayList;
    }
}
