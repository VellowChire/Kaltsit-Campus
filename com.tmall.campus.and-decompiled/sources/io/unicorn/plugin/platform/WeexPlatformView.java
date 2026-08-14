package io.unicorn.plugin.platform;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.WeexValueImpl;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.platform.MethodInvoker;
import com.taobao.android.weex_framework.platform.SimpleComponentHolder;
import com.taobao.android.weex_framework.util.MUSLog;
import io.unicorn.util.ViewUtils;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public abstract class WeexPlatformView implements PlatformView, Serializable {
    private static final String TAG = "UnicornPlatformView";
    private Context mContext;
    private MethodInvokeExecutor mInvokerExecutor;
    private SimpleComponentHolder mInvokersHolder;
    private int mViewId;
    private String mWhiteScreenInfo;
    private WeexNestedScrollManager nestedScrollManager;
    private final String KEY_BOOL_WHITE_SCREEN = "isWhiteScreen";
    private final String KEY_WHITE_MSG = "message";
    private HashMap<String, String> mWhiteScreenInfoMap = new HashMap<>();

    @Override // io.unicorn.plugin.platform.PlatformView
    public abstract View getView();

    @Override // io.unicorn.plugin.platform.PlatformView
    public void onActivityDestroy() {
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    public void onActivityPause() {
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    public void onActivityResume() {
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    public void onActivityStart() {
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    public void onActivityStop() {
    }

    public void onAddEvent(String str) {
    }

    public void onCreated() {
    }

    public void onDispose() {
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    @SuppressLint({"NewApi"})
    public void onFlutterViewAttached(@NonNull View view) {
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    @SuppressLint({"NewApi"})
    public void onFlutterViewDetached() {
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    @SuppressLint({"NewApi"})
    @Deprecated
    public void onInputConnectionLocked() {
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    @SuppressLint({"NewApi"})
    @Deprecated
    public void onInputConnectionUnlocked() {
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    @Deprecated
    public void onPause() {
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    @Deprecated
    public void onReceivedMessage(String str, JSONArray jSONArray, BridgeCallback bridgeCallback) {
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    @Deprecated
    public void onReceivedMessage(String str, JSONObject jSONObject, BridgeCallback bridgeCallback) {
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    @Deprecated
    public void onReceivedRender(JSONArray jSONArray, BridgeCallback bridgeCallback) {
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    @Deprecated
    public void onReceivedRender(JSONObject jSONObject, BridgeCallback bridgeCallback) {
    }

    public void onRemoveEvent(String str) {
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    @Deprecated
    public void onResume() {
    }

    public void onUpdateEvents(HashSet<String> hashSet) {
    }

    public WeexPlatformView(Context context, int i) {
        this.mContext = context;
        this.mViewId = i;
    }

    public Context getContext() {
        return this.mContext;
    }

    public MUSDKInstance getMUSInstance() {
        return this.mInvokerExecutor.getMUSInstance();
    }

    public WeexInstance getWeexInstance() {
        return this.mInvokerExecutor.getWeexInstance();
    }

    public int getViewId() {
        return this.mViewId;
    }

    public void attach(@NonNull SimpleComponentHolder simpleComponentHolder, @NonNull MethodInvokeExecutor methodInvokeExecutor) {
        this.mInvokersHolder = simpleComponentHolder;
        this.mInvokerExecutor = methodInvokeExecutor;
    }

    public void bindData(HashMap<String, String> map, HashMap<String, String> map2, HashSet<String> hashSet) {
        if (map != null) {
            onUpdateStyles(map);
        }
        if (map2 != null) {
            onUpdateAttrs(map2);
        }
        if (hashSet != null) {
            onUpdateEvents(hashSet);
        }
        onCreated();
    }

    public void onUpdateStyles(Map<String, String> map) {
        updateProperties(map);
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    public void onUpdateAttrs(Map<String, String> map) {
        updateProperties(map);
    }

    private void updateProperties(Map<String, String> map) {
        if (this.mInvokersHolder.isPropertyInvokersEmpty()) {
            return;
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            MethodInvoker propertyInvoker = this.mInvokersHolder.getPropertyInvoker(entry.getKey());
            if (propertyInvoker != null) {
                try {
                    Type[] parameterTypes = propertyInvoker.getParameterTypes();
                    if (parameterTypes.length != 1) {
                        Log.e(TAG, "setXXX method only supports one parameter：" + propertyInvoker);
                    } else {
                        propertyInvoker.invoke(this, MethodInvokeExecutor.parseArgument(parameterTypes[0], entry.getValue()));
                    }
                } catch (Exception e) {
                    MUSLog.m78526e(TAG, " Invoker " + propertyInvoker.toString(), e);
                }
            }
        }
    }

    public WeexValue CallUINodeMethod(String str, WeexValue[] weexValueArr) {
        WeexNestedScrollManager weexNestedScrollManager;
        MethodInvoker methodInvokerNG = this.mInvokersHolder.getMethodInvokerNG(str, weexValueArr.length > 0);
        if (methodInvokerNG != null) {
            return WeexValueImpl.convert(this.mInvokerExecutor.invokeNG(this, methodInvokerNG, weexValueArr));
        }
        if (!"scroll".equals(str) || (weexNestedScrollManager = this.nestedScrollManager) == null) {
            return null;
        }
        weexNestedScrollManager.triggerPlatformListScroll(((Boolean) weexValueArr[0].getValue()).booleanValue(), ((Double) weexValueArr[1].getValue()).doubleValue());
        return null;
    }

    public void onInvokeUnknownMethod(String str, JSONArray jSONArray) {
        if ("scroll".equals(str)) {
            dispatchPlatformViewMessage(str, jSONArray);
        }
    }

    private void dispatchPlatformViewMessage(String str, JSONArray jSONArray) {
        str.hashCode();
        if (str.equals("scroll")) {
            scroll(jSONArray);
        }
    }

    private void scroll(JSONArray jSONArray) {
        try {
            WeexNestedScrollManager weexNestedScrollManager = this.nestedScrollManager;
            if (weexNestedScrollManager != null) {
                weexNestedScrollManager.triggerPlatformListScroll(jSONArray.getBoolean(0), jSONArray.getDouble(1));
            }
        } catch (Exception e) {
            MUSLog.m78526e(TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_WEEX, "dispatchPlatformViewMessage:", e);
        }
    }

    public void setWeexPlatformListDelegate(IWeexPlatformListDelegate iWeexPlatformListDelegate) {
        if (this.nestedScrollManager == null) {
            this.nestedScrollManager = new WeexNestedScrollManager(this, iWeexPlatformListDelegate);
        }
    }

    public WeexNestedScrollManager getNestedScrollManager() {
        return this.nestedScrollManager;
    }

    public void fireEvent(@NonNull String str, @Nullable Object obj) {
        this.mInvokerExecutor.invokeJSEvent(this.mViewId, str, obj);
    }

    public void fireEvent(@NonNull String str) {
        this.mInvokerExecutor.invokeJSEvent(this.mViewId, str, null);
    }

    @Override // io.unicorn.plugin.platform.PlatformView
    public void dispose() {
        onDispose();
    }

    public void setWhiteScreenInfo(String str) {
        this.mWhiteScreenInfo = str;
    }

    public Map<String, String> checkWhiteScreenInfo() {
        this.mWhiteScreenInfoMap.put("isWhiteScreen", String.valueOf(checkIsWhiteScreen()));
        this.mWhiteScreenInfoMap.put("message", String.valueOf(this.mWhiteScreenInfo));
        return this.mWhiteScreenInfoMap;
    }

    public boolean checkIsWhiteScreen() {
        if (getView() == null) {
            return true;
        }
        if (ViewUtils.isViewVisible(getView()) && ViewUtils.checkParentVisible(getView().getParent())) {
            return !ViewUtils.hasLeafViewOrSizeIgnore(getView(), 3);
        }
        return false;
    }
}
