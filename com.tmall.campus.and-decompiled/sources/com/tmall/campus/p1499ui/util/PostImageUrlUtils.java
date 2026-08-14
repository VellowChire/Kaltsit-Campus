package com.tmall.campus.p1499ui.util;

import android.net.Uri;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: PostImageUrlUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m86443d2 = {"Lcom/tmall/campus/ui/util/PostImageUrlUtils;", "", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class PostImageUrlUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: PostImageUrlUtils.kt */
    @Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/ui/util/PostImageUrlUtils$Companion;", "", "()V", "PARAM_TMXY_HEIGHT", "", "PARAM_TMXY_WIDTH", "removeQueryParameters", "url", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    @SourceDebugExtension({"SMAP\nPostImageUrlUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostImageUrlUtils.kt\ncom/tmall/campus/ui/util/PostImageUrlUtils$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,26:1\n1855#2:27\n1856#2:29\n1#3:28\n*S KotlinDebug\n*F\n+ 1 PostImageUrlUtils.kt\ncom/tmall/campus/ui/util/PostImageUrlUtils$Companion\n*L\n18#1:27\n18#1:29\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final String removeQueryParameters(@NotNull String url) {
            String queryParameter;
            Intrinsics.checkNotNullParameter(url, "url");
            Uri uri = Uri.parse(url);
            Uri.Builder builderBuildUpon = uri.buildUpon();
            builderBuildUpon.clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                if (!Intrinsics.areEqual(str, "tmxy_width") && !Intrinsics.areEqual(str, "tmxy_height") && (queryParameter = uri.getQueryParameter(str)) != null) {
                    builderBuildUpon.appendQueryParameter(str, queryParameter);
                }
            }
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }
}
