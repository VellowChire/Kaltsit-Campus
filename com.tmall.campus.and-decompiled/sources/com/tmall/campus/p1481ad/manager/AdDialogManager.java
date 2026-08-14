package com.tmall.campus.p1481ad.manager;

import androidx.fragment.app.FragmentManager;
import com.tmall.campus.p1481ad.bean.AdResourceCode;
import com.tmall.campus.p1481ad.dialog.OperateAdDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdDialogManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010JU\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\u0016\b\u0002\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/ad/manager/AdDialogManager;", "", "Landroidx/fragment/app/FragmentManager;", "manager", "Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;", "data", "", "nodeId", "Lkotlin/Function1;", "", "", "listener", "clickListener", "showDialog", "(Landroidx/fragment/app/FragmentManager;Lcom/tmall/campus/ad/bean/AdResourceCode$AdResource;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "<init>", "()V", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AdDialogManager {

    @NotNull
    public static final AdDialogManager INSTANCE = new AdDialogManager();

    public final void showDialog(@NotNull FragmentManager manager, @NotNull AdResourceCode.AdResource data, @NotNull String nodeId, @Nullable final Function1<? super Boolean, Unit> listener, @Nullable Function1<? super String, Unit> clickListener) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        OperateAdDialog operateAdDialogCreate = OperateAdDialog.INSTANCE.create(data, nodeId);
        operateAdDialogCreate.setCloseListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.ad.manager.AdDialogManager.showDialog.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                Function1<Boolean, Unit> function1 = listener;
                if (function1 != null) {
                    function1.invoke(Boolean.valueOf(z));
                }
            }
        });
        operateAdDialogCreate.setOnItemClickListener(clickListener);
        operateAdDialogCreate.show(manager, "AdDialogManager");
    }
}
