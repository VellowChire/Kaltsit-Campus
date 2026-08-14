package com.tmall.campus.assistant.feel;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PageSession.kt */
/* JADX INFO: loaded from: classes7.dex */
@Keep
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/assistant/feel/PageSession;", "", "id", "", "pageName", "params", "", "latestEvent", "Lcom/tmall/campus/assistant/feel/PageEvent;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/tmall/campus/assistant/feel/PageEvent;)V", "getId", "()Ljava/lang/String;", "getLatestEvent", "()Lcom/tmall/campus/assistant/feel/PageEvent;", "getPageName", "getParams", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final /* data */ class PageSession {

    @NotNull
    private final String id;

    @Nullable
    private final PageEvent latestEvent;

    @NotNull
    private final String pageName;

    @Nullable
    private final Map<String, String> params;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PageSession copy$default(PageSession pageSession, String str, String str2, Map map, PageEvent pageEvent, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pageSession.id;
        }
        if ((i & 2) != 0) {
            str2 = pageSession.pageName;
        }
        if ((i & 4) != 0) {
            map = pageSession.params;
        }
        if ((i & 8) != 0) {
            pageEvent = pageSession.latestEvent;
        }
        return pageSession.copy(str, str2, map, pageEvent);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @Nullable
    public final Map<String, String> component3() {
        return this.params;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final PageEvent getLatestEvent() {
        return this.latestEvent;
    }

    @NotNull
    public final PageSession copy(@NotNull String id, @NotNull String pageName, @Nullable Map<String, String> params, @Nullable PageEvent latestEvent) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return new PageSession(id, pageName, params, latestEvent);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageSession)) {
            return false;
        }
        PageSession pageSession = (PageSession) other;
        return Intrinsics.areEqual(this.id, pageSession.id) && Intrinsics.areEqual(this.pageName, pageSession.pageName) && Intrinsics.areEqual(this.params, pageSession.params) && Intrinsics.areEqual(this.latestEvent, pageSession.latestEvent);
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.pageName.hashCode()) * 31;
        Map<String, String> map = this.params;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        PageEvent pageEvent = this.latestEvent;
        return iHashCode2 + (pageEvent != null ? pageEvent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PageSession(id=" + this.id + ", pageName=" + this.pageName + ", params=" + this.params + ", latestEvent=" + this.latestEvent + DinamicTokenizer.TokenRPR;
    }

    public PageSession(@NotNull String id, @NotNull String pageName, @Nullable Map<String, String> map, @Nullable PageEvent pageEvent) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.id = id;
        this.pageName = pageName;
        this.params = map;
        this.latestEvent = pageEvent;
    }

    public /* synthetic */ PageSession(String str, String str2, Map map, PageEvent pageEvent, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : map, (i & 8) != 0 ? null : pageEvent);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    @Nullable
    public final Map<String, String> getParams() {
        return this.params;
    }

    @Nullable
    public final PageEvent getLatestEvent() {
        return this.latestEvent;
    }
}
