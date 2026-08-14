package com.taobao.android.weex_framework.p1469ui;

import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSProps;
import com.taobao.android.weex_framework.bridge.MUSInvokable;
import com.taobao.android.weex_framework.bridge.MUSMethodInvokable;
import com.taobao.android.weex_framework.bridge.MUSThreadStrategy;
import com.taobao.android.weex_framework.p1469ui.INode;
import com.taobao.android.weex_framework.util.MUSLog;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleNodeHolder<T extends INode> implements IMUSNodeHolder<T> {
    private volatile Map<String, MUSInvokable<INode>> attrInvokers;
    private final UINodeCreator<T> creator;
    private volatile boolean initFlag;
    private volatile Map<String, MUSInvokable<INode>> methodInvokers;
    private final Class<? extends INode> nodeClazz;
    private volatile Map<String, MUSInvokable<INode>> refreshInvokers;

    public SimpleNodeHolder(Class<T> cls) {
        this(new SimpleNodeCreator(cls), cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SimpleNodeHolder(UINodeCreator<T> uINodeCreator, Class<T> cls) {
        this.creator = uINodeCreator;
        this.nodeClazz = cls;
    }

    private void initInvokers() {
        if (this.initFlag) {
            return;
        }
        synchronized (this) {
            try {
                if (this.initFlag) {
                    return;
                }
                Tuple<Map<String, MUSInvokable<INode>>, Map<String, MUSInvokable<INode>>, Map<String, MUSInvokable<INode>>> methods = getMethods(this.nodeClazz);
                this.attrInvokers = (Map) ((Tuple) methods).first;
                this.methodInvokers = (Map) ((Tuple) methods).second;
                this.refreshInvokers = (Map) ((Tuple) methods).third;
                this.initFlag = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Tuple<Map<String, MUSInvokable<INode>>, Map<String, MUSInvokable<INode>>, Map<String, MUSInvokable<INode>>> getMethods(Class cls) {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        try {
            for (Method method : cls.getMethods()) {
                try {
                    retrieveInvoker(method, method.getDeclaredAnnotations(), map2, map, map3);
                } catch (ArrayIndexOutOfBoundsException | IncompatibleClassChangeError unused) {
                }
            }
        } catch (IndexOutOfBoundsException unused2) {
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
        return new Tuple<>(map, map2, map3);
    }

    private static void retrieveInvoker(@NonNull Method method, @Nullable Annotation[] annotationArr, Map<String, MUSInvokable<INode>> map, Map<String, MUSInvokable<INode>> map2, Map<String, MUSInvokable<INode>> map3) {
        if (annotationArr == null) {
            return;
        }
        for (Annotation annotation : annotationArr) {
            if (annotation != null) {
                if (annotation instanceof MUSNodeProp) {
                    MUSNodeProp mUSNodeProp = (MUSNodeProp) annotation;
                    String strName = mUSNodeProp.name();
                    if (!mUSNodeProp.refresh()) {
                        map2.put(strName, new MUSMethodInvokable(method, MUSThreadStrategy.CURRENT, mUSNodeProp));
                        return;
                    } else {
                        map3.put(strName, new MUSMethodInvokable(method, MUSThreadStrategy.CURRENT, mUSNodeProp));
                        return;
                    }
                }
                if (annotation instanceof MUSMethod) {
                    MUSMethod mUSMethod = (MUSMethod) annotation;
                    String strAlias = mUSMethod.alias();
                    if (TextUtils.equals(mUSMethod.alias(), "_")) {
                        strAlias = method.getName();
                    }
                    map.put(strAlias, new MUSMethodInvokable(method, mUSMethod.uiThread() ? MUSThreadStrategy.UI : MUSThreadStrategy.JS));
                    return;
                }
            }
        }
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IMUSNodeHolder
    @AnyThread
    public MUSInvokable<T> getAttrInvoker(String str) {
        initInvokers();
        return (MUSInvokable) this.attrInvokers.get(str);
    }

    @Override // com.taobao.android.weex_framework.p1469ui.IMUSNodeHolder
    public MUSInvokable<T> getRefreshInvoker(String str) {
        initInvokers();
        return (MUSInvokable) this.refreshInvokers.get(str);
    }

    @Override // com.taobao.android.weex_framework.bridge.JavascriptInvokable
    public MUSInvokable<T> getMethodInvoker(String str) {
        initInvokers();
        return (MUSInvokable) this.methodInvokers.get(str);
    }

    @Override // com.taobao.android.weex_framework.bridge.JavascriptInvokable
    public String getSyncMethods() {
        return "";
    }

    @Override // com.taobao.android.weex_framework.bridge.JavascriptInvokable
    public String getAsyncMethods() {
        return "";
    }

    @Override // com.taobao.android.weex_framework.bridge.JavascriptInvokable
    public String getMethods() {
        initInvokers();
        Set<String> setKeySet = this.methodInvokers.keySet();
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.addAll(setKeySet);
            return jSONArray.toJSONString();
        } catch (Exception e) {
            MUSLog.m78528e(e);
            return "[]";
        }
    }

    @Override // com.taobao.android.weex_framework.p1469ui.UINodeCreator
    public T create(MUSDKInstance mUSDKInstance, int i, @Nullable MUSProps mUSProps, @Nullable MUSProps mUSProps2) {
        T t = (T) this.creator.create(mUSDKInstance, i, mUSProps, mUSProps2);
        t.bindNodeHolder(this);
        t.setInstance(mUSDKInstance);
        if (mUSProps != null) {
            t.updateStyles(mUSProps);
        }
        if (mUSProps2 != null) {
            t.updateAttrs(mUSProps2);
        }
        return t;
    }

    public static class SimpleNodeCreator<T extends INode> implements UINodeCreator<T> {
        private Constructor<? extends INode> constructor;

        @NonNull
        private final Class<? extends INode> nodeClazz;

        private SimpleNodeCreator(@Nullable Class<? extends INode> cls) {
            if (cls == null) {
                throw new IllegalArgumentException("node class can't be null");
            }
            this.nodeClazz = cls;
        }

        private void loadConstructor() {
            Class<? extends INode> cls = this.nodeClazz;
            try {
                this.constructor = cls.getConstructor(Integer.TYPE);
            } catch (NoSuchMethodException unused) {
                throw new RuntimeException(cls.getSimpleName() + " must have a default constructor");
            }
        }

        @Override // com.taobao.android.weex_framework.p1469ui.UINodeCreator
        public T create(MUSDKInstance mUSDKInstance, int i, @Nullable MUSProps mUSProps, @Nullable MUSProps mUSProps2) {
            if (this.constructor == null) {
                loadConstructor();
            }
            Constructor<? extends INode> constructor = this.constructor;
            if (constructor == null) {
                return null;
            }
            try {
                return (T) constructor.newInstance(Integer.valueOf(i));
            } catch (Exception e) {
                MUSLog.m78528e(e);
                return null;
            }
        }
    }

    public static class Tuple<F, S, T> {
        private F first;
        private S second;
        private T third;

        public Tuple(F f, S s, T t) {
            this.first = f;
            this.second = s;
            this.third = t;
        }
    }
}
