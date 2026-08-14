package com.taobao.android.dinamicx_v4.animation.impl;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import com.taobao.android.dinamicx_v4.animation.DXAnimatedValue;
import com.taobao.android.dinamicx_v4.animation.DXAnimationTarget;
import com.taobao.android.dinamicx_v4.animation.DXBaseAnimation;
import com.taobao.android.dinamicx_v4.animation.IDXAnimation;
import com.taobao.android.dinamicx_v4.animation.spec.DXTweenSpec;
import com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DXTweenAnimation<T> extends DXBaseAnimation<T> {
    private AnimatorSet mAnimatorSet;
    private boolean mCancelByRestart;
    private Set<WeakReference<ViewPropertyAnimator>> mRTAnimatorRefs;

    public ViewPropertyAnimator animateProperty(@NonNull View view, @NonNull String str, @NonNull T t) {
        return null;
    }

    public abstract Property<View, T> getPropertyByName(@NonNull String str);

    public abstract ViewPropertyAnimator onAnimateProperty(@NonNull View view, @NonNull String str, @NonNull T t);

    public abstract PropertyValuesHolder onCreateValuesHolder(@NonNull String str, @NonNull T t, @NonNull T t2);

    public DXTweenAnimation(@NonNull DXTweenSpec<T> dXTweenSpec) {
        super(dXTweenSpec);
        this.mCancelByRestart = false;
    }

    @Override // com.taobao.android.dinamicx_v4.animation.IDXAnimation
    public void cancel() {
        cancelCommonAnimation();
        cancelRTAnimation();
    }

    @Override // com.taobao.android.dinamicx_v4.animation.IDXAnimation
    public void start() {
        T targetValue;
        List<String> properties;
        T currentValue;
        PropertyValuesHolder propertyValuesHolderOnCreateValuesHolder;
        this.mCancelByRestart = true;
        cancelCommonAnimation();
        this.mCancelByRestart = false;
        List<DXAnimationTarget> targets = getTargets();
        if (targets == null || (targetValue = getTargetValue()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet<ViewPropertyAnimator> hashSet = new HashSet();
        for (DXAnimationTarget dXAnimationTarget : targets) {
            View target = dXAnimationTarget.getTarget();
            if (target != null && (properties = dXAnimationTarget.getProperties()) != null && !properties.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                ViewPropertyAnimator viewPropertyAnimator = null;
                int i = 0;
                while (i < properties.size()) {
                    String str = properties.get(i);
                    IDXAnimation.TargetValueTransformer<T> targetValueTransformer = this.mTargetValueTransformer;
                    T tTransformPropertyTargetValue = targetValueTransformer != null ? targetValueTransformer.transformPropertyTargetValue(str, target, targetValue) : targetValue;
                    ViewPropertyAnimator viewPropertyAnimatorAnimateProperty = animateProperty(target, str, tTransformPropertyTargetValue);
                    if (viewPropertyAnimatorAnimateProperty == null && (currentValue = getCurrentValue(target, str)) != null && (propertyValuesHolderOnCreateValuesHolder = onCreateValuesHolder(str, currentValue, tTransformPropertyTargetValue)) != null) {
                        arrayList2.add(propertyValuesHolderOnCreateValuesHolder);
                    }
                    i++;
                    viewPropertyAnimator = viewPropertyAnimatorAnimateProperty;
                }
                if (viewPropertyAnimator != null) {
                    hashSet.add(viewPropertyAnimator);
                    viewPropertyAnimator.setDuration(r9.durationMillis).setStartDelay(r9.delayMillis).setInterpolator(((DXTweenSpec) getAnimationSpec()).interpolator).withStartAction(new ViewPropertyAnimatorStartAction(target, properties)).withEndAction(new ViewPropertyAnimatorEndAction(target, properties));
                }
                if (!arrayList2.isEmpty()) {
                    ObjectAnimator objectAnimator = new ObjectAnimator();
                    DXTweenSpec dXTweenSpec = (DXTweenSpec) getAnimationSpec();
                    objectAnimator.setTarget(target);
                    objectAnimator.setValues((PropertyValuesHolder[]) arrayList2.toArray(new PropertyValuesHolder[0]));
                    int i2 = dXTweenSpec.iterations;
                    objectAnimator.setRepeatCount(i2 != -1 ? Math.max(0, i2 - 1) : -1);
                    objectAnimator.setRepeatMode(dXTweenSpec.repeatMode);
                    if (this.mOnAnimationListener != null) {
                        objectAnimator.addListener(new CommonAnimatorListener(target));
                    }
                    arrayList.add(objectAnimator);
                }
            }
        }
        if (!arrayList.isEmpty()) {
            this.mAnimatorSet = new AnimatorSet();
            DXTweenSpec dXTweenSpec2 = (DXTweenSpec) getAnimationSpec();
            this.mAnimatorSet.setDuration(dXTweenSpec2.durationMillis);
            this.mAnimatorSet.setStartDelay(dXTweenSpec2.delayMillis);
            this.mAnimatorSet.setInterpolator(dXTweenSpec2.interpolator);
            this.mAnimatorSet.playTogether(arrayList);
            this.mAnimatorSet.start();
        }
        if (hashSet.isEmpty()) {
            return;
        }
        this.mRTAnimatorRefs = new HashSet();
        for (ViewPropertyAnimator viewPropertyAnimator2 : hashSet) {
            this.mRTAnimatorRefs.add(new WeakReference<>(viewPropertyAnimator2));
            viewPropertyAnimator2.start();
        }
    }

    public void cancelCommonAnimation() {
        AnimatorSet animatorSet = this.mAnimatorSet;
        if (animatorSet == null) {
            return;
        }
        animatorSet.cancel();
        this.mAnimatorSet = null;
    }

    public void cancelRTAnimation() {
        Set<WeakReference<ViewPropertyAnimator>> set = this.mRTAnimatorRefs;
        if (set == null) {
            return;
        }
        Iterator<WeakReference<ViewPropertyAnimator>> it = set.iterator();
        while (it.hasNext()) {
            ViewPropertyAnimator viewPropertyAnimator = it.next().get();
            if (viewPropertyAnimator != null) {
                viewPropertyAnimator.cancel();
            }
        }
        this.mRTAnimatorRefs = null;
    }

    public T getCurrentValue(@NonNull View view, @NonNull String str) {
        Property<View, T> propertyByName = getPropertyByName(str);
        if (propertyByName == null) {
            return null;
        }
        return propertyByName.get(view);
    }

    public DXAnimatedValue<T> getAnimatedValue(@NonNull View view, @NonNull ValueAnimator valueAnimator) {
        PropertyValuesHolder[] values = valueAnimator.getValues();
        if (values == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (PropertyValuesHolder propertyValuesHolder : values) {
            Property<View, T> propertyByName = getPropertyByName(propertyValuesHolder.getPropertyName());
            if (propertyByName != null) {
                arrayList.add(new Pair(propertyValuesHolder.getPropertyName(), propertyByName.get(view)));
            }
        }
        return new DXAnimatedValue<>(view, arrayList);
    }

    public DXAnimatedValue<T> getAnimatedValueByProperties(@NonNull View view, @NonNull Collection<String> collection) {
        ArrayList arrayList = new ArrayList();
        for (String str : collection) {
            Property<View, T> propertyByName = getPropertyByName(str);
            if (propertyByName != null) {
                arrayList.add(new Pair(str, propertyByName.get(view)));
            }
        }
        return new DXAnimatedValue<>(view, arrayList);
    }

    public class CommonAnimatorListener extends AnimatorListenerAdapter {
        final WeakReference<View> targetRef;

        public CommonAnimatorListener(View view) {
            this.targetRef = new WeakReference<>(view);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            DXAnimatedValue<T> animatedValueByAnimator = getAnimatedValueByAnimator(this.targetRef, animator);
            if (animatedValueByAnimator == null) {
                return;
            }
            ((DXBaseAnimation) DXTweenAnimation.this).mOnAnimationListener.onSingleTargetAnimationStart(animatedValueByAnimator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            DXAnimatedValue<T> animatedValueByAnimator = getAnimatedValueByAnimator(this.targetRef, animator);
            if (animatedValueByAnimator == null) {
                return;
            }
            ((DXBaseAnimation) DXTweenAnimation.this).mOnAnimationListener.onSingleTargetAnimationEnd(animatedValueByAnimator, DXTweenAnimation.this.mCancelByRestart);
        }

        public DXAnimatedValue<T> getAnimatedValueByAnimator(@NonNull WeakReference<View> weakReference, @NonNull Animator animator) {
            View view = weakReference.get();
            if (view == null || !(animator instanceof ValueAnimator) || ((DXBaseAnimation) DXTweenAnimation.this).mOnAnimationListener == null) {
                return null;
            }
            return DXTweenAnimation.this.getAnimatedValue(view, (ValueAnimator) animator);
        }
    }

    public abstract class ViewPropertyAnimatorAction implements Runnable {

        @NonNull
        final List<String> properties;
        final WeakReference<View> targetRef;

        public abstract void onAction(@NonNull View view);

        public ViewPropertyAnimatorAction(@NonNull View view, @NonNull List<String> list) {
            this.targetRef = new WeakReference<>(view);
            this.properties = list;
        }

        @Override // java.lang.Runnable
        public void run() {
            View view = this.targetRef.get();
            if (((DXBaseAnimation) DXTweenAnimation.this).mOnAnimationListener == null || view == null) {
                return;
            }
            onAction(view);
        }
    }

    public class ViewPropertyAnimatorStartAction extends DXTweenAnimation<T>.ViewPropertyAnimatorAction {
        public ViewPropertyAnimatorStartAction(@NonNull View view, @NonNull List<String> list) {
            super(view, list);
        }

        @Override // com.taobao.android.dinamicx_v4.animation.impl.DXTweenAnimation.ViewPropertyAnimatorAction
        public void onAction(@NonNull View view) {
            ((DXBaseAnimation) DXTweenAnimation.this).mOnAnimationListener.onSingleTargetAnimationStart(DXTweenAnimation.this.getAnimatedValueByProperties(view, this.properties));
        }
    }

    public class ViewPropertyAnimatorEndAction extends DXTweenAnimation<T>.ViewPropertyAnimatorAction {
        public ViewPropertyAnimatorEndAction(@NonNull View view, @NonNull List<String> list) {
            super(view, list);
        }

        @Override // com.taobao.android.dinamicx_v4.animation.impl.DXTweenAnimation.ViewPropertyAnimatorAction
        public void onAction(@NonNull View view) {
            ((DXBaseAnimation) DXTweenAnimation.this).mOnAnimationListener.onSingleTargetAnimationEnd(DXTweenAnimation.this.getAnimatedValueByProperties(view, this.properties), false);
        }
    }

    public static class DXFloatTweenAnimation extends DXTweenAnimation<Float> {
        public DXFloatTweenAnimation(@NonNull DXTweenSpec<Float> dXTweenSpec) {
            super(dXTweenSpec);
        }

        @Override // com.taobao.android.dinamicx_v4.animation.impl.DXTweenAnimation
        public PropertyValuesHolder onCreateValuesHolder(@NonNull String str, @NonNull Float f, @NonNull Float f2) {
            Property<View, Float> propertyByName = getPropertyByName(str);
            if (propertyByName != null) {
                return PropertyValuesHolder.ofFloat(propertyByName, f.floatValue(), f2.floatValue());
            }
            return null;
        }

        @Override // com.taobao.android.dinamicx_v4.animation.impl.DXTweenAnimation
        public Property<View, Float> getPropertyByName(@NonNull String str) {
            DXAnimationProperty dXAnimationProperty = DXAnimationProperty.get(str, Float.class);
            if (dXAnimationProperty == null) {
                return null;
            }
            return dXAnimationProperty.property;
        }

        @Override // com.taobao.android.dinamicx_v4.animation.impl.DXTweenAnimation
        public ViewPropertyAnimator onAnimateProperty(@NonNull View view, @NonNull String str, @NonNull Float f) {
            DXAnimationProperty dXAnimationProperty = DXAnimationProperty.get(str, Float.class);
            if (dXAnimationProperty == null) {
                return null;
            }
            return dXAnimationProperty.animateProperty(view, f);
        }
    }
}
