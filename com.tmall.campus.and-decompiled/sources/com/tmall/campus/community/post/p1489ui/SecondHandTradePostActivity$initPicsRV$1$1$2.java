package com.tmall.campus.community.post.p1489ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tmall.campus.photoselector.MediaFile;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SecondHandTradePostActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\n¢\u0006\u0002\b\u0007"}, m86443d2 = {"<anonymous>", "", "size", "", "list", "", "Lcom/tmall/campus/photoselector/MediaFile;", "invoke"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SecondHandTradePostActivity$initPicsRV$1$1$2 extends Lambda implements Function2<Integer, List<? extends MediaFile>, Unit> {
    final /* synthetic */ SecondHandTradePostActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SecondHandTradePostActivity$initPicsRV$1$1$2(SecondHandTradePostActivity secondHandTradePostActivity) {
        super(2);
        this.this$0 = secondHandTradePostActivity;
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: invoke */
    public /* bridge */ /* synthetic */ Unit mo86887invoke(Integer num, List<? extends MediaFile> list) {
        invoke(num.intValue(), (List<MediaFile>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(final int i, @Nullable List<MediaFile> list) {
        if ((i == 2 || i >= 3) && i != this.this$0.selectedPicSize) {
            RecyclerView recyclerView = this.this$0.rvMediaFiles;
            if (recyclerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rvMediaFiles");
                recyclerView = null;
            }
            final SecondHandTradePostActivity secondHandTradePostActivity = this.this$0;
            recyclerView.post(new Runnable() { // from class: com.tmall.campus.community.post.ui.SecondHandTradePostActivity$initPicsRV$1$1$2$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    SecondHandTradePostActivity$initPicsRV$1$1$2.invoke$lambda$0(secondHandTradePostActivity, i);
                }
            });
        }
        this.this$0.selectedPicSize = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(SecondHandTradePostActivity this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateLayoutManager(i);
    }
}
