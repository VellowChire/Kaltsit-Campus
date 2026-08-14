package androidx.paging;

import androidx.paging.LoadState;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PageEvent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002:\u0003\u000f\u0010\u0011B\u0007\b\u0004¢\u0006\u0002\u0010\u0003J;\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJK\u0010\n\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0000\"\b\b\u0001\u0010\u000b*\u00020\u00022(\u0010\f\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\r0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJE\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u000b0\u0000\"\b\b\u0001\u0010\u000b*\u00020\u00022\"\u0010\f\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\t\u0082\u0001\u0003\u0012\u0013\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, m86443d2 = {"Landroidx/paging/PageEvent;", "T", "", "()V", AtomString.ATOM_EXT_filter, "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AtomString.ATOM_EXT_flatMap, "R", "transform", "", AtomString.ATOM_EXT_map, "Drop", "Insert", "LoadStateUpdate", "Landroidx/paging/PageEvent$Insert;", "Landroidx/paging/PageEvent$Drop;", "Landroidx/paging/PageEvent$LoadStateUpdate;", "paging-common"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
public abstract class PageEvent<T> {
    public /* synthetic */ PageEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ Object filter$suspendImpl(PageEvent pageEvent, Function2 function2, Continuation continuation) {
        return pageEvent;
    }

    public static /* synthetic */ Object flatMap$suspendImpl(PageEvent pageEvent, Function2 function2, Continuation continuation) {
        return pageEvent;
    }

    public static /* synthetic */ Object map$suspendImpl(PageEvent pageEvent, Function2 function2, Continuation continuation) {
        return pageEvent;
    }

    @Nullable
    public Object filter(@NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @NotNull Continuation<? super PageEvent<T>> continuation) {
        return filter$suspendImpl(this, function2, continuation);
    }

    @Nullable
    public <R> Object flatMap(@NotNull Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function2, @NotNull Continuation<? super PageEvent<R>> continuation) {
        return flatMap$suspendImpl(this, function2, continuation);
    }

    @Nullable
    public <R> Object map(@NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super PageEvent<R>> continuation) {
        return map$suspendImpl(this, function2, continuation);
    }

    private PageEvent() {
    }

