package com.tmall.campus.flower;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.tmall.campus.user.biz.UserDataSpace;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: FlowerViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\u0007¢\u0006\u0004\b\n\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0013\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\u0004¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/flower/FlowerViewModel;", "Landroidx/lifecycle/ViewModel;", "", "setFlowersRead", "()V", "Landroidx/lifecycle/MutableLiveData;", "", "getUnClaimFlowers", "()Landroidx/lifecycle/MutableLiveData;", "clearTask", "<init>", "Companion", "biz_flowers_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class FlowerViewModel extends ViewModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: FlowerViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/flower/FlowerViewModel$Companion;", "", "()V", "get", "Lcom/tmall/campus/flower/FlowerViewModel;", "activity", "Landroidx/appcompat/app/AppCompatActivity;", "biz_flowers_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final FlowerViewModel get(@NotNull AppCompatActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            ViewModel viewModel = new ViewModelProvider(activity).get(FlowerViewModel.class);
            Intrinsics.checkNotNullExpressionValue(viewModel, "get(...)");
            return (FlowerViewModel) viewModel;
        }
    }

    public final void setFlowersRead() {
        UserDataSpace.INSTANCE.setUnClaimFlowersRead();
    }

    @NotNull
    public final MutableLiveData<Integer> getUnClaimFlowers() {
        return FlowerRepository.INSTANCE.getUnClaimFlowers();
    }

    public final void clearTask() {
        FlowerRepository.INSTANCE.clearTask();
    }
}
