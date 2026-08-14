package com.taobao.android.abilitykit.mega;

import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.abilitykit.AKIBuilderAbility;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaHubBuilder.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class MegaHubBuilder<DATA> implements AKIBuilderAbility<DATA> {
    private final Mapper mapper;
    private final String megaApi;
    private final String megaName;
    private final Lazy wrapper$delegate;

    @JvmOverloads
    public MegaHubBuilder(@NotNull String str, @NotNull String str2) {
        this(str, str2, null, 4, null);
    }

    private final MegaWrapper getWrapper() {
        return (MegaWrapper) this.wrapper$delegate.getValue();
    }

    @JvmOverloads
    public MegaHubBuilder(@NotNull String megaName, @NotNull String megaApi, @Nullable Mapper mapper) {
        Intrinsics.checkNotNullParameter(megaName, "megaName");
        Intrinsics.checkNotNullParameter(megaApi, "megaApi");
        this.megaName = megaName;
        this.megaApi = megaApi;
        this.mapper = mapper;
        this.wrapper$delegate = LazyKt__LazyJVMKt.lazy(new Function0<MegaWrapper>() { // from class: com.taobao.android.abilitykit.mega.MegaHubBuilder$wrapper$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final MegaWrapper invoke() {
                return new MegaWrapper(null, this.this$0.megaName, this.this$0.megaApi, this.this$0.mapper);
            }
        });
    }

    public /* synthetic */ MegaHubBuilder(String str, String str2, Mapper mapper, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : mapper);
    }

    @Override // com.taobao.android.abilitykit.AKIBuilderAbility
    @NotNull
    public AKBaseAbility<?> build(@Nullable DATA data) {
        return getWrapper();
    }
}
