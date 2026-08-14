package com.tmall.campus.messager;

import androidx.fragment.app.FragmentManager;
import com.didi.drouter.annotation.Service;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.tmall.campus.p1499ui.widget.dialog.IMessageProvider;
import com.tmall.campus.route.bean.ExtUserInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MessagerService.kt */
/* JADX INFO: loaded from: classes7.dex */
@Service(function = {IMessageProvider.class})
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\bJ&\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0010J&\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0010J&\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u0096@¢\u0006\u0002\u0010\u0013J&\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0010J&\u0010\u0015\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\fH\u0096@¢\u0006\u0002\u0010\u0010¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/messager/MessagerService;", "Lcom/tmall/campus/ui/widget/dialog/IMessageProvider;", "()V", "getRecentUsers", "", "Lcom/tmall/campus/route/bean/ExtUserInfo;", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendAINoteShareMessage", "", "targetUserId", "", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "customJsonStr", "(Ljava/lang/String;Landroidx/fragment/app/FragmentManager;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendCardShareMessage", "sendFlowerMessage", "(Ljava/lang/String;Landroidx/fragment/app/FragmentManager;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendLinkShareMessage", "sendPostShareMessage", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MessagerService implements IMessageProvider {
    @Override // com.tmall.campus.p1499ui.widget.dialog.IMessageProvider
    @Nullable
    public Object sendFlowerMessage(@NotNull String str, @NotNull FragmentManager fragmentManager, int i, @NotNull Continuation<? super Boolean> continuation) {
        return Messager.INSTANCE.sendFlowerMessage(str, fragmentManager, i, continuation);
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.IMessageProvider
    @Nullable
    public Object sendPostShareMessage(@NotNull String str, @NotNull FragmentManager fragmentManager, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation) {
        return Messager.INSTANCE.sendShareMessage(404, str, fragmentManager, str2, continuation);
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.IMessageProvider
    @Nullable
    public Object sendLinkShareMessage(@NotNull String str, @NotNull FragmentManager fragmentManager, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation) {
        return Messager.INSTANCE.sendShareMessage(402, str, fragmentManager, str2, continuation);
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.IMessageProvider
    @Nullable
    public Object sendCardShareMessage(@NotNull String str, @NotNull FragmentManager fragmentManager, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation) {
        return Messager.INSTANCE.sendShareMessage(403, str, fragmentManager, str2, continuation);
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.IMessageProvider
    @Nullable
    public Object sendAINoteShareMessage(@NotNull String str, @NotNull FragmentManager fragmentManager, @NotNull String str2, @NotNull Continuation<? super Boolean> continuation) {
        return Messager.INSTANCE.sendShareMessage(406, str, fragmentManager, str2, continuation);
    }

    @Override // com.tmall.campus.p1499ui.widget.dialog.IMessageProvider
    @Nullable
    public Object getRecentUsers(int i, @NotNull Continuation<? super List<ExtUserInfo>> continuation) {
        return Messager.INSTANCE.getRecentUsers(i, continuation);
    }
}
