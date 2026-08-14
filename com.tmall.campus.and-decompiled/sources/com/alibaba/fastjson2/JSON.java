package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.JSONWriter;
import com.alibaba.fastjson2.reader.ObjectReader;
import com.alibaba.fastjson2.reader.ObjectReaderProvider;
import com.alibaba.fastjson2.writer.ObjectWriter;
import com.alibaba.fastjson2.writer.ObjectWriterAdapter;
import com.alibaba.fastjson2.writer.ObjectWriterProvider;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.lang.reflect.Type;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public interface JSON {
    static Object parse(String str) {
        Object object;
        Object obj;
        if (str == null || str.isEmpty()) {
            return null;
        }
        ObjectReaderProvider defaultObjectReaderProvider = JSONFactory.getDefaultObjectReaderProvider();
        JSONReader.Context context = new JSONReader.Context(defaultObjectReaderProvider);
        JSONReaderUTF16 jSONReaderUTF16 = new JSONReaderUTF16(context, str, 0, str.length());
        try {
            char cCurrent = jSONReaderUTF16.current();
            if (context.objectSupplier == null && (context.features & JSONReader.Feature.UseNativeObject.mask) == 0 && (cCurrent == '{' || cCurrent == '[')) {
                if (cCurrent == '{') {
                    JSONObject jSONObject = new JSONObject();
                    jSONReaderUTF16.read(jSONObject, 0L);
                    obj = jSONObject;
                } else {
                    JSONArray jSONArray = new JSONArray();
                    jSONReaderUTF16.read((List) jSONArray);
                    obj = jSONArray;
                }
                object = obj;
                if (jSONReaderUTF16.resolveTasks != null) {
                    jSONReaderUTF16.handleResolveTasks(obj);
                    object = obj;
                }
            } else {
                object = defaultObjectReaderProvider.getObjectReader(Object.class, false).readObject(jSONReaderUTF16, null, null, 0L);
            }
            if (jSONReaderUTF16.f4403ch != 26 && (context.features & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderUTF16.info("input not end"));
            }
            jSONReaderUTF16.close();
            return object;
        } catch (Throwable th) {
            try {
                jSONReaderUTF16.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static Object parse(byte[] bArr, JSONReader.Context context) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ObjectReader objectReader = context.getObjectReader(Object.class);
        JSONReaderUTF8 jSONReaderUTF8 = new JSONReaderUTF8(context, null, bArr, 0, bArr.length);
        try {
            Object object = objectReader.readObject(jSONReaderUTF8, null, null, 0L);
            if (jSONReaderUTF8.f4403ch != 26 && (context.features & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderUTF8.info("input not end"));
            }
            jSONReaderUTF8.close();
            return object;
        } catch (Throwable th) {
            try {
                jSONReaderUTF8.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static JSONObject parseObject(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.Context context = new JSONReader.Context(JSONFactory.defaultObjectReaderProvider);
        JSONReaderUTF16 jSONReaderUTF16 = new JSONReaderUTF16(context, str, 0, str.length());
        try {
            if (!jSONReaderUTF16.nextIfNull()) {
                JSONObject jSONObject = new JSONObject();
                jSONReaderUTF16.read(jSONObject, 0L);
                if (jSONReaderUTF16.resolveTasks != null) {
                    jSONReaderUTF16.handleResolveTasks(jSONObject);
                }
                if (jSONReaderUTF16.f4403ch != 26 && (context.features & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                    throw new JSONException(jSONReaderUTF16.info("input not end"));
                }
                jSONReaderUTF16.close();
                return jSONObject;
            }
            jSONReaderUTF16.close();
            return null;
        } catch (Throwable th) {
            try {
                jSONReaderUTF16.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static JSONObject parseObject(String str, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.Context contextCreateReadContext = JSONFactory.createReadContext(featureArr);
        JSONReaderUTF16 jSONReaderUTF16 = new JSONReaderUTF16(contextCreateReadContext, str, 0, str.length());
        try {
            if (!jSONReaderUTF16.nextIfNull()) {
                JSONObject jSONObject = new JSONObject();
                jSONReaderUTF16.read(jSONObject, 0L);
                if (jSONReaderUTF16.resolveTasks != null) {
                    jSONReaderUTF16.handleResolveTasks(jSONObject);
                }
                if (jSONReaderUTF16.f4403ch != 26 && (contextCreateReadContext.features & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                    throw new JSONException(jSONReaderUTF16.info("input not end"));
                }
                jSONReaderUTF16.close();
                return jSONObject;
            }
            jSONReaderUTF16.close();
            return null;
        } catch (Throwable th) {
            try {
                jSONReaderUTF16.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static <T> T parseObject(String str, Class<T> cls) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        ObjectReaderProvider objectReaderProvider = JSONFactory.defaultObjectReaderProvider;
        JSONReader.Context context = new JSONReader.Context(objectReaderProvider);
        ObjectReader objectReader = objectReaderProvider.getObjectReader(cls, (JSONFactory.defaultReaderFeatures & JSONReader.Feature.FieldBased.mask) != 0);
        JSONReader jSONReaderUTF16 = new JSONReaderUTF16(context, str, 0, str.length());
        try {
            T t = (T) objectReader.readObject(jSONReaderUTF16, cls, null, 0L);
            if (jSONReaderUTF16.resolveTasks != null) {
                jSONReaderUTF16.handleResolveTasks(t);
            }
            if (jSONReaderUTF16.f4403ch != 26 && (context.features & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderUTF16.info("input not end"));
            }
            jSONReaderUTF16.close();
            return t;
        } catch (Throwable th) {
            try {
                jSONReaderUTF16.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static <T> T parseObject(String str, Type type) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        ObjectReaderProvider objectReaderProvider = JSONFactory.defaultObjectReaderProvider;
        JSONReader.Context context = new JSONReader.Context(objectReaderProvider);
        JSONReaderUTF16 jSONReaderUTF16 = new JSONReaderUTF16(context, str, 0, str.length());
        try {
            T t = (T) objectReaderProvider.getObjectReader(type, (JSONFactory.defaultReaderFeatures & JSONReader.Feature.FieldBased.mask) != 0).readObject(jSONReaderUTF16, type, null, 0L);
            if (jSONReaderUTF16.resolveTasks != null) {
                jSONReaderUTF16.handleResolveTasks(t);
            }
            if (jSONReaderUTF16.f4403ch != 26 && (context.features & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderUTF16.info("input not end"));
            }
            jSONReaderUTF16.close();
            return t;
        } catch (Throwable th) {
            try {
                jSONReaderUTF16.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static <T> T parseObject(String str, TypeReference<T> typeReference, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        ObjectReaderProvider objectReaderProvider = JSONFactory.defaultObjectReaderProvider;
        JSONReader.Context context = new JSONReader.Context(objectReaderProvider, featureArr);
        Type type = typeReference.getType();
        ObjectReader objectReader = objectReaderProvider.getObjectReader(type, (JSONFactory.defaultReaderFeatures & JSONReader.Feature.FieldBased.mask) != 0);
        JSONReader jSONReaderUTF16 = new JSONReaderUTF16(context, str, 0, str.length());
        try {
            T t = (T) objectReader.readObject(jSONReaderUTF16, type, null, 0L);
            if (jSONReaderUTF16.resolveTasks != null) {
                jSONReaderUTF16.handleResolveTasks(t);
            }
            if (jSONReaderUTF16.f4403ch != 26 && (context.features & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderUTF16.info("input not end"));
            }
            jSONReaderUTF16.close();
            return t;
        } catch (Throwable th) {
            try {
                jSONReaderUTF16.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static <T> T parseObject(String str, Class<T> cls, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        ObjectReaderProvider objectReaderProvider = JSONFactory.defaultObjectReaderProvider;
        JSONReader.Context context = new JSONReader.Context(objectReaderProvider, featureArr);
        ObjectReader objectReader = objectReaderProvider.getObjectReader(cls, (context.features & JSONReader.Feature.FieldBased.mask) != 0);
        JSONReader jSONReaderUTF16 = new JSONReaderUTF16(context, str, 0, str.length());
        try {
            T t = (T) objectReader.readObject(jSONReaderUTF16, cls, null, 0L);
            if (jSONReaderUTF16.resolveTasks != null) {
                jSONReaderUTF16.handleResolveTasks(t);
            }
            if (jSONReaderUTF16.f4403ch != 26 && (context.features & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderUTF16.info("input not end"));
            }
            jSONReaderUTF16.close();
            return t;
        } catch (Throwable th) {
            try {
                jSONReaderUTF16.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static <T> T parseObject(String str, Type type, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        ObjectReaderProvider objectReaderProvider = JSONFactory.defaultObjectReaderProvider;
        JSONReader.Context context = new JSONReader.Context(objectReaderProvider, featureArr);
        ObjectReader objectReader = objectReaderProvider.getObjectReader(type, (context.features & JSONReader.Feature.FieldBased.mask) != 0);
        JSONReader jSONReaderUTF16 = new JSONReaderUTF16(context, str, 0, str.length());
        try {
            T t = (T) objectReader.readObject(jSONReaderUTF16, type, null, 0L);
            if (jSONReaderUTF16.resolveTasks != null) {
                jSONReaderUTF16.handleResolveTasks(t);
            }
            if (jSONReaderUTF16.f4403ch != 26 && (context.features & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderUTF16.info("input not end"));
            }
            jSONReaderUTF16.close();
            return t;
        } catch (Throwable th) {
            try {
                jSONReaderUTF16.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static <T> T parseObject(byte[] bArr, Class<T> cls, JSONReader.Context context) {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        JSONReaderUTF8 jSONReaderUTF8 = new JSONReaderUTF8(context, null, bArr, 0, bArr.length);
        try {
            T t = (T) context.provider.getObjectReader(cls, (context.features & JSONReader.Feature.FieldBased.mask) != 0).readObject(jSONReaderUTF8, cls, null, 0L);
            if (jSONReaderUTF8.resolveTasks != null) {
                jSONReaderUTF8.handleResolveTasks(t);
            }
            if (jSONReaderUTF8.f4403ch != 26 && (context.features & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderUTF8.info("input not end"));
            }
            jSONReaderUTF8.close();
            return t;
        } catch (Throwable th) {
            try {
                jSONReaderUTF8.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static JSONArray parseArray(String str, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.Context context = new JSONReader.Context(JSONFactory.defaultObjectReaderProvider, featureArr);
        JSONReaderUTF16 jSONReaderUTF16 = new JSONReaderUTF16(context, str, 0, str.length());
        try {
            if (!jSONReaderUTF16.nextIfNull()) {
                JSONArray jSONArray = new JSONArray();
                jSONReaderUTF16.read((List) jSONArray);
                if (jSONReaderUTF16.resolveTasks != null) {
                    jSONReaderUTF16.handleResolveTasks(jSONArray);
                }
                if (jSONReaderUTF16.f4403ch != 26 && (context.features & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                    throw new JSONException(jSONReaderUTF16.info("input not end"));
                }
                jSONReaderUTF16.close();
                return jSONArray;
            }
            jSONReaderUTF16.close();
            return null;
        } catch (Throwable th) {
            try {
                jSONReaderUTF16.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static <T> List<T> parseArray(String str, Class<T> cls) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.Context context = new JSONReader.Context(JSONFactory.defaultObjectReaderProvider);
        JSONReaderUTF16 jSONReaderUTF16 = new JSONReaderUTF16(context, str, 0, str.length());
        try {
            List<T> array = jSONReaderUTF16.readArray(cls);
            if (jSONReaderUTF16.resolveTasks != null) {
                jSONReaderUTF16.handleResolveTasks(array);
            }
            if (jSONReaderUTF16.f4403ch != 26 && (context.features & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderUTF16.info("input not end"));
            }
            jSONReaderUTF16.close();
            return array;
        } catch (Throwable th) {
            try {
                jSONReaderUTF16.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static <T> List<T> parseArray(String str, Class<T> cls, JSONReader.Feature... featureArr) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        JSONReader.Context context = new JSONReader.Context(JSONFactory.defaultObjectReaderProvider, featureArr);
        JSONReaderUTF16 jSONReaderUTF16 = new JSONReaderUTF16(context, str, 0, str.length());
        try {
            List<T> array = jSONReaderUTF16.readArray(cls);
            if (jSONReaderUTF16.resolveTasks != null) {
                jSONReaderUTF16.handleResolveTasks(array);
            }
            if (jSONReaderUTF16.f4403ch != 26 && (context.features & JSONReader.Feature.IgnoreCheckClose.mask) == 0) {
                throw new JSONException(jSONReaderUTF16.info("input not end"));
            }
            jSONReaderUTF16.close();
            return array;
        } catch (Throwable th) {
            try {
                jSONReaderUTF16.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    static String toJSONString(Object obj) {
        ObjectWriterProvider objectWriterProvider = JSONFactory.defaultObjectWriterProvider;
        JSONWriter.Context context = new JSONWriter.Context(objectWriterProvider);
        try {
            JSONWriter jSONWriterUTF8 = (JSONFactory.defaultWriterFeatures & JSONWriter.Feature.OptimizedForAscii.mask) != 0 ? new JSONWriterUTF8(context) : new JSONWriterUTF16(context);
            try {
                if (obj == null) {
                    jSONWriterUTF8.writeNull();
                } else {
                    jSONWriterUTF8.rootObject = obj;
                    jSONWriterUTF8.path = JSONWriter.Path.ROOT;
                    Class<?> cls = obj.getClass();
                    if (cls == JSONObject.class && context.features == 0) {
                        jSONWriterUTF8.write((JSONObject) obj);
                    } else {
                        objectWriterProvider.getObjectWriter(cls, cls, (context.features & JSONWriter.Feature.FieldBased.mask) != 0).write(jSONWriterUTF8, obj, null, null, 0L);
                    }
                }
                String string = jSONWriterUTF8.toString();
                jSONWriterUTF8.close();
                return string;
            } catch (Throwable th) {
                try {
                    jSONWriterUTF8.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (NullPointerException e) {
            e = e;
            throw new JSONException("JSON#toJSONString cannot serialize '" + obj + DXBindingXConstant.SINGLE_QUOTE, e);
        } catch (NumberFormatException e2) {
            e = e2;
            throw new JSONException("JSON#toJSONString cannot serialize '" + obj + DXBindingXConstant.SINGLE_QUOTE, e);
        }
    }

    static String toJSONString(Object obj, JSONWriter.Feature... featureArr) {
        ObjectWriterProvider objectWriterProvider = JSONFactory.defaultObjectWriterProvider;
        JSONWriter.Context context = new JSONWriter.Context(objectWriterProvider, featureArr);
        boolean z = (context.features & JSONWriter.Feature.FieldBased.mask) != 0;
        JSONWriter jSONWriterM1915of = JSONWriter.m1915of(context);
        try {
            if (obj == null) {
                jSONWriterM1915of.writeNull();
            } else {
                jSONWriterM1915of.rootObject = obj;
                jSONWriterM1915of.path = JSONWriter.Path.ROOT;
                Class<?> cls = obj.getClass();
                objectWriterProvider.getObjectWriter(cls, cls, z).write(jSONWriterM1915of, obj, null, null, 0L);
            }
            String string = jSONWriterM1915of.toString();
            jSONWriterM1915of.close();
            return string;
        } catch (Throwable th) {
            if (jSONWriterM1915of != null) {
                try {
                    jSONWriterM1915of.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    static Object toJSON(Object obj) {
        return toJSON(obj, null);
    }

    static Object toJSON(Object obj, JSONWriter.Feature... featureArr) {
        if (obj == null) {
            return null;
        }
        if ((obj instanceof JSONObject) || (obj instanceof JSONArray)) {
            return obj;
        }
        JSONWriter.Context contextCreateWriteContext = featureArr == null ? JSONFactory.createWriteContext() : JSONFactory.createWriteContext(featureArr);
        Class<?> cls = obj.getClass();
        ObjectWriter objectWriter = contextCreateWriteContext.getObjectWriter(cls, cls);
        if ((objectWriter instanceof ObjectWriterAdapter) && !contextCreateWriteContext.isEnabled(JSONWriter.Feature.ReferenceDetection)) {
            return ((ObjectWriterAdapter) objectWriter).toJSONObject(obj, contextCreateWriteContext.features);
        }
        try {
            JSONWriter jSONWriterM1915of = JSONWriter.m1915of(contextCreateWriteContext);
            try {
                objectWriter.write(jSONWriterM1915of, obj, null, null, contextCreateWriteContext.features);
                String string = jSONWriterM1915of.toString();
                jSONWriterM1915of.close();
                return parse(string);
            } catch (Throwable th) {
                if (jSONWriterM1915of != null) {
                    try {
                        jSONWriterM1915of.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (NullPointerException | NumberFormatException e) {
            throw new JSONException("toJSONString error", e);
        }
    }
}
