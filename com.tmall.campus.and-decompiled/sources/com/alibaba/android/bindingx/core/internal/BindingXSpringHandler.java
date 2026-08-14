package com.alibaba.android.bindingx.core.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.bindingx.core.BindingXCore;
import com.alibaba.android.bindingx.core.LogProxy;
import com.alibaba.android.bindingx.core.PlatformManager;
import com.alibaba.android.bindingx.core.internal.PhysicsAnimationDriver;
import com.taobao.android.dinamicx_v4.animation.util.DXAnimationSpecFactory;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BindingXSpringHandler extends AbstractEventHandler implements PhysicsAnimationDriver.OnAnimationUpdateListener, PhysicsAnimationDriver.OnAnimationEndListener {
    public SpringAnimationDriver mSpringAnimationDriver;

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public boolean onCreate(@NonNull String str, @NonNull String str2) {
        return true;
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public void onStart(@NonNull String str, @NonNull String str2) {
    }

    public BindingXSpringHandler(Context context, PlatformManager platformManager, Object... objArr) {
        super(context, platformManager, objArr);
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler, com.alibaba.android.bindingx.core.IEventHandler
    public void onBindExpression(@NonNull String str, @Nullable Map<String, Object> map, @Nullable ExpressionPair expressionPair, @NonNull List<Map<String, Object>> list, @Nullable BindingXCore.JavaScriptCallback javaScriptCallback) {
        double d;
        double d2;
        super.onBindExpression(str, map, expressionPair, list, javaScriptCallback);
        SpringAnimationDriver springAnimationDriver = this.mSpringAnimationDriver;
        if (springAnimationDriver != null) {
            double currentVelocity = springAnimationDriver.getCurrentVelocity();
            double currentValue = this.mSpringAnimationDriver.getCurrentValue();
            this.mSpringAnimationDriver.cancel();
            d2 = currentVelocity;
            d = currentValue;
        } else {
            d = 0.0d;
            d2 = 0.0d;
        }
        SpringAnimationDriver springAnimationDriver2 = new SpringAnimationDriver();
        this.mSpringAnimationDriver = springAnimationDriver2;
        springAnimationDriver2.setOnAnimationUpdateListener(this);
        this.mSpringAnimationDriver.setOnAnimationEndListener(this);
        this.mSpringAnimationDriver.start(resolveParams(this.mOriginParams, d, d2));
        fireEventByState("start", this.mSpringAnimationDriver.getCurrentValue(), this.mSpringAnimationDriver.getCurrentVelocity(), new Object[0]);
    }

    public final Map<String, Object> resolveParams(Map<String, Object> map, double d, double d2) {
        if (map == null) {
            return Collections.emptyMap();
        }
        Map<String, Object> mapValue = Utils.getMapValue(map, "eventConfig");
        if (mapValue.get("initialVelocity") == null) {
            if (mapValue.isEmpty()) {
                mapValue = new HashMap<>();
            }
            mapValue.put("initialVelocity", Double.valueOf(d2));
        }
        if (mapValue.get("fromValue") == null) {
            if (mapValue.isEmpty()) {
                mapValue = new HashMap<>();
            }
            mapValue.put("fromValue", Double.valueOf(d));
        }
        return mapValue;
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public void onExit(@NonNull Map<String, Object> map) {
        fireEventByState("exit", ((Double) map.get("p")).doubleValue(), ((Double) map.get("v")).doubleValue(), new Object[0]);
        SpringAnimationDriver springAnimationDriver = this.mSpringAnimationDriver;
        if (springAnimationDriver != null) {
            springAnimationDriver.cancel();
        }
    }

    public final void fireEventByState(String str, double d, double d2, Object... objArr) {
        if (this.mCallback != null) {
            HashMap map = new HashMap();
            map.put("state", str);
            map.put("position", Double.valueOf(d));
            map.put("velocity", Double.valueOf(d2));
            map.put("token", this.mToken);
            if (objArr != null && objArr.length > 0) {
                Object obj = objArr[0];
                if (obj instanceof Map) {
                    map.putAll((Map) obj);
                }
            }
            this.mCallback.callback(map);
            LogProxy.m1874d(">>>>>>>>>>>fire event:(" + str + ",position:" + d + ",velocity:" + d2 + ")");
        }
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public void onUserIntercept(String str, @NonNull Map<String, Object> map) {
        SpringAnimationDriver springAnimationDriver = this.mSpringAnimationDriver;
        if (springAnimationDriver != null) {
            fireEventByState("interceptor", springAnimationDriver.getCurrentValue(), this.mSpringAnimationDriver.getCurrentVelocity(), Collections.singletonMap("interceptor", str));
        }
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public boolean onDisable(@NonNull String str, @NonNull String str2) {
        clearExpressions();
        SpringAnimationDriver springAnimationDriver = this.mSpringAnimationDriver;
        if (springAnimationDriver == null) {
            return true;
        }
        fireEventByState("end", springAnimationDriver.getCurrentValue(), this.mSpringAnimationDriver.getCurrentVelocity(), new Object[0]);
        this.mSpringAnimationDriver.setOnAnimationEndListener(null);
        this.mSpringAnimationDriver.setOnAnimationUpdateListener(null);
        this.mSpringAnimationDriver.cancel();
        return true;
    }

    @Override // com.alibaba.android.bindingx.core.internal.PhysicsAnimationDriver.OnAnimationUpdateListener
    public void onAnimationUpdate(@NonNull PhysicsAnimationDriver physicsAnimationDriver, double d, double d2) {
        if (LogProxy.sEnableLog) {
            LogProxy.m1877v(String.format(Locale.getDefault(), "animation update, [value: %f, velocity: %f]", Double.valueOf(d), Double.valueOf(d2)));
        }
        try {
            JSMath.applySpringValueToScope(this.mScope, d, d2);
            if (evaluateExitExpression(this.mExitExpressionPair, this.mScope)) {
                return;
            }
            consumeExpression(this.mExpressionHoldersMap, this.mScope, DXAnimationSpecFactory.SPRING_SPEC);
        } catch (Exception e) {
            LogProxy.m1876e("runtime error", e);
        }
    }

    @Override // com.alibaba.android.bindingx.core.internal.PhysicsAnimationDriver.OnAnimationEndListener
    public void onAnimationEnd(@NonNull PhysicsAnimationDriver physicsAnimationDriver, double d, double d2) {
        if (LogProxy.sEnableLog) {
            LogProxy.m1877v(String.format(Locale.getDefault(), "animation end, [value: %f, velocity: %f]", Double.valueOf(d), Double.valueOf(d2)));
        }
        fireEventByState("end", this.mSpringAnimationDriver.getCurrentValue(), this.mSpringAnimationDriver.getCurrentVelocity(), new Object[0]);
    }
}
