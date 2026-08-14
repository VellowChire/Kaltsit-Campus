package com.alibaba.android.bindingx.core.internal;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.bindingx.core.BindingXCore;
import com.alibaba.android.bindingx.core.LogProxy;
import com.alibaba.android.bindingx.core.PlatformManager;
import com.alibaba.android.bindingx.core.internal.OrientationDetector;
import com.alibaba.p035ha.bizerrorreporter.BizErrorBuilder;
import com.mobile.auth.gatewayauth.Constant;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class BindingXOrientationHandler extends AbstractEventHandler implements OrientationDetector.OnOrientationChangedListener {
    public boolean isStarted;
    public OrientationEvaluator mEvaluator3D;
    public OrientationEvaluator mEvaluatorX;
    public OrientationEvaluator mEvaluatorY;
    public double mLastAlpha;
    public double mLastBeta;
    public double mLastGamma;
    public OrientationDetector mOrientationDetector;
    public LinkedList<Double> mRecordsAlpha;
    public String mSceneType;
    public double mStartAlpha;
    public double mStartBeta;
    public double mStartGamma;
    public ValueHolder mValueHolder;
    public Vector3 mVectorX;
    public Vector3 mVectorY;

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public void onStart(@NonNull String str, @NonNull String str2) {
    }

    public BindingXOrientationHandler(Context context, PlatformManager platformManager, Object... objArr) {
        super(context, platformManager, objArr);
        this.isStarted = false;
        this.mRecordsAlpha = new LinkedList<>();
        this.mVectorX = new Vector3(0.0d, 0.0d, 1.0d);
        this.mVectorY = new Vector3(0.0d, 1.0d, 1.0d);
        this.mValueHolder = new ValueHolder(0.0d, 0.0d, 0.0d);
        if (context != null) {
            this.mOrientationDetector = OrientationDetector.getInstance(context);
        }
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public boolean onCreate(@NonNull String str, @NonNull String str2) {
        OrientationDetector orientationDetector = this.mOrientationDetector;
        if (orientationDetector == null) {
            return false;
        }
        orientationDetector.addOrientationChangedListener(this);
        return this.mOrientationDetector.start(1);
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler, com.alibaba.android.bindingx.core.IEventHandler
    public void onBindExpression(@NonNull String str, @Nullable Map<String, Object> map, @Nullable ExpressionPair expressionPair, @NonNull List<Map<String, Object>> list, @Nullable BindingXCore.JavaScriptCallback javaScriptCallback) {
        String lowerCase;
        super.onBindExpression(str, map, expressionPair, list, javaScriptCallback);
        if (map != null) {
            String str2 = (String) map.get("sceneType");
            if (TextUtils.isEmpty(str2)) {
                lowerCase = "2d";
            } else {
                lowerCase = str2.toLowerCase();
            }
        } else {
            lowerCase = null;
        }
        if (TextUtils.isEmpty(lowerCase) || (!"2d".equals(lowerCase) && !"3d".equals(lowerCase))) {
            lowerCase = "2d";
        }
        this.mSceneType = lowerCase;
        LogProxy.m1874d("[ExpressionOrientationHandler] sceneType is " + lowerCase);
        if ("2d".equals(lowerCase)) {
            this.mEvaluatorX = new OrientationEvaluator(null, Double.valueOf(90.0d), null);
            this.mEvaluatorY = new OrientationEvaluator(Double.valueOf(0.0d), null, Double.valueOf(90.0d));
        } else if ("3d".equals(lowerCase)) {
            this.mEvaluator3D = new OrientationEvaluator(null, null, null);
        }
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public boolean onDisable(@NonNull String str, @NonNull String str2) {
        clearExpressions();
        if (this.mOrientationDetector == null) {
            return false;
        }
        fireEventByState("end", this.mLastAlpha, this.mLastBeta, this.mLastGamma, new Object[0]);
        return this.mOrientationDetector.removeOrientationChangedListener(this);
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler, com.alibaba.android.bindingx.core.IEventHandler
    public void onDestroy() {
        super.onDestroy();
        OrientationDetector orientationDetector = this.mOrientationDetector;
        if (orientationDetector != null) {
            orientationDetector.removeOrientationChangedListener(this);
            this.mOrientationDetector.stop();
        }
        if (this.mExpressionHoldersMap != null) {
            this.mExpressionHoldersMap.clear();
            this.mExpressionHoldersMap = null;
        }
    }

    @Override // com.alibaba.android.bindingx.core.internal.OrientationDetector.OnOrientationChangedListener
    public void onOrientationChanged(double d, double d2, double d3) {
        char c;
        double d4;
        boolean zCalculate3D;
        double dRound = Math.round(d);
        double dRound2 = Math.round(d2);
        double dRound3 = Math.round(d3);
        if (dRound == this.mLastAlpha && dRound2 == this.mLastBeta && dRound3 == this.mLastGamma) {
            return;
        }
        if (this.isStarted) {
            c = 1;
            d4 = dRound3;
        } else {
            this.isStarted = true;
            c = 1;
            fireEventByState("start", dRound, dRound2, dRound3, new Object[0]);
            this.mStartAlpha = dRound;
            this.mStartBeta = dRound2;
            d4 = dRound3;
            this.mStartGamma = d4;
        }
        if ("2d".equals(this.mSceneType)) {
            zCalculate3D = calculate2D(dRound, dRound2, d4);
        } else if (!"3d".equals(this.mSceneType)) {
            return;
        } else {
            zCalculate3D = calculate3D(dRound, dRound2, d4);
        }
        if (zCalculate3D) {
            ValueHolder valueHolder = this.mValueHolder;
            double d5 = valueHolder.f4341x;
            double d6 = valueHolder.f4342y;
            double d7 = valueHolder.f4343z;
            this.mLastAlpha = dRound;
            this.mLastBeta = dRound2;
            this.mLastGamma = d4;
            try {
                if (LogProxy.sEnableLog) {
                    Locale locale = Locale.getDefault();
                    Object[] objArr = new Object[6];
                    objArr[0] = Double.valueOf(dRound);
                    objArr[c] = Double.valueOf(dRound2);
                    objArr[2] = Double.valueOf(d4);
                    objArr[3] = Double.valueOf(d5);
                    objArr[4] = Double.valueOf(d6);
                    objArr[5] = Double.valueOf(d7);
                    LogProxy.m1874d(String.format(locale, "[OrientationHandler] orientation changed. (alpha:%f,beta:%f,gamma:%f,x:%f,y:%f,z:%f)", objArr));
                }
                JSMath.applyOrientationValuesToScope(this.mScope, dRound, dRound2, d4, this.mStartAlpha, this.mStartBeta, this.mStartGamma, d5, d6, d7);
                if (evaluateExitExpression(this.mExitExpressionPair, this.mScope)) {
                    return;
                }
                consumeExpression(this.mExpressionHoldersMap, this.mScope, Constant.PROTOCOL_WEB_VIEW_ORIENTATION);
            } catch (Exception e) {
                LogProxy.m1876e("runtime error", e);
            }
        }
    }

    public final boolean calculate2D(double d, double d2, double d3) {
        if (this.mEvaluatorX != null && this.mEvaluatorY != null) {
            this.mRecordsAlpha.add(Double.valueOf(d));
            if (this.mRecordsAlpha.size() > 5) {
                this.mRecordsAlpha.removeFirst();
            }
            formatRecords(this.mRecordsAlpha, 360);
            LinkedList<Double> linkedList = this.mRecordsAlpha;
            double dDoubleValue = (linkedList.get(linkedList.size() - 1).doubleValue() - this.mStartAlpha) % 360.0d;
            Quaternion quaternionCalculate = this.mEvaluatorX.calculate(d, d2, d3, dDoubleValue);
            Quaternion quaternionCalculate2 = this.mEvaluatorY.calculate(d, d2, d3, dDoubleValue);
            this.mVectorX.set(0.0d, 0.0d, 1.0d);
            this.mVectorX.applyQuaternion(quaternionCalculate);
            this.mVectorY.set(0.0d, 1.0d, 1.0d);
            this.mVectorY.applyQuaternion(quaternionCalculate2);
            double degrees = Math.toDegrees(Math.acos(this.mVectorX.f4357x)) - 90.0d;
            double degrees2 = Math.toDegrees(Math.acos(this.mVectorY.f4358y)) - 90.0d;
            if (Double.isNaN(degrees) || Double.isNaN(degrees2) || Double.isInfinite(degrees) || Double.isInfinite(degrees2)) {
                return false;
            }
            double dRound = Math.round(degrees);
            double dRound2 = Math.round(degrees2);
            ValueHolder valueHolder = this.mValueHolder;
            valueHolder.f4341x = dRound;
            valueHolder.f4342y = dRound2;
        }
        return true;
    }

    public final boolean calculate3D(double d, double d2, double d3) {
        if (this.mEvaluator3D != null) {
            this.mRecordsAlpha.add(Double.valueOf(d));
            if (this.mRecordsAlpha.size() > 5) {
                this.mRecordsAlpha.removeFirst();
            }
            formatRecords(this.mRecordsAlpha, 360);
            LinkedList<Double> linkedList = this.mRecordsAlpha;
            Quaternion quaternionCalculate = this.mEvaluator3D.calculate(d, d2, d3, (linkedList.get(linkedList.size() - 1).doubleValue() - this.mStartAlpha) % 360.0d);
            if (Double.isNaN(quaternionCalculate.f4350x) || Double.isNaN(quaternionCalculate.f4351y) || Double.isNaN(quaternionCalculate.f4352z) || Double.isInfinite(quaternionCalculate.f4350x) || Double.isInfinite(quaternionCalculate.f4351y) || Double.isInfinite(quaternionCalculate.f4352z)) {
                return false;
            }
            ValueHolder valueHolder = this.mValueHolder;
            valueHolder.f4341x = quaternionCalculate.f4350x;
            valueHolder.f4342y = quaternionCalculate.f4351y;
            valueHolder.f4343z = quaternionCalculate.f4352z;
        }
        return true;
    }

    public final void formatRecords(List<Double> list, int i) {
        int size = list.size();
        if (size > 1) {
            for (int i2 = 1; i2 < size; i2++) {
                int i3 = i2 - 1;
                if (list.get(i3) != null && list.get(i2) != null) {
                    if (list.get(i2).doubleValue() - list.get(i3).doubleValue() < (-i) / 2) {
                        double d = i;
                        list.set(i2, Double.valueOf(list.get(i2).doubleValue() + ((Math.floor(list.get(i3).doubleValue() / d) + 1.0d) * d)));
                    }
                    if (list.get(i2).doubleValue() - list.get(i3).doubleValue() > i / 2) {
                        list.set(i2, Double.valueOf(list.get(i2).doubleValue() - ((double) i)));
                    }
                }
            }
        }
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public void onExit(@NonNull Map<String, Object> map) {
        fireEventByState("exit", ((Double) map.get("alpha")).doubleValue(), ((Double) map.get(BizErrorBuilder._TARGET)).doubleValue(), ((Double) map.get("gamma")).doubleValue(), new Object[0]);
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public void onUserIntercept(String str, @NonNull Map<String, Object> map) {
        fireEventByState("interceptor", ((Double) map.get("alpha")).doubleValue(), ((Double) map.get(BizErrorBuilder._TARGET)).doubleValue(), ((Double) map.get("gamma")).doubleValue(), Collections.singletonMap("interceptor", str));
    }

    public final void fireEventByState(String str, double d, double d2, double d3, Object... objArr) {
        if (this.mCallback != null) {
            HashMap map = new HashMap();
            map.put("state", str);
            map.put("alpha", Double.valueOf(d));
            map.put(BizErrorBuilder._TARGET, Double.valueOf(d2));
            map.put("gamma", Double.valueOf(d3));
            map.put("token", this.mToken);
            if (objArr != null && objArr.length > 0) {
                Object obj = objArr[0];
                if (obj instanceof Map) {
                    map.putAll((Map) obj);
                }
            }
            this.mCallback.callback(map);
            LogProxy.m1874d(">>>>>>>>>>>fire event:(" + str + SymbolExpUtil.SYMBOL_COMMA + d + SymbolExpUtil.SYMBOL_COMMA + d2 + SymbolExpUtil.SYMBOL_COMMA + d3 + ")");
        }
    }

    public static class ValueHolder {

        /* JADX INFO: renamed from: x */
        public double f4341x;

        /* JADX INFO: renamed from: y */
        public double f4342y;

        /* JADX INFO: renamed from: z */
        public double f4343z;

        public ValueHolder(double d, double d2, double d3) {
            this.f4341x = d;
            this.f4342y = d2;
            this.f4343z = d3;
        }
    }
}
