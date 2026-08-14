package com.alibaba.android.bindingx.core;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.constraintlayout.motion.widget.Key;
import com.alibaba.android.bindingx.core.internal.BindingXOrientationHandler;
import com.alibaba.android.bindingx.core.internal.BindingXPinchHandler;
import com.alibaba.android.bindingx.core.internal.BindingXRotationHandler;
import com.alibaba.android.bindingx.core.internal.BindingXSpringHandler;
import com.alibaba.android.bindingx.core.internal.BindingXTimingHandler;
import com.alibaba.android.bindingx.core.internal.BindingXTouchHandler;
import com.alibaba.android.bindingx.core.internal.ExpressionPair;
import com.alibaba.android.bindingx.core.internal.Utils;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.dinamicx_v4.animation.util.DXAnimationSpecFactory;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class BindingXCore implements IHandlerCleanable {
    public static final Map<String, ObjectCreator<IEventHandler, Context, PlatformManager>> sGlobalEventHandlerCreatorMap = new HashMap(4);
    public Map<String, Map<String, IEventHandler>> mBindingCouples;
    public final Map<String, ObjectCreator<IEventHandler, Context, PlatformManager>> mInternalEventHandlerCreatorMap = new HashMap(8);
    public final PlatformManager mPlatformManager;

    public interface JavaScriptCallback {
        void callback(Object obj);
    }

    public interface ObjectCreator<Type, ParamA, ParamB> {
        Type createWith(@NonNull ParamA parama, @NonNull ParamB paramb, Object... objArr);
    }

    public BindingXCore(@NonNull PlatformManager platformManager) {
        this.mPlatformManager = platformManager;
        registerEventHandler("pan", new ObjectCreator<IEventHandler, Context, PlatformManager>() { // from class: com.alibaba.android.bindingx.core.BindingXCore.1
            @Override // com.alibaba.android.bindingx.core.BindingXCore.ObjectCreator
            public IEventHandler createWith(@NonNull Context context, @NonNull PlatformManager platformManager2, Object... objArr) {
                return new BindingXTouchHandler(context, platformManager2, objArr);
            }
        });
        registerEventHandler("pinch", new ObjectCreator<IEventHandler, Context, PlatformManager>() { // from class: com.alibaba.android.bindingx.core.BindingXCore.2
            @Override // com.alibaba.android.bindingx.core.BindingXCore.ObjectCreator
            public IEventHandler createWith(@NonNull Context context, @NonNull PlatformManager platformManager2, Object... objArr) {
                return new BindingXPinchHandler(context, platformManager2, objArr);
            }
        });
        registerEventHandler(Key.ROTATION, new ObjectCreator<IEventHandler, Context, PlatformManager>() { // from class: com.alibaba.android.bindingx.core.BindingXCore.3
            @Override // com.alibaba.android.bindingx.core.BindingXCore.ObjectCreator
            public IEventHandler createWith(@NonNull Context context, @NonNull PlatformManager platformManager2, Object... objArr) {
                return new BindingXRotationHandler(context, platformManager2, objArr);
            }
        });
        registerEventHandler(Constant.PROTOCOL_WEB_VIEW_ORIENTATION, new ObjectCreator<IEventHandler, Context, PlatformManager>() { // from class: com.alibaba.android.bindingx.core.BindingXCore.4
            @Override // com.alibaba.android.bindingx.core.BindingXCore.ObjectCreator
            public IEventHandler createWith(@NonNull Context context, @NonNull PlatformManager platformManager2, Object... objArr) {
                return new BindingXOrientationHandler(context, platformManager2, objArr);
            }
        });
        registerEventHandler(DXBindingXConstant.TIMING, new ObjectCreator<IEventHandler, Context, PlatformManager>() { // from class: com.alibaba.android.bindingx.core.BindingXCore.5
            @Override // com.alibaba.android.bindingx.core.BindingXCore.ObjectCreator
            public IEventHandler createWith(@NonNull Context context, @NonNull PlatformManager platformManager2, Object... objArr) {
                return new BindingXTimingHandler(context, platformManager2, objArr);
            }
        });
        registerEventHandler(DXAnimationSpecFactory.SPRING_SPEC, new ObjectCreator<IEventHandler, Context, PlatformManager>() { // from class: com.alibaba.android.bindingx.core.BindingXCore.6
            @Override // com.alibaba.android.bindingx.core.BindingXCore.ObjectCreator
            public IEventHandler createWith(@NonNull Context context, @NonNull PlatformManager platformManager2, Object... objArr) {
                return new BindingXSpringHandler(context, platformManager2, objArr);
            }
        });
    }

    public String doBind(@Nullable Context context, @Nullable String str, @NonNull Map<String, Object> map, @NonNull JavaScriptCallback javaScriptCallback, Object... objArr) {
        Map<String, Object> map2;
        String stringValue = Utils.getStringValue(map, "eventType");
        String stringValue2 = Utils.getStringValue(map, "instanceId");
        LogProxy.enableLogIfNeeded(map);
        Object obj = map.get(WeexContainerFragment.KEY_OPTIONS);
        if (obj == null || !(obj instanceof Map)) {
            map2 = null;
        } else {
            try {
                map2 = Utils.toMap(new JSONObject((Map<?, ?>) obj));
            } catch (Exception e) {
                LogProxy.m1876e("parse external config failed.\n", e);
                map2 = null;
            }
        }
        return doBind(Utils.getStringValue(map, AtomString.ATOM_EXT_anchor), stringValue2, stringValue, map2, Utils.getExpressionPair(map, DXBindingXConstant.EXIT_EXPRESSION), Utils.getRuntimeProps(map), Utils.getCustomInterceptors(map), javaScriptCallback, context, str, map, objArr);
    }

    public void doUnbind(@Nullable Map<String, Object> map) {
        if (map == null) {
            return;
        }
        doUnbind(Utils.getStringValue(map, "token"), Utils.getStringValue(map, "eventType"));
    }

    public void doUnbind(@Nullable String str, @Nullable String str2) {
        LogProxy.m1874d("disable binding [" + str + SymbolExpUtil.SYMBOL_COMMA + str2 + "]");
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            LogProxy.m1874d("disable binding failed(0x1) [" + str + SymbolExpUtil.SYMBOL_COMMA + str2 + "]");
            return;
        }
        Map<String, Map<String, IEventHandler>> map = this.mBindingCouples;
        if (map == null || map.isEmpty()) {
            LogProxy.m1874d("disable binding failed(0x2) [" + str + SymbolExpUtil.SYMBOL_COMMA + str2 + "]");
            return;
        }
        Map<String, IEventHandler> map2 = this.mBindingCouples.get(str);
        if (map2 == null || map2.isEmpty()) {
            LogProxy.m1874d("disable binding failed(0x3) [" + str + SymbolExpUtil.SYMBOL_COMMA + str2 + "]");
            return;
        }
        IEventHandler iEventHandler = map2.get(str2);
        if (iEventHandler == null) {
            LogProxy.m1874d("disable binding failed(0x4) [" + str + SymbolExpUtil.SYMBOL_COMMA + str2 + "]");
            return;
        }
        if (iEventHandler.onDisable(str, str2)) {
            this.mBindingCouples.remove(str);
            LogProxy.m1874d("disable binding success[" + str + SymbolExpUtil.SYMBOL_COMMA + str2 + "]");
            return;
        }
        LogProxy.m1874d("disabled failed(0x4) [" + str + SymbolExpUtil.SYMBOL_COMMA + str2 + "]");
    }

    public void doRelease() {
        Map<String, Map<String, IEventHandler>> map = this.mBindingCouples;
        if (map != null) {
            try {
                for (Map<String, IEventHandler> map2 : map.values()) {
                    if (map2 != null && !map2.isEmpty()) {
                        for (IEventHandler iEventHandler : map2.values()) {
                            if (iEventHandler != null) {
                                iEventHandler.onDestroy();
                            }
                        }
                    }
                }
                this.mBindingCouples.clear();
                this.mBindingCouples = null;
            } catch (Exception e) {
                LogProxy.m1876e("release failed", e);
            }
        }
    }

    public String doPrepare(@Nullable Context context, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable Map<String, Object> map, @Nullable Map<String, Object> map2, @Nullable Object... objArr) {
        IEventHandler iEventHandler;
        if (TextUtils.isEmpty(str4)) {
            LogProxy.m1875e("[doPrepare] failed. can not found eventType");
            return null;
        }
        if (context == null) {
            LogProxy.m1875e("[doPrepare] failed. context or wxInstance is null");
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = generateToken();
        }
        if (this.mBindingCouples == null) {
            this.mBindingCouples = new HashMap();
        }
        Map<String, IEventHandler> map3 = this.mBindingCouples.get(str2);
        if (map3 != null && (iEventHandler = map3.get(str4)) != null) {
            if (LogProxy.sEnableLog) {
                LogProxy.m1874d("you have already enabled binding,[token:" + str2 + ",type:" + str4 + "]");
            }
            iEventHandler.setExtensionParams(objArr);
            iEventHandler.onStart(str2, str4);
            if (LogProxy.sEnableLog) {
                LogProxy.m1874d("enableBinding success.[token:" + str2 + ",type:" + str4 + "]");
            }
        } else {
            if (map3 == null) {
                map3 = new HashMap<>(4);
                this.mBindingCouples.put(str2, map3);
            }
            IEventHandler iEventHandlerCreateEventHandler = createEventHandler(context, str, str4);
            if (iEventHandlerCreateEventHandler != null) {
                iEventHandlerCreateEventHandler.setAnchorInstanceId(str3);
                iEventHandlerCreateEventHandler.setToken(str2);
                iEventHandlerCreateEventHandler.setGlobalConfig(map);
                iEventHandlerCreateEventHandler.setExtensionParams(objArr);
                if (iEventHandlerCreateEventHandler.onCreate(str2, str4)) {
                    iEventHandlerCreateEventHandler.onStart(str2, str4);
                    map3.put(str4, iEventHandlerCreateEventHandler);
                    if (LogProxy.sEnableLog) {
                        LogProxy.m1874d("enableBinding success.[token:" + str2 + ",type:" + str4 + "]");
                    }
                } else {
                    if (LogProxy.sEnableLog) {
                        LogProxy.m1875e("expression enabled failed. [token:" + str2 + ",type:" + str4 + "]");
                    }
                    return null;
                }
            } else {
                LogProxy.m1875e("unknown eventType: " + str4);
                return null;
            }
        }
        return str2;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public String doBind(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Map<String, Object> map, @Nullable ExpressionPair expressionPair, @Nullable List<Map<String, Object>> list, @Nullable Map<String, ExpressionPair> map2, @Nullable JavaScriptCallback javaScriptCallback, @Nullable Context context, @Nullable String str4, @Nullable Map<String, Object> map3, @Nullable Object... objArr) {
        String str5;
        Map<String, Map<String, IEventHandler>> map4;
        Map<String, IEventHandler> map5;
        Map<String, IEventHandler> map6;
        IEventHandler iEventHandler = null;
        if (TextUtils.isEmpty(str3) || list == null) {
            LogProxy.m1875e("doBind failed,illegal argument.[" + str3 + SymbolExpUtil.SYMBOL_COMMA + list + "]");
            return null;
        }
        if (this.mBindingCouples != null && !TextUtils.isEmpty(str) && (map6 = this.mBindingCouples.get(str)) != null) {
            iEventHandler = map6.get(str3);
        }
        IEventHandler iEventHandler2 = iEventHandler;
        if (iEventHandler2 == null) {
            if (LogProxy.sEnableLog) {
                LogProxy.m1874d("binding not enabled,try auto enable it.[sourceRef:" + str + ",eventType:" + str3 + "]");
            }
            String strDoPrepare = doPrepare(context, str4, str, str2, str3, map, map3, objArr);
            if (!TextUtils.isEmpty(strDoPrepare) && (map4 = this.mBindingCouples) != null && (map5 = map4.get(strDoPrepare)) != null) {
                iEventHandler2 = map5.get(str3);
            }
            str5 = strDoPrepare;
        } else {
            str5 = str;
        }
        if (iEventHandler2 != null) {
            iEventHandler2.setOriginalParams(map3);
            iEventHandler2.onBindExpression(str3, map, expressionPair, list, javaScriptCallback);
            if (LogProxy.sEnableLog) {
                LogProxy.m1874d("createBinding success.[exitExp:" + expressionPair + ",args:" + list + "]");
            }
            iEventHandler2.setInterceptors(map2);
        } else if (LogProxy.sEnableLog) {
            LogProxy.m1875e("internal error.binding failed for ref:" + str + ",type:" + str3);
        }
        return str5;
    }

    public void registerEventHandler(String str, ObjectCreator<IEventHandler, Context, PlatformManager> objectCreator) {
        if (TextUtils.isEmpty(str) || objectCreator == null) {
            return;
        }
        this.mInternalEventHandlerCreatorMap.put(str, objectCreator);
    }

    public final String generateToken() {
        return UUID.randomUUID().toString();
    }

    @Nullable
    public final IEventHandler createEventHandler(@NonNull Context context, @Nullable String str, @NonNull String str2) {
        if (!this.mInternalEventHandlerCreatorMap.isEmpty() && this.mPlatformManager != null) {
            ObjectCreator<IEventHandler, Context, PlatformManager> objectCreator = this.mInternalEventHandlerCreatorMap.get(str2);
            if (objectCreator == null) {
                objectCreator = sGlobalEventHandlerCreatorMap.get(str2);
            }
            iEventHandlerCreateWith = objectCreator != null ? objectCreator.createWith(context, this.mPlatformManager, str) : null;
            if (iEventHandlerCreateWith != null) {
                iEventHandlerCreateWith.setHandlerCleaner(this);
            }
        }
        return iEventHandlerCreateWith;
    }

    @Override // com.alibaba.android.bindingx.core.IHandlerCleanable
    public void cleanHandlerByToken(@NonNull String str) {
        Map<String, Map<String, IEventHandler>> map = this.mBindingCouples;
        if (map != null) {
            map.remove(str);
        }
    }
}
