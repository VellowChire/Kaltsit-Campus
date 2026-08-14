package com.taobao.android.abilitykit.ability.pop.presenter;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import com.alibaba.ability.utils.LoggingUtils;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.ability.pop.model.AKPopConfig;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.ability.pop.presenter.IAKPopPresenter;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.abilitykit.utils.AppMonitorUtils;
import com.taobao.android.abilitykit.utils.OrangeUtil;
import com.taobao.android.megautils.KeyHooker;
import com.taobao.android.megautils.ScreenUtil;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AKPopViewPresenter.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class AKPopViewPresenter<PARAMS extends AKPopParams, CONTEXT extends AKUIAbilityRuntimeContext> extends AKBasePopPresenter<PARAMS, CONTEXT> {

    @Nullable
    private View mContainerView;
    private boolean mDismissed;

    @Nullable
    private KeyHooker mHooker;

    @Nullable
    public final View getMContainerView() {
        return this.mContainerView;
    }

    public final void setMContainerView(@Nullable View view) {
        this.mContainerView = view;
    }

    @Nullable
    public final KeyHooker getMHooker() {
        return this.mHooker;
    }

    public final void setMHooker(@Nullable KeyHooker keyHooker) {
        this.mHooker = keyHooker;
    }

    public final boolean getMDismissed() {
        return this.mDismissed;
    }

    public final void setMDismissed(boolean z) {
        this.mDismissed = z;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.presenter.AKBasePopPresenter
    public boolean doShow(@NotNull final PARAMS params, @NotNull final View container, @Nullable View view, @Nullable View view2, @NotNull final IAKPopPresenter.IAkPopDismissListener listener) {
        Window window;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.mDismissed) {
            return false;
        }
        WeakReference<Context> mContextRef = getMContextRef();
        Context context = mContextRef != null ? mContextRef.get() : null;
        LoggingUtils loggingUtils = LoggingUtils.INSTANCE;
        StringBuilder sb = new StringBuilder();
        sb.append("doShowPresenter ctx : ");
        sb.append(context != null ? context.getClass().getName() : null);
        loggingUtils.logE(AKConst.STD_POP_TAG, sb.toString());
        boolean z = context instanceof Activity;
        if (!z) {
            IAKPopRender<PARAMS, CONTEXT> mRender = getMRender();
            AppMonitorUtils.alarmStdPopFail(new AKBaseAbilityData(mRender != null ? mRender.getClass().getSimpleName() : "", params.getParams()), new AKAbilityError(90001, "Ctx Not Activity"));
        }
        if (!z) {
            context = null;
        }
        Activity activity = (Activity) context;
        if (activity == null) {
            return false;
        }
        this.mContainerView = container;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        float f = 0;
        if (params.popConfig.getTopMargin() > f) {
            marginLayoutParams.topMargin = ScreenUtil.dip2px(activity, params.popConfig.getTopMargin());
        }
        if (params.popConfig.getBottomMargin() > f) {
            marginLayoutParams.bottomMargin = ScreenUtil.dip2px(activity, params.popConfig.getBottomMargin());
        }
        if (params.popConfig.getLeftMargin() > f) {
            marginLayoutParams.leftMargin = ScreenUtil.dip2px(activity, params.popConfig.getLeftMargin());
        }
        if (params.popConfig.getRightMargin() > f) {
            marginLayoutParams.rightMargin = ScreenUtil.dip2px(activity, params.popConfig.getRightMargin());
        }
        if (Intrinsics.areEqual(params.popConfig.getAttachMode(), "activity")) {
            activity.setContentView(container, marginLayoutParams);
        } else if (params.popConfig.getPopContainerId() != -1) {
            View viewFindViewById = activity.findViewById(params.popConfig.getPopContainerId());
            ViewGroup viewGroup = (ViewGroup) (viewFindViewById instanceof ViewGroup ? viewFindViewById : null);
            if (viewGroup != null) {
                viewGroup.addView(container, marginLayoutParams);
            } else {
                loggingUtils.logE(AKConst.STD_POP_TAG, "can't findViewById : " + params.popConfig.getPopContainerId());
            }
        } else {
            activity.addContentView(container, marginLayoutParams);
        }
        if (!params.popConfig.getDroidShouldHandleBack()) {
            return true;
        }
        if (activity.getParent() == null || OrangeUtil.useCurrentActWindow()) {
            window = activity.getWindow();
        } else {
            Activity parent = activity.getParent();
            Intrinsics.checkNotNullExpressionValue(parent, "activity.parent");
            window = parent.getWindow();
        }
        Intrinsics.checkNotNullExpressionValue(window, "window");
        KeyHooker keyHooker = new KeyHooker(window, new KeyHooker.IKeyListener() { // from class: com.taobao.android.abilitykit.ability.pop.presenter.AKPopViewPresenter$doShow$$inlined$let$lambda$1
            private boolean isDown;

            @Override // com.taobao.android.megautils.KeyHooker.IKeyListener
            public boolean dispatchKeyEvent(@NotNull KeyEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (e.getKeyCode() != 4) {
                    return false;
                }
                if (OrangeUtil.isFixPopBack()) {
                    if (this.isDown && e.getAction() == 1) {
                        if (params.popConfig.getDroidBlockHandleBack()) {
                            listener.onBlockBackDismissed(null);
                            return true;
                        }
                        this.this$0.dismiss(null, true);
                        return true;
                    }
                    if (e.getAction() != 0) {
                        return true;
                    }
                    this.isDown = true;
                    return true;
                }
                if (e.getAction() != 1) {
                    return true;
                }
                if (params.popConfig.getDroidBlockHandleBack()) {
                    listener.onBlockBackDismissed(null);
                    return true;
                }
                this.this$0.dismiss(null, true);
                return true;
            }
        });
        keyHooker.startListening();
        Unit unit = Unit.INSTANCE;
        this.mHooker = keyHooker;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    @Override // com.taobao.android.abilitykit.ability.pop.presenter.AKBasePopPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void doDismiss() {
        AKPopConfig aKPopConfig;
        IAKPopRender<PARAMS, CONTEXT> mRender;
        if (this.mDismissed) {
            return;
        }
        if (OrangeUtil.enableCbCloseWhenRmPop() && (mRender = getMRender()) != null) {
            mRender.onLifecycleCallback(IAKPopRender.LifecycleType.BEFORE_CLOSE, null);
        }
        View view = this.mContainerView;
        if (view != null) {
            PARAMS mParams = getMParams();
            if (mParams == null || !mParams.useActivityGroup) {
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = (ViewGroup) (parent instanceof ViewGroup ? parent : null);
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
            } else {
                PARAMS mParams2 = getMParams();
                if (!Intrinsics.areEqual((mParams2 == null || (aKPopConfig = mParams2.popConfig) == null) ? null : aKPopConfig.getDrawerMode(), AKPopParams.PAD_FULL_SCREEN_DRAWER)) {
                }
            }
        }
        KeyHooker keyHooker = this.mHooker;
        if (keyHooker != null) {
            keyHooker.stop();
        }
        this.mDismissed = true;
        onDismissed();
    }
}
