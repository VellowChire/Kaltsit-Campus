package com.tmall.campus.push;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.ConfirmDialog;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.JumpPathUtils;
import com.tmall.campus.utils.ActivityLifecycleCallbacks;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NotificationUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/push/NotificationUtils;", "", "", "init", "()V", "Landroid/content/Context;", "activity", "openNotifySetting", "(Landroid/content/Context;)V", AtomString.ATOM_EXT_context, "", "targetTitle", "clearNotificationsByTitle", "(Landroid/content/Context;Ljava/lang/String;)V", "targetUrl", "clearNotificationsByUrl", "showPermissionGuide", "Landroidx/fragment/app/FragmentActivity;", "fragmentActivity", "showDialog", "(Landroidx/fragment/app/FragmentActivity;)V", "curDate", "Ljava/lang/String;", "<init>", "campus_push_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nNotificationUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationUtils.kt\ncom/tmall/campus/push/NotificationUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,174:1\n1#2:175\n13309#3,2:176\n13309#3,2:178\n*S KotlinDebug\n*F\n+ 1 NotificationUtils.kt\ncom/tmall/campus/push/NotificationUtils\n*L\n128#1:176,2\n156#1:178,2\n*E\n"})
public final class NotificationUtils {

    @NotNull
    public static final NotificationUtils INSTANCE = new NotificationUtils();

    @Nullable
    public static String curDate;

    public final void init() {
        StringBuilder sb = new StringBuilder();
        sb.append("run: ");
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        sb.append(((Number) kVPreferences.get("deny_times", 0)).intValue());
        Log.d("NotificationInitJob", sb.toString());
        if (((Number) kVPreferences.get("deny_times", 0)).intValue() >= 3) {
            return;
        }
        String str = (String) kVPreferences.get("today_date", "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("YYYY-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
        String str2 = simpleDateFormat.format(new Date(System.currentTimeMillis()));
        curDate = str2;
        if (!Intrinsics.areEqual(str2, str)) {
            kVPreferences.remove(str);
            kVPreferences.put("today_date", curDate);
        }
        String str3 = curDate;
        if (str3 == null) {
            return;
        }
        if (str3 == null || !((Boolean) kVPreferences.get(str3, Boolean.FALSE)).booleanValue()) {
            if (RTPermissions.INSTANCE.checkNotifyPermission()) {
                kVPreferences.put("deny_times", 0);
                String str4 = curDate;
                if (str4 != null) {
                    kVPreferences.put(str4, Boolean.TRUE);
                    return;
                }
                return;
            }
            if (((Boolean) kVPreferences.get("notification_checked", Boolean.FALSE)).booleanValue()) {
                showPermissionGuide();
            }
            Boolean bool = Boolean.TRUE;
            kVPreferences.put("notification_checked", bool);
            String str5 = curDate;
            if (str5 != null) {
                kVPreferences.put(str5, bool);
            }
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.push.NotificationUtils$showPermissionGuide$1 */
    /* JADX INFO: compiled from: NotificationUtils.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.push.NotificationUtils$showPermissionGuide$1", m86453f = "NotificationUtils.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227911 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227911(Continuation<? super C227911> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C227911(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227911) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0052  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Activity top2 = ActivityStack.INSTANCE.getTop();
            Log.d("NotificationInitJob", "run: topActivity: " + top2);
            if (top2 == null || !(top2 instanceof FragmentActivity)) {
                AppInfo.INSTANCE.getApplication().registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() { // from class: com.tmall.campus.push.NotificationUtils.showPermissionGuide.1.1
                    @Override // com.tmall.campus.utils.ActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
                    public void onActivityResumed(@NotNull Activity activity) {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        if (activity instanceof FragmentActivity) {
                            AppInfo.INSTANCE.getApplication().unregisterActivityLifecycleCallbacks(this);
                            NotificationUtils.INSTANCE.showDialog((FragmentActivity) activity);
                        }
                    }
                });
            } else {
                FragmentActivity fragmentActivity = (FragmentActivity) top2;
                if (!fragmentActivity.isFinishing() && !fragmentActivity.isDestroyed() && !Intrinsics.areEqual(top2.getClass().getName(), "com.tmall.campus.launcher.SplashActivity")) {
                    NotificationUtils.INSTANCE.showDialog(fragmentActivity);
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void showPermissionGuide() {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new C227911(null), 2, null);
    }

    public final void showDialog(final FragmentActivity fragmentActivity) {
        ConfirmDialog onDismissListener = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, Resource.getString(R$string.notify_permission_title), Resource.getString(R$string.notify_permission_content), Resource.getString(R$string.notify_permission_allow), null, 8, null).setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.push.NotificationUtils$showDialog$dialog$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    NotificationUtils.INSTANCE.openNotifySetting(fragmentActivity);
                } else {
                    KVPreferences kVPreferences = KVPreferences.INSTANCE;
                    kVPreferences.put("deny_times", Integer.valueOf(((Number) kVPreferences.get("deny_times", 0)).intValue() + 1));
                }
            }
        });
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        onDismissListener.show(supportFragmentManager, (String) null);
    }

    public final void openNotifySetting(@NotNull Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        try {
            JumpPathUtils.INSTANCE.openNotifySettings(activity);
        } catch (Exception e) {
            e.printStackTrace();
            JumpPathUtils.openSettings(activity);
        }
    }

    public final void clearNotificationsByTitle(@NotNull Context context, @Nullable String targetTitle) {
        Bundle bundle;
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(context, "context");
        if (targetTitle == null || targetTitle.length() == 0) {
            return;
        }
        try {
            Object systemService = context.getSystemService(RemoteMessageConst.NOTIFICATION);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
            String packageName = context.getPackageName();
            if (activeNotifications != null) {
                for (StatusBarNotification statusBarNotification : activeNotifications) {
                    if (Intrinsics.areEqual(statusBarNotification.getPackageName(), packageName)) {
                        Notification notification = statusBarNotification.getNotification();
                        if (Intrinsics.areEqual((notification == null || (bundle = notification.extras) == null || (charSequence = bundle.getCharSequence(NotificationCompat.EXTRA_TITLE)) == null) ? null : charSequence.toString(), targetTitle)) {
                            notificationManager.cancel(statusBarNotification.getTag(), statusBarNotification.getId());
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void clearNotificationsByUrl(@NotNull Context context, @Nullable String targetUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (targetUrl == null || targetUrl.length() == 0) {
            return;
        }
        try {
            Object systemService = context.getSystemService(RemoteMessageConst.NOTIFICATION);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            StatusBarNotification[] activeNotifications = notificationManager.getActiveNotifications();
            String packageName = context.getPackageName();
            if (activeNotifications != null) {
                for (StatusBarNotification statusBarNotification : activeNotifications) {
                    if (Intrinsics.areEqual(statusBarNotification.getPackageName(), packageName)) {
                        if (Intrinsics.areEqual(statusBarNotification.getTag(), "url_" + targetUrl.hashCode())) {
                            notificationManager.cancel(statusBarNotification.getTag(), statusBarNotification.getId());
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
