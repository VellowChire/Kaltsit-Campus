package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.filter.NameFilter;
import com.alibaba.fastjson2.filter.PropertyFilter;
import com.alibaba.fastjson2.filter.PropertyPreFilter;
import com.alibaba.fastjson2.filter.ValueFilter;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectWriterAdapter<T> implements ObjectWriter<T> {
    public final boolean containsNoneFieldGetter;
    public final long features;
    public final FieldWriter[] fieldWriterArray;
    public final List<FieldWriter> fieldWriters;
    public final boolean googleCollection;
    public boolean hasFilter;
    public final boolean hasValueField;
    public final long[] hashCodes;
    public final short[] mapping;
    public NameFilter nameFilter;
    public char[] nameWithColonUTF16;
    public byte[] nameWithColonUTF8;
    public final Class objectClass;
    public PropertyFilter propertyFilter;
    public PropertyPreFilter propertyPreFilter;
    public final boolean serializable;
    public final String typeKey;
    public byte[] typeKeyJSONB;
    public String typeName;
    public long typeNameHash;
    public byte[] typeNameJSONB;
    public ValueFilter valueFilter;

    public ObjectWriterAdapter(Class<T> cls, String str, String str2, long j, List<FieldWriter> list) {
        this.objectClass = cls;
        this.typeName = str2;
        this.typeKey = (str == null || str.isEmpty()) ? "@type" : str;
        this.features = j;
        this.fieldWriters = list;
        this.serializable = cls == null || Serializable.class.isAssignableFrom(cls);
        this.googleCollection = "com.google.common.collect.AbstractMapBasedMultimap$RandomAccessWrappedList".equals(str2) || "com.google.common.collect.AbstractMapBasedMultimap$WrappedSet".equals(str2);
        FieldWriter[] fieldWriterArr = new FieldWriter[list.size()];
        this.fieldWriterArray = fieldWriterArr;
        list.toArray(fieldWriterArr);
        this.hasValueField = fieldWriterArr.length == 1 && (fieldWriterArr[0].features & 281474976710656L) != 0;
        int length = fieldWriterArr.length;
        long[] jArr = new long[length];
        int i = 0;
        boolean z = false;
        while (true) {
            FieldWriter[] fieldWriterArr2 = this.fieldWriterArray;
            if (i >= fieldWriterArr2.length) {
                break;
            }
            FieldWriter fieldWriter = fieldWriterArr2[i];
            jArr[i] = Fnv.hashCode64(fieldWriter.fieldName);
            if (fieldWriter.method != null && (fieldWriter.features & 4503599627370496L) == 0) {
                z = true;
            }
            i++;
        }
        this.containsNoneFieldGetter = z;
        long[] jArrCopyOf = Arrays.copyOf(jArr, length);
        this.hashCodes = jArrCopyOf;
        Arrays.sort(jArrCopyOf);
        this.mapping = new short[jArrCopyOf.length];
        for (int i2 = 0; i2 < length; i2++) {
            this.mapping[Arrays.binarySearch(this.hashCodes, jArr[i2])] = (short) i2;
        }
    }

    public String getTypeName() {
        Class cls;
        if (this.typeName == null && (cls = this.objectClass) != null) {
            if (Enum.class.isAssignableFrom(cls) && !this.objectClass.isEnum()) {
                this.typeName = this.objectClass.getSuperclass().getName();
            } else {
                this.typeName = TypeUtils.getTypeName(this.objectClass);
            }
        }
        return this.typeName;
    }

    public byte[] getTypeNameJSONB() {
        String typeName;
        if (this.typeNameJSONB == null && (typeName = getTypeName()) != null) {
            this.typeNameJSONB = JSONB.toBytes(typeName);
        }
        return this.typeNameJSONB;
    }

    public long getTypeNameHash() {
        String typeName;
        if (this.typeNameHash == 0 && (typeName = getTypeName()) != null) {
            this.typeNameHash = Fnv.hashCode64(typeName);
        }
        return this.typeNameHash;
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public FieldWriter getFieldWriter(long j) {
        int iBinarySearch = Arrays.binarySearch(this.hashCodes, j);
        if (iBinarySearch < 0) {
            return null;
        }
        return this.fieldWriterArray[this.mapping[iBinarySearch]];
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public final boolean hasFilter(JSONWriter jSONWriter) {
        return this.hasFilter || jSONWriter.hasFilter(this.containsNoneFieldGetter);
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void setPropertyFilter(PropertyFilter propertyFilter) {
        this.propertyFilter = propertyFilter;
        if (propertyFilter != null) {
            this.hasFilter = true;
        }
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void setValueFilter(ValueFilter valueFilter) {
        this.valueFilter = valueFilter;
        if (valueFilter != null) {
            this.hasFilter = true;
        }
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void setNameFilter(NameFilter nameFilter) {
        this.nameFilter = nameFilter;
        if (nameFilter != null) {
            this.hasFilter = true;
        }
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void setPropertyPreFilter(PropertyPreFilter propertyPreFilter) {
        this.propertyPreFilter = propertyPreFilter;
        if (propertyPreFilter != null) {
            this.hasFilter = true;
        }
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeArrayMappingJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (jSONWriter.isWriteTypeInfo(obj, type, j)) {
            writeClassInfo(jSONWriter);
        }
        int size = this.fieldWriters.size();
        jSONWriter.startArray(size);
        for (int i = 0; i < size; i++) {
            this.fieldWriters.get(i).writeValue(jSONWriter, obj);
        }
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        long features = this.features | j | jSONWriter.getFeatures();
        if (!this.serializable) {
            if ((JSONWriter.Feature.ErrorOnNoneSerializable.mask & features) != 0) {
                errorOnNoneSerializable();
                return;
            } else if ((JSONWriter.Feature.IgnoreNoneSerializable.mask & features) != 0) {
                jSONWriter.writeNull();
                return;
            }
        }
        if ((features & JSONWriter.Feature.IgnoreNoneSerializable.mask) != 0) {
            writeWithFilter(jSONWriter, obj, obj2, type, j);
            return;
        }
        int length = this.fieldWriterArray.length;
        if (jSONWriter.isWriteTypeInfo(obj, type, j)) {
            writeClassInfo(jSONWriter);
        }
        jSONWriter.startObject();
        for (int i = 0; i < length; i++) {
            this.fieldWriters.get(i).write(jSONWriter, obj);
        }
        jSONWriter.endObject();
    }

    public final void writeClassInfo(JSONWriter jSONWriter) {
        jSONWriter.getClass();
        jSONWriter.writeTypeName(getTypeNameJSONB(), getTypeNameHash());
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (this.hasValueField) {
            this.fieldWriterArray[0].writeValue(jSONWriter, obj);
            return;
        }
        long features = this.features | j | jSONWriter.getFeatures();
        boolean z = (JSONWriter.Feature.BeanToArray.mask & features) != 0;
        if (jSONWriter.jsonb) {
            if (z) {
                writeArrayMappingJSONB(jSONWriter, obj, obj2, type, j);
                return;
            } else {
                writeJSONB(jSONWriter, obj, obj2, type, j);
                return;
            }
        }
        if (this.googleCollection) {
            ObjectWriterImplCollection.INSTANCE.write(jSONWriter, (Collection) obj, obj2, type, j);
            return;
        }
        if (z) {
            writeArrayMapping(jSONWriter, obj, obj2, type, j);
            return;
        }
        if (!this.serializable) {
            if ((JSONWriter.Feature.ErrorOnNoneSerializable.mask & features) != 0) {
                errorOnNoneSerializable();
                return;
            } else if ((features & JSONWriter.Feature.IgnoreNoneSerializable.mask) != 0) {
                jSONWriter.writeNull();
                return;
            }
        }
        if (hasFilter(jSONWriter)) {
            writeWithFilter(jSONWriter, obj, obj2, type, j);
            return;
        }
        jSONWriter.startObject();
        if (((this.features | j) & JSONWriter.Feature.WriteClassName.mask) != 0 || jSONWriter.isWriteTypeInfo(obj, j)) {
            writeTypeInfo(jSONWriter);
        }
        int size = this.fieldWriters.size();
        for (int i = 0; i < size; i++) {
            this.fieldWriters.get(i).write(jSONWriter, obj);
        }
        jSONWriter.endObject();
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public List<FieldWriter> getFieldWriters() {
        return this.fieldWriters;
    }

    public boolean writeTypeInfo(JSONWriter jSONWriter) {
        String typeName = getTypeName();
        if (jSONWriter.utf8) {
            if (this.nameWithColonUTF8 == null) {
                int length = this.typeKey.length();
                int length2 = typeName.length();
                int i = length + length2;
                byte[] bArr = new byte[i + 5];
                bArr[0] = 34;
                this.typeKey.getBytes(0, length, bArr, 1);
                bArr[length + 1] = 34;
                bArr[length + 2] = 58;
                bArr[length + 3] = 34;
                typeName.getBytes(0, length2, bArr, length + 4);
                bArr[i + 4] = 34;
                this.nameWithColonUTF8 = bArr;
            }
            jSONWriter.writeNameRaw(this.nameWithColonUTF8);
            return true;
        }
        if (jSONWriter.utf16) {
            if (this.nameWithColonUTF16 == null) {
                int length3 = this.typeKey.length();
                int length4 = typeName.length();
                int i2 = length3 + length4;
                char[] cArr = new char[i2 + 5];
                cArr[0] = Typography.quote;
                this.typeKey.getChars(0, length3, cArr, 1);
                cArr[length3 + 1] = Typography.quote;
                cArr[length3 + 2] = ':';
                cArr[length3 + 3] = Typography.quote;
                typeName.getChars(0, length4, cArr, length3 + 4);
                cArr[i2 + 4] = Typography.quote;
                this.nameWithColonUTF16 = cArr;
            }
            jSONWriter.writeNameRaw(this.nameWithColonUTF16);
            return true;
        }
        if (jSONWriter.jsonb) {
            if (this.typeKeyJSONB == null) {
                this.typeKeyJSONB = JSONB.toBytes(this.typeKey);
            }
            jSONWriter.writeRaw(this.typeKeyJSONB);
            jSONWriter.writeRaw(this.typeNameJSONB);
            return true;
        }
        jSONWriter.writeString(this.typeKey);
        jSONWriter.writeColon();
        jSONWriter.writeString(typeName);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ae  */
    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void writeWithFilter(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        int i;
        int i2;
        PropertyFilter propertyFilter;
        ValueFilter valueFilter;
        PropertyPreFilter propertyPreFilter;
        NameFilter nameFilter;
        long j2;
        long j3;
        ObjectWriterAdapter<T> objectWriterAdapter = this;
        if (obj == null) {
            jSONWriter.writeNull();
            return;
        }
        if (jSONWriter.isWriteTypeInfo(obj, type, j)) {
            if (jSONWriter.jsonb) {
                writeClassInfo(jSONWriter);
                jSONWriter.startObject();
            } else {
                jSONWriter.startObject();
                writeTypeInfo(jSONWriter);
            }
        } else {
            jSONWriter.startObject();
        }
        JSONWriter.Context context = jSONWriter.context;
        long j4 = 0;
        boolean z = ((context.getFeatures() | j) & JSONWriter.Feature.IgnoreNonFieldGetter.mask) != 0;
        context.getBeforeFilter();
        PropertyPreFilter propertyPreFilter2 = context.getPropertyPreFilter();
        if (propertyPreFilter2 == null) {
            propertyPreFilter2 = objectWriterAdapter.propertyPreFilter;
        }
        PropertyPreFilter propertyPreFilter3 = propertyPreFilter2;
        NameFilter nameFilter2 = context.getNameFilter();
        if (nameFilter2 == null) {
            nameFilter2 = objectWriterAdapter.nameFilter;
        } else {
            NameFilter nameFilter3 = objectWriterAdapter.nameFilter;
            if (nameFilter3 != null) {
                nameFilter2 = NameFilter.compose(nameFilter3, nameFilter2);
            }
        }
        NameFilter nameFilter4 = nameFilter2;
        context.getContextNameFilter();
        ValueFilter valueFilter2 = context.getValueFilter();
        if (valueFilter2 == null) {
            valueFilter2 = objectWriterAdapter.valueFilter;
        } else {
            ValueFilter valueFilter3 = objectWriterAdapter.valueFilter;
            if (valueFilter3 != null) {
                valueFilter2 = ValueFilter.compose(valueFilter3, valueFilter2);
            }
        }
        ValueFilter valueFilter4 = valueFilter2;
        context.getContextValueFilter();
        PropertyFilter propertyFilter2 = context.getPropertyFilter();
        if (propertyFilter2 == null) {
            propertyFilter2 = objectWriterAdapter.propertyFilter;
        }
        PropertyFilter propertyFilter3 = propertyFilter2;
        context.getLabelFilter();
        int size = objectWriterAdapter.fieldWriters.size();
        int i3 = 0;
        while (i3 < size) {
            FieldWriter fieldWriter = objectWriterAdapter.fieldWriters.get(i3);
            Field field = fieldWriter.field;
            if (!z || fieldWriter.method == null || (fieldWriter.features & 4503599627370496L) != j4) {
                String str = fieldWriter.fieldName;
                if (propertyPreFilter3 == null || propertyPreFilter3.process(jSONWriter, obj, str)) {
                    if (nameFilter4 == null && propertyFilter3 == null && valueFilter4 == null) {
                        fieldWriter.write(jSONWriter, obj);
                    } else {
                        try {
                            Object fieldValue = fieldWriter.getFieldValue(obj);
                            if (fieldValue != null || jSONWriter.isWriteNulls()) {
                                String strProcess = nameFilter4 != null ? nameFilter4.process(obj, str, fieldValue) : str;
                                if (propertyFilter3 == null || propertyFilter3.apply(obj, str, fieldValue)) {
                                    boolean z2 = (strProcess == null || strProcess == str) ? false : true;
                                    Object objApply = valueFilter4 != null ? valueFilter4.apply(obj, str, fieldValue) : fieldValue;
                                    if (objApply != fieldValue) {
                                        if (z2) {
                                            jSONWriter.writeName(strProcess);
                                            jSONWriter.writeColon();
                                        } else {
                                            fieldWriter.writeFieldName(jSONWriter);
                                        }
                                        if (objApply == null) {
                                            jSONWriter.writeNull();
                                            i = i3;
                                            i2 = size;
                                            propertyFilter = propertyFilter3;
                                            valueFilter = valueFilter4;
                                            propertyPreFilter = propertyPreFilter3;
                                            nameFilter = nameFilter4;
                                        } else {
                                            ObjectWriter objectWriter = fieldWriter.getObjectWriter(jSONWriter, objApply.getClass());
                                            i = i3;
                                            i2 = size;
                                            Object obj3 = objApply;
                                            propertyFilter = propertyFilter3;
                                            valueFilter = valueFilter4;
                                            propertyPreFilter = propertyPreFilter3;
                                            nameFilter = nameFilter4;
                                            objectWriter.write(jSONWriter, obj3, obj2, type, j);
                                        }
                                    } else {
                                        i = i3;
                                        i2 = size;
                                        propertyFilter = propertyFilter3;
                                        valueFilter = valueFilter4;
                                        propertyPreFilter = propertyPreFilter3;
                                        nameFilter = nameFilter4;
                                        if (!z2) {
                                            fieldWriter.write(jSONWriter, obj);
                                        } else {
                                            jSONWriter.writeName(strProcess);
                                            jSONWriter.writeColon();
                                            if (fieldValue == null) {
                                                fieldWriter.getObjectWriter(jSONWriter, fieldWriter.fieldClass).write(jSONWriter, null, obj2, type, j);
                                            } else {
                                                fieldWriter.getObjectWriter(jSONWriter, fieldValue.getClass()).write(jSONWriter, fieldValue, obj2, type, j);
                                            }
                                        }
                                    }
                                    j3 = 0;
                                } else {
                                    i = i3;
                                    i2 = size;
                                    propertyFilter = propertyFilter3;
                                    valueFilter = valueFilter4;
                                    propertyPreFilter = propertyPreFilter3;
                                    nameFilter = nameFilter4;
                                    j3 = 0;
                                }
                            }
                        } finally {
                            if ((j2 > j3 ? 1 : (j2 == j3 ? 0 : -1)) != 0) {
                            }
                        }
                    }
                    i = i3;
                    i2 = size;
                    propertyFilter = propertyFilter3;
                    valueFilter = valueFilter4;
                    propertyPreFilter = propertyPreFilter3;
                    nameFilter = nameFilter4;
                    j3 = j4;
                } else {
                    i = i3;
                    i2 = size;
                    propertyFilter = propertyFilter3;
                    valueFilter = valueFilter4;
                    propertyPreFilter = propertyPreFilter3;
                    nameFilter = nameFilter4;
                    j3 = j4;
                }
            }
            i3 = i + 1;
            j4 = j3;
            size = i2;
            valueFilter4 = valueFilter;
            propertyPreFilter3 = propertyPreFilter;
            nameFilter4 = nameFilter;
            propertyFilter3 = propertyFilter;
            objectWriterAdapter = this;
        }
        context.getAfterFilter();
        jSONWriter.endObject();
    }

    public JSONObject toJSONObject(T t) {
        return toJSONObject(t, 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JSONObject toJSONObject(T t, long j) {
        JSONObject jSONObject = new JSONObject();
        for (FieldWriter fieldWriter : this.fieldWriters) {
            Object fieldValue = fieldWriter.getFieldValue(t);
            Class cls = fieldWriter.fieldClass;
            if ((fieldWriter.features & 562949953421312L) == 0) {
                if (fieldValue != null) {
                    String name = fieldValue.getClass().getName();
                    if (Collection.class.isAssignableFrom(cls) && fieldValue.getClass() != JSONObject.class && !name.equals("com.alibaba.fastjson.JSONObject")) {
                        Collection collection = (Collection) fieldValue;
                        JSONArray jSONArray = new JSONArray(collection.size());
                        Iterator it = collection.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            jSONArray.add(next == t ? jSONObject : JSON.toJSON(next));
                        }
                        fieldValue = jSONArray;
                    }
                }
                if (fieldValue != null || ((this.features | j) & JSONWriter.Feature.WriteNulls.mask) != 0) {
                    if (fieldValue == t) {
                        fieldValue = jSONObject;
                    }
                    jSONObject.put(fieldWriter.fieldName, fieldValue);
                }
            } else if (fieldValue instanceof Map) {
                jSONObject.putAll((Map) fieldValue);
            } else {
                ObjectWriter initWriter = fieldWriter.getInitWriter();
                if (initWriter == null) {
                    initWriter = JSONFactory.defaultObjectWriterProvider.getObjectWriter(fieldWriter.fieldClass);
                }
                for (FieldWriter fieldWriter2 : initWriter.getFieldWriters()) {
                    jSONObject.put(fieldWriter2.fieldName, fieldWriter2.getFieldValue(fieldValue));
                }
            }
        }
        return jSONObject;
    }

    public String toString() {
        return this.objectClass.getName();
    }

    public void errorOnNoneSerializable() {
        throw new JSONException("not support none serializable class " + this.objectClass.getName());
    }
}
