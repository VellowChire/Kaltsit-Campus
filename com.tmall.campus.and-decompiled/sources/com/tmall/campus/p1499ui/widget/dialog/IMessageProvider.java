package com.tmall.campus.p1499ui.widget.dialog;

import androidx.fragment.app.FragmentManager;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.tmall.campus.route.bean.ExtUserInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IMessageProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0007J&\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u000fJ&\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u000fJ&\u0010\u0011\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0006H¦@¢\u0006\u0002\u0010\u0012J&\u0010\u0013\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u000fJ&\u0010\u0014\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000bH¦@¢\u0006\u0002\u0010\u000f¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/IMessageProvider;", "", "getRecentUsers", "", "Lcom/tmall/campus/route/bean/ExtUserInfo;", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendAINoteShareMessage", "", "targetUserId", "", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "customJsonStr", "(Ljava/lang/String;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendCardShareMessage", "sendFlowerMessage", "(Ljava/lang/String;Landroidx/fragment/app/FragmentManager;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendLinkShareMessage", "sendPostShareMessage", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface IMessageProvider {
    @Nullable
    Object getRecentUsers(int i, @NotNull Continuation<? super List<ExtUserInfo>> continuation);

    @Nullable
    Object sendAINoteShareMessage(@NotNull String str, @NotNull FragmentManager fragmentManager, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation);

    @Nullable
    Object sendCardShareMessage(@NotNull String str, @NotNull FragmentManager fragmentManager, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation);

    @Nullable
    Object sendFlowerMessage(@NotNull String str, @NotNull FragmentManager fragmentManager, int i, @NotNull Continuation<? super Boolean> continuation);

    @Nullable
    Object sendLinkShareMessage(@NotNull String str, @NotNull FragmentManager fragmentManager, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation);

    @Nullable
    Object sendPostShareMessage(@NotNull String str, @NotNull FragmentManager fragmentManager, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation);
}
