package com.alibaba.android.bindingx.core.internal;

import android.content.Context;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import com.alibaba.android.bindingx.core.LogProxy;
import com.alibaba.android.bindingx.core.PlatformManager;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractScrollEventHandler extends AbstractEventHandler {
    public boolean isStart;
    public int mContentOffsetX;
    public int mContentOffsetY;

    public AbstractScrollEventHandler(Context context, PlatformManager platformManager, Object... objArr) {
        super(context, platformManager, objArr);
        this.isStart = false;
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    @CallSuper
    public boolean onDisable(@NonNull String str, @NonNull String str2) {
        clearExpressions();
        this.isStart = false;
        fireEventByState("end", this.mContentOffsetX, this.mContentOffsetY, 0.0d, 0.0d, 0.0d, 0.0d, new Object[0]);
        return true;
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public void onExit(@NonNull Map<String, Object> map) {
        fireEventByState("exit", ((Double) map.get("internal_x")).doubleValue(), ((Double) map.get("internal_y")).doubleValue(), 0.0d, 0.0d, 0.0d, 0.0d, new Object[0]);
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public void onUserIntercept(String str, @NonNull Map<String, Object> map) {
        fireEventByState("interceptor", ((Double) map.get("internal_x")).doubleValue(), ((Double) map.get("internal_y")).doubleValue(), ((Double) map.get("dx")).doubleValue(), ((Double) map.get("dy")).doubleValue(), ((Double) map.get("tdx")).doubleValue(), ((Double) map.get("tdy")).doubleValue(), Collections.singletonMap("interceptor", str));
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler, com.alibaba.android.bindingx.core.IEventHandler
    @CallSuper
    public void onDestroy() {
        super.onDestroy();
        this.isStart = false;
    }

    public void handleScrollEvent(int i, int i2, int i3, int i4, int i5, int i6) {
        handleScrollEvent(i, i2, i3, i4, i5, i6, "scroll");
    }

    public void handleScrollEvent(int i, int i2, int i3, int i4, int i5, int i6, String str) {
        AbstractScrollEventHandler abstractScrollEventHandler;
        if (LogProxy.sEnableLog) {
            LogProxy.m1874d(String.format(Locale.getDefault(), "[ScrollHandler] scroll changed. (contentOffsetX:%d,contentOffsetY:%d,dx:%d,dy:%d,tdx:%d,tdy:%d)", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        this.mContentOffsetX = i;
        this.mContentOffsetY = i2;
        if (this.isStart) {
            abstractScrollEventHandler = this;
        } else {
            this.isStart = true;
            abstractScrollEventHandler = this;
            abstractScrollEventHandler.fireEventByState("start", i, i2, i3, i4, i5, i6, new Object[0]);
        }
        try {
            JSMath.applyScrollValuesToScope(abstractScrollEventHandler.mScope, i, i2, i3, i4, i5, i6, abstractScrollEventHandler.mPlatformManager.getResolutionTranslator());
            if (abstractScrollEventHandler.evaluateExitExpression(abstractScrollEventHandler.mExitExpressionPair, abstractScrollEventHandler.mScope)) {
                return;
            }
            abstractScrollEventHandler.consumeExpression(abstractScrollEventHandler.mExpressionHoldersMap, abstractScrollEventHandler.mScope, str);
        } catch (Exception e) {
            LogProxy.m1876e("runtime error", e);
        }
    }

    public void fireEventByState(String str, double d, double d2, double d3, double d4, double d5, double d6, Object... objArr) {
        if (this.mCallback != null) {
            HashMap map = new HashMap();
            map.put("state", str);
            double dNativeToWeb = this.mPlatformManager.getResolutionTranslator().nativeToWeb(d, new Object[0]);
            double dNativeToWeb2 = this.mPlatformManager.getResolutionTranslator().nativeToWeb(d2, new Object[0]);
            map.put("x", Double.valueOf(dNativeToWeb));
            map.put("y", Double.valueOf(dNativeToWeb2));
            double dNativeToWeb3 = this.mPlatformManager.getResolutionTranslator().nativeToWeb(d3, new Object[0]);
            double dNativeToWeb4 = this.mPlatformManager.getResolutionTranslator().nativeToWeb(d4, new Object[0]);
            map.put("dx", Double.valueOf(dNativeToWeb3));
            map.put("dy", Double.valueOf(dNativeToWeb4));
            double dNativeToWeb5 = this.mPlatformManager.getResolutionTranslator().nativeToWeb(d5, new Object[0]);
            double dNativeToWeb6 = this.mPlatformManager.getResolutionTranslator().nativeToWeb(d6, new Object[0]);
            map.put("tdx", Double.valueOf(dNativeToWeb5));
            map.put("tdy", Double.valueOf(dNativeToWeb6));
            map.put("token", this.mToken);
            if (objArr != null && objArr.length > 0) {
                Object obj = objArr[0];
                if (obj instanceof Map) {
                    map.putAll((Map) obj);
                }
            }
            this.mCallback.callback(map);
            LogProxy.m1874d(">>>>>>>>>>>fire event:(" + str + SymbolExpUtil.SYMBOL_COMMA + dNativeToWeb + SymbolExpUtil.SYMBOL_COMMA + dNativeToWeb2 + SymbolExpUtil.SYMBOL_COMMA + dNativeToWeb3 + SymbolExpUtil.SYMBOL_COMMA + dNativeToWeb4 + SymbolExpUtil.SYMBOL_COMMA + dNativeToWeb5 + SymbolExpUtil.SYMBOL_COMMA + dNativeToWeb6 + ")");
        }
    }
}
