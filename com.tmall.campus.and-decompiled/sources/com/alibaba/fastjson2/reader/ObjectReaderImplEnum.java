package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.Fnv;
import com.alibaba.fastjson2.util.TypeUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ObjectReaderImplEnum implements ObjectReader {
    public final Method createMethod;
    public final Type createMethodParamType;
    public final Class enumClass;
    public long[] enumNameHashCodes;
    public final Enum[] enums;
    public long[] intValues;
    public final Enum[] ordinalEnums;
    public String[] stringValues;
    public final long typeNameHash;
    public final Member valueField;
    public final Type valueFieldType;

    /* JADX WARN: Multi-variable type inference failed */
    public ObjectReaderImplEnum(Class cls, Method method, Member member, Enum[] enumArr, Enum[] enumArr2, long[] jArr) {
        Class<?> returnType;
        Object objInvoke;
        this.enumClass = cls;
        this.createMethod = method;
        if (member instanceof AccessibleObject) {
            ((AccessibleObject) member).setAccessible(true);
        }
        this.valueField = member;
        Class<?> cls2 = null;
        if (member instanceof Field) {
            returnType = ((Field) member).getType();
        } else {
            returnType = member instanceof Method ? ((Method) member).getReturnType() : null;
        }
        this.valueFieldType = returnType;
        if (returnType != null) {
            if (returnType == String.class) {
                this.stringValues = new String[enumArr.length];
            } else {
                this.intValues = new long[enumArr.length];
            }
            for (int i = 0; i < enumArr.length; i++) {
                Enum r11 = enumArr[i];
                try {
                    if (member instanceof Field) {
                        objInvoke = ((Field) member).get(r11);
                    } else {
                        objInvoke = ((Method) member).invoke(r11, new Object[0]);
                    }
                    if (returnType == String.class) {
                        this.stringValues[i] = (String) objInvoke;
                    } else if (objInvoke instanceof Number) {
                        this.intValues[i] = ((Number) objInvoke).longValue();
                    }
                } catch (Exception unused) {
                }
            }
        }
        if (method != null) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 1) {
                cls2 = parameterTypes[0];
            }
        }
        this.createMethodParamType = cls2;
        this.typeNameHash = Fnv.hashCode64(TypeUtils.getTypeName(cls));
        this.enums = enumArr;
        this.ordinalEnums = enumArr2;
        this.enumNameHashCodes = jArr;
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Class getObjectClass() {
        return this.enumClass;
    }

    public Enum getEnumByHashCode(long j) {
        int iBinarySearch;
        if (this.enums != null && (iBinarySearch = Arrays.binarySearch(this.enumNameHashCodes, j)) >= 0) {
            return this.enums[iBinarySearch];
        }
        return null;
    }

    public Enum getEnum(String str) {
        if (str == null) {
            return null;
        }
        return getEnumByHashCode(Fnv.hashCode64(str));
    }

    public Enum getEnumByOrdinal(int i) {
        if (i >= 0) {
            Enum[] enumArr = this.ordinalEnums;
            if (i < enumArr.length) {
                return enumArr[i];
            }
        }
        throw new JSONException("No enum ordinal " + this.enumClass.getCanonicalName() + "." + i);
    }

    /* JADX INFO: renamed from: of */
    public Enum m1919of(int i) {
        Enum enumByOrdinal;
        Member member = this.valueField;
        if (member == null) {
            enumByOrdinal = getEnumByOrdinal(i);
        } else {
            try {
                int i2 = 0;
                Enum r3 = null;
                if (member instanceof Field) {
                    Enum[] enumArr = this.enums;
                    int length = enumArr.length;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        Enum r4 = enumArr[i2];
                        if (((Field) this.valueField).getInt(r4) == i) {
                            r3 = r4;
                            break;
                        }
                        i2++;
                    }
                } else {
                    Method method = (Method) member;
                    for (Enum r6 : this.enums) {
                        if (((Number) method.invoke(r6, new Object[0])).intValue() == i) {
                            enumByOrdinal = r6;
                            break;
                        }
                    }
                }
                enumByOrdinal = r3;
            } catch (Exception e) {
                throw new JSONException("parse enum error, class " + this.enumClass.getName() + ", value " + i, e);
            }
        }
        if (enumByOrdinal != null) {
            return enumByOrdinal;
        }
        throw new JSONException("None enum ordinal or value " + i);
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readJSONBObject(JSONReader jSONReader, Type type, Object obj, long j) {
        Enum enumByHashCode;
        int offset = jSONReader.getOffset();
        int type2 = jSONReader.getType();
        if (type2 == -110) {
            ObjectReader objectReaderCheckAutoType = jSONReader.checkAutoType(this.enumClass, 0L, j);
            if (objectReaderCheckAutoType != null) {
                if (objectReaderCheckAutoType != this) {
                    return objectReaderCheckAutoType.readJSONBObject(jSONReader, type, obj, j);
                }
            } else if (jSONReader.isEnabled(JSONReader.Feature.ErrorOnNotSupportAutoType)) {
                throw new JSONException(jSONReader.info("not support enumType : " + jSONReader.getString()));
            }
        }
        if (type2 >= -16 && type2 <= 72) {
            if (type2 <= 47) {
                jSONReader.next();
            } else {
                type2 = jSONReader.readInt32Value();
            }
            enumByHashCode = getEnumByOrdinal(type2);
        } else {
            if (jSONReader.nextIfNullOrEmptyString()) {
                return null;
            }
            enumByHashCode = getEnumByHashCode(jSONReader.readValueHashCode());
            if (enumByHashCode == null) {
                enumByHashCode = getEnumByHashCode(jSONReader.getNameHashCodeLCase());
            }
        }
        if (enumByHashCode != null || jSONReader.getOffset() != offset || !(type instanceof ParameterizedType) || !List.class.isAssignableFrom((Class) ((ParameterizedType) type).getRawType())) {
            return enumByHashCode;
        }
        throw new JSONException(ObjectReaderImplEnum.class.getSimpleName() + " parses error, JSONReader not forward when field type belongs to collection to avoid OOM");
    }

    @Override // com.alibaba.fastjson2.reader.ObjectReader
    public Object readObject(JSONReader jSONReader, Type type, Object obj, long j) {
        int offset = jSONReader.getOffset();
        Type type2 = this.createMethodParamType;
        Enum enumValueOf = null;
        if (type2 != null) {
            Object obj2 = jSONReader.read(type2);
            try {
                return this.createMethod.invoke(null, obj2);
            } catch (IllegalAccessException | InvocationTargetException e) {
                throw new JSONException(jSONReader.info("create enum error, enumClass " + this.enumClass.getName() + ", paramValue " + obj2), e);
            }
        }
        int i = 0;
        if (jSONReader.isInt()) {
            int int32Value = jSONReader.readInt32Value();
            if (this.valueField == null) {
                enumValueOf = getEnumByOrdinal(int32Value);
            } else {
                if (this.intValues != null) {
                    while (true) {
                        long[] jArr = this.intValues;
                        if (i >= jArr.length) {
                            break;
                        }
                        if (jArr[i] == int32Value) {
                            enumValueOf = this.enums[i];
                            break;
                        }
                        i++;
                    }
                }
                if (enumValueOf == null && jSONReader.isEnabled(JSONReader.Feature.ErrorOnEnumNotMatch)) {
                    throw new JSONException(jSONReader.info("parse enum error, class " + this.enumClass.getName() + ", " + this.valueField.getName() + TextNode.PADDING_TEXT + int32Value));
                }
            }
        } else if (!jSONReader.nextIfNullOrEmptyString()) {
            if (this.stringValues != null && jSONReader.isString()) {
                String string = jSONReader.readString();
                while (true) {
                    String[] strArr = this.stringValues;
                    if (i >= strArr.length) {
                        break;
                    }
                    if (string.equals(strArr[i])) {
                        enumValueOf = this.enums[i];
                        break;
                    }
                    i++;
                }
                if (enumValueOf == null && this.valueField != null) {
                    try {
                        enumValueOf = Enum.valueOf(this.enumClass, string);
                    } catch (IllegalArgumentException unused) {
                    }
                }
            } else if (this.intValues != null && jSONReader.isString()) {
                int int32Value2 = jSONReader.readInt32Value();
                while (true) {
                    long[] jArr2 = this.intValues;
                    if (i >= jArr2.length) {
                        break;
                    }
                    if (jArr2[i] == int32Value2) {
                        enumValueOf = this.enums[i];
                        break;
                    }
                    i++;
                }
            } else {
                long valueHashCode = jSONReader.readValueHashCode();
                if (valueHashCode == -3750763034362895579L) {
                    return null;
                }
                Enum enumByHashCode = getEnumByHashCode(valueHashCode);
                if (enumByHashCode == null) {
                    enumByHashCode = getEnumByHashCode(jSONReader.getNameHashCodeLCase());
                }
                enumValueOf = enumByHashCode;
            }
            if (enumValueOf == null && jSONReader.isEnabled(JSONReader.Feature.ErrorOnEnumNotMatch)) {
                throw new JSONException(jSONReader.info("parse enum error, class " + this.enumClass.getName() + ", value " + jSONReader.getString()));
            }
        }
        if (enumValueOf != null || jSONReader.getOffset() != offset || !(type instanceof ParameterizedType) || !List.class.isAssignableFrom((Class) ((ParameterizedType) type).getRawType())) {
            return enumValueOf;
        }
        throw new JSONException(ObjectReaderImplEnum.class.getSimpleName() + " parses error, JSONReader not forward when field type belongs to collection to avoid OOM");
    }
}
