package com.taobao.android.stdpop;

import android.app.Activity;
import android.app.LocalActivityManager;
import android.content.ActivityNotFoundException;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.android.abilitykit.AKAbilityError;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKBaseAbilityData;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.ability.pop.IGestureState;
import com.taobao.android.abilitykit.ability.pop.IStdPopAnimateListener;
import com.taobao.android.abilitykit.ability.pop.IWindowChangeListener;
import com.taobao.android.abilitykit.ability.pop.model.AKNativeParams;
import com.taobao.android.abilitykit.ability.pop.presenter.AKPopViewPresenter;
import com.taobao.android.abilitykit.ability.pop.render.AKFragmentPopRender;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRenderCallback;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.abilitykit.utils.OrangeUtil;
import com.taobao.android.abilitykit.utils.Utils;
import com.taobao.android.megautils.DataAssemblyUtils;
import com.taobao.android.tbabilitykit.pop.StdPopActivityGroup;
import com.taobao.android.tbabilitykit.utils.BizUtils;
import com.taobao.android.tbabilitykit.weex.pop.render.WeexFragmentProxy;
import com.taobao.android.weex.WeexExternalEventType;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_ability.page.WeexFragment;
import com.taobao.tao.log.TLog;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PopUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class PopUtils {

    @NotNull
    public static final PopUtils INSTANCE = new PopUtils();
    private static final String SUB_ACTIVITY_TAG = "StdPop";

    private PopUtils() {
    }

    @JvmStatic
    @NotNull
    public static final AKAbilityExecuteResult<?> showNativePopWithIntent(@NotNull final Intent intent, @NotNull final AKUIAbilityRuntimeContext akContext, @NotNull final AKNativeParams popParams, @NotNull AKBaseAbilityData akData, @NotNull AKIAbilityCallback akCb) {
        Object aKFragmentPopRender;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(akContext, "akContext");
        Intrinsics.checkNotNullParameter(popParams, "popParams");
        Intrinsics.checkNotNullParameter(akData, "akData");
        Intrinsics.checkNotNullParameter(akCb, "akCb");
        String fragmentClass = popParams.getFragmentClass();
        if (fragmentClass == null) {
            fragmentClass = intent.getStringExtra("fragmentName");
        }
        popParams.setFragmentClass(fragmentClass);
        Context context = akContext.getContext();
        if (context != null) {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
            Intrinsics.checkNotNullExpressionValue(listQueryIntentActivities, "it.packageManager.queryIntentActivities(intent, 0)");
            if (listQueryIntentActivities.size() > 0) {
                popParams.setActivityInfo(listQueryIntentActivities.get(0).activityInfo);
            }
        }
        if (popParams.getFragmentClass() == null) {
            popParams.useActivityGroup = true;
            aKFragmentPopRender = new IAKPopRender<AKNativeParams, AKUIAbilityRuntimeContext>(intent, akContext, popParams) { // from class: com.taobao.android.stdpop.PopUtils$showNativePopWithIntent$render$1
                final /* synthetic */ AKUIAbilityRuntimeContext $akContext;
                final /* synthetic */ Intent $intent;
                final /* synthetic */ AKNativeParams $popParams;
                private IAKPopRenderCallback callback;
                private boolean hasDowned;
                private StdPopActivityGroup mCtx;
                private int mOrientation;
                private AKNativeParams params;
                private WeakReference<IStdPopAnimateListener> stdPopAnimateListener;
                private WeakReference<IWindowChangeListener> windowStateChangedListener;

                @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
                public void onDestroyView() {
                }

                @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
                public void onViewAttached(@Nullable View view) {
                }

                @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
                public void onViewDetached(@Nullable View view) {
                }

                {
                    this.$akContext = akContext;
                    this.$popParams = popParams;
                    Object context2 = akContext.getContext();
                    this.stdPopAnimateListener = new WeakReference<>((IStdPopAnimateListener) (context2 instanceof IStdPopAnimateListener ? context2 : null));
                    Context context3 = akContext.getContext();
                    this.windowStateChangedListener = new WeakReference<>((IWindowChangeListener) (context3 instanceof IWindowChangeListener ? context3 : null));
                    this.mOrientation = -1;
                }

                private final void startSubActivity(StdPopActivityGroup stdPopActivityGroup, AKNativeParams aKNativeParams, IAKPopRenderCallback iAKPopRenderCallback) {
                    Bundle extras;
                    try {
                        LocalActivityManager localActivityManager = stdPopActivityGroup.getLocalActivityManager();
                        if (localActivityManager != null) {
                            if (localActivityManager.getCurrentActivity() != null) {
                                localActivityManager.destroyActivity("StdPop", true);
                            }
                            Intent intent2 = this.$intent;
                            Context context2 = this.$akContext.getContext();
                            if (context2 == null) {
                                throw new NullPointerException("null cannot be cast to non-null type android.app.Activity");
                            }
                            Intent intent3 = ((Activity) context2).getIntent();
                            if (intent3 != null && (extras = intent3.getExtras()) != null) {
                                intent2.putExtras(extras);
                            }
                            intent2.removeExtra(AKConst.STD_POP_TO_PAGE);
                            intent2.removeExtra(AKConst.STD_POP_ORIGIN_COMPONENT_CLS_NAME);
                            intent2.removeExtra(AKConst.STD_POP_ORIGIN_COMPONENT_PKG_NAME);
                            Unit unit = Unit.INSTANCE;
                            Window windowStartActivity = localActivityManager.startActivity("StdPop", intent2);
                            if (windowStartActivity != null) {
                                try {
                                    if (Utils.isLargeScreen(this.$akContext.getContext()) && OrangeUtil.recoverSubActivityDecorRootSpaceAndTheme()) {
                                        View.class.getDeclaredMethod("setIsRootNamespace", Boolean.TYPE).invoke(windowStartActivity.getDecorView(), Boolean.FALSE);
                                        String drawerMode = this.$popParams.popConfig.getDrawerMode();
                                        if (drawerMode != null && drawerMode.length() != 0) {
                                            aKNativeParams.popConfig.setContentBgColor(Utils.getActivityBgGround(aKNativeParams.getActivityInfo(), stdPopActivityGroup));
                                        }
                                    }
                                } catch (Throwable th) {
                                    TLog.loge(AKConst.STD_POP_TAG, "setIsRootNamespace error", th);
                                }
                                iAKPopRenderCallback.onRenderSuccess(windowStartActivity.getDecorView());
                                return;
                            }
                        }
                        iAKPopRenderCallback.onRenderFailed(new AKAbilityError(90001, "StartSubActivityFail"), null);
                    } catch (Throwable th2) {
                        StringWriter stringWriter = new StringWriter();
                        th2.printStackTrace(new PrintWriter(stringWriter));
                        TLog.loge(AKConst.STD_POP_TAG, "localManagerStartError " + stringWriter);
                        AppMonitor.Counter.commit("AbilityKit", "localManagerStartError", th2.toString(), 1.0d);
                        if (!OrangeUtil.localActStartErrorDowngradeToNav(stdPopActivityGroup) || (th2 instanceof ActivityNotFoundException)) {
                            return;
                        }
                        Intent intent4 = this.$intent;
                        stdPopActivityGroup.startActivityForResult(intent4, intent4.getIntExtra("stdPopShowWithCode", -1));
                        stdPopActivityGroup.finish();
                    }
                }

                @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
                public void onCreateView(@NotNull AKUIAbilityRuntimeContext akCtx, @NotNull AKNativeParams params, @Nullable View view, @NotNull IAKPopRenderCallback callback) {
                    Intrinsics.checkNotNullParameter(akCtx, "akCtx");
                    Intrinsics.checkNotNullParameter(params, "params");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    Context context2 = akCtx.getContext();
                    if (!(context2 instanceof StdPopActivityGroup)) {
                        context2 = null;
                    }
                    StdPopActivityGroup stdPopActivityGroup = (StdPopActivityGroup) context2;
                    this.mCtx = stdPopActivityGroup;
                    this.params = params;
                    this.callback = callback;
                    if (stdPopActivityGroup != null) {
                        Resources resources = stdPopActivityGroup.getResources();
                        Intrinsics.checkNotNullExpressionValue(resources, "it.resources");
                        this.mOrientation = resources.getConfiguration().orientation;
                        startSubActivity(stdPopActivityGroup, params, callback);
                    }
                }

                @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
                public void onSizeChanged(int i, int i2) {
                    AKNativeParams aKNativeParams;
                    StdPopActivityGroup stdPopActivityGroup = this.mCtx;
                    if (stdPopActivityGroup == null || (aKNativeParams = this.params) == null || !aKNativeParams.getRecreateOnSysChanged()) {
                        return;
                    }
                    Resources resources = stdPopActivityGroup.getResources();
                    Intrinsics.checkNotNullExpressionValue(resources, "act.resources");
                    int i3 = resources.getConfiguration().orientation;
                    if (this.mOrientation != i3) {
                        this.mOrientation = i3;
                        IAKPopRenderCallback iAKPopRenderCallback = this.callback;
                        Intrinsics.checkNotNull(iAKPopRenderCallback);
                        startSubActivity(stdPopActivityGroup, aKNativeParams, iAKPopRenderCallback);
                        stdPopActivityGroup.setupSubActivity();
                    }
                }

                @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
                public boolean canContentViewScrollVertically(@NotNull View contentView, int i) {
                    LocalActivityManager localActivityManager;
                    Intrinsics.checkNotNullParameter(contentView, "contentView");
                    StdPopActivityGroup stdPopActivityGroup = this.mCtx;
                    ComponentCallbacks2 currentActivity = (stdPopActivityGroup == null || (localActivityManager = stdPopActivityGroup.getLocalActivityManager()) == null) ? null : localActivityManager.getCurrentActivity();
                    if (!(currentActivity instanceof IGestureState)) {
                        currentActivity = null;
                    }
                    IGestureState iGestureState = (IGestureState) currentActivity;
                    Boolean boolValueOf = iGestureState != null ? Boolean.valueOf(iGestureState.canScrollVertically()) : null;
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    return !this.$popParams.popConfig.getDroidPanEnable();
                }

                @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
                public void onLifecycleCallback(@NotNull String type, @Nullable JSONObject jSONObject) {
                    StdPopActivityGroup stdPopActivityGroup;
                    LocalActivityManager localActivityManager;
                    Activity currentActivity;
                    FragmentManager supportFragmentManager;
                    Intrinsics.checkNotNullParameter(type, "type");
                    boolean zAreEqual = Intrinsics.areEqual(jSONObject != null ? jSONObject.getString("from") : null, "innerPopForward");
                    if (!zAreEqual) {
                        sendBroadCast(type, jSONObject);
                    }
                    if (this.$popParams.popConfig.getEnableSendEventToFromPage() || zAreEqual) {
                        if (jSONObject != null) {
                            jSONObject.remove("from");
                        }
                        IStdPopAnimateListener iStdPopAnimateListener = this.stdPopAnimateListener.get();
                        if (Intrinsics.areEqual(type, IAKPopRender.LifecycleType.CHANGE_POSITION) || Intrinsics.areEqual(type, IAKPopRender.LifecycleType.ANIMATION_POSITION_CHANGE)) {
                            if (iStdPopAnimateListener != null) {
                                iStdPopAnimateListener.onPopPositionChanged(jSONObject);
                            }
                            sendBroadCast("mega.stdPop.broadcast.positionChanged", jSONObject);
                            return;
                        } else {
                            if (iStdPopAnimateListener != null) {
                                iStdPopAnimateListener.onPopStateChanged(type, jSONObject);
                            }
                            if (jSONObject != null) {
                                jSONObject.put("popState", (Object) type);
                            }
                            sendBroadCast("mega.stdPop.broadcast.popStateChanged", jSONObject);
                            return;
                        }
                    }
                    if (!this.$popParams.popConfig.getEnableBindingX() || (stdPopActivityGroup = this.mCtx) == null || (localActivityManager = stdPopActivityGroup.getLocalActivityManager()) == null || (currentActivity = localActivityManager.getCurrentActivity()) == null) {
                        return;
                    }
                    if (!(currentActivity instanceof FragmentActivity)) {
                        currentActivity = null;
                    }
                    FragmentActivity fragmentActivity = (FragmentActivity) currentActivity;
                    Fragment fragmentFindFragmentByTag = (fragmentActivity == null || (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) == null) ? null : supportFragmentManager.findFragmentByTag("ali_mus_fragment_tag");
                    if ((fragmentFindFragmentByTag instanceof WeexFragment) || (fragmentFindFragmentByTag instanceof WeexContainerFragment)) {
                        WeexFragmentProxy weexFragmentProxy = new WeexFragmentProxy(fragmentFindFragmentByTag);
                        if (Intrinsics.areEqual(type, IAKPopRender.LifecycleType.CHANGE_POSITION) || Intrinsics.areEqual(type, IAKPopRender.LifecycleType.ANIMATION_POSITION_CHANGE)) {
                            Object obj = jSONObject != null ? jSONObject.get("data") : null;
                            if (!(obj instanceof JSONObject)) {
                                obj = null;
                            }
                            JSONObject jSONObject2 = (JSONObject) obj;
                            if (jSONObject2 != null) {
                                if (!this.hasDowned) {
                                    this.hasDowned = true;
                                    weexFragmentProxy.handleWindowDrag(jSONObject2, this.mCtx, WeexExternalEventType.START);
                                }
                                weexFragmentProxy.handleWindowDrag(jSONObject2, this.mCtx, WeexExternalEventType.UPDATE);
                            }
                        }
                        if (Intrinsics.areEqual(type, IAKPopRender.LifecycleType.OUT_ANIMATION_END) || Intrinsics.areEqual(type, IAKPopRender.LifecycleType.IN_ANIMATION_END) || Intrinsics.areEqual(type, IAKPopRender.LifecycleType.PAN_ANIMATION_RECOVER_END)) {
                            Object obj2 = jSONObject != null ? jSONObject.get("data") : null;
                            JSONObject jSONObject3 = (JSONObject) (obj2 instanceof JSONObject ? obj2 : null);
                            if (jSONObject3 != null) {
                                if (!this.hasDowned) {
                                    weexFragmentProxy.handleWindowDrag(jSONObject3, this.mCtx, WeexExternalEventType.START);
                                }
                                this.hasDowned = false;
                                weexFragmentProxy.handleWindowDrag(jSONObject3, this.mCtx, WeexExternalEventType.END);
                            }
                        }
                    }
                }

                @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopRender
                public void onWindowStateChanged(@NotNull String state, @Nullable JSONObject jSONObject) {
                    Intrinsics.checkNotNullParameter(state, "state");
                    if (this.$popParams.popConfig.getEnableWindowEvent()) {
                        IWindowChangeListener iWindowChangeListener = this.windowStateChangedListener.get();
                        if (iWindowChangeListener != null) {
                            iWindowChangeListener.onWindowStateChanged(state, jSONObject);
                            TLog.loge(AKConst.STD_POP_TAG, AKConst.STD_POP_TAG, "send event to " + iWindowChangeListener.getClass().getName() + ' ' + state);
                        }
                        if (jSONObject != null) {
                            jSONObject.put("windowState", state);
                        }
                        sendBroadCast("mega.stdPop.broadcast.windowStateChanged", jSONObject);
                    }
                }

                private final void sendBroadCast(String str, JSONObject jSONObject) {
                    Context applicationContext;
                    StdPopActivityGroup stdPopActivityGroup = this.mCtx;
                    if (stdPopActivityGroup == null || (applicationContext = stdPopActivityGroup.getApplicationContext()) == null) {
                        return;
                    }
                    Intent intent2 = new Intent(str);
                    intent2.replaceExtras(DataAssemblyUtils.addJson2Bundle(intent2.getExtras(), jSONObject));
                    LocalBroadcastManager.getInstance(applicationContext).sendBroadcast(intent2);
                }
            };
        } else {
            aKFragmentPopRender = new AKFragmentPopRender(null);
        }
        AKPopViewPresenter aKPopViewPresenter = new AKPopViewPresenter();
        aKPopViewPresenter.setRender(aKFragmentPopRender);
        AKAbilityExecuteResult<?> aKAbilityExecuteResultShowPop = BizUtils.showPop(aKPopViewPresenter, popParams, akData, akContext, akCb);
        Intrinsics.checkNotNullExpressionValue(aKAbilityExecuteResultShowPop, "BizUtils.showPop(\n      …           akCb\n        )");
        return aKAbilityExecuteResultShowPop;
    }

    @JvmStatic
    @NotNull
    public static final AKAbilityExecuteResult<?> showNativePopWithFragment(@NotNull Fragment fragment, @NotNull AKUIAbilityRuntimeContext akContext, @NotNull AKNativeParams popParams, @NotNull AKBaseAbilityData akData, @NotNull AKIAbilityCallback akCb) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(akContext, "akContext");
        Intrinsics.checkNotNullParameter(popParams, "popParams");
        Intrinsics.checkNotNullParameter(akData, "akData");
        Intrinsics.checkNotNullParameter(akCb, "akCb");
        AKPopViewPresenter aKPopViewPresenter = new AKPopViewPresenter();
        aKPopViewPresenter.setRender(new AKFragmentPopRender(fragment));
        AKAbilityExecuteResult<?> aKAbilityExecuteResultShowPop = BizUtils.showPop(aKPopViewPresenter, popParams, akData, akContext, akCb);
        Intrinsics.checkNotNullExpressionValue(aKAbilityExecuteResultShowPop, "BizUtils.showPop(\n      …           akCb\n        )");
        return aKAbilityExecuteResultShowPop;
    }
}
