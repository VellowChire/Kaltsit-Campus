package com.tmall.campus.bizwebview.push;

import android.app.Activity;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.bean.CardInfo;
import com.tmall.campus.p1499ui.manager.CampusCardResManager;
import com.tmall.campus.p1499ui.widget.dialog.CampusCardDialog;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SimpleDialogManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.bizwebview.push.SimpleDialogManager$showCardDialog$1$1", m86453f = "SimpleDialogManager.kt", m86454i = {}, m86455l = {38}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
@SourceDebugExtension({"SMAP\nSimpleDialogManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimpleDialogManager.kt\ncom/tmall/campus/bizwebview/push/SimpleDialogManager$showCardDialog$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
public final class SimpleDialogManager$showCardDialog$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CardInfo $cardInfo;
    final /* synthetic */ Activity $context;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleDialogManager$showCardDialog$1$1(Activity activity, CardInfo cardInfo, Continuation<? super SimpleDialogManager$showCardDialog$1$1> continuation) {
        super(2, continuation);
        this.$context = activity;
        this.$cardInfo = cardInfo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SimpleDialogManager$showCardDialog$1$1(this.$context, this.$cardInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((SimpleDialogManager$showCardDialog$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
        } catch (Exception e) {
            Logger.e$default(Logger.INSTANCE, "SimpleDialogManager", "Show dialog failed: " + e.getMessage(), null, 4, null);
        }
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Logger logger = Logger.INSTANCE;
            Logger.e$default(logger, "SimpleDialogManager", "Show card dialog，current foreground context：" + this.$context.getClass().getSimpleName(), null, 4, null);
            ArrayList arrayList = new ArrayList();
            String frontImageUrl = this.$cardInfo.getFrontImageUrl();
            if (frontImageUrl != null) {
                Boxing.boxBoolean(arrayList.add(frontImageUrl));
            }
            String backImageUrl = this.$cardInfo.getBackImageUrl();
            if (backImageUrl != null) {
                Boxing.boxBoolean(arrayList.add(backImageUrl));
            }
            if (!arrayList.isEmpty()) {
                Logger.e$default(logger, "SimpleDialogManager", "Start downloading card images: " + arrayList, null, 4, null);
                CampusCardResManager campusCardResManager = CampusCardResManager.INSTANCE;
                this.label = 1;
                if (campusCardResManager.downloadImage(arrayList, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            CampusCardDialog.INSTANCE.newInstance(this.$context, this.$cardInfo).show();
            return Unit.INSTANCE;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Logger.e$default(Logger.INSTANCE, "SimpleDialogManager", "Card images download completed", null, 4, null);
        CampusCardDialog.INSTANCE.newInstance(this.$context, this.$cardInfo).show();
        return Unit.INSTANCE;
    }
}
