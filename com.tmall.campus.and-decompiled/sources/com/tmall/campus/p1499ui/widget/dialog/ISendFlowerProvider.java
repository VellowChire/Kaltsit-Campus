package com.tmall.campus.p1499ui.widget.dialog;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ISendFlowerProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004JN\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00022$\b\u0002\u0010\f\u001a\u001e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tH¦@¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/ISendFlowerProvider;", "", "", "getFlowerCount", "()I", "", "bizType", "bizId", "amount", "Lkotlin/Function3;", "", "", "callback", "sendFlowers", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public interface ISendFlowerProvider {
    int getFlowerCount();

    @Nullable
    Object sendFlowers(@NotNull String str, @NotNull String str2, int i, @Nullable Function3<? super Boolean, ? super Integer, ? super String, Unit> function3, @NotNull Continuation<? super Unit> continuation);
}
