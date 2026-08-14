package com.alibaba.android.bindingx.core.internal;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.bindingx.core.BindingXCore;
import com.alibaba.android.bindingx.core.BindingXJSFunctionRegister;
import com.alibaba.android.bindingx.core.BindingXPropertyInterceptor;
import com.alibaba.android.bindingx.core.IEventHandler;
import com.alibaba.android.bindingx.core.IHandlerCleanable;
import com.alibaba.android.bindingx.core.LogProxy;
import com.alibaba.android.bindingx.core.PlatformManager;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractEventHandler implements IEventHandler {
    public String mAnchorInstanceId;
    public BindingXCore.JavaScriptCallback mCallback;
    public Context mContext;
    public volatile ExpressionPair mExitExpressionPair;
    public volatile Map<String, List<ExpressionHolder>> mExpressionHoldersMap;
    public Object[] mExtensionParams;
    public IHandlerCleanable mHandlerCleaner;
    public String mInstanceId;
    public volatile Map<String, ExpressionPair> mInterceptorsMap;
    public Map<String, Object> mOriginParams;
    public PlatformManager mPlatformManager;
    public String mToken;
    public final Map<String, Object> mScope = new HashMap(64);
    public Cache<String, Expression> mCachedExpressionMap = new Cache<>(16);

    public abstract void onExit(@NonNull Map<String, Object> map);

    public abstract void onUserIntercept(String str, @NonNull Map<String, Object> map);

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public void setGlobalConfig(@Nullable Map<String, Object> map) {
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractEventHandler(Context context, PlatformManager platformManager, Object... objArr) {
        String str;
        this.mContext = context;
        this.mPlatformManager = platformManager;
        if (objArr == null || objArr.length <= 0) {
            str = null;
        } else {
            Object obj = objArr[0];
            if (obj instanceof String) {
                str = (String) obj;
            }
        }
        this.mInstanceId = str;
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public void setOriginalParams(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            this.mOriginParams = Collections.emptyMap();
        } else {
            this.mOriginParams = map;
        }
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public void setAnchorInstanceId(String str) {
        this.mAnchorInstanceId = str;
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public void onBindExpression(@NonNull String str, @Nullable Map<String, Object> map, @Nullable ExpressionPair expressionPair, @NonNull List<Map<String, Object>> list, @Nullable BindingXCore.JavaScriptCallback javaScriptCallback) {
        clearExpressions();
        transformArgs(str, list);
        this.mCallback = javaScriptCallback;
        this.mExitExpressionPair = expressionPair;
        if (!this.mScope.isEmpty()) {
            this.mScope.clear();
        }
        applyFunctionsToScope();
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    @CallSuper
    public void onDestroy() {
        this.mCachedExpressionMap.clear();
        BindingXPropertyInterceptor.getInstance().clearCallbacks();
    }

    public final void applyFunctionsToScope() {
        Map<String, JSFunctionInterface> jSFunctions = BindingXJSFunctionRegister.getInstance().getJSFunctions();
        if (jSFunctions == null || jSFunctions.isEmpty()) {
            return;
        }
        this.mScope.putAll(jSFunctions);
    }

    public final void transformArgs(@NonNull String str, @NonNull List<Map<String, Object>> list) {
        Map<String, Object> map;
        if (this.mExpressionHoldersMap == null) {
            this.mExpressionHoldersMap = new HashMap();
        }
        for (Map<String, Object> map2 : list) {
            String stringValue = Utils.getStringValue(map2, DXBindingXConstant.ELEMENT);
            String stringValue2 = Utils.getStringValue(map2, "instanceId");
            String stringValue3 = Utils.getStringValue(map2, DXBindingXConstant.PROPERTY);
            ExpressionPair expressionPair = Utils.getExpressionPair(map2, "expression");
            Object obj = map2.get(WeexContainerFragment.KEY_CONFIG);
            if (obj == null || !(obj instanceof Map)) {
                map = null;
            } else {
                try {
                    map = Utils.toMap(new JSONObject((Map<?, ?>) obj));
                } catch (Exception e) {
                    LogProxy.m1876e("parse config failed", e);
                    map = null;
                }
            }
            Map<String, Object> map3 = map;
            if (TextUtils.isEmpty(stringValue) || TextUtils.isEmpty(stringValue3) || expressionPair == null) {
                LogProxy.m1875e("skip illegal binding args[" + stringValue + SymbolExpUtil.SYMBOL_COMMA + stringValue3 + SymbolExpUtil.SYMBOL_COMMA + expressionPair + "]");
            } else {
                ExpressionHolder expressionHolder = new ExpressionHolder(stringValue, stringValue2, expressionPair, stringValue3, str, map3);
                List<ExpressionHolder> list2 = this.mExpressionHoldersMap.get(stringValue);
                if (list2 == null) {
                    ArrayList arrayList = new ArrayList(4);
                    this.mExpressionHoldersMap.put(stringValue, arrayList);
                    arrayList.add(expressionHolder);
                } else if (!list2.contains(expressionHolder)) {
                    list2.add(expressionHolder);
                }
            }
        }
    }

    public boolean evaluateExitExpression(ExpressionPair expressionPair, @NonNull Map<String, Object> map) {
        boolean zBooleanValue = false;
        if (ExpressionPair.isValid(expressionPair)) {
            Expression expressionCreateFrom = Expression.createFrom(expressionPair);
            if (expressionCreateFrom == null) {
                return false;
            }
            try {
                zBooleanValue = ((Boolean) expressionCreateFrom.execute(map)).booleanValue();
            } catch (Exception e) {
                LogProxy.m1876e("evaluateExitExpression failed. ", e);
            }
        }
        if (zBooleanValue) {
            clearExpressions();
            try {
                onExit(map);
            } catch (Exception e2) {
                LogProxy.m1876e("execute exit expression failed: ", e2);
            }
            LogProxy.m1874d("exit = true,consume finished");
        }
        return zBooleanValue;
    }

    @Override // com.alibaba.android.bindingx.core.IEventInterceptor
    public void setInterceptors(@Nullable Map<String, ExpressionPair> map) {
        this.mInterceptorsMap = map;
    }

    public void performInterceptIfNeeded(@NonNull String str, @NonNull ExpressionPair expressionPair, @NonNull Map<String, Object> map) {
        Expression expressionCreateFrom;
        if (ExpressionPair.isValid(expressionPair) && (expressionCreateFrom = Expression.createFrom(expressionPair)) != null) {
            try {
                if (((Boolean) expressionCreateFrom.execute(map)).booleanValue()) {
                    onUserIntercept(str, map);
                }
            } catch (Exception e) {
                LogProxy.m1876e("evaluate interceptor [" + str + "] expression failed. ", e);
            }
        }
    }

    public final void tryInterceptAllIfNeeded(@NonNull Map<String, Object> map) {
        if (this.mInterceptorsMap == null || this.mInterceptorsMap.isEmpty()) {
            return;
        }
        for (Map.Entry<String, ExpressionPair> entry : this.mInterceptorsMap.entrySet()) {
            String key = entry.getKey();
            ExpressionPair value = entry.getValue();
            if (!TextUtils.isEmpty(key) && value != null) {
                performInterceptIfNeeded(key, value, map);
            }
        }
    }

    public void consumeExpression(@Nullable Map<String, List<ExpressionHolder>> map, @NonNull Map<String, Object> map2, @NonNull String str) throws JSONException, IllegalArgumentException {
        tryInterceptAllIfNeeded(map2);
        if (map == null) {
            LogProxy.m1875e("expression args is null");
            return;
        }
        if (map.isEmpty()) {
            LogProxy.m1875e("no expression need consumed");
            return;
        }
        if (LogProxy.sEnableLog) {
            LogProxy.m1874d(String.format(Locale.getDefault(), "consume expression with %d tasks. event type is %s", Integer.valueOf(map.size()), str));
        }
        LinkedList linkedList = new LinkedList();
        Iterator<List<ExpressionHolder>> it = map.values().iterator();
        while (it.hasNext()) {
            for (ExpressionHolder expressionHolder : it.next()) {
                if (str.equals(expressionHolder.eventType)) {
                    linkedList.clear();
                    Object[] objArr = this.mExtensionParams;
                    if (objArr != null && objArr.length > 0) {
                        Collections.addAll(linkedList, objArr);
                    }
                    String str2 = TextUtils.isEmpty(expressionHolder.targetInstanceId) ? this.mInstanceId : expressionHolder.targetInstanceId;
                    if (!TextUtils.isEmpty(str2)) {
                        linkedList.add(str2);
                    }
                    ExpressionPair expressionPair = expressionHolder.expressionPair;
                    if (ExpressionPair.isValid(expressionPair)) {
                        Expression expressionCreateFrom = this.mCachedExpressionMap.get(expressionPair.transformed);
                        if (expressionCreateFrom == null) {
                            expressionCreateFrom = Expression.createFrom(expressionPair);
                            if (expressionCreateFrom != null) {
                                if (!TextUtils.isEmpty(expressionPair.transformed)) {
                                    this.mCachedExpressionMap.put(expressionPair.transformed, expressionCreateFrom);
                                }
                            }
                        }
                        Object objExecute = expressionCreateFrom.execute(map2);
                        if (objExecute == null) {
                            LogProxy.m1875e("failed to execute expression,expression result is null");
                        } else if (((objExecute instanceof Double) && Double.isNaN(((Double) objExecute).doubleValue())) || ((objExecute instanceof Float) && Float.isNaN(((Float) objExecute).floatValue()))) {
                            LogProxy.m1875e("failed to execute expression,expression result is NaN");
                        } else {
                            View viewFindViewBy = this.mPlatformManager.getViewFinder().findViewBy(expressionHolder.targetRef, linkedList.toArray());
                            BindingXPropertyInterceptor.getInstance().performIntercept(viewFindViewBy, expressionHolder.prop, objExecute, this.mPlatformManager.getResolutionTranslator(), expressionHolder.config, expressionHolder.targetRef, str2);
                            if (viewFindViewBy == null) {
                                LogProxy.m1875e("failed to execute expression,target view not found.[ref:" + expressionHolder.targetRef + "]");
                            } else {
                                this.mPlatformManager.getViewUpdater().synchronouslyUpdateViewOnUIThread(viewFindViewBy, expressionHolder.prop, objExecute, this.mPlatformManager.getResolutionTranslator(), expressionHolder.config, expressionHolder.targetRef, str2);
                            }
                        }
                    }
                } else {
                    LogProxy.m1874d("skip expression with wrong event type.[expected:" + str + ",found:" + expressionHolder.eventType + "]");
                }
            }
        }
    }

    public void clearExpressions() {
        LogProxy.m1874d("all expression are cleared");
        if (this.mExpressionHoldersMap != null) {
            this.mExpressionHoldersMap.clear();
            this.mExpressionHoldersMap = null;
        }
        this.mExitExpressionPair = null;
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public void setToken(String str) {
        this.mToken = str;
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public void setExtensionParams(Object[] objArr) {
        this.mExtensionParams = objArr;
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public void setHandlerCleaner(IHandlerCleanable iHandlerCleanable) {
        this.mHandlerCleaner = iHandlerCleanable;
    }

    public static class Cache<K, V> extends LinkedHashMap<K, V> {
        private int maxSize;

        public Cache(int i) {
            super(4, 0.75f, true);
            this.maxSize = Math.max(i, 4);
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            return size() > this.maxSize;
        }
    }
}
