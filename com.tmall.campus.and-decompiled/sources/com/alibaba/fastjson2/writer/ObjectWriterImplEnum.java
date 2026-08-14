package com.alibaba.fastjson2.writer;

import com.alibaba.fastjson2.JSONB;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.Enum;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectWriterImplEnum<E extends Enum<E>> extends ObjectWriterPrimitiveImpl {
    public String[] annotationNames;
    public final Class defineClass;
    public final Enum[] enumConstants;
    public final Class enumType;
    public final long features;
    public final long[] hashCodes;
    public byte[][] jsonbNames;
    public final String[] names;
    public long typeNameHash;
    public byte[] typeNameJSONB;
    public final Member valueField;

    /* JADX WARN: Multi-variable type inference failed */
    public ObjectWriterImplEnum(Class cls, Class cls2, Member member, String[] strArr, long j) {
        this.defineClass = cls;
        this.enumType = cls2;
        this.features = j;
        this.valueField = member;
        if (member instanceof AccessibleObject) {
            try {
                ((AccessibleObject) member).setAccessible(true);
            } catch (Throwable unused) {
            }
        }
        Enum[] enumArr = (Enum[]) cls2.getEnumConstants();
        this.enumConstants = enumArr;
        this.names = new String[enumArr.length];
        this.hashCodes = new long[enumArr.length];
        int i = 0;
        while (true) {
            Enum[] enumArr2 = this.enumConstants;
            if (i < enumArr2.length) {
                String strName = enumArr2[i].name();
                this.names[i] = strName;
                this.hashCodes[i] = Fnv.hashCode64(strName);
                i++;
            } else {
                this.annotationNames = strArr;
                return;
            }
        }
    }

    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    public void writeJSONB(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        if (jSONWriter.isWriteTypeInfo(obj, type, j)) {
            if (this.typeNameJSONB == null) {
                String typeName = TypeUtils.getTypeName(this.enumType);
                this.typeNameJSONB = JSONB.toBytes(typeName);
                this.typeNameHash = Fnv.hashCode64(typeName);
            }
            jSONWriter.writeTypeName(this.typeNameJSONB, this.typeNameHash);
        }
        Enum r2 = (Enum) obj;
        if (jSONWriter.isEnabled(JSONWriter.Feature.WriteEnumUsingToString)) {
            jSONWriter.writeString(r2.toString());
            return;
        }
        if (this.jsonbNames == null) {
            this.jsonbNames = new byte[this.names.length][];
        }
        int iOrdinal = r2.ordinal();
        byte[] bytes = this.jsonbNames[iOrdinal];
        if (bytes == null) {
            bytes = JSONB.toBytes(this.names[iOrdinal]);
            this.jsonbNames[iOrdinal] = bytes;
        }
        jSONWriter.writeRaw(bytes);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    @Override // com.alibaba.fastjson2.writer.ObjectWriter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(JSONWriter jSONWriter, Object obj, Object obj2, Type type, long j) {
        Object objInvoke;
        String strName;
        Enum r3 = (Enum) obj;
        if (r3 == null) {
            jSONWriter.writeNull();
            return;
        }
        Member member = this.valueField;
        if (member != null) {
            try {
                if (member instanceof Field) {
                    objInvoke = ((Field) member).get(obj);
                } else {
                    objInvoke = ((Method) member).invoke(obj, new Object[0]);
                }
                if (objInvoke != obj) {
                    jSONWriter.writeAny(objInvoke);
                    return;
                }
            } catch (Exception e) {
                throw new JSONException("getEnumValue error", e);
            }
        }
        if (jSONWriter.isEnabled(JSONWriter.Feature.WriteEnumUsingToString)) {
            jSONWriter.writeString(r3.toString());
            return;
        }
        if (this.annotationNames != null) {
            int iOrdinal = r3.ordinal();
            String[] strArr = this.annotationNames;
            strName = iOrdinal < strArr.length ? strArr[iOrdinal] : null;
        }
        if (strName == null) {
            strName = r3.name();
        }
        jSONWriter.writeString(strName);
    }
}
