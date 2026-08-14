package com.tmall.campus.assistant.chat;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.assistant.chat.card.CardViewProvider;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AICardCollector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00110\u0006j\b\u0012\u0004\u0012\u00020\u0011`\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00110\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0005\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/AICardCollector;", "", "()V", "currMatchedIndex", "", "currMatchingCards", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "currMatchingStr", "isInMatchMode", "", "isMatchCompleted", "matchedCardType", "pendingCardType", "pendingText", "getTextComponents", "Lcom/tmall/campus/assistant/chat/AICardCollector$CardMatchResult;", "text", "process", "", DXBindingXConstant.RESET, "", "startMatch", "CardMatchResult", "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAICardCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AICardCollector.kt\ncom/tmall/campus/assistant/chat/AICardCollector\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,255:1\n1054#2:256\n1054#2:257\n*S KotlinDebug\n*F\n+ 1 AICardCollector.kt\ncom/tmall/campus/assistant/chat/AICardCollector\n*L\n31#1:256\n136#1:257\n*E\n"})
public final class AICardCollector {
    public static int currMatchedIndex;
    public static boolean isInMatchMode;
    public static boolean isMatchCompleted;

    @Nullable
    public static String matchedCardType;

    @Nullable
    public static String pendingCardType;

    @NotNull
    public static final AICardCollector INSTANCE = new AICardCollector();

    @NotNull
    public static String currMatchingStr = "";

    @NotNull
    public static String pendingText = "";

    @NotNull
    public static final ArrayList<String> currMatchingCards = new ArrayList<>();

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final ArrayList<CardMatchResult> getTextComponents(@Nullable String text) {
        String str;
        int length;
        ArrayList<CardMatchResult> arrayList = new ArrayList<>();
        if (text != null && text.length() != 0) {
            int i = 2;
            String str2 = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            Object[] objArr5 = 0;
            Object[] objArr6 = 0;
            Object[] objArr7 = 0;
            Object[] objArr8 = 0;
            Object[] objArr9 = 0;
            try {
                List<String> supportCards = CardViewProvider.INSTANCE.getSupportCards();
                if (supportCards.isEmpty()) {
                    arrayList.add(new CardMatchResult(text, str2, i, objArr9 == true ? 1 : 0));
                    return arrayList;
                }
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(supportCards, new Comparator() { // from class: com.tmall.campus.assistant.chat.AICardCollector$getTextComponents$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((String) t2).length()), Integer.valueOf(((String) t).length()));
                    }
                });
                int length2 = text.length();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i2 >= length2) {
                        break;
                    }
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) text, Typography.less, i2, false, 4, (Object) null);
                    if (iIndexOf$default != -1) {
                        if (iIndexOf$default > i3) {
                            String strSubstring = text.substring(i3, iIndexOf$default);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            arrayList.add(new CardMatchResult(strSubstring, objArr8 == true ? 1 : 0, i, objArr7 == true ? 1 : 0));
                        }
                        Iterator it = listSortedWith.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                str = null;
                                length = 0;
                                break;
                            }
                            str = (String) it.next();
                            length = str.length();
                            if (iIndexOf$default + length <= length2) {
                                for (int i4 = 0; i4 < length; i4++) {
                                    if (text.charAt(iIndexOf$default + i4) != str.charAt(i4)) {
                                        break;
                                    }
                                }
                                break;
                            }
                        }
                        if (str != null) {
                            arrayList.add(new CardMatchResult(null, str));
                            i3 = iIndexOf$default + length;
                        } else {
                            arrayList.add(new CardMatchResult("<", objArr6 == true ? 1 : 0, i, objArr5 == true ? 1 : 0));
                            i3 = iIndexOf$default + 1;
                        }
                        i2 = i3;
                    } else if (i3 < length2) {
                        String strSubstring2 = text.substring(i3);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        arrayList.add(new CardMatchResult(strSubstring2, objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0));
                    }
                }
                return arrayList;
            } catch (Exception unused) {
                arrayList.clear();
                arrayList.add(new CardMatchResult(text, objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public final List<CardMatchResult> process(@Nullable String text) {
        String strSubstring;
        ArrayList arrayList = new ArrayList();
        int i = 2;
        String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        Object[] objArr6 = 0;
        Object[] objArr7 = 0;
        Object[] objArr8 = 0;
        Object[] objArr9 = 0;
        Object[] objArr10 = 0;
        Object[] objArr11 = 0;
        if (text == null || text.length() == 0) {
            arrayList.add(new CardMatchResult(text, objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0));
            return arrayList;
        }
        if (isMatchCompleted) {
            arrayList.add(new CardMatchResult(text, str, i, objArr11 == true ? 1 : 0));
            return arrayList;
        }
        if (isInMatchMode) {
            currMatchingStr = text;
            strSubstring = null;
        } else {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) text, Typography.less, 0, false, 6, (Object) null);
            if (iIndexOf$default == -1) {
                arrayList.add(new CardMatchResult(text, objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0));
                return arrayList;
            }
            isInMatchMode = true;
            if (iIndexOf$default > 0) {
                strSubstring = text.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            } else {
                strSubstring = null;
            }
            String strSubstring2 = text.substring(iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            currMatchingStr = strSubstring2;
            ArrayList<String> arrayList2 = currMatchingCards;
            if (arrayList2.isEmpty()) {
                arrayList2.addAll(CollectionsKt___CollectionsKt.sortedWith(CardViewProvider.INSTANCE.getSupportCards(), new Comparator() { // from class: com.tmall.campus.assistant.chat.AICardCollector$process$$inlined$sortedByDescending$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((String) t2).length()), Integer.valueOf(((String) t).length()));
                    }
                }));
            }
        }
        startMatch();
        if (!isMatchCompleted) {
            if (strSubstring != null) {
                arrayList.add(new CardMatchResult(strSubstring, objArr10 == true ? 1 : 0, i, objArr9 == true ? 1 : 0));
            }
            return arrayList;
        }
        if (strSubstring != null) {
            arrayList.add(new CardMatchResult(strSubstring, objArr8 == true ? 1 : 0, i, objArr7 == true ? 1 : 0));
        }
        arrayList.add(new CardMatchResult(null, matchedCardType));
        if (pendingText.length() > 0) {
            arrayList.add(new CardMatchResult(pendingText, objArr6 == true ? 1 : 0, i, objArr5 == true ? 1 : 0));
        }
        reset();
        return arrayList;
    }

    public final void startMatch() {
        String strSubstring;
        if (currMatchingCards.isEmpty()) {
            isInMatchMode = false;
            isMatchCompleted = true;
            return;
        }
        int length = currMatchingStr.length();
        ArrayList arrayList = new ArrayList();
        int length2 = currMatchingStr.length();
        for (int i = 0; i < length2 && !isMatchCompleted; i++) {
            char cCharAt = currMatchingStr.charAt(i);
            int i2 = currMatchedIndex + i;
            for (String str : currMatchingCards) {
                if (i2 < str.length() && str.charAt(i2) == cCharAt) {
                    if (i2 == str.length() - 1) {
                        isMatchCompleted = true;
                        matchedCardType = str;
                        int i3 = currMatchedIndex + i + 1;
                        if (pendingText.length() > i3) {
                            strSubstring = pendingText.substring(i3);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        } else {
                            strSubstring = "";
                        }
                        pendingText = strSubstring;
                        return;
                    }
                    Intrinsics.checkNotNull(str);
                    arrayList.add(str);
                }
            }
            ArrayList<String> arrayList2 = currMatchingCards;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            arrayList.clear();
            if (arrayList2.isEmpty()) {
                isInMatchMode = false;
                isMatchCompleted = true;
                return;
            }
        }
        currMatchedIndex += length;
        if (pendingText.length() == 0) {
            pendingText = currMatchingStr;
            return;
        }
        String str2 = pendingText + currMatchingStr;
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        pendingText = str2;
    }

    public final void reset() {
        isInMatchMode = false;
        isMatchCompleted = false;
        currMatchedIndex = 0;
        currMatchingStr = "";
        pendingText = "";
        currMatchingCards.clear();
        matchedCardType = null;
        pendingCardType = null;
    }

    /* JADX INFO: compiled from: AICardCollector.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0006\u0010\u0013\u001a\u00020\u000fJ\u0006\u0010\u0014\u001a\u00020\u000fJ\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u0007\"\u0004\b\t\u0010\n¨\u0006\u0016"}, m86443d2 = {"Lcom/tmall/campus/assistant/chat/AICardCollector$CardMatchResult;", "", "text", "", "matchCardType", "(Ljava/lang/String;Ljava/lang/String;)V", "getMatchCardType", "()Ljava/lang/String;", "getText", "setText", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "isCard", "isText", AtomString.ATOM_toString, "biz_assistant_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class CardMatchResult {

        @Nullable
        private final String matchCardType;

        @Nullable
        private String text;

        public static /* synthetic */ CardMatchResult copy$default(CardMatchResult cardMatchResult, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = cardMatchResult.text;
            }
            if ((i & 2) != 0) {
                str2 = cardMatchResult.matchCardType;
            }
            return cardMatchResult.copy(str, str2);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMatchCardType() {
            return this.matchCardType;
        }

        @NotNull
        public final CardMatchResult copy(@Nullable String text, @Nullable String matchCardType) {
            return new CardMatchResult(text, matchCardType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CardMatchResult)) {
                return false;
            }
            CardMatchResult cardMatchResult = (CardMatchResult) other;
            return Intrinsics.areEqual(this.text, cardMatchResult.text) && Intrinsics.areEqual(this.matchCardType, cardMatchResult.matchCardType);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.matchCardType;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CardMatchResult(text=" + this.text + ", matchCardType=" + this.matchCardType + DinamicTokenizer.TokenRPR;
        }

        public CardMatchResult(@Nullable String str, @Nullable String str2) {
            this.text = str;
            this.matchCardType = str2;
        }

        public /* synthetic */ CardMatchResult(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i & 2) != 0 ? null : str2);
        }

        @Nullable
        public final String getMatchCardType() {
            return this.matchCardType;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        public final void setText(@Nullable String str) {
            this.text = str;
        }

        public final boolean isText() {
            String str = this.text;
            String string = str != null ? StringsKt__StringsKt.trim((CharSequence) str).toString() : null;
            return (string == null || string.length() == 0 || this.matchCardType != null) ? false : true;
        }

        public final boolean isCard() {
            String str = this.text;
            return (str == null || str.length() == 0) && this.matchCardType != null;
        }
    }
}
