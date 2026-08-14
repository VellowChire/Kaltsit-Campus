package com.taobao.android.weex_framework.platform;

import android.content.Context;
import android.util.Log;
import com.taobao.android.weex_framework.util.AtomString;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleComponentHolder {
    private static final String TAG = "SimpleComponentHolder";
    private final Class<?> mClazz;
    private ComponentCreator mCreator;
    private Map<String, MethodInvoker> mGetterInvokers;
    private boolean mHasLoaded;
    private Map<String, MethodInvoker> mMethodInvokers;
    private Map<String, MethodInvoker> mPropertyInvokers;
    private Map<String, MethodInvoker> mSetterInvokers;

    public static class DefaultComponentCreator implements ComponentCreator {
        private Class<?> mClazz;
        private Constructor<?> mConstructor;

        public DefaultComponentCreator(Class<?> cls) {
            this.mClazz = cls;
        }

        @Override // com.taobao.android.weex_framework.platform.ComponentCreator
        public Object create(Context context, int i) {
            if (this.mConstructor == null) {
                loadConstructor();
            }
            try {
                return this.mConstructor.newInstance(context, Integer.valueOf(i));
            } catch (IllegalAccessException e) {
                Log.e(SimpleComponentHolder.TAG, AtomString.ATOM_EXT_create, e);
                return null;
            } catch (InstantiationException e2) {
                Log.e(SimpleComponentHolder.TAG, AtomString.ATOM_EXT_create, e2);
                return null;
            } catch (InvocationTargetException e3) {
                Log.e(SimpleComponentHolder.TAG, AtomString.ATOM_EXT_create, e3);
                return null;
            }
        }

        private void loadConstructor() {
            try {
                this.mConstructor = this.mClazz.getConstructor(Context.class, Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                throw new RuntimeException("Can't find constructor of component");
            }
        }
    }

    public SimpleComponentHolder(Class<?> cls) {
        this(cls, new DefaultComponentCreator(cls));
    }

    public SimpleComponentHolder(Class<?> cls, ComponentCreator componentCreator) {
        this.mHasLoaded = false;
        this.mClazz = cls;
        this.mCreator = componentCreator;
        this.mPropertyInvokers = new HashMap();
        this.mMethodInvokers = new HashMap();
        this.mSetterInvokers = new HashMap();
        this.mGetterInvokers = new HashMap();
    }

    public synchronized Object createInstance(Context context, int i) {
        return this.mCreator.create(context, i);
    }

    private void retrievalMethod() {
        if (this.mHasLoaded) {
            return;
        }
        try {
            for (Method method : this.mClazz.getMethods()) {
                try {
                    Annotation[] declaredAnnotations = method.getDeclaredAnnotations();
                    int length = declaredAnnotations.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        Annotation annotation = declaredAnnotations[i];
                        if (annotation != null) {
                            if (annotation instanceof JSMethod) {
                                JSMethod jSMethod = (JSMethod) annotation;
                                String strAlias = jSMethod.alias();
                                if ("_".equals(strAlias)) {
                                    strAlias = method.getName();
                                }
                                this.mMethodInvokers.put(strAlias, new MethodInvoker(method, jSMethod.uiThread()));
                            } else if (annotation instanceof WXComponentProp) {
                                this.mPropertyInvokers.put(((WXComponentProp) annotation).name(), new MethodInvoker(method, true));
                                break;
                            } else if (annotation instanceof JSSetter) {
                                this.mSetterInvokers.put(((JSSetter) annotation).name(), new MethodInvoker(method, true));
                                break;
                            } else if (annotation instanceof JSGetter) {
                                this.mGetterInvokers.put(((JSGetter) annotation).name(), new MethodInvoker(method, true));
                                break;
                            }
                        }
                        i++;
                    }
                } catch (ArrayIndexOutOfBoundsException | IncompatibleClassChangeError unused) {
                }
            }
        } catch (Exception e) {
            Log.e(TAG, "retrievalMethod", e);
        }
        this.mHasLoaded = true;
    }

    public boolean isPropertyInvokersEmpty() {
        if (!this.mHasLoaded) {
            retrievalMethod();
        }
        return this.mPropertyInvokers.isEmpty();
    }

    public boolean isMethodInvokersEmpty() {
        if (!this.mHasLoaded) {
            retrievalMethod();
        }
        return this.mMethodInvokers.isEmpty();
    }

    public MethodInvoker getPropertyInvoker(String str) {
        if (!this.mHasLoaded) {
            retrievalMethod();
        }
        return this.mPropertyInvokers.get(str);
    }

    public MethodInvoker getMethodInvoker(String str, JSONArray jSONArray) {
        if (!this.mHasLoaded) {
            retrievalMethod();
        }
        if (this.mMethodInvokers.containsKey(str)) {
            return this.mMethodInvokers.get(str);
        }
        if (jSONArray.length() > 0) {
            return this.mSetterInvokers.get(str);
        }
        return this.mGetterInvokers.get(str);
    }

    public MethodInvoker getMethodInvokerNG(String str, boolean z) {
        if (!this.mHasLoaded) {
            retrievalMethod();
        }
        if (this.mMethodInvokers.containsKey(str)) {
            return this.mMethodInvokers.get(str);
        }
        if (z) {
            return this.mSetterInvokers.get(str);
        }
        return this.mGetterInvokers.get(str);
    }

    public String getDOMMethods() {
        if (!this.mHasLoaded) {
            retrievalMethod();
        }
        return setToJsonString(this.mMethodInvokers.keySet());
    }

    public String getSetterMethods() {
        if (!this.mHasLoaded) {
            retrievalMethod();
        }
        return setToJsonString(this.mSetterInvokers.keySet());
    }

    public String getGetterMethods() {
        if (!this.mHasLoaded) {
            retrievalMethod();
        }
        return setToJsonString(this.mGetterInvokers.keySet());
    }

    private String setToJsonString(Set<String> set) {
        try {
            com.alibaba.fastjson.JSONArray jSONArray = new com.alibaba.fastjson.JSONArray();
            jSONArray.addAll(set);
            return jSONArray.toJSONString();
        } catch (Exception unused) {
            return "[]";
        }
    }
}
