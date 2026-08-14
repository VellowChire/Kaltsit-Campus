package com.alibaba.android.bindingx.core.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import androidx.annotation.NonNull;
import com.alibaba.android.bindingx.core.LogProxy;
import com.alibaba.android.bindingx.core.PlatformManager;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes2.dex */
public class BindingXPinchHandler extends AbstractEventHandler implements View.OnTouchListener, ScaleGestureDetector.OnScaleGestureListener {
    public double mAbsoluteScaleFactor;
    public boolean mInProgress;
    public int[] mPointerIds;
    public ScaleGestureDetector mScaleGestureDetector;

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return true;
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public void onStart(@NonNull String str, @NonNull String str2) {
    }

    public BindingXPinchHandler(Context context, PlatformManager platformManager, Object... objArr) {
        super(context, platformManager, objArr);
        this.mPointerIds = new int[2];
        this.mAbsoluteScaleFactor = 1.0d;
        this.mScaleGestureDetector = new ScaleGestureDetector(context, this, new Handler(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper()));
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public void onExit(@NonNull Map<String, Object> map) {
        fireEventByState("exit", ((Double) map.get("s")).doubleValue(), new Object[0]);
    }

    @Override // com.alibaba.android.bindingx.core.internal.AbstractEventHandler
    public void onUserIntercept(String str, @NonNull Map<String, Object> map) {
        fireEventByState("interceptor", ((Double) map.get("s")).doubleValue(), Collections.singletonMap("interceptor", str));
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public boolean onCreate(@NonNull String str, @NonNull String str2) {
        View viewFindViewBy = this.mPlatformManager.getViewFinder().findViewBy(str, TextUtils.isEmpty(this.mAnchorInstanceId) ? this.mInstanceId : this.mAnchorInstanceId);
        if (viewFindViewBy == null) {
            LogProxy.m1875e("[BindingXPinchHandler] onCreate failed. sourceView not found:" + str);
            return false;
        }
        viewFindViewBy.setOnTouchListener(this);
        LogProxy.m1874d("[BindingXPinchHandler] onCreate success. {source:" + str + ",type:" + str2 + C3781i.f5608d);
        return true;
    }

    @Override // com.alibaba.android.bindingx.core.IEventHandler
    public boolean onDisable(@NonNull String str, @NonNull String str2) {
        View viewFindViewBy = this.mPlatformManager.getViewFinder().findViewBy(str, TextUtils.isEmpty(this.mAnchorInstanceId) ? this.mInstanceId : this.mAnchorInstanceId);
        LogProxy.m1874d("remove touch listener success.[" + str + SymbolExpUtil.SYMBOL_COMMA + str2 + "]");
        if (viewFindViewBy == null) {
            return false;
        }
        viewFindViewBy.setOnTouchListener(null);
        return true;
    }

    private void fireEventByState(String str, double d, Object... objArr) {
        if (this.mCallback != null) {
            HashMap map = new HashMap();
            map.put("state", str);
            map.put("scale", Double.valueOf(d));
            map.put("token", this.mToken);
            if (objArr != null && objArr.length > 0) {
                Object obj = objArr[0];
                if (obj instanceof Map) {
                    map.putAll((Map) obj);
                }
            }
            this.mCallback.callback(map);
            LogProxy.m1874d(">>>>>>>>>>>fire event:(" + str + SymbolExpUtil.SYMBOL_COMMA + d + ")");
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mInProgress = false;
            this.mPointerIds[0] = motionEvent.getPointerId(motionEvent.getActionIndex());
            this.mPointerIds[1] = -1;
        } else if (actionMasked == 1) {
            pinchEnd();
        } else if (actionMasked == 5) {
            if (!this.mInProgress) {
                this.mPointerIds[1] = motionEvent.getPointerId(motionEvent.getActionIndex());
                this.mInProgress = true;
                pinchStart();
            }
        } else if (actionMasked == 6 && this.mInProgress) {
            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
            int[] iArr = this.mPointerIds;
            if (pointerId == iArr[0] || pointerId == iArr[1]) {
                pinchEnd();
            }
        }
        return this.mScaleGestureDetector.onTouchEvent(motionEvent);
    }

    public final void pinchStart() {
        LogProxy.m1874d("[PinchHandler] pinch gesture begin");
        fireEventByState("start", 1.0d, new Object[0]);
    }

    public final void pinchEnd() {
        if (this.mInProgress) {
            LogProxy.m1874d("[PinchHandler] pinch gesture end");
            fireEventByState("end", this.mAbsoluteScaleFactor, new Object[0]);
            this.mInProgress = false;
            int[] iArr = this.mPointerIds;
            iArr[0] = -1;
            iArr[1] = -1;
            this.mAbsoluteScaleFactor = 1.0d;
        }
    }

    @Override // android.view.ScaleGestureDetector.OnScaleGestureListener
    public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        if (!Float.isNaN(scaleFactor) && !Float.isInfinite(scaleFactor)) {
            this.mAbsoluteScaleFactor *= (double) scaleFactor;
            try {
                if (LogProxy.sEnableLog) {
                    LogProxy.m1874d(String.format(Locale.getDefault(), "[PinchHandler] current scale factor: %f", Double.valueOf(this.mAbsoluteScaleFactor)));
                }
                JSMath.applyScaleFactorToScope(this.mScope, this.mAbsoluteScaleFactor);
                if (!evaluateExitExpression(this.mExitExpressionPair, this.mScope)) {
                    consumeExpression(this.mExpressionHoldersMap, this.mScope, "pinch");
                }
            } catch (Exception e) {
                LogProxy.m1876e("runtime error", e);
            }
        }
        return true;
    }
}
