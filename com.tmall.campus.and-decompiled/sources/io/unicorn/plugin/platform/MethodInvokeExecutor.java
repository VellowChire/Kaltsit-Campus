package io.unicorn.plugin.platform;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.module.WeexCallbackImpl;
import com.taobao.android.weex.musadapter.AdapterMUSCallback;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.bridge.MUSCallback;
import com.taobao.android.weex_framework.platform.MethodInvoker;
import com.taobao.android.weex_framework.util.MUSLog;
import io.noties.markwon.image.ImageSizeResolverDef;
import io.unicorn.embedding.engine.systemchannels.PlatformViewsChannel;
import io.unicorn.plugin.common.JSONUtil;
import java.lang.ref.WeakReference;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class MethodInvokeExecutor {
    private static final String TAG = "MethodInvokeExecutor";
    private PlatformViewsController mPlatformViewController;
    private PlatformViewsChannel mPlatformViewsChannel;
    private WeakReference<WeexInstance> mWxInstance;

    public static void preloadClass() {
    }

    public MethodInvokeExecutor(PlatformViewsController platformViewsController) {
        this.mPlatformViewController = platformViewsController;
    }

    public void setWeexInstance(WeexInstance weexInstance) {
        this.mWxInstance = new WeakReference<>(weexInstance);
    }

    public MUSDKInstance getMUSInstance() {
        WeakReference<WeexInstance> weakReference = this.mWxInstance;
        return ((WeexInstanceImpl) (weakReference == null ? null : weakReference.get())).getAdapterMUSInstance();
    }

    public WeexInstance getWeexInstance() {
        return this.mWxInstance.get();
    }

    public void setPlatformViewsChannel(PlatformViewsChannel platformViewsChannel) {
        this.mPlatformViewsChannel = platformViewsChannel;
    }

    public Object invokeNG(Object obj, MethodInvoker methodInvoker, WeexValue[] weexValueArr) {
        try {
            try {
                return methodInvoker.invoke(obj, prepareArgumentNGs(methodInvoker.getParameterTypes(), weexValueArr));
            } catch (Exception e) {
                MUSLog.m78526e(TAG, obj + " Invoker " + methodInvoker.toString(), e);
                return null;
            }
        } catch (Exception e2) {
            MUSLog.m78528e(e2);
            return null;
        }
    }

    public void invokeJSEvent(int i, @NonNull String str, @Nullable Object obj) {
        PlatformViewsChannel platformViewsChannel = this.mPlatformViewsChannel;
        if (platformViewsChannel == null) {
            return;
        }
        platformViewsChannel.invokeJSEvent(i, str, obj);
        if (this.mPlatformViewController == null || !str.equals("scrollable.scroll")) {
            return;
        }
        this.mPlatformViewController.switchToTextureIfNeeded(i);
    }

    private Object[] prepareArgumentNGs(Type[] typeArr, WeexValue[] weexValueArr) throws Exception {
        int length = weexValueArr == null ? 0 : weexValueArr.length;
        Object[] objArr = new Object[typeArr.length];
        for (int i = 0; i < typeArr.length; i++) {
            Type type = typeArr[i];
            if (i >= length) {
                if (!type.getClass().isPrimitive()) {
                    objArr[i] = null;
                } else {
                    throw new Exception("[prepareArguments] method argument list not match.");
                }
            } else {
                WeexValue weexValue = weexValueArr[i];
                if (weexValue != null && weexValue.getType() == WeexValue.Type.FUNCTION) {
                    if (type == WeexCallback.class || type == Object.class) {
                        objArr[i] = new WeexCallbackImpl(this.mWxInstance.get(), ((Long) weexValue.getValue()).longValue());
                    } else if (type == MUSCallback.class) {
                        objArr[i] = new AdapterMUSCallback(((WeexInstanceImpl) this.mWxInstance.get()).getAdapterMUSInstance(), ((Long) weexValue.getValue()).intValue(), null);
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
        return objArr;
    }

    public static Object parseArgument(Type type, Object obj) {
        if (obj != null) {
            if (obj.getClass() == type) {
                return obj;
            }
            if ((type instanceof Class) && ((Class) type).isAssignableFrom(obj.getClass())) {
                return obj;
            }
        }
        if (type == String.class) {
            return obj instanceof String ? obj : JSONUtil.wrap(obj).toString();
        }
        Class<?> cls = Integer.TYPE;
        if (type == cls) {
            return (obj.getClass().isAssignableFrom(cls) || (obj instanceof Integer)) ? obj : Integer.valueOf(getInt(obj));
        }
        Class<?> cls2 = Long.TYPE;
        if (type == cls2) {
            if (obj.getClass().isAssignableFrom(cls2) || (obj instanceof Long)) {
                return obj;
            }
            if (obj instanceof Integer) {
                return Long.valueOf(((Integer) obj).intValue());
            }
            return Long.valueOf(getLong(obj));
        }
        Class<?> cls3 = Double.TYPE;
        if (type == cls3) {
            return (obj.getClass().isAssignableFrom(cls3) || (obj instanceof Double)) ? obj : Double.valueOf(getDouble(obj));
        }
        Class<?> cls4 = Float.TYPE;
        if (type == cls4) {
            if (obj.getClass().isAssignableFrom(cls4) || (obj instanceof Float)) {
                return obj;
            }
            if (obj instanceof Double) {
                return Float.valueOf((float) ((Double) obj).doubleValue());
            }
            return getFloat(obj);
        }
        Class<?> cls5 = Boolean.TYPE;
        if (type == cls5) {
            return (obj.getClass().isAssignableFrom(cls5) || (obj instanceof Boolean)) ? obj : getBoolean(obj);
        }
        if (type == JSONArray.class && obj != null && obj.getClass() == JSONArray.class) {
            return obj;
        }
        if (type == JSONObject.class && obj != null && obj.getClass() == JSONObject.class) {
            return obj;
        }
        if ((type instanceof ParameterizedType) && (obj instanceof String)) {
            Type rawType = ((ParameterizedType) type).getRawType();
            try {
                if (rawType != HashMap.class && rawType != Map.class) {
                    if (rawType != List.class) {
                        if (rawType == ArrayList.class) {
                        }
                    }
                    return JSONUtil.unwrap(new JSONArray((String) obj));
                }
                return JSONUtil.unwrap(new JSONObject((String) obj));
            } catch (Exception e) {
                MUSLog.m78528e(e);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static int getInt(Object obj) {
        String strSubstring;
        int i;
        int i2 = 0;
        if (obj == 0) {
            return 0;
        }
        String strTrim = obj.toString().trim();
        if (strTrim.length() < 2) {
            strSubstring = "";
        } else {
            strSubstring = strTrim.substring(strTrim.length() - 2, strTrim.length());
        }
        if (TextUtils.equals(ImageSizeResolverDef.UNIT_PX, strSubstring)) {
            try {
                String strSubstring2 = strTrim.substring(0, strTrim.length() - 2);
                if (!TextUtils.isEmpty(strSubstring2) && strSubstring2.contains(".")) {
                    i = (int) parseFloat(strSubstring2);
                } else {
                    i = Integer.parseInt(strSubstring2);
                }
                return i;
            } catch (NumberFormatException e) {
                MUSLog.m78526e(TAG, "Argument format error! value is " + obj, e);
                return 0;
            } catch (Exception e2) {
                MUSLog.m78526e(TAG, "Argument error! value is " + obj, e2);
                return 0;
            }
        }
        try {
            obj = obj;
            if (!TextUtils.isEmpty(strTrim)) {
                if (strTrim.contains(".")) {
                    float f = parseFloat(strTrim);
                    i2 = (int) f;
                    obj = f;
                } else {
                    i2 = Integer.parseInt(strTrim);
                    obj = obj;
                }
            }
            return i2;
        } catch (NumberFormatException e3) {
            MUSLog.m78526e(TAG, "The parameter format is not supported", e3);
            return i2;
        } catch (Exception e4) {
            MUSLog.m78526e(TAG, "Argument error! value is " + obj, e4);
            return i2;
        }
    }

    public static long getLong(Object obj) {
        if (obj == null) {
            return 0L;
        }
        String strTrim = obj.toString().trim();
        if (strTrim.endsWith(ImageSizeResolverDef.UNIT_PX)) {
            try {
                return Long.parseLong(strTrim.substring(0, strTrim.indexOf(ImageSizeResolverDef.UNIT_PX)));
            } catch (NumberFormatException e) {
                MUSLog.m78526e(TAG, "Argument format error! value is " + obj, e);
            } catch (Exception e2) {
                MUSLog.m78526e(TAG, "Argument error! value is " + obj, e2);
            }
        } else {
            try {
                return Long.parseLong(strTrim);
            } catch (NumberFormatException e3) {
                MUSLog.m78526e(TAG, "Argument format error! value is " + obj, e3);
            } catch (Exception e4) {
                MUSLog.m78526e(TAG, "Argument error! value is " + obj, e4);
            }
        }
        return 0L;
    }

    public static double getDouble(Object obj) {
        if (obj == null) {
            return 0.0d;
        }
        String strTrim = obj.toString().trim();
        if (strTrim.endsWith(ImageSizeResolverDef.UNIT_PX)) {
            try {
                return Double.parseDouble(strTrim.substring(0, strTrim.indexOf(ImageSizeResolverDef.UNIT_PX)));
            } catch (NumberFormatException e) {
                MUSLog.m78526e(TAG, "Argument format error! value is " + obj, e);
            } catch (Exception e2) {
                MUSLog.m78526e(TAG, "Argument error! value is " + obj, e2);
            }
        } else {
            try {
                return Double.parseDouble(strTrim);
            } catch (NumberFormatException e3) {
                MUSLog.m78526e(TAG, "Argument format error! value is " + obj, e3);
            } catch (Exception e4) {
                MUSLog.m78526e(TAG, "Argument error! value is " + obj, e4);
            }
        }
        return 0.0d;
    }

    public static Float getFloat(Object obj) {
        Float fValueOf = Float.valueOf(Float.NaN);
        if (obj == null) {
            return fValueOf;
        }
        String strTrim = obj.toString().trim();
        if (strTrim.endsWith(ImageSizeResolverDef.UNIT_PX)) {
            try {
                return Float.valueOf(Float.parseFloat(strTrim.substring(0, strTrim.indexOf(ImageSizeResolverDef.UNIT_PX))));
            } catch (NumberFormatException e) {
                MUSLog.m78526e(TAG, "Argument format error! value is " + obj, e);
            } catch (Exception e2) {
                MUSLog.m78526e(TAG, "Argument error! value is " + obj, e2);
            }
        } else {
            try {
                return Float.valueOf(Float.parseFloat(strTrim));
            } catch (NumberFormatException e3) {
                MUSLog.m78526e(TAG, "Argument format error! value is " + obj, e3);
            } catch (Exception e4) {
                MUSLog.m78526e(TAG, "Argument error! value is " + obj, e4);
            }
        }
        return fValueOf;
    }

    public static Boolean getBoolean(Object obj) {
        if (obj == null) {
            return Boolean.FALSE;
        }
        String strTrim = obj.toString().trim();
        try {
            return Boolean.valueOf(!TextUtils.isEmpty(strTrim) && "true".equals(strTrim));
        } catch (NumberFormatException e) {
            MUSLog.m78526e(TAG, "The parameter format is not supported", e);
            return Boolean.FALSE;
        } catch (Exception e2) {
            MUSLog.m78526e(TAG, "Argument error! value is " + obj, e2);
            return Boolean.FALSE;
        }
    }

    public static float parseFloat(String str) {
        try {
            if (TextUtils.isEmpty(str) || TextUtils.equals(str, "null")) {
                return 0.0f;
            }
            return Float.parseFloat(str);
        } catch (NumberFormatException e) {
            MUSLog.m78528e(e);
            return 0.0f;
        }
    }
}
