package com.beizi.fusion;

import android.content.ContentValues;
import android.database.Cursor;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.ma */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6389ma implements InterfaceC6629ub {
    private String[] columns;
    protected long primaryID;

    /* JADX INFO: renamed from: a */
    private String[] m23001a() {
        Field[] declaredFields = getClass().getDeclaredFields();
        if (declaredFields.length <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (field.isAnnotationPresent(InterfaceC6357l6.class)) {
                field.setAccessible(true);
                InterfaceC6357l6 interfaceC6357l6 = (InterfaceC6357l6) field.getAnnotation(InterfaceC6357l6.class);
                if (interfaceC6357l6 != null) {
                    arrayList.add(interfaceC6357l6.column());
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    @Override // com.beizi.fusion.InterfaceC6629ub
    public String[] getColumns() {
        String[] strArr = this.columns;
        if (strArr == null || strArr.length == 0) {
            this.columns = m23001a();
        }
        return this.columns;
    }

    @Override // com.beizi.fusion.InterfaceC6629ub
    public ContentValues getContentValuesStruct() {
        Map<String, String> mapStruct = getMapStruct();
        if (mapStruct == null || mapStruct.isEmpty()) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        for (Map.Entry<String, String> entry : mapStruct.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (value != null) {
                contentValues.put(key, value);
            }
        }
        return contentValues;
    }

    public Map<String, String> getMapStruct() {
        HashMap map = new HashMap();
        List<Field> listM24508b = AbstractC6583sl.m24508b(getClass());
        if (!listM24508b.isEmpty()) {
            for (Field field : listM24508b) {
                InterfaceC6357l6 interfaceC6357l6 = (InterfaceC6357l6) field.getAnnotation(InterfaceC6357l6.class);
                if (interfaceC6357l6 != null) {
                    field.setAccessible(true);
                    String strColumn = interfaceC6357l6.column();
                    try {
                        Object obj = field.get(this);
                        if (obj != null) {
                            if (interfaceC6357l6.encode()) {
                                map.put(strColumn, C6215g3.m21308c(obj.toString()));
                            } else {
                                map.put(strColumn, obj.toString());
                            }
                        }
                    } catch (IllegalAccessException e) {
                        AbstractC6556rm.m24193a(e);
                    }
                }
            }
        }
        return map;
    }

    public long getPrimaryID() {
        return this.primaryID;
    }

    @Override // com.beizi.fusion.InterfaceC6629ub
    public void parseFromDb(Cursor cursor) {
        int columnIndex;
        if (cursor != null) {
            int columnIndex2 = cursor.getColumnIndex("id");
            if (columnIndex2 != -1) {
                setPrimaryID(cursor.getLong(columnIndex2));
            }
            for (Field field : getClass().getDeclaredFields()) {
                if (field.isAnnotationPresent(InterfaceC6357l6.class)) {
                    field.setAccessible(true);
                    InterfaceC6357l6 interfaceC6357l6 = (InterfaceC6357l6) field.getAnnotation(InterfaceC6357l6.class);
                    if (interfaceC6357l6 != null && (columnIndex = cursor.getColumnIndex(interfaceC6357l6.column())) != -1) {
                        try {
                            String string = cursor.getString(columnIndex);
                            if (interfaceC6357l6.encode()) {
                                field.set(this, C6215g3.m21307b(string));
                            } else {
                                field.set(this, string);
                            }
                        } catch (IllegalAccessException e) {
                            AbstractC6556rm.m24193a(e);
                        }
                    }
                }
            }
        }
    }

    public void setPrimaryID(long j) {
        this.primaryID = j;
    }
}
