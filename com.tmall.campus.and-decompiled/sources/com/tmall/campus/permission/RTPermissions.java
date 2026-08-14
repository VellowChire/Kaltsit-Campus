package com.tmall.campus.permission;

import android.app.Activity;
import android.app.Dialog;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.MainThread;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.alibaba.android.intl.privacy.PrivacyInterceptor;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.runtimepermission.PermissionUtil;
import com.tmall.campus.p1499ui.notification.AppNotification;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.ActivityLifecycleCallbacks;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: RTPermissions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010 \n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b?\u0010/J\u0019\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\tH\u0087@¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0012\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0014\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0013J#\u0010\u0015\u001a\u00020\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u0010H\u0007¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\tH\u0087@¢\u0006\u0004\b\u0016\u0010\u000fJ\u0010\u0010\u0015\u001a\u00020\tH\u0087@¢\u0006\u0004\b\u0015\u0010\u000fJ2\u0010\u001d\u001a\u00020\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0087@¢\u0006\u0004\b\u001d\u0010\u001eJ9\u0010\u001d\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u00182\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u0010H\u0007¢\u0006\u0004\b\u001d\u0010\u001fJE\u0010\u001d\u001a\u00020\u00042\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\u001a\u001a\u00020\u00182\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u0010H\u0007¢\u0006\u0004\b\u001d\u0010 J%\u0010!\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0007¢\u0006\u0004\b!\u0010\"J%\u0010$\u001a\u00020\t2\u0006\u0010\b\u001a\u00020#2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0007¢\u0006\u0004\b$\u0010%J\u001b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b)\u0010*J\u0019\u0010,\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0007¢\u0006\u0004\b.\u0010/J%\u00102\u001a\u0002012\u0006\u00100\u001a\u00020#2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0007¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00182\u0006\u00104\u001a\u000201H\u0007¢\u0006\u0004\b5\u00106R&\u00107\u001a\u0006\u0012\u0002\b\u00030\u00028\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010\u0006R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00180<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>¨\u0006@"}, m86443d2 = {"Lcom/tmall/campus/permission/RTPermissions;", "", "Ljava/lang/Class;", "clazz", "", "setLauncherActivity", "(Ljava/lang/Class;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "isPrivacyIntercepted", "(Landroid/content/Context;)Z", "checkNotifyPermission", "()Z", "requestLocation", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "listener", "requestAlbum", "(Lkotlin/jvm/functions/Function1;)V", "requestCalendar", "requestRecordAudio", "requestCamera", "", "", "permissions", "tip", "Lcom/tmall/campus/permission/PermissionScene;", "scene", "requestPermissions", "([Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/permission/PermissionScene;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "([Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "([Ljava/lang/String;Ljava/lang/String;Lcom/tmall/campus/permission/PermissionScene;Lkotlin/jvm/functions/Function1;)V", "checkPermission", "(Landroid/content/Context;[Ljava/lang/String;)Z", "Landroid/app/Activity;", "shouldShowRequestRationale", "(Landroid/app/Activity;[Ljava/lang/String;)Z", "Lcom/tmall/campus/permission/PermissionUIInfo;", "permissionUIInfo", "Landroid/app/Dialog;", "showTipsNotification", "(Lcom/tmall/campus/permission/PermissionUIInfo;)Landroid/app/Dialog;", MUSConstants.ARIA_ROLE_DIALOG, "dismissNotification", "(Landroid/app/Dialog;)V", "setupPermissionDelegate", "()V", "activity", "Lcom/tmall/campus/permission/PermissionState;", "getPermissionState", "(Landroid/app/Activity;[Ljava/lang/String;)Lcom/tmall/campus/permission/PermissionState;", "state", "getPermissionStateValue", "(Lcom/tmall/campus/permission/PermissionState;)Ljava/lang/String;", "launcherActivityClass", "Ljava/lang/Class;", "getLauncherActivityClass$campus_permission_release", "()Ljava/lang/Class;", "setLauncherActivityClass$campus_permission_release", "", "permissionActivityList", "Ljava/util/List;", "<init>", "campus_permission_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nRTPermissions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RTPermissions.kt\ncom/tmall/campus/permission/RTPermissions\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,253:1\n1#2:254\n13309#3,2:255\n13309#3,2:257\n*S KotlinDebug\n*F\n+ 1 RTPermissions.kt\ncom/tmall/campus/permission/RTPermissions\n*L\n157#1:255,2\n230#1:257,2\n*E\n"})
public final class RTPermissions {
    public static Class<?> launcherActivityClass;

