package com.taobao.themis.kernel.utils;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSPrefetchDataManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m86443d2 = {"<anonymous>", "", "originData", "invoke"}, m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
final class TMSPrefetchDataManager$generateRequestParams$1$1 extends Lambda implements Function1<String, String> {
    final /* synthetic */ DataProvider $dataProvider;
    final /* synthetic */ TMSPrefetchDataManager this$0;

    public TMSPrefetchDataManager$generateRequestParams$1$1(TMSPrefetchDataManager tMSPrefetchDataManager, DataProvider dataProvider) {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final String invoke(@NotNull String originData) {
        Intrinsics.checkNotNullParameter(originData, "originData");
        return TMSPrefetchDataManager.access$translateTemplateParam(null, originData, null);
    }
}
