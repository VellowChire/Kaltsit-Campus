package com.tmall.campus.utils.extensions;

import android.net.Uri;
import com.alipay.sdk.p048m.p075n.C3734a;
import java.util.Collection;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\n\u001a!\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\u0007\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\b\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0006¨\u0006\n"}, m86443d2 = {"", "key", "value", "addOrReplaceQueryParam", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "removeLineBreakAndSpace", "(Ljava/lang/String;)Ljava/lang/String;", "removeLineBreak", "removeBothEndsLineBreak", "removeBothEndsQuotation", "campus_utils_release"}, m86444k = 2, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nStringExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringExtensions.kt\ncom/tmall/campus/utils/extensions/StringExtensionsKt\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,91:1\n1099#2,3:92\n*S KotlinDebug\n*F\n+ 1 StringExtensions.kt\ncom/tmall/campus/utils/extensions/StringExtensionsKt\n*L\n49#1:92,3\n*E\n"})
public final class StringExtensionsKt {
    @NotNull
    public static final String addOrReplaceQueryParam(@NotNull String str, @NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            Uri uri = Uri.parse(str);
            String encodedQuery = uri.getEncodedQuery();
            if (encodedQuery != null && encodedQuery.length() != 0) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) StringsKt__StringsKt.split$default((CharSequence) encodedQuery, new String[]{"&"}, false, 0, 6, (Object) null));
                int size = mutableList.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        if (StringsKt__StringsJVMKt.startsWith$default((String) mutableList.get(i), key + C3734a.f5362h, false, 2, null)) {
                            mutableList.set(i, key + C3734a.f5362h + value);
                            break;
                        }
                        i++;
                    } else {
                        mutableList.add(key + C3734a.f5362h + value);
                        break;
                    }
                }
                builderBuildUpon.encodedQuery(CollectionsKt___CollectionsKt.joinToString$default(mutableList, "&", null, null, 0, null, null, 62, null));
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNull(string);
                return string;
            }
            return str + '?' + key + C3734a.f5362h + value;
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    @NotNull
    public static final String removeLineBreakAndSpace(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strReplaceAll = Pattern.compile("\\n{3,}").matcher(str).replaceAll("\n\n");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
        return StringsKt__StringsKt.trim((CharSequence) strReplaceAll).toString();
    }

    @NotNull
    public static final String removeLineBreak(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strReplaceAll = Pattern.compile("\\n{3,}").matcher(str).replaceAll("\n\n");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    @NotNull
    public static final String removeBothEndsLineBreak(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strReplaceAll = Pattern.compile("(^\n)|(\n$)").matcher(str).replaceAll("");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    @NotNull
    public static final String removeBothEndsQuotation(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String strReplaceAll = Pattern.compile("^([\"'])|([\"'])$").matcher(str).replaceAll("");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }
}
