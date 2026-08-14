package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.IOUtils;
import com.alibaba.fastjson2.writer.FieldWriter;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterAdapter;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class JSONPathSegmentName extends JSONPathSegment {
    public final String name;
    public final long nameHashCode;

    public JSONPathSegmentName(String str, long j) {
        this.name = str;
        this.nameHashCode = j;
    }

    @Override // com.alibaba.fastjson2.JSONPathSegment
    public void eval(JSONPath.Context context) {
        Object obj;
        ObjectWriter objectWriter;
        Object obj2;
        JSONPath.Context context2 = context.parent;
        if (context2 == null) {
            obj = context.root;
        } else {
            obj = context2.value;
        }
        if (obj == null) {
            return;
        }
        Collection jSONArray = null;
        Long lValueOf = null;
        if (obj instanceof Map) {
            Map map = (Map) obj;
            Object value = map.get(this.name);
            if (value == null) {
                boolean zIsNumber = IOUtils.isNumber(this.name);
                Iterator it = map.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    if ((key instanceof Enum) && ((Enum) key).name().equals(this.name)) {
                        value = entry.getValue();
                        break;
                    } else if (key instanceof Long) {
                        if (lValueOf == null && zIsNumber) {
                            lValueOf = Long.valueOf(Long.parseLong(this.name));
                        }
                        if (key.equals(lValueOf)) {
                            value = entry.getValue();
                            break;
                        }
                    }
                }
            }
            context.value = value;
            return;
        }
        if (obj instanceof Collection) {
            Collection collection = (Collection) obj;
            int size = collection.size();
            for (Object obj3 : collection) {
                if ((obj3 instanceof Map) && (obj2 = ((Map) obj3).get(this.name)) != null) {
                    if (!(obj2 instanceof Collection)) {
                        if (jSONArray == null) {
                            jSONArray = new JSONArray(size);
                        }
                        jSONArray.add(obj2);
                    } else if (size == 1) {
                        jSONArray = (Collection) obj2;
                    } else {
                        if (jSONArray == null) {
                            jSONArray = new JSONArray(size);
                        }
                        jSONArray.addAll((Collection) obj2);
                    }
                }
            }
            context.value = jSONArray;
            return;
        }
        Class<?> cls = obj.getClass();
        JSONWriter.Context context3 = context.path.writerContext;
        if (context3 != null) {
            objectWriter = context3.getObjectWriter(cls);
        } else {
            objectWriter = JSONFactory.defaultObjectWriterProvider.getObjectWriter(cls);
        }
        if (objectWriter instanceof ObjectWriterAdapter) {
            FieldWriter fieldWriter = objectWriter.getFieldWriter(this.nameHashCode);
            if (fieldWriter != null) {
                context.value = fieldWriter.getFieldValue(obj);
                return;
            }
            return;
        }
        if ((obj instanceof Number) || (obj instanceof Boolean)) {
            context.value = null;
            return;
        }
        throw new JSONException("not support : " + cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || JSONPathSegmentName.class != obj.getClass()) {
            return false;
        }
        JSONPathSegmentName jSONPathSegmentName = (JSONPathSegmentName) obj;
        if (this.nameHashCode == jSONPathSegmentName.nameHashCode && this.name == jSONPathSegmentName.name) {
            return true;
        }
        String str = this.name;
        return str != null && str.equals(jSONPathSegmentName.name);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.name, Long.valueOf(this.nameHashCode)});
    }

    public String toString() {
        return this.name;
    }
}
