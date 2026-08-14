package com.taobao.android.weex_framework.bridge;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.weex.musadapter.AdapterMUSCallback;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSInstance;
import com.taobao.android.weex_framework.MUSValue;
import com.taobao.android.weex_framework.p1469ui.MUSNodeProp;
import com.taobao.android.weex_framework.util.MUSUtils;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes6.dex */
public class MUSMethodInvokable<T> implements MUSInvokable<T> {

    @Nullable
    private final Object mDefault;

    @NonNull
    private final Method mMethod;

    @NonNull
    private final Type[] mParams;

    @NonNull
    private final MUSThreadStrategy mStrategy;

    public MUSMethodInvokable(@NonNull Method method, @NonNull MUSThreadStrategy mUSThreadStrategy) {
        this.mMethod = method;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        this.mParams = genericParameterTypes;
        this.mStrategy = mUSThreadStrategy;
        this.mDefault = null;
        checkMethodParamSupported(genericParameterTypes);
    }

    public MUSMethodInvokable(@NonNull Method method, @NonNull MUSThreadStrategy mUSThreadStrategy, MUSNodeProp mUSNodeProp) {
        this.mMethod = method;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        this.mParams = genericParameterTypes;
        this.mStrategy = mUSThreadStrategy;
        if (genericParameterTypes.length == 1) {
            Type type = genericParameterTypes[0];
            if (type == Integer.TYPE) {
                this.mDefault = Integer.valueOf(mUSNodeProp.defaultInt());
            } else if (type == Float.TYPE) {
                this.mDefault = Float.valueOf(mUSNodeProp.defaultFloat());
            } else if (type == Boolean.TYPE) {
                this.mDefault = Boolean.valueOf(mUSNodeProp.defaultBoolean());
            } else {
                this.mDefault = null;
            }
        } else {
            this.mDefault = null;
        }
        checkMethodParamSupported(genericParameterTypes);
    }

    @Override // com.taobao.android.weex_framework.bridge.MUSInvokable
    @Nullable
    public Object getDefault() {
        return this.mDefault;
    }

    private void checkMethodParamSupported(@Nullable Type[] typeArr) {
        if (typeArr == null) {
            return;
        }
        for (Type type : typeArr) {
            if (!MUSUtils.isTypeSupported(type)) {
                throw new IllegalArgumentException("[MUSMethodInvokable] method " + this.mMethod.getName() + "() arg type: '" + type + "' is not supported");
            }
        }
    }

    @Override // com.taobao.android.weex_framework.bridge.MUSInvokable
    public Object invoke(MUSDKInstance mUSDKInstance, Object obj, T t, MUSValue[] mUSValueArr) throws Exception {
        int length = mUSValueArr == null ? 0 : mUSValueArr.length;
        Type[] typeArr = this.mParams;
        int length2 = typeArr.length;
        if (length == 0 && length2 == 0) {
            return this.mMethod.invoke(t, new Object[0]);
        }
        Object[] objArr = new Object[length2];
        for (int i = 0; i < length2; i++) {
            Type type = typeArr[i];
            if (i >= length) {
                if (!type.getClass().isPrimitive()) {
                    objArr[i] = null;
                } else {
                    throw new IllegalArgumentException("[prepareArguments] method argument list not match.");
                }
            } else {
                MUSValue mUSValue = mUSValueArr[i];
                if (mUSValue != null && mUSValue.isFunction()) {
                    if (type == MUSCallback.class || type == Object.class) {
                        objArr[i] = new AdapterMUSCallback((MUSDKAdapterInstance) mUSDKInstance, mUSValue.getFunctionId(), obj);
                    } else if (type == MUSValue.class) {
                        objArr[i] = mUSValue;
                    } else {
                        throw new IllegalArgumentException("[prepareArguments] MUSCallback can't assign to " + type);
                    }
                } else {
                    objArr[i] = MUSUtils.parseArgument(type, mUSValue);
                }
            }
        }
        return this.mMethod.invoke(t, objArr);
    }

