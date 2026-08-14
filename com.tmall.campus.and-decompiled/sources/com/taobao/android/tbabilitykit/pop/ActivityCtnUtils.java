package com.taobao.android.tbabilitykit.pop;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.StdPopContext;
import com.taobao.android.abilitykit.ability.pop.model.AKNativeParams;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.abilitykit.utils.Utils;
import com.taobao.android.megautils.DataAssemblyUtils;
import com.taobao.android.nav.Nav;
import com.taobao.android.tbabilitykit.pop.StdPopActivityGroup;
import java.lang.ref.WeakReference;
import java.util.Stack;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ActivityCtnUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class ActivityCtnUtils {

    @NotNull
    public static final ActivityCtnUtils INSTANCE = new ActivityCtnUtils();
    private static final Stack<StdPopRunnable> sSack = new Stack<>();

    private ActivityCtnUtils() {
    }

    public static /* synthetic */ void show$default(AKUIAbilityRuntimeContext aKUIAbilityRuntimeContext, StdPopRunnable stdPopRunnable, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        show(aKUIAbilityRuntimeContext, stdPopRunnable, z);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @JvmStatic
    public static final void show(@NotNull AKUIAbilityRuntimeContext akCtx, @NotNull StdPopRunnable runnable, boolean z) {
        Object context;
        Integer integer;
        Uri data;
        ComponentName component;
        ComponentName component2;
        Bundle extras;
        Intrinsics.checkNotNullParameter(akCtx, "akCtx");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        sSack.push(runnable);
        AKPopParams popParams = runnable.getPopParams();
        boolean z2 = akCtx instanceof StdPopContext;
        StdPopContext stdPopContext = (StdPopContext) (!z2 ? null : akCtx);
        Intent originIntent = stdPopContext != null ? stdPopContext.getOriginIntent() : null;
        if (z2) {
            WeakReference<Object> fromContainer = ((StdPopContext) akCtx).getFromContainer();
            context = fromContainer != null ? fromContainer.get() : null;
        } else {
            context = akCtx.getContext();
        }
        Fragment fragment = (Fragment) (!(context instanceof Fragment) ? null : context);
        boolean z3 = context instanceof Context;
        Context context2 = (Context) (!z3 ? null : context);
        if (context2 == null) {
            context2 = akCtx.getContext();
        }
        Intent intent = new Intent(context2, (Class<?>) (z ? StdPopActivityGroup.class : StdPopContainerActivity.class));
        try {
            intent.putExtra(Nav.NAV_TO_URL_START_UPTIME, SystemClock.uptimeMillis());
            intent.putExtra(Nav.NAV_TO_URL_START_TIME, System.currentTimeMillis());
        } catch (ClassNotFoundException | NoClassDefFoundError | NoSuchMethodError | NoSuchMethodException unused) {
        }
        String str = popParams.url;
        if (str != null) {
            intent.setData(Uri.parse(str));
        }
        JSONObject jSONObject = popParams.content;
        if (jSONObject != null) {
            Bundle bundleAddJson2Bundle = DataAssemblyUtils.addJson2Bundle(intent.getExtras(), jSONObject);
            if (originIntent != null && (extras = originIntent.getExtras()) != null) {
                bundleAddJson2Bundle.putAll(extras);
            }
            intent.replaceExtras(bundleAddJson2Bundle);
        }
        intent.putExtra(AKConst.STD_POP_ORIGIN_COMPONENT_CLS_NAME, (originIntent == null || (component2 = originIntent.getComponent()) == null) ? null : component2.getClassName());
        intent.putExtra(AKConst.STD_POP_ORIGIN_COMPONENT_PKG_NAME, (originIntent == null || (component = originIntent.getComponent()) == null) ? null : component.getPackageName());
        intent.putExtra(AKConst.STD_POP_TO_PAGE, (originIntent == null || (data = originIntent.getData()) == null) ? null : data.toString());
        boolean zIsLargeScreen = Utils.isLargeScreen(akCtx.getContext());
        INSTANCE.recoverIntent(intent, originIntent);
        JSONObject jSONObject2 = popParams.extConfig;
        int iIntValue = (jSONObject2 == null || (integer = jSONObject2.getInteger("showNativeWithCode")) == null) ? -1 : integer.intValue();
        if (fragment != null && fragment.getActivity() != null) {
            if (zIsLargeScreen && z) {
                StdPopActivityGroup.Companion companion = StdPopActivityGroup.Companion;
                AKPopParams popParams2 = runnable.getPopParams();
                if (popParams2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type com.taobao.android.abilitykit.ability.pop.model.AKNativeParams");
                }
                companion.dealLaunchMode(((AKNativeParams) popParams2).getActivityInfo(), intent, originIntent, fragment.getActivity());
                FragmentActivity activity = fragment.getActivity();
                intent.putExtra(StdPopActivityGroup.KEY_ORIENTATION, activity != null ? Integer.valueOf(activity.getRequestedOrientation()) : null);
            }
            if (iIntValue != -1) {
                fragment.startActivityForResult(intent, iIntValue);
                return;
            } else {
                fragment.startActivity(intent);
                return;
            }
        }
        if (context instanceof Activity) {
            if (zIsLargeScreen && z) {
                StdPopActivityGroup.Companion companion2 = StdPopActivityGroup.Companion;
                AKPopParams popParams3 = runnable.getPopParams();
                if (popParams3 != null) {
                    companion2.dealLaunchMode(((AKNativeParams) popParams3).getActivityInfo(), intent, originIntent, (Context) context);
                    intent.putExtra(StdPopActivityGroup.KEY_ORIENTATION, ((Activity) context).getRequestedOrientation());
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.taobao.android.abilitykit.ability.pop.model.AKNativeParams");
                }
            }
            if (iIntValue != -1) {
                ((Activity) context).startActivityForResult(intent, iIntValue);
                return;
            } else {
                ((Activity) context).startActivity(intent);
                return;
            }
        }
        if (zIsLargeScreen && z) {
            StdPopActivityGroup.Companion companion3 = StdPopActivityGroup.Companion;
            AKPopParams popParams4 = runnable.getPopParams();
            if (popParams4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.taobao.android.abilitykit.ability.pop.model.AKNativeParams");
            }
            companion3.dealLaunchMode(((AKNativeParams) popParams4).getActivityInfo(), intent, originIntent, (Context) (!z3 ? null : context));
        }
        intent.addFlags(268435456);
        Context context3 = (Context) (z3 ? context : null);
        if (context3 != null) {
            context3.startActivity(intent);
        }
    }

    private final void recoverIntent(Intent intent, Intent intent2) {
        if (intent2 != null) {
            intent.setFlags(intent2.getFlags() & (-608337921));
        }
    }

    @JvmStatic
    @Nullable
    public static final StdPopRunnable getRunnable() {
        Stack<StdPopRunnable> stack = sSack;
        if (stack.empty()) {
            return null;
        }
        return stack.pop();
    }
}
