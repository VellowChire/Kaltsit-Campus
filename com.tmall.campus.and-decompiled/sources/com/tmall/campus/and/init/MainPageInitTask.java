package com.tmall.campus.and.init;

import android.content.Context;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.and.p1484dp.DeepLink;
import com.tmall.campus.baseapi.chain.InitTask;
import com.tmall.campus.community.widget.WidgetDispatcher;
import com.tmall.campus.nfc.NfcDispatcher;
import com.tmall.campus.push.PushManager;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainPageInitTask.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@¢\u0006\u0002\u0010\u0007¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/and/init/MainPageInitTask;", "Lcom/tmall/campus/baseapi/chain/InitTask;", "()V", "process", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class MainPageInitTask implements InitTask {

    @NotNull
    public static final MainPageInitTask INSTANCE = new MainPageInitTask();

    @Override // com.tmall.campus.baseapi.chain.InitTask
    @Nullable
    public Object process(@NotNull Context context, @NotNull Continuation<? super Boolean> continuation) {
        if (DeepLink.INSTANCE.handle(context)) {
            return Boxing.boxBoolean(false);
        }
        if (PushManager.INSTANCE.handle(context)) {
            return Boxing.boxBoolean(false);
        }
        if (NfcDispatcher.INSTANCE.handle(context)) {
            return Boxing.boxBoolean(false);
        }
        if (WidgetDispatcher.INSTANCE.handle(context)) {
            return Boxing.boxBoolean(false);
        }
        return Boxing.boxBoolean(false);
    }
}
