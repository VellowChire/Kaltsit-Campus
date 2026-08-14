package com.tmall.campus.apicenter;

import android.content.Context;
import com.alibaba.fastjson.JSONObject;
import com.tmall.campus.apicenter.CallAdapter;
import com.tmall.campus.apicenter.Converter;
import com.tmall.campus.apicenter.converter.BuiltInConverters;
import com.tmall.campus.apicenter.converter.FastJsonConverterFactory;
import com.tmall.campus.apicenter.converter.Transformer;
import com.tmall.campus.utils.AppInfo;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.mtop.domain.MtopResponse;

/* JADX INFO: loaded from: classes7.dex */
public final class APICenter {
    public static APICenter INSTANCE;
    public List<CallAdapter.Factory> callAdapterFactories;
    public Context context;
    public List<Converter.Factory> converterFactories;
    public final Map<Method, APIMethod<?, ?>> serviceMethodCache = new ConcurrentHashMap();

    public static void init(Config config) {
        init(AppInfo.getAppContext(), config);
    }

    public static void init(Context context, Config config) {
        Utils.checkNotNull(context, "context == null");
        Utils.checkNotNull(config, "config == null");
        APICenter aPICenter = get();
        if (aPICenter.converterFactories != null || aPICenter.callAdapterFactories != null) {
            throw new ExceptionInInitializerError("duplicate set config");
        }
        synchronized (APICenter.class) {
            ArrayList arrayList = new ArrayList(config.callAdapterFactories);
            arrayList.add(new DefaultCallAdapterFactory());
            ArrayList arrayList2 = new ArrayList(config.converterFactories.size() + 2);
            arrayList2.add(new BuiltInConverters());
            arrayList2.addAll(config.converterFactories);
            arrayList2.add(FastJsonConverterFactory.create(config.transformers));
            aPICenter.converterFactories = Collections.unmodifiableList(arrayList2);
            aPICenter.callAdapterFactories = Collections.unmodifiableList(arrayList);
            aPICenter.context = context;
        }
    }

    public static APICenter get() {
        if (INSTANCE == null) {
            synchronized (APICenter.class) {
                try {
                    if (INSTANCE == null) {
                        INSTANCE = new APICenter();
                    }
                } finally {
                }
            }
        }
        return INSTANCE;
    }

    public Context getContext() {
        Context context = this.context;
        return context != null ? context : AppInfo.getAppContext();
    }

    public <T> T create(Class<T> cls) {
        Utils.validateServiceInterface(cls);
        return (T) Proxy.newProxyInstance(cls.getClassLoader(), new Class[]{cls}, new InvocationHandler() { // from class: com.tmall.campus.apicenter.APICenter.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                if (method.getDeclaringClass() != Object.class) {
                    APIMethod aPIMethodLoadServiceMethod = APICenter.this.loadServiceMethod(method);
                    if (objArr == null) {
                        objArr = new Object[0];
                    }
                    return aPIMethodLoadServiceMethod.invoke(objArr);
                }
                return method.invoke(this, objArr);
            }
        });
    }

    public final APIMethod loadServiceMethod(Method method) {
        APIMethod<?, ?> annotations;
        APIMethod<?, ?> aPIMethod = this.serviceMethodCache.get(method);
        if (aPIMethod != null) {
            return aPIMethod;
        }
        synchronized (this.serviceMethodCache) {
            try {
                annotations = this.serviceMethodCache.get(method);
                if (annotations == null) {
                    annotations = APIMethod.parseAnnotations(this, method);
                    this.serviceMethodCache.put(method, annotations);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return annotations;
    }

    public CallAdapter<?, ?> callAdapter(Type type, Annotation[] annotationArr) {
        Utils.checkNotNull(this.callAdapterFactories, "You Must Call init first.");
        Utils.checkNotNull(type, "type == null");
        Utils.checkNotNull(annotationArr, "annotations == null");
        Iterator<CallAdapter.Factory> it = this.callAdapterFactories.iterator();
        while (it.hasNext()) {
            CallAdapter<?, ?> callAdapter = it.next().get(type, annotationArr, this);
            if (callAdapter != null) {
                return callAdapter;
            }
        }
        throw new IllegalArgumentException("Could not locate call adapter for " + type);
    }

    public <T> Converter<MtopResponse, T> responseBodyConverter(Type type, Annotation[] annotationArr) {
        Utils.checkNotNull(this.converterFactories, "You Must Call init first.");
        Utils.checkNotNull(type, "type == null");
        Utils.checkNotNull(annotationArr, "annotations == null");
        Iterator<Converter.Factory> it = this.converterFactories.iterator();
        while (it.hasNext()) {
            Converter<MtopResponse, T> converter = (Converter<MtopResponse, T>) it.next().responseBodyConverter(type, annotationArr, this);
            if (converter != null) {
                return converter;
            }
        }
        throw new IllegalArgumentException("Could not locate MtopResponse converter for " + type);
    }

    public static class Config {
        public final List<Converter.Factory> converterFactories = new ArrayList();
        public final List<CallAdapter.Factory> callAdapterFactories = new ArrayList();
        public final List<Transformer<Object, JSONObject>> transformers = new ArrayList();
    }
}
