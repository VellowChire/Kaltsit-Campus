package com.taobao.android.weex.module;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex_framework.bridge.MUSThreadStrategy;
import com.taobao.android.weex_framework.p1469ui.MUSNodeProp;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexMethodInvokable<T> implements WeexInvokable<T> {

    @Nullable
    private final Object mDefault;

    @NonNull
    private final Method mMethod;

    @NonNull
    private final Type[] mParams;

    @NonNull
    private final MUSThreadStrategy mStrategy;

    public WeexMethodInvokable(@NonNull Method method, @NonNull MUSThreadStrategy mUSThreadStrategy) {
        this.mMethod = method;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        this.mParams = genericParameterTypes;
        this.mStrategy = mUSThreadStrategy;
        this.mDefault = null;
        checkMethodParamSupported(genericParameterTypes);
    }

    public WeexMethodInvokable(@NonNull Method method, @NonNull MUSThreadStrategy mUSThreadStrategy, MUSNodeProp mUSNodeProp) {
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

    @Override // com.taobao.android.weex.module.WeexInvokable
    @Nullable
    public Object getDefault() {
        return this.mDefault;
    }

    private void checkMethodParamSupported(@Nullable Type[] typeArr) {
        if (typeArr == null) {
            return;
        }
        for (Type type : typeArr) {
            if (!WeexUtils.isTypeSupported(type)) {
                throw new IllegalArgumentException("[WeexMethodInvokable] method " + this.mMethod.getName() + "() arg type: '" + type + "' is not supported");
            }
        }
    }

    @Override // com.taobao.android.weex.module.WeexInvokable
    public Object invoke(WeexInstance weexInstance, T t, WeexValue[] weexValueArr) throws Exception {
        int length = weexValueArr == null ? 0 : weexValueArr.length;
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
                WeexValue weexValue = weexValueArr[i];
                if (weexValue != null && weexValue.getType() == WeexValue.Type.FUNCTION) {
                    if (type == WeexCallback.class || type == Object.class) {
                        objArr[i] = new WeexCallbackImpl(weexInstance, ((Long) weexValue.getValue()).longValue());
                    } else if (type == WeexValue.class) {
                        objArr[i] = weexValue;
                    } else {
                        throw new IllegalArgumentException("[prepareArguments] WeexCallback can't assign to " + type);
                    }
                } else {
                    objArr[i] = WeexUtils.parseArgument(type, weexValue);
                }
            }
        }
        while (length2 < length) {
            WeexValue weexValue2 = weexValueArr[length2];
            if (weexValue2 != null && weexValue2.getType() == WeexValue.Type.FUNCTION) {
                ((WeexInstanceImpl) weexInstance).removeCallback(weexValue2.getFunctionID());
            }
            length2++;
        }
        return this.mMethod.invoke(t, objArr);
    }

    @Override // com.taobao.android.weex.module.WeexInvokable
    public Object invokeSingle(WeexInstance weexInstance, T t, @Nullable WeexValue weexValue) throws Exception {
        Object weexCallbackImpl;
        Type[] typeArr = this.mParams;
        if (typeArr.length != 1) {
            throw new IllegalArgumentException("[prepareArguments] method argument list not match.");
        }
        Type type = typeArr[0];
        if (weexValue.isNull() && getDefault() != null) {
            return this.mMethod.invoke(t, getDefault());
        }
        if (weexValue.getType() == WeexValue.Type.FUNCTION) {
            if (type == WeexCallback.class || type == Object.class) {
                weexCallbackImpl = new WeexCallbackImpl(weexInstance, ((Integer) weexValue.getValue()).intValue());
            } else {
                weexCallbackImpl = weexValue;
                if (type != WeexValue.class) {
                    throw new IllegalArgumentException("[prepareArguments] WeexCallback can't assign to " + type);
                }
            }
        } else {
            weexCallbackImpl = WeexUtils.parseArgument(type, weexValue);
        }
        return this.mMethod.invoke(t, weexCallbackImpl);
    }

    @Override // com.taobao.android.weex.module.WeexInvokable
    public Object invokeSingle(WeexInstance weexInstance, T t, Object obj) throws Exception {
        if (this.mParams.length != 1) {
            throw new IllegalArgumentException("[prepareArguments] method argument list not match.");
        }
        if (obj == null && getDefault() != null) {
            return this.mMethod.invoke(t, getDefault());
        }
        return this.mMethod.invoke(t, obj);
    }

    @Override // com.taobao.android.weex.module.WeexInvokable
    @NonNull
    public MUSThreadStrategy getStrategy() {
        return this.mStrategy;
    }

    public String toString() {
        return this.mMethod.getName();
    }
}
