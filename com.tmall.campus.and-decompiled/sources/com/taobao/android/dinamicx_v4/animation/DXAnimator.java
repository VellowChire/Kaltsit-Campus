package com.taobao.android.dinamicx_v4.animation;

import android.os.Looper;
import android.view.Choreographer;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx_v4.animation.IDXAnimation;
import com.taobao.android.dinamicx_v4.animation.util.DXAnimationSpecFactory;
import com.taobao.android.dinamicx_v4.animation.util.DXAnimationUtil;
import com.taobao.android.dinamicx_v4.responsive.impl.PropertyInfo;
import com.taobao.android.dxv4common.constant.DXRelevanceAnimationType;
import com.taobao.android.dxv4common.model.responsive.IDXStateProtocol;
import com.taobao.android.dxv4common.util.DXNodeParserUtil;
import com.taobao.android.dxv4common.v4protocol.IDXExpressionEngine;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DXAnimator implements Runnable, IDXAnimation.OnAnimationListener, IDXAnimation.TargetValueTransformer {
    private IDXAnimation mAnimation;
    private final int mAnimationSpecExprIndex;
    private IDXStateProtocol mAnimationState;

    @NonNull
    private final Class<?> mAnimatorType;

    @DXRelevanceAnimationType
    private byte mChangeFlag = -1;
    private Choreographer mChoreographer;
    private FrameCallback mFrameCallback;
    private WeakReference<DXWidgetNode> mRoot;
    private final int mTargetValueExprIndex;

    public DXAnimator(byte b, int i, int i2) {
        this.mTargetValueExprIndex = i;
        this.mAnimationSpecExprIndex = i2;
        if (b == 0 || b == 1) {
            this.mAnimatorType = Float.class;
        } else {
            this.mAnimatorType = Object.class;
        }
    }

    public void upgrade(@NonNull DXWidgetNode dXWidgetNode, @NonNull IDXStateProtocol iDXStateProtocol) {
        this.mRoot = new WeakReference<>(dXWidgetNode);
        this.mAnimationState = iDXStateProtocol;
    }

    public void markNeedRestart(@DXRelevanceAnimationType final byte b) {
        if (this.mChangeFlag >= 0) {
            return;
        }
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            DXRunnableManager.runOnUIThreadAtFrontOfQueue(new Runnable() { // from class: com.taobao.android.dinamicx_v4.animation.DXAnimator.1
                @Override // java.lang.Runnable
                public void run() {
                    DXAnimator.this.markNeedRestart(b);
                }
            });
            return;
        }
        if (this.mAnimation == null) {
            b = 0;
        }
        this.mChangeFlag = b;
        if (this.mChoreographer == null) {
            this.mChoreographer = Choreographer.getInstance();
        }
        if (this.mFrameCallback == null) {
            this.mFrameCallback = new FrameCallback();
        }
        this.mChoreographer.postFrameCallback(this.mFrameCallback);
    }

    public DXWidgetNode getRoot() {
        WeakReference<DXWidgetNode> weakReference = this.mRoot;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Nullable
    public List<DXAnimationTarget> createAnimationTargets() {
        IDXStateProtocol iDXStateProtocol = this.mAnimationState;
        ArrayList arrayList = null;
        if (iDXStateProtocol == null) {
            return null;
        }
        List<PropertyInfo> listPropertyList = iDXStateProtocol.propertyList();
        if (listPropertyList != null && !listPropertyList.isEmpty()) {
            arrayList = new ArrayList();
            for (PropertyInfo propertyInfo : listPropertyList) {
                WeakReference<DXWidgetNode> node = propertyInfo.getNode();
                Collection<String> propertyNames = propertyInfo.getPropertyNames();
                if (node != null && propertyNames != null && !propertyNames.isEmpty()) {
                    arrayList.add(new DXAnimationTarget(node, new ArrayList(propertyNames)));
                }
            }
        }
        return arrayList;
    }

    public IDXAnimation createAnimation(@NonNull IDXAnimationSpec iDXAnimationSpec) {
        IDXAnimation iDXAnimationCreateAnimation = iDXAnimationSpec.createAnimation();
        iDXAnimationCreateAnimation.setOnAnimationListener(this);
        iDXAnimationCreateAnimation.setTargetValueTransformer(this);
        return iDXAnimationCreateAnimation;
    }

    public void restart(@Nullable Object obj, @Nullable IDXAnimationSpec iDXAnimationSpec) {
        boolean z = (obj == null || obj.equals(this.mAnimation.getTargetValue())) ? false : true;
        if (iDXAnimationSpec != null && !iDXAnimationSpec.equals(this.mAnimation.getAnimationSpec())) {
            this.mAnimation = createAnimation(iDXAnimationSpec);
        } else if (!z) {
            return;
        }
        List<DXAnimationTarget> listCreateAnimationTargets = createAnimationTargets();
        if (listCreateAnimationTargets == null || listCreateAnimationTargets.isEmpty()) {
            return;
        }
        if (obj != null) {
            this.mAnimation.setTargetValue(obj);
        }
        this.mAnimation.setTargets(listCreateAnimationTargets);
        this.mAnimation.start();
    }

    @Override // java.lang.Runnable
    public void run() {
        DXWidgetNode root;
        Object value;
        if (this.mChangeFlag >= 0 && (root = getRoot()) != null) {
            byte b = this.mChangeFlag;
            IDXAnimationSpec iDXAnimationSpecCreate = null;
            if (b == 1 || b == 0) {
                IDXExpressionEngine.EngineResult engineResultExeExprWithIndex = DXNodeParserUtil.exeExprWithIndex(root, this.mTargetValueExprIndex);
                if (engineResultExeExprWithIndex == null || !engineResultExeExprWithIndex.success) {
                    return;
                }
                if (this.mAnimatorType == Float.class) {
                    value = Float.valueOf(engineResultExeExprWithIndex.result.convertToFloat());
                } else {
                    value = engineResultExeExprWithIndex.result.getValue();
                }
            } else {
                value = null;
            }
            byte b2 = this.mChangeFlag;
            if (b2 == 2 || b2 == 0) {
                int i = this.mAnimationSpecExprIndex;
                if (i < 0) {
                    iDXAnimationSpecCreate = DXAnimationSpecFactory.create(null, this.mAnimatorType);
                } else {
                    IDXExpressionEngine.EngineResult engineResultExeExprWithIndex2 = DXNodeParserUtil.exeExprWithIndex(root, i);
                    if (engineResultExeExprWithIndex2 == null || !engineResultExeExprWithIndex2.success || !engineResultExeExprWithIndex2.result.isMap()) {
                        return;
                    } else {
                        iDXAnimationSpecCreate = DXAnimationSpecFactory.create(engineResultExeExprWithIndex2.result.getMap(), this.mAnimatorType);
                    }
                }
            }
            if (this.mAnimation == null) {
                if (value == null || iDXAnimationSpecCreate == null) {
                    return;
                } else {
                    this.mAnimation = createAnimation(iDXAnimationSpecCreate);
                }
            }
            restart(value, iDXAnimationSpecCreate);
            this.mChangeFlag = (byte) -1;
        }
    }

    @Override // com.taobao.android.dinamicx_v4.animation.IDXAnimation.OnAnimationListener
    public void onSingleTargetAnimationStart(@NonNull DXAnimatedValue dXAnimatedValue) {
        DXAnimationUtil.changeWidgetNodeAnimationFlag(dXAnimatedValue, false);
    }

    @Override // com.taobao.android.dinamicx_v4.animation.IDXAnimation.OnAnimationListener
    public void onSingleTargetAnimationEnd(@NonNull DXAnimatedValue dXAnimatedValue, boolean z) {
        IDXAnimation iDXAnimation;
        if (z) {
            return;
        }
        DXAnimationUtil.changeWidgetNodeAnimationFlag(dXAnimatedValue, true);
        IDXStateProtocol iDXStateProtocol = this.mAnimationState;
        if (iDXStateProtocol == null || (iDXAnimation = this.mAnimation) == null) {
            return;
        }
        iDXStateProtocol.setState(iDXAnimation.getTargetValue());
    }

    @Override // com.taobao.android.dinamicx_v4.animation.IDXAnimation.TargetValueTransformer
    @NonNull
    public Object transformPropertyTargetValue(@NonNull String str, @NonNull View view, @NonNull Object obj) {
        return DXAnimationUtil.transformPropertyTargetValue(str, view, obj);
    }

    @RequiresApi(api = 16)
    public class FrameCallback implements Choreographer.FrameCallback {
        public FrameCallback() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j) {
            DXAnimator.this.run();
        }
    }
}
