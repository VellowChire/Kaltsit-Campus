package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONPath;
import com.alibaba.fastjson2.util.IOUtils;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
public final class JSONPathSegmentIndex extends JSONPathSegment {
    public final int index;
    public static final JSONPathSegmentIndex ZERO = new JSONPathSegmentIndex(0);
    public static final JSONPathSegmentIndex ONE = new JSONPathSegmentIndex(1);
    public static final JSONPathSegmentIndex TWO = new JSONPathSegmentIndex(2);

    public JSONPathSegmentIndex(int i) {
        if (i < 0) {
            throw new JSONException("not support negative index");
        }
        this.index = i;
    }

    /* JADX INFO: renamed from: of */
    public static JSONPathSegmentIndex m1907of(int i) {
        if (i == 0) {
            return ZERO;
        }
        if (i == 1) {
            return ONE;
        }
        if (i == 2) {
            return TWO;
        }
        return new JSONPathSegmentIndex(i);
    }

    @Override // com.alibaba.fastjson2.JSONPathSegment
    public void eval(JSONPath.Context context) {
        Object obj;
        JSONPath.Context context2 = context.parent;
        if (context2 == null) {
            obj = context.root;
        } else {
            obj = context2.value;
        }
        if (obj == null) {
            context.eval = true;
            return;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (this.index < list.size()) {
                context.value = list.get(this.index);
            }
            context.eval = true;
            return;
        }
        if ((obj instanceof SortedSet) || (obj instanceof LinkedHashSet) || (this.index == 0 && (obj instanceof Collection) && ((Collection) obj).size() == 1)) {
            Iterator it = ((Collection) obj).iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (i == this.index) {
                    context.value = next;
                    break;
                }
                i++;
            }
            context.eval = true;
            return;
        }
        if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            int i2 = this.index;
            if (i2 < objArr.length) {
                context.value = objArr[i2];
            }
            context.eval = true;
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls.isArray()) {
            int length = Array.getLength(obj);
            int i3 = this.index;
            if (i3 < length) {
                context.value = Array.get(obj, i3);
            }
            context.eval = true;
            return;
        }
        if (Map.class.isAssignableFrom(cls)) {
            context.value = eval((Map) obj);
            context.eval = true;
        } else {
            if (this.index == 0) {
                context.value = obj;
                context.eval = true;
                return;
            }
            throw new JSONException("jsonpath not support operate : " + context.path + ", objectClass" + cls.getName());
        }
    }

    public final Object eval(Map map) {
        Object obj = map.get(Integer.valueOf(this.index));
        if (obj == null) {
            obj = map.get(Integer.toString(this.index));
        }
        if (obj != null) {
            return obj;
        }
        int size = map.size();
        Iterator it = map.entrySet().iterator();
        int i = 0;
        if (size == 1 || (map instanceof LinkedHashMap) || (map instanceof SortedMap)) {
            while (i <= this.index && i < size && it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (key instanceof Long) {
                    if (key.equals(Long.valueOf(this.index))) {
                        return value;
                    }
                } else if (i == this.index) {
                    obj = value;
                }
                i++;
            }
            return obj;
        }
        while (i <= this.index && i < map.size() && it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            Object key2 = entry2.getKey();
            Object value2 = entry2.getValue();
            if ((key2 instanceof Long) && key2.equals(Long.valueOf(this.index))) {
                return value2;
            }
            i++;
        }
        return obj;
    }

    public String toString() {
        int iStringSize = IOUtils.stringSize(this.index);
        char[] cArr = new char[iStringSize + 2];
        cArr[0] = '[';
        IOUtils.writeInt32(cArr, 1, this.index);
        cArr[iStringSize + 1] = ']';
        return new String(cArr);
    }
}
