package com.tmall.campus.bizwebview.push;

import android.app.Activity;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.bean.CardInfo;
import com.tmall.campus.p1499ui.bean.GooseInfo;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: SimpleDialogManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/push/SimpleDialogManager;", "", "Lcom/tmall/campus/ui/bean/CardInfo;", "cardInfo", "", "showCardDialog", "(Lcom/tmall/campus/ui/bean/CardInfo;)V", "Lcom/tmall/campus/ui/bean/GooseInfo;", "gooseInfo", "showGooseDialog", "(Lcom/tmall/campus/ui/bean/GooseInfo;)V", "<init>", "()V", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class SimpleDialogManager {

    @NotNull
    public static final SimpleDialogManager INSTANCE = new SimpleDialogManager();

    public final void showCardDialog(@NotNull CardInfo cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        Activity top2 = ActivityStack.INSTANCE.getTop();
        Unit unit = null;
        if (top2 != null) {
            if (!top2.isDestroyed() && !top2.isFinishing()) {
                CoroutineExtensionsKt.launch$default(top2, Dispatchers.getMain(), (CoroutineStart) null, new SimpleDialogManager$showCardDialog$1$1(top2, cardInfo, null), 2, (Object) null);
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            Logger.e$default(Logger.INSTANCE, "SimpleDialogManager", "Cannot show dialog, no top activity found", null, 4, null);
        }
    }

    public final void showGooseDialog(@NotNull GooseInfo gooseInfo) {
        Intrinsics.checkNotNullParameter(gooseInfo, "gooseInfo");
        Activity top2 = ActivityStack.INSTANCE.getTop();
        Unit unit = null;
        if (top2 != null) {
            if (!top2.isDestroyed() && !top2.isFinishing()) {
                CoroutineExtensionsKt.launch$default(top2, Dispatchers.getMain(), (CoroutineStart) null, new SimpleDialogManager$showGooseDialog$1$1(top2, gooseInfo, null), 2, (Object) null);
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            Logger.e$default(Logger.INSTANCE, "SimpleDialogManager", "Cannot show loop dialog, no top activity found", null, 4, null);
        }
    }
}
