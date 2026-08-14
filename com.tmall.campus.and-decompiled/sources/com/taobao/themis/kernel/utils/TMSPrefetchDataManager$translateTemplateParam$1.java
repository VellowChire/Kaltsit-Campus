package com.taobao.themis.kernel.utils;

import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.MatchResult;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSPrefetchDataManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, m86443d2 = {"<anonymous>", "", AtomString.ATOM_EXT_match, "Lkotlin/text/MatchResult;", "invoke"}, m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
final class TMSPrefetchDataManager$translateTemplateParam$1 extends Lambda implements Function1<MatchResult, CharSequence> {
    final /* synthetic */ DataProvider $dataProvider;
    final /* synthetic */ String $param;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMSPrefetchDataManager$translateTemplateParam$1(DataProvider dataProvider, String str) {
        super(1);
        this.$param = str;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final CharSequence invoke(@NotNull MatchResult match) {
        Intrinsics.checkNotNullParameter(match, "match");
        if (match.getGroupValues().size() < 2) {
            return "";
        }
        String str = match.getGroupValues().get(1);
        if (StringsKt__StringsJVMKt.startsWith$default(str, "queryParams", false, 2, null) || Intrinsics.areEqual(str, "url")) {
            throw null;
        }
        throw new UnsupportedOperationException("unsupported parameter: " + str + ", originParam: " + this.$param);
    }
}