    @NotNull
    public static final RTPermissions INSTANCE = new RTPermissions();

    @NotNull
    public static final List<String> permissionActivityList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.taobao.runtimepermission.PermissionActivity", "android.taobao.windvane.runtimepermission.PermissionActivity"});

    /* JADX INFO: compiled from: RTPermissions.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PermissionState.values().length];
            try {
                iArr[PermissionState.ALLOWED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PermissionState.DENY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PermissionState.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public final Class<?> getLauncherActivityClass$campus_permission_release() {
        Class<?> cls = launcherActivityClass;
        if (cls != null) {
            return cls;
        }
        Intrinsics.throwUninitializedPropertyAccessException("launcherActivityClass");
        return null;
    }

    public final void setLauncherActivityClass$campus_permission_release(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<set-?>");
        launcherActivityClass = cls;
    }

    public final void setLauncherActivity(@NotNull Class<?> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        setLauncherActivityClass$campus_permission_release(clazz);
        PermissionManager.INSTANCE.init();
    }

    public final boolean isPrivacyIntercepted(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PrivacyInterceptor.init(new PrivacyControlImpl());
        return PrivacyInterceptor.intercept(context);
    }

    @JvmStatic
    @MainThread
    @Nullable
    public static final Object requestLocation(@NotNull Continuation<? super Boolean> continuation) {
        return requestPermissions$default(PermissionManager.INSTANCE.getLocationPermissions(), Resource.getString(R$string.location_permission_tip), null, continuation, 4, null);
    }

    @JvmStatic
    @MainThread
    public static final void requestAlbum(@NotNull Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        requestPermissions(PermissionManager.INSTANCE.getStoragePermissions(), Resource.getString(R$string.storage_permission_tip), listener);
    }

    @JvmStatic
    @MainThread
    public static final void requestCalendar(@NotNull Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        requestPermissions(PermissionManager.INSTANCE.getCalendarPermissions(), Resource.getString(R$string.calendar_permission_tip), listener);
    }

    @JvmStatic
    @MainThread
    public static final void requestRecordAudio(@NotNull Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        requestPermissions(PermissionManager.INSTANCE.getRecordAudioPermissions(), Resource.getString(R$string.record_audio_permission_tip), listener);
    }

    @JvmStatic
    @Nullable
    public static final Object requestCamera(@NotNull Continuation<? super Boolean> continuation) {
        return requestPermissions$default(PermissionManager.INSTANCE.getCameraPermissions(), Resource.getString(R$string.camera_permission_tip), null, continuation, 4, null);
    }

    @JvmStatic
    @Nullable
    public static final Object requestRecordAudio(@NotNull Continuation<? super Boolean> continuation) {
        return requestPermissions$default(PermissionManager.INSTANCE.getRecordAudioPermissions(), Resource.getString(R$string.record_audio_permission_tip), null, continuation, 4, null);
    }

    public static /* synthetic */ Object requestPermissions$default(String[] strArr, String str, PermissionScene permissionScene, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            permissionScene = null;
        }
        return requestPermissions(strArr, str, permissionScene, (Continuation<? super Boolean>) continuation);
    }

    @JvmStatic
    @Nullable
    public static final Object requestPermissions(@NotNull String[] strArr, @NotNull String str, @Nullable PermissionScene permissionScene, @NotNull Continuation<? super Boolean> continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        PermissionManager.INSTANCE.setCurrentScene(permissionScene);
        PermissionUtil.buildPermissionTask(AppInfo.getAppContext(), strArr).setTaskOnPermissionGranted(new Runnable() { // from class: com.tmall.campus.permission.RTPermissions$requestPermissions$2$1
            @Override // java.lang.Runnable
            public final void run() {
                PermissionManager.INSTANCE.setCurrentScene(null);
                Continuation<Boolean> continuation2 = safeContinuation;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m87511constructorimpl(Boolean.TRUE));
            }
        }).setTaskOnPermissionDenied(new Runnable() { // from class: com.tmall.campus.permission.RTPermissions$requestPermissions$2$2
            @Override // java.lang.Runnable
            public final void run() {
                PermissionManager.INSTANCE.setCurrentScene(null);
                Continuation<Boolean> continuation2 = safeContinuation;
                Result.Companion companion = Result.INSTANCE;
                continuation2.resumeWith(Result.m87511constructorimpl(Boolean.FALSE));
            }
        }).setRationalStr(str).execute();
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    @JvmStatic
    public static final void requestPermissions(@NotNull String[] permissions, @NotNull String tip, @NotNull Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(tip, "tip");
        Intrinsics.checkNotNullParameter(listener, "listener");
        requestPermissions(permissions, tip, (PermissionScene) null, listener);
    }

    @JvmStatic
    public static final void requestPermissions(@NotNull String[] permissions, @NotNull String tip, @Nullable PermissionScene scene, @NotNull final Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(tip, "tip");
        Intrinsics.checkNotNullParameter(listener, "listener");
        PermissionManager.INSTANCE.setCurrentScene(scene);
        PermissionUtil.buildPermissionTask(AppInfo.getAppContext(), permissions).setTaskOnPermissionGranted(new Runnable() { // from class: com.tmall.campus.permission.RTPermissions$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RTPermissions.requestPermissions$lambda$1(listener);
            }
        }).setTaskOnPermissionDenied(new Runnable() { // from class: com.tmall.campus.permission.RTPermissions$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                RTPermissions.requestPermissions$lambda$2(listener);
            }
        }).setRationalStr(tip).execute();
    }

    public static final void requestPermissions$lambda$1(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        PermissionManager.INSTANCE.setCurrentScene(null);
        listener.invoke(Boolean.TRUE);
    }

    public static final void requestPermissions$lambda$2(Function1 listener) {
        Intrinsics.checkNotNullParameter(listener, "$listener");
        PermissionManager.INSTANCE.setCurrentScene(null);
        listener.invoke(Boolean.FALSE);
    }

    @JvmStatic
    public static final boolean checkPermission(@NotNull Context context, @NotNull String[] permissions) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        int length = permissions.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                str = null;
                break;
            }
            str = permissions[i];
            if (ContextCompat.checkSelfPermission(context, str) == -1) {
                break;
            }
            i++;
        }
        return str == null;
    }

    public final Dialog showTipsNotification(PermissionUIInfo permissionUIInfo) {
        Integer iconResId;
        String tipTitle;
        String tipContent;
        Integer iconResId2;
        if (permissionUIInfo == null || (iconResId = permissionUIInfo.getIconResId()) == null || iconResId.intValue() <= 0 || (tipTitle = permissionUIInfo.getTipTitle()) == null || tipTitle.length() == 0 || (tipContent = permissionUIInfo.getTipContent()) == null || tipContent.length() == 0 || (iconResId2 = permissionUIInfo.getIconResId()) == null) {
            return null;
        }
        return AppNotification.INSTANCE.show(iconResId2.intValue(), permissionUIInfo.getTipTitle(), permissionUIInfo.getTipContent());
    }

    public final void dismissNotification(final Dialog dialog) {
        AppInfo.INSTANCE.getApplication().registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() { // from class: com.tmall.campus.permission.RTPermissions.dismissNotification.1
            @Override // com.tmall.campus.utils.ActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
            public void onActivityDestroyed(@NotNull Activity activity) {
                Dialog dialog2;
                Intrinsics.checkNotNullParameter(activity, "activity");
                super.onActivityDestroyed(activity);
                if (RTPermissions.permissionActivityList.contains(activity.getClass().getName()) && (dialog2 = dialog) != null) {
                    dialog2.dismiss();
                }
                AppInfo.INSTANCE.getApplication().unregisterActivityLifecycleCallbacks(this);
            }
        });
    }

    @JvmStatic
    public static final void setupPermissionDelegate() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ActivityCompat.setPermissionCompatDelegate(new ActivityCompat.PermissionCompatDelegate() { // from class: com.tmall.campus.permission.RTPermissions.setupPermissionDelegate.1
            @Override // androidx.core.app.ActivityCompat.PermissionCompatDelegate
            public boolean onActivityResult(@NotNull Activity activity, int requestCode, int resultCode, @Nullable Intent intent) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                return false;
            }

            /* JADX WARN: Type inference failed for: r3v3, types: [T, android.app.Dialog] */
            @Override // androidx.core.app.ActivityCompat.PermissionCompatDelegate
            public boolean requestPermissions(@NotNull Activity activity, @NotNull String[] permissions, int requestCode) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                Log.d("RTPermissions", "requestPermissions: " + permissions + ' ' + requestCode);
                int length = permissions.length;
                for (int i = 0; i < length; i++) {
                    KVPreferences.INSTANCE.put(permissions[i], Boolean.TRUE);
                }
                PermissionScene currentScene = PermissionManager.INSTANCE.getCurrentScene();
                Ref.ObjectRef<Dialog> objectRef2 = objectRef;
                for (String str : permissions) {
                    PermissionUIInfo permissionUIInfo = PermissionManager.INSTANCE.getPermissionUIInfo(str.toString(), currentScene);
                    if (permissionUIInfo != null) {
                        objectRef2.element = RTPermissions.INSTANCE.showTipsNotification(permissionUIInfo);
                    }
                }
                RTPermissions.INSTANCE.dismissNotification(objectRef.element);
                return false;
            }
        });
    }

    @JvmStatic
    @NotNull
    public static final PermissionState getPermissionState(@NotNull Activity activity, @NotNull String[] permissions) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (checkPermission(activity, permissions)) {
            return PermissionState.ALLOWED;
        }
        boolean z = !checkPermission(activity, permissions);
        boolean zShouldShowRequestRationale = shouldShowRequestRationale(activity, permissions);
        boolean z2 = true;
        for (String str : permissions) {
            z2 = ((Boolean) KVPreferences.INSTANCE.get(str, Boolean.FALSE)).booleanValue() && z2;
        }
        if (z2 && z && !zShouldShowRequestRationale) {
            return PermissionState.DENY;
        }
        return PermissionState.UNKNOWN;
    }

    @JvmStatic
    @NotNull
    public static final String getPermissionStateValue(@NotNull PermissionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            return PermissionState.ALLOWED.getValue();
        }
        if (i == 2) {
            return PermissionState.DENY.getValue();
        }
        if (i == 3) {
            return PermissionState.UNKNOWN.getValue();
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean checkNotifyPermission() {
        Object systemService = AppInfo.getAppContext().getSystemService(RemoteMessageConst.NOTIFICATION);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return ((NotificationManager) systemService).areNotificationsEnabled();
    }

    @JvmStatic
    public static final boolean shouldShowRequestRationale(@NotNull Activity context, @NotNull String[] permissions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        for (String str : permissions) {
            if (ActivityCompat.shouldShowRequestPermissionRationale(context, str)) {
                return true;
            }
        }
        return false;
    }
}