    /* JADX INFO: compiled from: PageEvent.kt */
    @Metadata(m86442d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\b\u0018\u0000 5*\b\b\u0001\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u00015BG\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000fJ\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0015\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b0\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\nHÆ\u0003J\t\u0010\u001d\u001a\u00020\nHÆ\u0003J\t\u0010\u001e\u001a\u00020\rHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\rHÆ\u0003JY\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0002HÖ\u0003J;\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00010\u00032\"\u0010%\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0'\u0012\u0006\u0012\u0004\u0018\u00010\u00020&H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010(JK\u0010)\u001a\b\u0012\u0004\u0012\u0002H*0\u0003\"\b\b\u0002\u0010**\u00020\u00022(\u0010+\u001a$\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H*0,0'\u0012\u0006\u0012\u0004\u0018\u00010\u00020&H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010(J\t\u0010-\u001a\u00020\nHÖ\u0001JE\u0010.\u001a\b\u0012\u0004\u0012\u0002H*0\u0003\"\b\b\u0002\u0010**\u00020\u00022\"\u0010+\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H*0'\u0012\u0006\u0012\u0004\u0018\u00010\u00020&H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010(J9\u0010/\u001a\b\u0012\u0004\u0012\u0002H*0\u0000\"\b\b\u0002\u0010**\u00020\u00022\u001e\u0010+\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b\u0012\n\u0012\b\u0012\u0004\u0012\u0002H*0\b00H\u0082\bJ\t\u00101\u001a\u000202HÖ\u0001JM\u00103\u001a\b\u0012\u0004\u0012\u0002H*0\u0000\"\b\b\u0002\u0010**\u00020\u00022*\u0010+\u001a&\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b0\u0007\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H*0\b0\u000700H\u0080\bø\u0001\u0001¢\u0006\u0002\b4R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000b\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b\u009920\u0001¨\u00066"}, m86443d2 = {"Landroidx/paging/PageEvent$Insert;", "T", "", "Landroidx/paging/PageEvent;", "loadType", "Landroidx/paging/LoadType;", "pages", "", "Landroidx/paging/TransformablePage;", "placeholdersBefore", "", "placeholdersAfter", "sourceLoadStates", "Landroidx/paging/LoadStates;", "mediatorLoadStates", "(Landroidx/paging/LoadType;Ljava/util/List;IILandroidx/paging/LoadStates;Landroidx/paging/LoadStates;)V", "getLoadType", "()Landroidx/paging/LoadType;", "getMediatorLoadStates", "()Landroidx/paging/LoadStates;", "getPages", "()Ljava/util/List;", "getPlaceholdersAfter", "()I", "getPlaceholdersBefore", "getSourceLoadStates", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", AtomString.ATOM_EXT_filter, "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AtomString.ATOM_EXT_flatMap, "R", "transform", "", "hashCode", AtomString.ATOM_EXT_map, "mapPages", "Lkotlin/Function1;", AtomString.ATOM_toString, "", "transformPages", "transformPages$paging_common", "Companion", "paging-common"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
    public static final /* data */ class Insert<T> extends PageEvent<T> {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;

        @NotNull
        private static final Insert<Object> EMPTY_REFRESH_LOCAL;

        @NotNull
        private final LoadType loadType;

        @Nullable
        private final LoadStates mediatorLoadStates;

        @NotNull
        private final List<TransformablePage<T>> pages;
        private final int placeholdersAfter;
        private final int placeholdersBefore;

        @NotNull
        private final LoadStates sourceLoadStates;

        public /* synthetic */ Insert(LoadType loadType, List list, int i, int i2, LoadStates loadStates, LoadStates loadStates2, DefaultConstructorMarker defaultConstructorMarker) {
            this(loadType, list, i, i2, loadStates, loadStates2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Insert copy$default(Insert insert, LoadType loadType, List list, int i, int i2, LoadStates loadStates, LoadStates loadStates2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                loadType = insert.loadType;
            }
            if ((i3 & 2) != 0) {
                list = insert.pages;
            }
            List list2 = list;
            if ((i3 & 4) != 0) {
                i = insert.placeholdersBefore;
            }
            int i4 = i;
            if ((i3 & 8) != 0) {
                i2 = insert.placeholdersAfter;
            }
            int i5 = i2;
            if ((i3 & 16) != 0) {
                loadStates = insert.sourceLoadStates;
            }
            LoadStates loadStates3 = loadStates;
            if ((i3 & 32) != 0) {
                loadStates2 = insert.mediatorLoadStates;
            }
            return insert.copy(loadType, list2, i4, i5, loadStates3, loadStates2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LoadType getLoadType() {
            return this.loadType;
        }

        @NotNull
        public final List<TransformablePage<T>> component2() {
            return this.pages;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getPlaceholdersBefore() {
            return this.placeholdersBefore;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getPlaceholdersAfter() {
            return this.placeholdersAfter;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LoadStates getSourceLoadStates() {
            return this.sourceLoadStates;
        }

        @Nullable
        /* JADX INFO: renamed from: component6, reason: from getter */
        public final LoadStates getMediatorLoadStates() {
            return this.mediatorLoadStates;
        }

        @NotNull
        public final Insert<T> copy(@NotNull LoadType loadType, @NotNull List<TransformablePage<T>> pages, int placeholdersBefore, int placeholdersAfter, @NotNull LoadStates sourceLoadStates, @Nullable LoadStates mediatorLoadStates) {
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            Intrinsics.checkNotNullParameter(pages, "pages");
            Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
            return new Insert<>(loadType, pages, placeholdersBefore, placeholdersAfter, sourceLoadStates, mediatorLoadStates);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Insert)) {
                return false;
            }
            Insert insert = (Insert) other;
            return this.loadType == insert.loadType && Intrinsics.areEqual(this.pages, insert.pages) && this.placeholdersBefore == insert.placeholdersBefore && this.placeholdersAfter == insert.placeholdersAfter && Intrinsics.areEqual(this.sourceLoadStates, insert.sourceLoadStates) && Intrinsics.areEqual(this.mediatorLoadStates, insert.mediatorLoadStates);
        }

        public int hashCode() {
            int iHashCode = ((((((((this.loadType.hashCode() * 31) + this.pages.hashCode()) * 31) + Integer.hashCode(this.placeholdersBefore)) * 31) + Integer.hashCode(this.placeholdersAfter)) * 31) + this.sourceLoadStates.hashCode()) * 31;
            LoadStates loadStates = this.mediatorLoadStates;
            return iHashCode + (loadStates == null ? 0 : loadStates.hashCode());
        }

        @NotNull
        public String toString() {
            return "Insert(loadType=" + this.loadType + ", pages=" + this.pages + ", placeholdersBefore=" + this.placeholdersBefore + ", placeholdersAfter=" + this.placeholdersAfter + ", sourceLoadStates=" + this.sourceLoadStates + ", mediatorLoadStates=" + this.mediatorLoadStates + DinamicTokenizer.TokenRPR;
        }

        public /* synthetic */ Insert(LoadType loadType, List list, int i, int i2, LoadStates loadStates, LoadStates loadStates2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(loadType, list, i, i2, loadStates, (i3 & 32) != 0 ? null : loadStates2);
        }

        @NotNull
        public final LoadType getLoadType() {
            return this.loadType;
        }

        @NotNull
        public final List<TransformablePage<T>> getPages() {
            return this.pages;
        }

        public final int getPlaceholdersBefore() {
            return this.placeholdersBefore;
        }

        public final int getPlaceholdersAfter() {
            return this.placeholdersAfter;
        }

        @NotNull
        public final LoadStates getSourceLoadStates() {
            return this.sourceLoadStates;
        }

        @Nullable
        public final LoadStates getMediatorLoadStates() {
            return this.mediatorLoadStates;
        }

        private Insert(LoadType loadType, List<TransformablePage<T>> list, int i, int i2, LoadStates loadStates, LoadStates loadStates2) {
            super(null);
            this.loadType = loadType;
            this.pages = list;
            this.placeholdersBefore = i;
            this.placeholdersAfter = i2;
            this.sourceLoadStates = loadStates;
            this.mediatorLoadStates = loadStates2;
            if (!(loadType == LoadType.APPEND || i >= 0)) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("Prepend insert defining placeholdersBefore must be > 0, but was ", Integer.valueOf(getPlaceholdersBefore())).toString());
            }
            if (!(loadType == LoadType.PREPEND || i2 >= 0)) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("Append insert defining placeholdersAfter must be > 0, but was ", Integer.valueOf(getPlaceholdersAfter())).toString());
            }
            if (!(loadType != LoadType.REFRESH || (list.isEmpty() ^ true))) {
                throw new IllegalArgumentException("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.".toString());
            }
        }

        @NotNull
        public final <R> Insert<R> transformPages$paging_common(@NotNull Function1<? super List<TransformablePage<T>>, ? extends List<TransformablePage<R>>> transform) {
            Intrinsics.checkNotNullParameter(transform, "transform");
            return new Insert<>(getLoadType(), transform.invoke(getPages()), getPlaceholdersBefore(), getPlaceholdersAfter(), getSourceLoadStates(), getMediatorLoadStates(), null);
        }

        private final <R> Insert<R> mapPages(Function1<? super TransformablePage<T>, TransformablePage<R>> transform) {
            LoadType loadType = getLoadType();
            List<TransformablePage<T>> pages = getPages();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(pages, 10));
            Iterator<T> it = pages.iterator();
            while (it.hasNext()) {
                arrayList.add(transform.invoke(it.next()));
            }
            return new Insert<>(loadType, arrayList, getPlaceholdersBefore(), getPlaceholdersAfter(), getSourceLoadStates(), getMediatorLoadStates(), null);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0091  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x00f0  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0108  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0091 -> B:18:0x00b4). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00de -> B:24:0x00e6). Please report as a decompilation issue!!! */
        @Override // androidx.paging.PageEvent
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public <R> Object map(@NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super PageEvent<R>> continuation) {
            PageEvent$Insert$map$1 pageEvent$Insert$map$1;
            Insert<T> insert;
            Collection arrayList;
            Iterator<T> it;
            LoadType loadType;
            Insert<T> insert2;
            Function2<? super T, ? super Continuation<? super R>, ? extends Object> function22;
            if (continuation instanceof PageEvent$Insert$map$1) {
                pageEvent$Insert$map$1 = (PageEvent$Insert$map$1) continuation;
                int i = pageEvent$Insert$map$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    pageEvent$Insert$map$1.label = i - Integer.MIN_VALUE;
                    insert = this;
                } else {
                    insert = this;
                    pageEvent$Insert$map$1 = new PageEvent$Insert$map$1(insert, continuation);
                }
            }
            Object obj = pageEvent$Insert$map$1.result;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = pageEvent$Insert$map$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                LoadType loadType2 = getLoadType();
                List<TransformablePage<T>> pages = getPages();
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(pages, 10));
                it = pages.iterator();
                loadType = loadType2;
                insert2 = insert;
                function22 = function2;
                if (it.hasNext()) {
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Collection collection = (Collection) pageEvent$Insert$map$1.L$10;
                Collection collection2 = (Collection) pageEvent$Insert$map$1.L$9;
                Iterator<T> it2 = (Iterator) pageEvent$Insert$map$1.L$8;
                Collection collection3 = (Collection) pageEvent$Insert$map$1.L$7;
                int[] originalPageOffsets = (int[]) pageEvent$Insert$map$1.L$6;
                TransformablePage transformablePage = (TransformablePage) pageEvent$Insert$map$1.L$5;
                Iterator<T> it3 = (Iterator) pageEvent$Insert$map$1.L$4;
                Collection collection4 = (Collection) pageEvent$Insert$map$1.L$3;
                LoadType loadType3 = (LoadType) pageEvent$Insert$map$1.L$2;
                Insert<T> insert3 = (Insert) pageEvent$Insert$map$1.L$1;
                Function2<? super T, ? super Continuation<? super R>, ? extends Object> function23 = (Function2) pageEvent$Insert$map$1.L$0;
                ResultKt.throwOnFailure(obj);
                TransformablePage transformablePage2 = transformablePage;
                Iterator<T> it4 = it2;
                LoadType loadType4 = loadType3;
                Collection collection5 = collection3;
                Insert<T> insert4 = insert3;
                collection2.add(obj);
                function22 = function23;
                Iterator<T> it5 = it3;
                Collection collection6 = collection4;
                Collection arrayList2 = collection5;
                TransformablePage transformablePage3 = transformablePage2;
                if (it4.hasNext()) {
                    T next = it4.next();
                    pageEvent$Insert$map$1.L$0 = function22;
                    pageEvent$Insert$map$1.L$1 = insert4;
                    pageEvent$Insert$map$1.L$2 = loadType4;
                    pageEvent$Insert$map$1.L$3 = collection6;
                    pageEvent$Insert$map$1.L$4 = it5;
                    pageEvent$Insert$map$1.L$5 = transformablePage3;
                    pageEvent$Insert$map$1.L$6 = originalPageOffsets;
                    pageEvent$Insert$map$1.L$7 = arrayList2;
                    pageEvent$Insert$map$1.L$8 = it4;
                    pageEvent$Insert$map$1.L$9 = arrayList2;
                    pageEvent$Insert$map$1.L$10 = collection;
                    pageEvent$Insert$map$1.label = 1;
                    Object objMo86887invoke = function22.mo86887invoke(next, pageEvent$Insert$map$1);
                    if (objMo86887invoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    transformablePage2 = transformablePage3;
                    collection4 = collection6;
                    collection2 = arrayList2;
                    it3 = it5;
                    function23 = function22;
                    obj = objMo86887invoke;
                    collection5 = collection2;
                    collection2.add(obj);
                    function22 = function23;
                    Iterator<T> it52 = it3;
                    Collection collection62 = collection4;
                    Collection arrayList22 = collection5;
                    TransformablePage transformablePage32 = transformablePage2;
                    if (it4.hasNext()) {
                        collection.add(new TransformablePage(originalPageOffsets, (List) arrayList22, transformablePage32.getHintOriginalPageOffset(), transformablePage32.getHintOriginalIndices()));
                        it = it52;
                        arrayList = collection62;
                        loadType = loadType4;
                        insert2 = insert4;
                        if (it.hasNext()) {
                            return new Insert(loadType, (List) arrayList, insert2.getPlaceholdersBefore(), insert2.getPlaceholdersAfter(), insert2.getSourceLoadStates(), insert2.getMediatorLoadStates(), null);
                        }
                        TransformablePage transformablePage4 = (TransformablePage) it.next();
                        originalPageOffsets = transformablePage4.getOriginalPageOffsets();
                        List<T> data = transformablePage4.getData();
                        arrayList22 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(data, 10));
                        it4 = data.iterator();
                        transformablePage32 = transformablePage4;
                        insert4 = insert2;
                        loadType4 = loadType;
                        collection62 = arrayList;
                        it52 = it;
                        collection = collection62;
                        if (it4.hasNext()) {
                        }
                    }
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00c7  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x012b A[LOOP:0: B:34:0x0121->B:36:0x012b, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:38:0x013e  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0155  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x009e -> B:18:0x00c1). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00fb -> B:27:0x0108). Please report as a decompilation issue!!! */
        @Override // androidx.paging.PageEvent
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public <R> Object flatMap(@NotNull Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function2, @NotNull Continuation<? super PageEvent<R>> continuation) {
            PageEvent$Insert$flatMap$1 pageEvent$Insert$flatMap$1;
            Collection arrayList;
            Iterator<T> it;
            Insert<T> insert;
            LoadType loadType;
            Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function22;
            Integer num;
            if (continuation instanceof PageEvent$Insert$flatMap$1) {
                pageEvent$Insert$flatMap$1 = (PageEvent$Insert$flatMap$1) continuation;
                int i = pageEvent$Insert$flatMap$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    pageEvent$Insert$flatMap$1.label = i - Integer.MIN_VALUE;
                } else {
                    pageEvent$Insert$flatMap$1 = new PageEvent$Insert$flatMap$1(this, continuation);
                }
            }
            Object obj = pageEvent$Insert$flatMap$1.result;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = pageEvent$Insert$flatMap$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                LoadType loadType2 = getLoadType();
                List<TransformablePage<T>> pages = getPages();
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(pages, 10));
                it = pages.iterator();
                insert = this;
                loadType = loadType2;
                function22 = function2;
                if (it.hasNext()) {
                }
            } else if (i2 == 1) {
                int i3 = pageEvent$Insert$flatMap$1.I$1;
                int i4 = pageEvent$Insert$flatMap$1.I$0;
                Collection collection = (Collection) pageEvent$Insert$flatMap$1.L$10;
                Collection collection2 = (Collection) pageEvent$Insert$flatMap$1.L$9;
                Iterator<T> it2 = (Iterator) pageEvent$Insert$flatMap$1.L$8;
                List list = (List) pageEvent$Insert$flatMap$1.L$7;
                List list2 = (List) pageEvent$Insert$flatMap$1.L$6;
                TransformablePage transformablePage = (TransformablePage) pageEvent$Insert$flatMap$1.L$5;
                Iterator<T> it3 = (Iterator) pageEvent$Insert$flatMap$1.L$4;
                Collection collection3 = (Collection) pageEvent$Insert$flatMap$1.L$3;
                LoadType loadType3 = (LoadType) pageEvent$Insert$flatMap$1.L$2;
                Insert<T> insert2 = (Insert) pageEvent$Insert$flatMap$1.L$1;
                Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function23 = (Function2) pageEvent$Insert$flatMap$1.L$0;
                ResultKt.throwOnFailure(obj);
                TransformablePage transformablePage2 = transformablePage;
                List list3 = list;
                Iterator<T> it4 = it2;
                List list4 = list2;
                int iIntValue = i3;
                PageEvent$Insert$flatMap$1 pageEvent$Insert$flatMap$12 = pageEvent$Insert$flatMap$1;
                Function2<? super T, ? super Continuation<? super Iterable<? extends R>>, ? extends Object> function24 = function23;
                insert = insert2;
                loadType = loadType3;
                int i5 = i4;
                CollectionsKt__MutableCollectionsKt.addAll(collection2, (Iterable) obj);
                List<Integer> hintOriginalIndices = transformablePage2.getHintOriginalIndices();
                if (hintOriginalIndices != null && (num = hintOriginalIndices.get(iIntValue)) != null) {
                    iIntValue = num.intValue();
                }
                while (list4.size() < list3.size()) {
                    list4.add(Boxing.boxInt(iIntValue));
                }
                function22 = function24;
                pageEvent$Insert$flatMap$1 = pageEvent$Insert$flatMap$12;
                List list5 = list4;
                Iterator<T> it5 = it4;
                List list6 = list3;
                it = it3;
                arrayList = collection3;
                iIntValue = i5;
                TransformablePage transformablePage3 = transformablePage2;
                if (it5.hasNext()) {
                    T next = it5.next();
                    int i6 = iIntValue + 1;
                    if (iIntValue < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    List list7 = list6;
                    pageEvent$Insert$flatMap$1.L$0 = function22;
                    pageEvent$Insert$flatMap$1.L$1 = insert;
                    pageEvent$Insert$flatMap$1.L$2 = loadType;
                    pageEvent$Insert$flatMap$1.L$3 = arrayList;
                    pageEvent$Insert$flatMap$1.L$4 = it;
                    pageEvent$Insert$flatMap$1.L$5 = transformablePage3;
                    pageEvent$Insert$flatMap$1.L$6 = list5;
                    pageEvent$Insert$flatMap$1.L$7 = list6;
                    pageEvent$Insert$flatMap$1.L$8 = it5;
                    pageEvent$Insert$flatMap$1.L$9 = list7;
                    pageEvent$Insert$flatMap$1.L$10 = collection;
                    pageEvent$Insert$flatMap$1.I$0 = i6;
                    pageEvent$Insert$flatMap$1.I$1 = iIntValue;
                    Iterator<T> it6 = it;
                    pageEvent$Insert$flatMap$1.label = 1;
                    Object objMo86887invoke = function22.mo86887invoke(next, pageEvent$Insert$flatMap$1);
                    if (objMo86887invoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    transformablePage2 = transformablePage3;
                    list3 = list6;
                    it4 = it5;
                    list4 = list5;
                    collection2 = list7;
                    i5 = i6;
                    collection3 = arrayList;
                    pageEvent$Insert$flatMap$12 = pageEvent$Insert$flatMap$1;
                    function24 = function22;
                    obj = objMo86887invoke;
                    it3 = it6;
                    CollectionsKt__MutableCollectionsKt.addAll(collection2, (Iterable) obj);
                    List<Integer> hintOriginalIndices2 = transformablePage2.getHintOriginalIndices();
                    if (hintOriginalIndices2 != null) {
                        iIntValue = num.intValue();
                    }
                    while (list4.size() < list3.size()) {
                    }
                    function22 = function24;
                    pageEvent$Insert$flatMap$1 = pageEvent$Insert$flatMap$12;
                    List list52 = list4;
                    Iterator<T> it52 = it4;
                    List list62 = list3;
                    it = it3;
                    arrayList = collection3;
                    iIntValue = i5;
                    TransformablePage transformablePage32 = transformablePage2;
                    if (it52.hasNext()) {
                        collection.add(new TransformablePage(transformablePage32.getOriginalPageOffsets(), list62, transformablePage32.getHintOriginalPageOffset(), list52));
                        it = it;
                        if (it.hasNext()) {
                            return new Insert(loadType, (List) arrayList, insert.getPlaceholdersBefore(), insert.getPlaceholdersAfter(), insert.getSourceLoadStates(), insert.getMediatorLoadStates(), null);
                        }
                        TransformablePage transformablePage4 = (TransformablePage) it.next();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator<T> it7 = transformablePage4.getData().iterator();
                        iIntValue = 0;
                        transformablePage32 = transformablePage4;
                        collection = arrayList;
                        list62 = arrayList2;
                        list52 = arrayList3;
                        it52 = it7;
                        if (it52.hasNext()) {
                        }
                    }
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00bd  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0100  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x0125  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0137  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0094 -> B:18:0x00b7). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00ec -> B:27:0x00f8). Please report as a decompilation issue!!! */
        @Override // androidx.paging.PageEvent
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object filter(@NotNull Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function2, @NotNull Continuation<? super PageEvent<T>> continuation) {
            PageEvent$Insert$filter$1 pageEvent$Insert$filter$1;
            Collection arrayList;
            Iterator<T> it;
            Insert<T> insert;
            LoadType loadType;
            Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function22;
            Integer num;
            if (continuation instanceof PageEvent$Insert$filter$1) {
                pageEvent$Insert$filter$1 = (PageEvent$Insert$filter$1) continuation;
                int i = pageEvent$Insert$filter$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    pageEvent$Insert$filter$1.label = i - Integer.MIN_VALUE;
                } else {
                    pageEvent$Insert$filter$1 = new PageEvent$Insert$filter$1(this, continuation);
                }
            }
            Object obj = pageEvent$Insert$filter$1.result;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = pageEvent$Insert$filter$1.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                LoadType loadType2 = getLoadType();
                List<TransformablePage<T>> pages = getPages();
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(pages, 10));
                it = pages.iterator();
                insert = this;
                loadType = loadType2;
                function22 = function2;
                if (it.hasNext()) {
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int iIntValue = pageEvent$Insert$filter$1.I$1;
                int i3 = pageEvent$Insert$filter$1.I$0;
                Collection collection = (Collection) pageEvent$Insert$filter$1.L$10;
                Object obj2 = pageEvent$Insert$filter$1.L$9;
                Iterator<T> it2 = (Iterator) pageEvent$Insert$filter$1.L$8;
                List list = (List) pageEvent$Insert$filter$1.L$7;
                List list2 = (List) pageEvent$Insert$filter$1.L$6;
                TransformablePage transformablePage = (TransformablePage) pageEvent$Insert$filter$1.L$5;
                Iterator<T> it3 = (Iterator) pageEvent$Insert$filter$1.L$4;
                Collection collection2 = (Collection) pageEvent$Insert$filter$1.L$3;
                LoadType loadType3 = (LoadType) pageEvent$Insert$filter$1.L$2;
                Insert<T> insert2 = (Insert) pageEvent$Insert$filter$1.L$1;
                Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> function23 = (Function2) pageEvent$Insert$filter$1.L$0;
                ResultKt.throwOnFailure(obj);
                insert = insert2;
                loadType = loadType3;
                TransformablePage transformablePage2 = transformablePage;
                int i4 = i3;
                if (((Boolean) obj).booleanValue()) {
                    list.add(obj2);
                    List<Integer> hintOriginalIndices = transformablePage2.getHintOriginalIndices();
                    if (hintOriginalIndices != null && (num = hintOriginalIndices.get(iIntValue)) != null) {
                        iIntValue = num.intValue();
                    }
                    list2.add(Boxing.boxInt(iIntValue));
                }
                function22 = function23;
                List list3 = list2;
                int i5 = i4;
                it = it3;
                arrayList = collection2;
                TransformablePage transformablePage3 = transformablePage2;
                if (it2.hasNext()) {
                    Object next = it2.next();
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    pageEvent$Insert$filter$1.L$0 = function22;
                    pageEvent$Insert$filter$1.L$1 = insert;
                    pageEvent$Insert$filter$1.L$2 = loadType;
                    pageEvent$Insert$filter$1.L$3 = arrayList;
                    pageEvent$Insert$filter$1.L$4 = it;
                    pageEvent$Insert$filter$1.L$5 = transformablePage3;
                    pageEvent$Insert$filter$1.L$6 = list3;
                    pageEvent$Insert$filter$1.L$7 = list;
                    pageEvent$Insert$filter$1.L$8 = it2;
                    pageEvent$Insert$filter$1.L$9 = next;
                    pageEvent$Insert$filter$1.L$10 = collection;
                    pageEvent$Insert$filter$1.I$0 = i6;
                    pageEvent$Insert$filter$1.I$1 = i5;
                    pageEvent$Insert$filter$1.label = 1;
                    Object objMo86887invoke = function22.mo86887invoke(next, pageEvent$Insert$filter$1);
                    if (objMo86887invoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Iterator<T> it4 = it;
                    function23 = function22;
                    obj = objMo86887invoke;
                    transformablePage2 = transformablePage3;
                    i4 = i6;
                    collection2 = arrayList;
                    iIntValue = i5;
                    list2 = list3;
                    obj2 = next;
                    it3 = it4;
                    if (((Boolean) obj).booleanValue()) {
                    }
                    function22 = function23;
                    List list32 = list2;
                    int i52 = i4;
                    it = it3;
                    arrayList = collection2;
                    TransformablePage transformablePage32 = transformablePage2;
                    if (it2.hasNext()) {
                        collection.add(new TransformablePage(transformablePage32.getOriginalPageOffsets(), list, transformablePage32.getHintOriginalPageOffset(), list32));
                        if (it.hasNext()) {
                            return new Insert(loadType, (List) arrayList, insert.getPlaceholdersBefore(), insert.getPlaceholdersAfter(), insert.getSourceLoadStates(), insert.getMediatorLoadStates(), null);
                        }
                        TransformablePage transformablePage4 = (TransformablePage) it.next();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator<T> it5 = transformablePage4.getData().iterator();
                        i52 = 0;
                        transformablePage32 = transformablePage4;
                        collection = arrayList;
                        list = arrayList2;
                        list32 = arrayList3;
                        it2 = it5;
                        if (it2.hasNext()) {
                        }
                    }
                }
            }
        }

        /* JADX INFO: compiled from: PageEvent.kt */
        @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JF\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\b0\u0004\"\b\b\u0002\u0010\b*\u00020\u00012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fJF\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\b0\u0004\"\b\b\u0002\u0010\b*\u00020\u00012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u000b0\n2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fJN\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\b0\u0004\"\b\b\u0002\u0010\b*\u00020\u00012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\b0\u000b0\n2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0014"}, m86443d2 = {"Landroidx/paging/PageEvent$Insert$Companion;", "", "()V", "EMPTY_REFRESH_LOCAL", "Landroidx/paging/PageEvent$Insert;", "getEMPTY_REFRESH_LOCAL", "()Landroidx/paging/PageEvent$Insert;", "Append", "T", "pages", "", "Landroidx/paging/TransformablePage;", "placeholdersAfter", "", "sourceLoadStates", "Landroidx/paging/LoadStates;", "mediatorLoadStates", "Prepend", "placeholdersBefore", "Refresh", "paging-common"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public static /* synthetic */ Insert Refresh$default(Companion companion, List list, int i, int i2, LoadStates loadStates, LoadStates loadStates2, int i3, Object obj) {
                if ((i3 & 16) != 0) {
                    loadStates2 = null;
                }
                return companion.Refresh(list, i, i2, loadStates, loadStates2);
            }

            @NotNull
            public final <T> Insert<T> Refresh(@NotNull List<TransformablePage<T>> pages, int placeholdersBefore, int placeholdersAfter, @NotNull LoadStates sourceLoadStates, @Nullable LoadStates mediatorLoadStates) {
                Intrinsics.checkNotNullParameter(pages, "pages");
                Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
                return new Insert<>(LoadType.REFRESH, pages, placeholdersBefore, placeholdersAfter, sourceLoadStates, mediatorLoadStates, null);
            }

            public static /* synthetic */ Insert Prepend$default(Companion companion, List list, int i, LoadStates loadStates, LoadStates loadStates2, int i2, Object obj) {
                if ((i2 & 8) != 0) {
                    loadStates2 = null;
                }
                return companion.Prepend(list, i, loadStates, loadStates2);
            }

            @NotNull
            public final <T> Insert<T> Prepend(@NotNull List<TransformablePage<T>> pages, int placeholdersBefore, @NotNull LoadStates sourceLoadStates, @Nullable LoadStates mediatorLoadStates) {
                Intrinsics.checkNotNullParameter(pages, "pages");
                Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
                return new Insert<>(LoadType.PREPEND, pages, placeholdersBefore, -1, sourceLoadStates, mediatorLoadStates, null);
            }

            public static /* synthetic */ Insert Append$default(Companion companion, List list, int i, LoadStates loadStates, LoadStates loadStates2, int i2, Object obj) {
                if ((i2 & 8) != 0) {
                    loadStates2 = null;
                }
                return companion.Append(list, i, loadStates, loadStates2);
            }

            @NotNull
            public final <T> Insert<T> Append(@NotNull List<TransformablePage<T>> pages, int placeholdersAfter, @NotNull LoadStates sourceLoadStates, @Nullable LoadStates mediatorLoadStates) {
                Intrinsics.checkNotNullParameter(pages, "pages");
                Intrinsics.checkNotNullParameter(sourceLoadStates, "sourceLoadStates");
                return new Insert<>(LoadType.APPEND, pages, -1, placeholdersAfter, sourceLoadStates, mediatorLoadStates, null);
            }

            @NotNull
            public final Insert<Object> getEMPTY_REFRESH_LOCAL() {
                return Insert.EMPTY_REFRESH_LOCAL;
            }
        }

        static {
            Companion companion = new Companion(null);
            INSTANCE = companion;
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(TransformablePage.INSTANCE.getEMPTY_INITIAL_PAGE());
            LoadState.NotLoading.Companion companion2 = LoadState.NotLoading.INSTANCE;
            EMPTY_REFRESH_LOCAL = Companion.Refresh$default(companion, listListOf, 0, 0, new LoadStates(companion2.getIncomplete$paging_common(), companion2.getComplete$paging_common(), companion2.getComplete$paging_common()), null, 16, null);
        }
    }

    /* JADX INFO: compiled from: PageEvent.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B%\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J7\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000e¨\u0006\u001e"}, m86443d2 = {"Landroidx/paging/PageEvent$Drop;", "T", "", "Landroidx/paging/PageEvent;", "loadType", "Landroidx/paging/LoadType;", "minPageOffset", "", "maxPageOffset", "placeholdersRemaining", "(Landroidx/paging/LoadType;III)V", "getLoadType", "()Landroidx/paging/LoadType;", "getMaxPageOffset", "()I", "getMinPageOffset", "pageCount", "getPageCount", "getPlaceholdersRemaining", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", AtomString.ATOM_toString, "", "paging-common"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
    public static final /* data */ class Drop<T> extends PageEvent<T> {

        @NotNull
        private final LoadType loadType;
        private final int maxPageOffset;
        private final int minPageOffset;
        private final int placeholdersRemaining;

        public static /* synthetic */ Drop copy$default(Drop drop, LoadType loadType, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                loadType = drop.loadType;
            }
            if ((i4 & 2) != 0) {
                i = drop.minPageOffset;
            }
            if ((i4 & 4) != 0) {
                i2 = drop.maxPageOffset;
            }
            if ((i4 & 8) != 0) {
                i3 = drop.placeholdersRemaining;
            }
            return drop.copy(loadType, i, i2, i3);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LoadType getLoadType() {
            return this.loadType;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getMinPageOffset() {
            return this.minPageOffset;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getMaxPageOffset() {
            return this.maxPageOffset;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getPlaceholdersRemaining() {
            return this.placeholdersRemaining;
        }

        @NotNull
        public final Drop<T> copy(@NotNull LoadType loadType, int minPageOffset, int maxPageOffset, int placeholdersRemaining) {
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            return new Drop<>(loadType, minPageOffset, maxPageOffset, placeholdersRemaining);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Drop)) {
                return false;
            }
            Drop drop = (Drop) other;
            return this.loadType == drop.loadType && this.minPageOffset == drop.minPageOffset && this.maxPageOffset == drop.maxPageOffset && this.placeholdersRemaining == drop.placeholdersRemaining;
        }

        public int hashCode() {
            return (((((this.loadType.hashCode() * 31) + Integer.hashCode(this.minPageOffset)) * 31) + Integer.hashCode(this.maxPageOffset)) * 31) + Integer.hashCode(this.placeholdersRemaining);
        }

        @NotNull
        public String toString() {
            return "Drop(loadType=" + this.loadType + ", minPageOffset=" + this.minPageOffset + ", maxPageOffset=" + this.maxPageOffset + ", placeholdersRemaining=" + this.placeholdersRemaining + DinamicTokenizer.TokenRPR;
        }

        @NotNull
        public final LoadType getLoadType() {
            return this.loadType;
        }

        public final int getMinPageOffset() {
            return this.minPageOffset;
        }

        public final int getMaxPageOffset() {
            return this.maxPageOffset;
        }

        public final int getPlaceholdersRemaining() {
            return this.placeholdersRemaining;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Drop(@NotNull LoadType loadType, int i, int i2, int i3) {
            super(null);
            Intrinsics.checkNotNullParameter(loadType, "loadType");
            this.loadType = loadType;
            this.minPageOffset = i;
            this.maxPageOffset = i2;
            this.placeholdersRemaining = i3;
            if (!(loadType != LoadType.REFRESH)) {
                throw new IllegalArgumentException("Drop load type must be PREPEND or APPEND".toString());
            }
            if (!(getPageCount() > 0)) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("Drop count must be > 0, but was ", Integer.valueOf(getPageCount())).toString());
            }
            if (!(i3 >= 0)) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("Invalid placeholdersRemaining ", Integer.valueOf(getPlaceholdersRemaining())).toString());
            }
        }

        public final int getPageCount() {
            return (this.maxPageOffset - this.minPageOffset) + 1;
        }
    }

    /* JADX INFO: compiled from: PageEvent.kt */
    @Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u0000*\b\b\u0001\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J%\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u0015"}, m86443d2 = {"Landroidx/paging/PageEvent$LoadStateUpdate;", "T", "", "Landroidx/paging/PageEvent;", "source", "Landroidx/paging/LoadStates;", "mediator", "(Landroidx/paging/LoadStates;Landroidx/paging/LoadStates;)V", "getMediator", "()Landroidx/paging/LoadStates;", "getSource", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "paging-common"}, m86444k = 1, m86445mv = {1, 5, 1}, m86447xi = 48)
    public static final /* data */ class LoadStateUpdate<T> extends PageEvent<T> {

        @Nullable
        private final LoadStates mediator;

        @NotNull
        private final LoadStates source;

        public static /* synthetic */ LoadStateUpdate copy$default(LoadStateUpdate loadStateUpdate, LoadStates loadStates, LoadStates loadStates2, int i, Object obj) {
            if ((i & 1) != 0) {
                loadStates = loadStateUpdate.source;
            }
            if ((i & 2) != 0) {
                loadStates2 = loadStateUpdate.mediator;
            }
            return loadStateUpdate.copy(loadStates, loadStates2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final LoadStates getSource() {
            return this.source;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LoadStates getMediator() {
            return this.mediator;
        }

        @NotNull
        public final LoadStateUpdate<T> copy(@NotNull LoadStates source, @Nullable LoadStates mediator) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new LoadStateUpdate<>(source, mediator);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoadStateUpdate)) {
                return false;
            }
            LoadStateUpdate loadStateUpdate = (LoadStateUpdate) other;
            return Intrinsics.areEqual(this.source, loadStateUpdate.source) && Intrinsics.areEqual(this.mediator, loadStateUpdate.mediator);
        }

        public int hashCode() {
            int iHashCode = this.source.hashCode() * 31;
            LoadStates loadStates = this.mediator;
            return iHashCode + (loadStates == null ? 0 : loadStates.hashCode());
        }

        @NotNull
        public String toString() {
            return "LoadStateUpdate(source=" + this.source + ", mediator=" + this.mediator + DinamicTokenizer.TokenRPR;
        }

        public /* synthetic */ LoadStateUpdate(LoadStates loadStates, LoadStates loadStates2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(loadStates, (i & 2) != 0 ? null : loadStates2);
        }

        @NotNull
        public final LoadStates getSource() {
            return this.source;
        }

        @Nullable
        public final LoadStates getMediator() {
            return this.mediator;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LoadStateUpdate(@NotNull LoadStates source, @Nullable LoadStates loadStates) {
            super(null);
            Intrinsics.checkNotNullParameter(source, "source");
            this.source = source;
            this.mediator = loadStates;
        }
    }
}
