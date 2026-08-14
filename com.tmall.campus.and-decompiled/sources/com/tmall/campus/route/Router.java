package com.tmall.campus.route;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.didi.drouter.router.Result;
import com.didi.drouter.router.RouterCallback;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.utils.AppInfo;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: Router.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016JM\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042*\u0010\b\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u00070\u0006\"\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\n\u001a\u00020\t2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\r\u001a\u00020\f2\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/route/Router;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", FileProvider.ATTR_PATH, "", "Lkotlin/Pair;", "pair", "", NotificationCompat.CATEGORY_NAVIGATION, "(Landroid/content/Context;Ljava/lang/String;[Lkotlin/Pair;)V", "Landroid/os/Bundle;", "bundle", "Lkotlin/Function0;", "onFailed", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Lkotlin/jvm/functions/Function0;)V", "handleMemberRoute", "(Ljava/lang/String;)Ljava/lang/String;", "handleProfilePostRoute", "handleCommunityPageRoute", "<init>", "()V", "campus_route_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRouter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Router.kt\ncom/tmall/campus/route/Router\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,93:1\n13309#2,2:94\n*S KotlinDebug\n*F\n+ 1 Router.kt\ncom/tmall/campus/route/Router\n*L\n22#1:94,2\n*E\n"})
public final class Router {

    @NotNull
    public static final Router INSTANCE = new Router();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v3, types: [T, java.lang.String] */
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
    public final void navigation(@Nullable Context context, @Nullable String path, @NotNull Pair<String, String>... pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        if (path == null || StringsKt__StringsJVMKt.isBlank(path)) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? HandleMemberRoute = handleMemberRoute(path);
        objectRef.element = HandleMemberRoute;
        ?? HandleProfilePostRoute = handleProfilePostRoute(HandleMemberRoute);
        objectRef.element = HandleProfilePostRoute;
        objectRef.element = handleCommunityPageRoute(HandleProfilePostRoute);
        try {
            Context application = context instanceof Activity ? (Activity) context : null;
            if (application == null) {
                application = AppInfo.INSTANCE.getApplication();
            }
            Request requestBuild = DRouter.build((String) objectRef.element);
            Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
            for (Pair<String, String> pair2 : pair) {
                requestBuild.putExtra(pair2.getFirst(), pair2.getSecond());
            }
            requestBuild.start(application, new RouterCallback() { // from class: com.tmall.campus.route.Router$$ExternalSyntheticLambda0
                @Override // com.didi.drouter.router.RouterCallback
                public final void onResult(Result result) {
                    Router.navigation$lambda$1(objectRef, result);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            RouteTracker.INSTANCE.reportError(objectRef.element, String.valueOf(e.getMessage()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void navigation$lambda$1(Ref.ObjectRef pathParam, Result it) {
        Intrinsics.checkNotNullParameter(pathParam, "$pathParam");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isActivityStarted()) {
            return;
        }
        RouteTracker.INSTANCE.reportError(pathParam.element, "activity started failed");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void navigation$default(Router router, Context context, String str, Bundle bundle, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        router.navigation(context, str, bundle, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.lang.String] */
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
    public final void navigation(@Nullable Context context, @Nullable String path, @NotNull Bundle bundle, @Nullable final Function0<Unit> onFailed) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (path == null || StringsKt__StringsJVMKt.isBlank(path)) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? HandleMemberRoute = handleMemberRoute(path);
        objectRef.element = HandleMemberRoute;
        ?? HandleProfilePostRoute = handleProfilePostRoute(HandleMemberRoute);
        objectRef.element = HandleProfilePostRoute;
        objectRef.element = handleCommunityPageRoute(HandleProfilePostRoute);
        try {
            Context application = context instanceof Activity ? (Activity) context : null;
            if (application == null) {
                application = AppInfo.INSTANCE.getApplication();
            }
            Request requestBuild = DRouter.build((String) objectRef.element);
            Intrinsics.checkNotNullExpressionValue(requestBuild, "build(...)");
            requestBuild.putExtras(bundle);
            requestBuild.start(application, new RouterCallback() { // from class: com.tmall.campus.route.Router$$ExternalSyntheticLambda1
                @Override // com.didi.drouter.router.RouterCallback
                public final void onResult(Result result) {
                    Router.navigation$lambda$2(objectRef, onFailed, result);
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            RouteTracker.INSTANCE.reportError(objectRef.element, String.valueOf(e.getMessage()));
            if (onFailed != null) {
                onFailed.invoke();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    public static final void navigation$lambda$2(Ref.ObjectRef pathParam, Function0 function0, Result it) {
        Intrinsics.checkNotNullParameter(pathParam, "$pathParam");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isActivityStarted()) {
            return;
        }
        RouteTracker.INSTANCE.reportError(pathParam.element, "activity started failed");
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final String handleMemberRoute(String path) {
        return (StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "/main/page", false, 2, (Object) null) && Intrinsics.areEqual(Uri.parse(path).getQueryParameter("tab"), "membercode") && MainTabConfigUtils.INSTANCE.mainTabConfig()) ? StringsKt__StringsJVMKt.replace$default(path, "/main/page", "/member/pay", false, 4, (Object) null) : path;
    }

    public final String handleProfilePostRoute(String path) {
        return (StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "/profile/post", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "homepageHavanaId", false, 2, (Object) null)) ? StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(path, "/profile/post", "/user/profile", false, 4, (Object) null), "homepageHavanaId", "uid", false, 4, (Object) null) : path;
    }

    public final String handleCommunityPageRoute(String path) {
        try {
            String string = StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "/community/page", false, 2, (Object) null) ? Uri.parse(StringsKt__StringsJVMKt.replace$default(path, "/community/page", "/main/page", false, 4, (Object) null)).buildUpon().appendQueryParameter("tab", "community").build().toString() : path;
            Intrinsics.checkNotNull(string);
            return string;
        } catch (Exception unused) {
            return path;
        }
    }
}
