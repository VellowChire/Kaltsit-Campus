package com.taobao.aranger.utils;

import android.content.ComponentName;
import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.aranger.ARanger;
import com.taobao.aranger.annotation.type.ServiceName;
import com.taobao.aranger.core.ipc.provider.ARangerProvider;
import com.taobao.aranger.core.wrapper.ParameterWrapper;
import com.taobao.aranger.exception.IPCException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public final class TypeUtils {
    private TypeUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static String getClassId(Class<?> cls) {
        return cls.getName();
    }

    public static String getMethodId(String str, ParameterWrapper[] parameterWrapperArr) {
        return str + DinamicTokenizer.TokenLPR + getMethodParameters(parameterWrapperArr) + DinamicTokenizer.TokenRPR;
    }

    private static String getConstructorId(Class cls, Class[] clsArr) {
        return cls.getSimpleName() + DinamicTokenizer.TokenLPR + getMethodParameters((Class<?>[]) clsArr) + DinamicTokenizer.TokenRPR;
    }

    private static String getMethodParameters(ParameterWrapper[] parameterWrapperArr) {
        StringBuilder sb = new StringBuilder();
        int length = parameterWrapperArr.length;
        if (length == 0) {
            return sb.toString();
        }
        sb.append(basicNameConvert(parameterWrapperArr[0].getName()));
        for (int i = 1; i < length; i++) {
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(basicNameConvert(parameterWrapperArr[i].getName()));
        }
        return sb.toString();
    }

    private static String getMethodParameters(Class<?>[] clsArr) {
        StringBuilder sb = new StringBuilder();
        int length = clsArr.length;
        if (length == 0) {
            return sb.toString();
        }
        sb.append(basicNameConvert(getClassId(clsArr[0])));
        for (int i = 1; i < length; i++) {
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append(basicNameConvert(getClassId(clsArr[i])));
        }
        return sb.toString();
    }

    public static Method getMethod(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2) throws IPCException {
        Method method;
        Method[] declaredMethods = cls.getDeclaredMethods();
        int length = declaredMethods.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                method = null;
                break;
            }
            method = declaredMethods[i];
            if (method.getName().equals(str) && classAssignable(method.getParameterTypes(), clsArr)) {
                method.setAccessible(true);
                break;
            }
            i++;
        }
        if (method == null) {
            return null;
        }
        if (method.getReturnType() == cls2) {
            return method;
        }
        throw new IPCException(15, "The method named " + str + " of the class " + cls.getName() + " matches the parameter types but not the return type. The return type is " + method.getReturnType().getName() + " but the required type is " + cls2.getName() + ". The method in the local interface must exactly match the method in the remote class.");
    }

    public static Constructor<?> getConstructor(Class<?> cls, Class<?>[] clsArr) throws IPCException {
        String constructorId = getConstructorId(cls, clsArr);
        Constructor constructor = TypeCenter.getInstance().getConstructor(constructorId);
        if (constructor != null) {
            return constructor;
        }
        Constructor[] constructors = cls.getConstructors();
        int length = constructors.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Constructor constructor2 = constructors[i];
            if (classAssignable(constructor2.getParameterTypes(), clsArr)) {
                constructor2.setAccessible(true);
                TypeCenter.getInstance().registerConstructor(constructorId, constructor2);
                constructor = constructor2;
                break;
            }
            i++;
        }
        if (constructor != null) {
            return constructor;
        }
        throw new IPCException(14, "The class " + cls.getName() + " do not have a constructor whose  parameter types match the required types.");
    }

    public static void validateServiceInterface(String str, Class<?> cls) throws IPCException {
        if (!cls.isInterface()) {
            throw new IPCException(18, "Only interfaces can be passed as the parameters.");
        }
        if (TextUtils.isEmpty(str)) {
            ServiceName serviceName = (ServiceName) cls.getAnnotation(ServiceName.class);
            if (serviceName == null || TextUtils.isEmpty(serviceName.value())) {
                throw new IPCException(18, "the interfaces must have ServiceName annotation.");
            }
        }
    }

    public static void validateComponentName(ComponentName componentName) throws IPCException {
        if (TextUtils.isEmpty(componentName.getClassName()) || TextUtils.isEmpty(componentName.getPackageName())) {
            throw new IPCException(26, "the package name or provider class name in component is null!");
        }
        if (ARanger.getContext().getPackageName().equals(componentName.getPackageName())) {
            try {
                if (!ARangerProvider.class.isAssignableFrom(Class.forName(componentName.getClassName()))) {
                    throw new IPCException(18, "Only class extends ARangerProvider can be passed as the parameters.");
                }
            } catch (ClassNotFoundException unused) {
                throw new IPCException(18, "The " + componentName.getClassName() + " class not found, please check the provider class name.");
            }
        }
    }

    public static boolean arrayContainsAnnotation(Annotation[] annotationArr, Class<? extends Annotation> cls) {
        if (annotationArr != null && cls != null) {
            for (Annotation annotation : annotationArr) {
                if (cls.isInstance(annotation)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean classMatch(Class<?> cls, Class<?> cls2) {
        return cls == cls2 || primitiveMatch(cls, cls2) || primitiveMatch(cls2, cls);
    }

    private static boolean primitiveMatch(Class cls, Class cls2) {
        return (cls == Boolean.class && cls2 == Boolean.TYPE) || (cls == Byte.class && cls2 == Byte.TYPE) || ((cls == Character.class && cls2 == Character.TYPE) || ((cls == Short.class && cls2 == Short.TYPE) || ((cls == Integer.class && cls2 == Integer.TYPE) || ((cls == Long.class && cls2 == Long.TYPE) || ((cls == Float.class && cls2 == Float.TYPE) || ((cls == Double.class && cls2 == Double.TYPE) || (cls == Void.class && cls2 == Void.TYPE)))))));
    }

    private static boolean classAssignable(Class<?>[] clsArr, Class<?>[] clsArr2) {
        if (clsArr.length != clsArr2.length) {
            return false;
        }
        int length = clsArr2.length;
        for (int i = 0; i < length; i++) {
            Class<?> cls = clsArr2[i];
            if (cls != null && !classMatch(clsArr[i], cls) && !clsArr[i].isAssignableFrom(clsArr2[i])) {
                return false;
            }
        }
        return true;
    }

    public static void convertObjectToArray(String str, Object obj, Object obj2) {
        str.hashCode();
        switch (str) {
            case "[B":
                byte[] bArr = (byte[]) obj2;
                if (bArr != null) {
                    byte[] bArr2 = (byte[]) obj;
                    System.arraycopy(bArr, 0, bArr2, 0, bArr2.length);
                    break;
                }
                break;
            case "[C":
                char[] cArr = (char[]) obj2;
                if (cArr != null) {
                    char[] cArr2 = (char[]) obj;
                    System.arraycopy(cArr, 0, cArr2, 0, cArr2.length);
                    break;
                }
                break;
            case "[D":
                double[] dArr = (double[]) obj2;
                if (dArr != null) {
                    double[] dArr2 = (double[]) obj;
                    System.arraycopy(dArr, 0, dArr2, 0, dArr2.length);
                    break;
                }
                break;
            case "[F":
                float[] fArr = (float[]) obj2;
                if (fArr != null) {
                    float[] fArr2 = (float[]) obj;
                    System.arraycopy(fArr, 0, fArr2, 0, fArr2.length);
                    break;
                }
                break;
            case "[I":
                int[] iArr = (int[]) obj2;
                if (iArr != null) {
                    int[] iArr2 = (int[]) obj;
                    System.arraycopy(iArr, 0, iArr2, 0, iArr2.length);
                    break;
                }
                break;
            case "[J":
                long[] jArr = (long[]) obj2;
                if (jArr != null) {
                    long[] jArr2 = (long[]) obj;
                    System.arraycopy(jArr, 0, jArr2, 0, jArr2.length);
                    break;
                }
                break;
            case "[S":
                short[] sArr = (short[]) obj2;
                if (sArr != null) {
                    short[] sArr2 = (short[]) obj;
                    System.arraycopy(sArr, 0, sArr2, 0, sArr2.length);
                    break;
                }
                break;
            case "[Z":
                boolean[] zArr = (boolean[]) obj2;
                if (zArr != null) {
                    boolean[] zArr2 = (boolean[]) obj;
                    System.arraycopy(zArr, 0, zArr2, 0, zArr2.length);
                    break;
                }
                break;
            default:
                Object[] objArr = (Object[]) obj2;
                if (objArr != null) {
                    Object[] objArr2 = (Object[]) obj;
                    System.arraycopy(objArr, 0, objArr2, 0, objArr2.length);
                    break;
                }
                break;
        }
    }

    public static int getObjectArraySize(String str, Object obj) {
        str.hashCode();
        switch (str) {
            case "[B":
                return ((byte[]) obj).length;
            case "[C":
                return ((char[]) obj).length;
            case "[D":
                return ((double[]) obj).length;
            case "[F":
                return ((float[]) obj).length;
            case "[I":
                return ((int[]) obj).length;
            case "[J":
                return ((long[]) obj).length;
            case "[S":
                return ((short[]) obj).length;
            case "[Z":
                return ((boolean[]) obj).length;
            default:
                return ((Object[]) obj).length;
        }
    }

    public static String basicNameConvert(String str) {
        str.hashCode();
        switch (str) {
            case "java.lang.Integer":
                return IAdInterListener.AdProdType.PRODUCT_INTERSTITIAL;
            case "java.lang.Float":
                return TypedValues.Custom.S_FLOAT;
            case "java.lang.Short":
                return "short";
            case "java.lang.Character":
                return "char";
            case "java.lang.Boolean":
                return "boolean";
            case "java.lang.Byte":
                return "byte";
            case "java.lang.Long":
                return "long";
            case "java.lang.Double":
                return "double";
            default:
                return str;
        }
    }

    public static Method getMethodForGettingInstance(Class<?> cls, String str, Class<?>[] clsArr) throws IPCException {
        Method method;
        Method[] declaredMethods = cls.getDeclaredMethods();
        int length = declaredMethods.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                method = null;
                break;
            }
            method = declaredMethods[i];
            String name = method.getName();
            if (((str.equals("") && name.equals("getInstance")) || (!str.equals("") && name.equals(str))) && classAssignable(method.getParameterTypes(), clsArr)) {
                method.setAccessible(true);
                break;
            }
            i++;
        }
        if (method == null) {
            throw new IPCException(36, "When getting instance, the method named " + str + " of the class " + cls.getName() + " is not found. The class must have a method for getting instance.");
        }
        if (method.getReturnType() == cls) {
            return method;
        }
        throw new IPCException(35, "When getting instance, the method named " + str + " of the class " + cls.getName() + " matches the parameter types but not the return type. The return type is " + method.getReturnType().getName() + " but the required type is " + cls.getName() + ".");
    }
}
