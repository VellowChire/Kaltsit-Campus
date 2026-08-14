package com.tmall.campus.assistant.session.history.bean;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIHistoryItem.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0002\u0005\u0006¨\u0006\u0007"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/history/bean/HistoryListItem;", "", "()V", "Header", "Item", "Lcom/tmall/campus/assistant/session/history/bean/HistoryListItem$Header;", "Lcom/tmall/campus/assistant/session/history/bean/HistoryListItem$Item;", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public abstract class HistoryListItem {
    public /* synthetic */ HistoryListItem(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: compiled from: AIHistoryItem.kt */
    @Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\r\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0004¨\u0006\u0012"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/history/bean/HistoryListItem$Header;", "Lcom/tmall/campus/assistant/session/history/bean/HistoryListItem;", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "getTitle", "<init>", "(Ljava/lang/String;)V", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class Header extends HistoryListItem {

        @NotNull
        public final String title;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Header) && Intrinsics.areEqual(this.title, ((Header) other).title);
        }

        public int hashCode() {
            return this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(title=" + this.title + DinamicTokenizer.TokenRPR;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Header(@NotNull String title) {
            super(null);
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }
    }

    public HistoryListItem() {
    }

    /* JADX INFO: compiled from: AIHistoryItem.kt */
    @Metadata(m86442d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/assistant/session/history/bean/HistoryListItem$Item;", "Lcom/tmall/campus/assistant/session/history/bean/HistoryListItem;", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/tmall/campus/assistant/session/history/bean/HistoryItem;", "historyItem", "Lcom/tmall/campus/assistant/session/history/bean/HistoryItem;", "getHistoryItem", "()Lcom/tmall/campus/assistant/session/history/bean/HistoryItem;", "<init>", "(Lcom/tmall/campus/assistant/session/history/bean/HistoryItem;)V", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class Item extends HistoryListItem {

        @NotNull
        public final HistoryItem historyItem;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Item) && Intrinsics.areEqual(this.historyItem, ((Item) other).historyItem);
        }

        public int hashCode() {
            return this.historyItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(historyItem=" + this.historyItem + DinamicTokenizer.TokenRPR;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Item(@NotNull HistoryItem historyItem) {
            super(null);
            Intrinsics.checkNotNullParameter(historyItem, "historyItem");
            this.historyItem = historyItem;
        }

        @NotNull
        public final HistoryItem getHistoryItem() {
            return this.historyItem;
        }
    }
}