    @Override // com.taobao.android.weex_framework.bridge.MUSInvokable
    public Object invokeSingle(MUSDKInstance mUSDKInstance, T t, @Nullable MUSValue mUSValue) throws Exception {
        Object adapterMUSCallback;
        Type[] typeArr = this.mParams;
        if (typeArr.length != 1) {
            throw new IllegalArgumentException("[prepareArguments] method argument list not match.");
        }
        Type type = typeArr[0];
        if (MUSValue.isNill(mUSValue) && getDefault() != null) {
            return this.mMethod.invoke(t, getDefault());
        }
        if (mUSValue != null && mUSValue.isFunction()) {
            if (type == MUSCallback.class || type == Object.class) {
                adapterMUSCallback = new AdapterMUSCallback((MUSDKAdapterInstance) mUSDKInstance, mUSValue.getFunctionId(), null);
            } else {
                adapterMUSCallback = mUSValue;
                if (type != MUSValue.class) {
                    throw new IllegalArgumentException("[prepareArguments] MUSCallback can't assign to " + type);
                }
            }
        } else {
            adapterMUSCallback = MUSUtils.parseArgument(type, mUSValue);
        }
        return this.mMethod.invoke(t, adapterMUSCallback);
    }

    @Override // com.taobao.android.weex_framework.bridge.MUSInvokable
    public Object invokeSingle(MUSDKInstance mUSDKInstance, T t, Object obj) throws Exception {
        if (this.mParams.length != 1) {
            throw new IllegalArgumentException("[prepareArguments] method argument list not match.");
        }
        if (obj == null && getDefault() != null) {
            return this.mMethod.invoke(t, getDefault());
        }
        return this.mMethod.invoke(t, obj);
    }

    @Override // com.taobao.android.weex_framework.bridge.MUSInvokable
    @NonNull
    public MUSThreadStrategy getStrategy() {
        return this.mStrategy;
    }

    public String toString() {
        return this.mMethod.getName();
    }

    @Override // com.taobao.android.weex_framework.bridge.MUSInvokable
    public Object invokeAdapter(MUSInstance mUSInstance, Object obj, T t, MUSValue[] mUSValueArr) throws Exception {
        int length = mUSValueArr == null ? 0 : mUSValueArr.length;
        Type[] typeArr = this.mParams;
        int length2 = typeArr.length;
        if (length == 0 && length2 == 0) {
            return this.mMethod.invoke(t, new Object[0]);
        }
        Object[] objArr = new Object[length2];
        for (int i = 0; i < length2; i++) {
            Type type = typeArr[i];
            if (i >= length) {
                if (!type.getClass().isPrimitive()) {
                    objArr[i] = null;
                } else {
                    throw new IllegalArgumentException("[prepareArguments] method argument list not match.");
                }
            } else {
                MUSValue mUSValue = mUSValueArr[i];
                if (mUSValue != null && mUSValue.isFunction()) {
                    if (type == MUSCallback.class || type == Object.class) {
                        objArr[i] = new AdapterMUSCallback((MUSDKAdapterInstance) mUSInstance, mUSValue.getFunctionId(), obj);
                    } else if (type == MUSValue.class) {
                        objArr[i] = mUSValue;
                    } else {
                        throw new IllegalArgumentException("[prepareArguments] MUSCallback can't assign to " + type);
                    }
                } else {
                    objArr[i] = MUSUtils.parseArgument(type, mUSValue);
                }
            }
        }
        while (length2 < length) {
            MUSValue mUSValue2 = mUSValueArr[length2];
            if (mUSValue2 != null && mUSValue2.isFunction()) {
                new AdapterMUSCallback((MUSDKAdapterInstance) mUSInstance, mUSValue2.getFunctionId(), obj).release();
            }
            length2++;
        }
        return this.mMethod.invoke(t, objArr);
    }
}
