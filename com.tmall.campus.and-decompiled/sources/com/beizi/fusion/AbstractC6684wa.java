package com.beizi.fusion;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.wa */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6684wa implements InterfaceC6436nd {
    @Override // com.beizi.fusion.InterfaceC6436nd
    public Map<String, String> getMacrosReplaceMap() {
        List<Field> listM24508b = AbstractC6583sl.m24508b(getClass());
        if (listM24508b.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap((int) ((((double) listM24508b.size()) / 0.75d) + 1.0d));
        for (Field field : listM24508b) {
            field.setAccessible(true);
            try {
                InterfaceC6635uh interfaceC6635uh = (InterfaceC6635uh) field.getAnnotation(InterfaceC6635uh.class);
                if (interfaceC6635uh != null) {
                    String strMacros = interfaceC6635uh.macros();
                    Object obj = field.get(this);
                    map.put(strMacros, obj != null ? obj.toString() : "");
                } else {
                    Object obj2 = field.get(this);
                    if (obj2 instanceof InterfaceC6436nd) {
                        map.putAll(((InterfaceC6436nd) obj2).getMacrosReplaceMap());
                    }
                }
            } catch (IllegalAccessException e) {
                AbstractC6556rm.m24193a(e);
            }
        }
        return map;
    }
}
