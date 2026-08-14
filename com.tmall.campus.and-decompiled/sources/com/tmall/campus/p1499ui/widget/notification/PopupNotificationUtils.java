package com.tmall.campus.p1499ui.widget.notification;

import android.graphics.drawable.Drawable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PopupNotificationUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J5\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nR\u001e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/notification/PopupNotificationUtils;", "", "", XQRichTextView.IMAGE_URL, "Landroid/graphics/drawable/Drawable;", RemoteMessageConst.Notification.ICON, "title", "content", "Lkotlinx/coroutines/Job;", "show", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/Job;", "Ljava/lang/ref/WeakReference;", "Lcom/tmall/campus/ui/widget/notification/PopupNotification;", "notificationRef", "Ljava/lang/ref/WeakReference;", "<init>", "()V", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PopupNotificationUtils {

    @NotNull
    public static final PopupNotificationUtils INSTANCE = new PopupNotificationUtils();

    @Nullable
    public static WeakReference<PopupNotification> notificationRef;

    /* JADX INFO: renamed from: com.tmall.campus.ui.widget.notification.PopupNotificationUtils$show$1 */
    /* JADX INFO: compiled from: PopupNotificationUtils.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.notification.PopupNotificationUtils$show$1", m86453f = "PopupNotificationUtils.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $content;
        final /* synthetic */ Drawable $icon;
        final /* synthetic */ String $imageUrl;
        final /* synthetic */ String $title;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C229651(String str, Drawable drawable, String str2, String str3, Continuation<? super C229651> continuation) {
            super(2, continuation);
            this.$imageUrl = str;
            this.$icon = drawable;
            this.$title = str2;
            this.$content = str3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C229651(this.$imageUrl, this.$icon, this.$title, this.$content, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C229651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                WeakReference weakReference = PopupNotificationUtils.notificationRef;
                if ((weakReference != null ? (PopupNotification) weakReference.get() : null) == null) {
                    PopupNotificationUtils.notificationRef = new WeakReference(new PopupNotification(AppInfo.getAppContext()));
                }
                WeakReference weakReference2 = PopupNotificationUtils.notificationRef;
                PopupNotification popupNotification = weakReference2 != null ? (PopupNotification) weakReference2.get() : null;
                if (popupNotification != null) {
                    popupNotification.update(this.$imageUrl, this.$icon, this.$title, this.$content);
                }
                if (popupNotification != null) {
                    popupNotification.show();
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @NotNull
    public final Job show(@Nullable String imageUrl, @Nullable Drawable icon, @Nullable String title, @Nullable String content) {
        return CoroutineExtensionsKt.launch$default(AppInfo.getAppContext(), Dispatchers.getMain(), (CoroutineStart) null, new C229651(imageUrl, icon, title, content, null), 2, (Object) null);
    }
}
