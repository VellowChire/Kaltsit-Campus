package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.function.BiConsumer;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.BeanUtils;
import com.alibaba.fastjson2.util.TypeUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class FieldReaderObject<T> extends FieldReader<T> {
    public final BiConsumer function;
    public ObjectReader initReader;

    public FieldReaderObject(String str, Type type, Class cls, int i, long j, String str2, Locale locale, Object obj, Method method, Field field, BiConsumer biConsumer) {
        super(str, type, cls, i, j, str2, locale, obj, method, field);
        this.function = biConsumer;
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public ObjectReader getInitReader() {
        return this.initReader;
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public ObjectReader getObjectReader(JSONReader jSONReader) {
        ObjectReader objectReader = this.initReader;
        if (objectReader != null) {
            return objectReader;
        }
        if (this.reader != null) {
            return this.reader;
        }
        ObjectReader objectReaderCreateFormattedObjectReader = FieldReader.createFormattedObjectReader(this.fieldType, this.fieldClass, this.format, this.locale);
        if (objectReaderCreateFormattedObjectReader != null) {
            this.reader = objectReaderCreateFormattedObjectReader;
            return objectReaderCreateFormattedObjectReader;
        }
        Class cls = this.fieldClass;
        if (cls != null && Map.class.isAssignableFrom(cls)) {
            ObjectReader objectReaderM1921of = ObjectReaderImplMap.m1921of(this.fieldType, this.fieldClass, this.features);
            this.reader = objectReaderM1921of;
            return objectReaderM1921of;
        }
        Class cls2 = this.fieldClass;
        if (cls2 != null && Collection.class.isAssignableFrom(cls2)) {
            ObjectReader objectReaderM1920of = ObjectReaderImplList.m1920of(this.fieldType, this.fieldClass, this.features);
            this.reader = objectReaderM1920of;
            return objectReaderM1920of;
        }
        JSONReader.Context context = jSONReader.context;
        ObjectReader objectReader2 = context.provider.getObjectReader(this.fieldType, (context.features & JSONReader.Feature.FieldBased.mask) != 0);
        this.reader = objectReader2;
        return objectReader2;
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public ObjectReader getObjectReader(JSONReader.Context context) {
        if (this.reader != null) {
            return this.reader;
        }
        ObjectReader objectReaderCreateFormattedObjectReader = FieldReader.createFormattedObjectReader(this.fieldType, this.fieldClass, this.format, this.locale);
        if (objectReaderCreateFormattedObjectReader != null) {
            this.reader = objectReaderCreateFormattedObjectReader;
            return objectReaderCreateFormattedObjectReader;
        }
        if (Map.class.isAssignableFrom(this.fieldClass)) {
            ObjectReader objectReaderM1921of = ObjectReaderImplMap.m1921of(this.fieldType, this.fieldClass, this.features);
            this.reader = objectReaderM1921of;
            return objectReaderM1921of;
        }
        if (Collection.class.isAssignableFrom(this.fieldClass)) {
            ObjectReader objectReaderM1920of = ObjectReaderImplList.m1920of(this.fieldType, this.fieldClass, this.features);
            this.reader = objectReaderM1920of;
            return objectReaderM1920of;
        }
        ObjectReader objectReader = context.provider.getObjectReader(this.fieldType, (context.features & JSONReader.Feature.FieldBased.mask) != 0);
        this.reader = objectReader;
        return objectReader;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e9  */
    @Override // com.alibaba.fastjson2.reader.FieldReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void readFieldValue(JSONReader jSONReader, T t) {
        Member member;
        String str;
        Object object;
        if (!this.fieldClassSerializable) {
            long j = jSONReader.context.features;
            if ((JSONReader.Feature.IgnoreNoneSerializable.mask & j) != 0) {
                jSONReader.skipValue();
                return;
            } else if ((j & JSONReader.Feature.ErrorOnNoneSerializable.mask) != 0) {
                throw new JSONException("not support none-Serializable");
            }
        }
        ObjectReader objectReaderCreateFormattedObjectReader = this.initReader;
        if (objectReaderCreateFormattedObjectReader == null) {
            objectReaderCreateFormattedObjectReader = FieldReader.createFormattedObjectReader(this.fieldType, this.fieldClass, this.format, this.locale);
            if (objectReaderCreateFormattedObjectReader != null) {
                this.initReader = objectReaderCreateFormattedObjectReader;
            } else {
                objectReaderCreateFormattedObjectReader = jSONReader.context.getObjectReader(this.fieldType);
                this.initReader = objectReaderCreateFormattedObjectReader;
            }
        }
        if (jSONReader.isReference()) {
            String reference = jSONReader.readReference();
            if ("..".equals(reference)) {
                accept(t, t);
                return;
            } else {
                addResolveTask(jSONReader, t, reference);
                return;
            }
        }
        try {
            if (jSONReader.nextIfNullOrEmptyString()) {
                object = this.defaultValue;
            } else if (jSONReader.jsonb) {
                if (this.fieldClass == Object.class) {
                    ObjectReader objectReaderCheckAutoType = jSONReader.checkAutoType(Object.class, 0L, this.features);
                    if (objectReaderCheckAutoType != null) {
                        object = objectReaderCheckAutoType.readJSONBObject(jSONReader, this.fieldType, this.fieldName, this.features);
                    } else {
                        object = jSONReader.readAny();
                    }
                } else {
                    object = objectReaderCreateFormattedObjectReader.readJSONBObject(jSONReader, this.fieldType, this.fieldName, this.features);
                }
            } else {
                object = objectReaderCreateFormattedObjectReader.readObject(jSONReader, this.fieldType, this.fieldName, this.features);
            }
            accept(t, object);
            if (this.noneStaticMemberClass) {
                BeanUtils.setNoneStaticMemberClassParent(object, t);
            }
        } catch (Exception e) {
            e = e;
            member = this.field;
            if (member == null) {
                member = this.method;
            }
            if (member == null) {
                str = "read field '" + member.getDeclaringClass().getName() + "." + member.getName();
            } else {
                str = "read field " + this.fieldName + " error";
            }
            throw new JSONException(jSONReader.info(str), e);
        } catch (IllegalAccessError e2) {
            e = e2;
            member = this.field;
            if (member == null) {
            }
            if (member == null) {
            }
            throw new JSONException(jSONReader.info(str), e);
        }
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public void readFieldValueJSONB(JSONReader jSONReader, T t) {
        JSONReader.Context context = jSONReader.context;
        long j = context.features;
        if (!this.fieldClassSerializable && jSONReader.getType() != -110) {
            if ((JSONReader.Feature.IgnoreNoneSerializable.mask & j) != 0) {
                jSONReader.skipValue();
                return;
            } else if ((JSONReader.Feature.ErrorOnNoneSerializable.mask & j) != 0) {
                throw new JSONException("not support none-Serializable");
            }
        }
        if (this.initReader == null) {
            this.initReader = context.provider.getObjectReader(this.fieldType, (j & JSONReader.Feature.FieldBased.mask) != 0);
        }
        if (jSONReader.isReference()) {
            String reference = jSONReader.readReference();
            if ("..".equals(reference)) {
                accept(t, t);
                return;
            } else {
                addResolveTask(jSONReader, t, reference);
                return;
            }
        }
        accept(t, this.initReader.readJSONBObject(jSONReader, this.fieldType, this.fieldName, this.features));
    }

    @Override // com.alibaba.fastjson2.reader.FieldReader
    public void accept(T t, Object obj) {
        if (obj != null || (this.features & JSONReader.Feature.IgnoreSetNullValue.mask) == 0) {
            if (this.fieldClass == Character.TYPE && (obj instanceof String)) {
                String str = (String) obj;
                if (str.length() > 0) {
                    obj = Character.valueOf(str.charAt(0));
                } else {
                    obj = (char) 0;
                }
            }
            if (obj != null && !this.fieldClass.isInstance(obj)) {
                obj = TypeUtils.cast(obj, this.fieldType);
            }
            try {
                BiConsumer biConsumer = this.function;
                if (biConsumer != null) {
                    biConsumer.accept(t, obj);
                    return;
                }
                Method method = this.method;
                if (method != null) {
                    method.invoke(t, obj);
                } else {
                    this.field.set(t, obj);
                }
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder();
                sb.append("set ");
                sb.append(this.function != null ? super.toString() : this.fieldName);
                sb.append(" error");
                throw new JSONException(sb.toString(), e);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.fastjson2.reader.FieldReader
    public Object readFieldValue(JSONReader jSONReader) {
        Object object;
        if (this.initReader == null) {
            this.initReader = getObjectReader(jSONReader);
        }
        if (jSONReader.jsonb) {
            object = this.initReader.readJSONBObject(jSONReader, this.fieldType, this.fieldName, this.features);
        } else {
            object = this.initReader.readObject(jSONReader, this.fieldType, this.fieldName, this.features);
        }
        Function buildFunction = this.initReader.getBuildFunction();
        return buildFunction != 0 ? buildFunction.apply(object) : object;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.fastjson2.reader.FieldReader
    public void processExtra(JSONReader jSONReader, Object obj) {
        if (this.initReader == null) {
            this.initReader = getObjectReader(jSONReader);
        }
        if ((this.initReader instanceof ObjectReaderBean) && this.field != null) {
            FieldReader fieldReader = this.initReader.getFieldReader(jSONReader.getFieldName());
            if (fieldReader != 0) {
                try {
                    Object objCreateInstance = this.field.get(obj);
                    if (objCreateInstance == null) {
                        objCreateInstance = this.initReader.createInstance(this.features);
                        accept(obj, objCreateInstance);
                    }
                    fieldReader.readFieldValue(jSONReader, objCreateInstance);
                    return;
                } catch (Exception e) {
                    throw new JSONException("read unwrapped field error", e);
                }
            }
        }
        jSONReader.skipValue();
    }
}
