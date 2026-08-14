package com.taobao.themis.web.runtime;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;
import kotlin.text.Typography;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TMSWebScripts.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class TMSWebScripts {

    @NotNull
    public static final TMSWebScripts INSTANCE = new TMSWebScripts();

    @NotNull
    public final String getRequiredElementsCheckJS(@NotNull List<String> requiredElements) {
        Intrinsics.checkNotNullParameter(requiredElements, "requiredElements");
        return StringsKt__IndentKt.trimIndent("\n    function checkRequiredElements(selectors) {\n      for (let i = 0; i < selectors.length; i++) {\n        const selector = selectors[i];\n        const element = document.querySelector(selector);\n        if (!element) {\n          return selector; // 只要找到一个不存在的元素就立即返回 false\n        }\n      }\n      return true; // 如果循环完成且没有返回 false，则表示所有元素都存在\n    }\n    checkRequiredElements([" + CollectionsKt___CollectionsKt.joinToString$default(requiredElements, SymbolExpUtil.SYMBOL_COMMA, null, null, 0, null, new Function1<String, CharSequence>() { // from class: com.taobao.themis.web.runtime.TMSWebScripts.getRequiredElementsCheckJS.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Typography.quote + it + Typography.quote;
            }
        }, 30, null) + "]);\n            ");
    }
}
