package kotlinx.coroutines.channels;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import com.varbto.utils.api.UtilConst;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Deprecated.kt */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(m86442d1 = {"\u0000D\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\u0010\u001f\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a+\u0010\u0004\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a#\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\t\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\b\u001a+\u0010\u000b\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\n\u001a\u00028\u0000H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a#\u0010\r\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\b\u001a+\u0010\u000e\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\n\u001a\u00028\u0000H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\f\u001a%\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\b\u001a#\u0010\u0010\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\b\u001a%\u0010\u0011\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\b\u001aC\u0010\u0016\u001a\u00028\u0001\"\b\b\u0000\u0010\u0000*\u00020\u0012\"\u0010\b\u0001\u0010\u0014*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0013*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00012\u0006\u0010\u0015\u001a\u00028\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001aA\u0010\u0016\u001a\u00028\u0001\"\b\b\u0000\u0010\u0000*\u00020\u0012\"\u000e\b\u0001\u0010\u0014*\b\u0012\u0004\u0012\u00028\u00000\u0018*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00012\u0006\u0010\u0015\u001a\u00028\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0019\u001a;\u0010\u001a\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u000e\b\u0001\u0010\u0014*\b\u0012\u0004\u0012\u00028\u00000\u0018*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0015\u001a\u00028\u0001H\u0081@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0019\u001a=\u0010\u001b\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010\u0014*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0013*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0015\u001a\u00028\u0001H\u0081@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u0017\u001aW\u0010!\u001a\u00028\u0002\"\u0004\b\u0000\u0010\u001c\"\u0004\b\u0001\u0010\u001d\"\u0018\b\u0002\u0010\u001f*\u0012\u0012\u0006\b\u0000\u0012\u00028\u0000\u0012\u0006\b\u0000\u0012\u00028\u00010\u001e*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010 0\u00012\u0006\u0010\u0015\u001a\u00028\u0002H\u0081@ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a#\u0010$\u001a\u00020#\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b$\u0010\b\u001a#\u0010%\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b%\u0010\b\u001aA\u0010)\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010(\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000&j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`'H\u0087@ø\u0001\u0000¢\u0006\u0004\b)\u0010*\u001aA\u0010+\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u001a\u0010(\u001a\u0016\u0012\u0006\b\u0000\u0012\u00028\u00000&j\n\u0012\u0006\b\u0000\u0012\u00028\u0000`'H\u0087@ø\u0001\u0000¢\u0006\u0004\b+\u0010*\u001a#\u0010,\u001a\u00020#\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0087@ø\u0001\u0000¢\u0006\u0004\b,\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006-"}, m86443d2 = {ExifInterface.LONGITUDE_EAST, "Lkotlinx/coroutines/channels/ReceiveChannel;", "", "index", "elementAt", "(Lkotlinx/coroutines/channels/ReceiveChannel;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "elementAtOrNull", AtomString.ATOM_EXT_first, "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "firstOrNull", DXBindingXConstant.ELEMENT, AtomString.ATOM_EXT_indexOf, "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", AtomString.ATOM_EXT_last, AtomString.ATOM_EXT_lastIndexOf, "lastOrNull", "single", "singleOrNull", "", "", UtilConst.CRASH_CAT_C, "destination", "filterNotNullTo", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Collection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/channels/SendChannel;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toChannel", "toCollection", "K", "V", "", "M", "Lkotlin/Pair;", "toMap", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", AtomString.ATOM_EXT_any, MUSMonitor.MODULE_MEASURE_KEY_COUNT, "Ljava/util/Comparator;", "Lkotlin/Comparator;", "comparator", "maxWith", "(Lkotlinx/coroutines/channels/ReceiveChannel;Ljava/util/Comparator;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "minWith", "none", "kotlinx-coroutines-core"}, m86444k = 5, m86445mv = {1, 6, 0}, m86448xs = "kotlinx/coroutines/channels/ChannelsKt")
public final /* synthetic */ class ChannelsKt__DeprecatedKt {

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$any$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0}, m86455l = {404}, m86456m = AtomString.ATOM_EXT_any, m86457n = {"$this$consume$iv"}, m86458s = {"L$0"})
    public static final class C252371<E> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C252371(Continuation<? super C252371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.any(null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$count$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0}, m86455l = {487}, m86456m = MUSMonitor.MODULE_MEASURE_KEY_COUNT, m86457n = {MUSMonitor.MODULE_MEASURE_KEY_COUNT, "$this$consume$iv$iv"}, m86458s = {"L$0", "L$1"})
    public static final class C252381<E> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C252381(Continuation<? super C252381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.count(null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$elementAt$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0, 0}, m86455l = {38}, m86456m = "elementAt", m86457n = {"$this$consume$iv", "index", MUSMonitor.MODULE_MEASURE_KEY_COUNT}, m86458s = {"L$0", "I$0", "I$1"})
    public static final class C252391<E> extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C252391(Continuation<? super C252391> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.elementAt(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$elementAtOrNull$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0, 0}, m86455l = {53}, m86456m = "elementAtOrNull", m86457n = {"$this$consume$iv", "index", MUSMonitor.MODULE_MEASURE_KEY_COUNT}, m86458s = {"L$0", "I$0", "I$1"})
    public static final class C252401<E> extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C252401(Continuation<? super C252401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.elementAtOrNull(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0}, m86455l = {487}, m86456m = "filterNotNullTo", m86457n = {"destination", "$this$consume$iv$iv"}, m86458s = {"L$0", "L$1"})
    public static final class C252411<E, C extends Collection<? super E>> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C252411(Continuation<? super C252411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.filterNotNullTo((ReceiveChannel) null, (Collection) null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterNotNullTo$3 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0, 1, 1}, m86455l = {487, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAG_RANGE}, m86456m = "filterNotNullTo", m86457n = {"destination", "$this$consume$iv$iv", "destination", "$this$consume$iv$iv"}, m86458s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C252423<E, C extends SendChannel<? super E>> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C252423(Continuation<? super C252423> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.filterNotNullTo((ReceiveChannel) null, (SendChannel) null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$first$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0}, m86455l = {65}, m86456m = AtomString.ATOM_EXT_first, m86457n = {"$this$consume$iv", AtomString.ATOM_EXT_iterator}, m86458s = {"L$0", "L$1"})
    public static final class C252431<E> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C252431(Continuation<? super C252431> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.first(null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$firstOrNull$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0}, m86455l = {75}, m86456m = "firstOrNull", m86457n = {"$this$consume$iv", AtomString.ATOM_EXT_iterator}, m86458s = {"L$0", "L$1"})
    public static final class C252441<E> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C252441(Continuation<? super C252441> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.firstOrNull(null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$indexOf$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0, 0}, m86455l = {487}, m86456m = AtomString.ATOM_EXT_indexOf, m86457n = {DXBindingXConstant.ELEMENT, "index", "$this$consume$iv$iv"}, m86458s = {"L$0", "L$1", "L$2"})
    public static final class C252451<E> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C252451(Continuation<? super C252451> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.indexOf(null, null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$last$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0, 1, 1, 1}, m86455l = {97, 100}, m86456m = AtomString.ATOM_EXT_last, m86457n = {"$this$consume$iv", AtomString.ATOM_EXT_iterator, "$this$consume$iv", AtomString.ATOM_EXT_iterator, AtomString.ATOM_EXT_last}, m86458s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class C252461<E> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C252461(Continuation<? super C252461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.last(null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastIndexOf$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0, 0, 0}, m86455l = {487}, m86456m = AtomString.ATOM_EXT_lastIndexOf, m86457n = {DXBindingXConstant.ELEMENT, AtomString.ATOM_lastIndex, "index", "$this$consume$iv$iv"}, m86458s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class C252471<E> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C252471(Continuation<? super C252471> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.lastIndexOf(null, null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$lastOrNull$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0, 1, 1, 1}, m86455l = {SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, Opcodes.IAND}, m86456m = "lastOrNull", m86457n = {"$this$consume$iv", AtomString.ATOM_EXT_iterator, "$this$consume$iv", AtomString.ATOM_EXT_iterator, AtomString.ATOM_EXT_last}, m86458s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    public static final class C252481<E> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C252481(Continuation<? super C252481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.lastOrNull(null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$maxWith$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0, 0, 1, 1, 1, 1}, m86455l = {420, 422}, m86456m = "maxWith", m86457n = {"comparator", "$this$consume$iv", AtomString.ATOM_EXT_iterator, "comparator", "$this$consume$iv", AtomString.ATOM_EXT_iterator, "max"}, m86458s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    public static final class C252491<E> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C252491(Continuation<? super C252491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.maxWith(null, null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$minWith$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0, 0, 1, 1, 1, 1}, m86455l = {434, 436}, m86456m = "minWith", m86457n = {"comparator", "$this$consume$iv", AtomString.ATOM_EXT_iterator, "comparator", "$this$consume$iv", AtomString.ATOM_EXT_iterator, "min"}, m86458s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    public static final class C252501<E> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C252501(Continuation<? super C252501> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.minWith(null, null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$none$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0}, m86455l = {447}, m86456m = "none", m86457n = {"$this$consume$iv"}, m86458s = {"L$0"})
    public static final class C252511<E> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C252511(Continuation<? super C252511> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.none(null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$single$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0, 1, 1}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH, MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE}, m86456m = "single", m86457n = {"$this$consume$iv", AtomString.ATOM_EXT_iterator, "$this$consume$iv", "single"}, m86458s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C252521<E> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C252521(Continuation<? super C252521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.single(null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$singleOrNull$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0, 1, 1}, m86455l = {Opcodes.FCMPL, MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF}, m86456m = "singleOrNull", m86457n = {"$this$consume$iv", AtomString.ATOM_EXT_iterator, "$this$consume$iv", "single"}, m86458s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C252531<E> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C252531(Continuation<? super C252531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt__DeprecatedKt.singleOrNull(null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toChannel$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0, 1, 1}, m86455l = {487, MediaPlayer.MEDIA_PLAYER_OPTION_STOP_SOURCE_ASYNC}, m86456m = "toChannel", m86457n = {"destination", "$this$consume$iv$iv", "destination", "$this$consume$iv$iv"}, m86458s = {"L$0", "L$1", "L$0", "L$1"})
    public static final class C252541<E, C extends SendChannel<? super E>> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C252541(Continuation<? super C252541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt.toChannel(null, null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toCollection$1 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0}, m86455l = {487}, m86456m = "toCollection", m86457n = {"destination", "$this$consume$iv$iv"}, m86458s = {"L$0", "L$1"})
    public static final class C252551<E, C extends Collection<? super E>> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C252551(Continuation<? super C252551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt.toCollection(null, null, this);
        }
    }

    /* JADX INFO: renamed from: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$toMap$2 */
    /* JADX INFO: compiled from: Deprecated.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 6, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt", m86453f = "Deprecated.kt", m86454i = {0, 0}, m86455l = {487}, m86456m = "toMap", m86457n = {"destination", "$this$consume$iv$iv"}, m86458s = {"L$0", "L$1"})
    public static final class C252562<K, V, M extends Map<? super K, ? super V>> extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C252562(Continuation<? super C252562> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ChannelsKt.toMap(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006c A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0064, B:27:0x006c, B:33:0x007d, B:34:0x0094), top: B:46:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007d A[Catch: all -> 0x0039, TRY_ENTER, TryCatch #2 {all -> 0x0039, blocks: (B:12:0x0035, B:25:0x0064, B:27:0x006c, B:33:0x007d, B:34:0x0094), top: B:46:0x0035 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005f -> B:25:0x0064). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object elementAt(ReceiveChannel receiveChannel, int i, Continuation continuation) {
        C252391 c252391;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator it;
        int i2;
        Object objHasNext;
        if (continuation instanceof C252391) {
            c252391 = (C252391) continuation;
            int i3 = c252391.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c252391.label = i3 - Integer.MIN_VALUE;
            } else {
                c252391 = new C252391(continuation);
            }
        }
        Object obj = c252391.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c252391.label;
        try {
            if (i4 == 0) {
                ResultKt.throwOnFailure(obj);
                if (i < 0) {
                    throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + i + '.');
                }
                it = receiveChannel.iterator();
                i2 = 0;
                c252391.L$0 = receiveChannel;
                c252391.L$1 = it;
                c252391.I$0 = i;
                c252391.I$1 = i2;
                c252391.label = 1;
                objHasNext = it.hasNext(c252391);
                if (objHasNext != coroutine_suspended) {
                }
            } else if (i4 == 1) {
                int i5 = c252391.I$1;
                i = c252391.I$0;
                ChannelIterator channelIterator = (ChannelIterator) c252391.L$1;
                receiveChannel2 = (ReceiveChannel) c252391.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    if (!((Boolean) obj).booleanValue()) {
                        Object next = channelIterator.next();
                        int i6 = i5 + 1;
                        if (i == i5) {
                            ChannelsKt.cancelConsumed(receiveChannel2, null);
                            return next;
                        }
                        it = channelIterator;
                        receiveChannel = receiveChannel2;
                        i2 = i6;
                        c252391.L$0 = receiveChannel;
                        c252391.L$1 = it;
                        c252391.I$0 = i;
                        c252391.I$1 = i2;
                        c252391.label = 1;
                        objHasNext = it.hasNext(c252391);
                        if (objHasNext != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel2 = receiveChannel;
                        i5 = i2;
                        channelIterator = it;
                        obj = objHasNext;
                        if (!((Boolean) obj).booleanValue()) {
                            throw new IndexOutOfBoundsException("ReceiveChannel doesn't contain element at index " + i + '.');
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        ChannelsKt.cancelConsumed(receiveChannel2, th);
                        throw th3;
                    }
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th4) {
            receiveChannel2 = receiveChannel;
            th = th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0070 A[Catch: all -> 0x0080, TRY_LEAVE, TryCatch #0 {all -> 0x0080, blocks: (B:27:0x0068, B:29:0x0070, B:23:0x0053, B:22:0x004e), top: B:43:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0064 -> B:27:0x0068). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object elementAtOrNull(ReceiveChannel receiveChannel, int i, Continuation continuation) {
        C252401 c252401;
        ChannelIterator it;
        int i2;
        Throwable th;
        ReceiveChannel receiveChannel2;
        Object objHasNext;
        if (continuation instanceof C252401) {
            c252401 = (C252401) continuation;
            int i3 = c252401.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c252401.label = i3 - Integer.MIN_VALUE;
            } else {
                c252401 = new C252401(continuation);
            }
        }
        Object obj = c252401.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c252401.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (i < 0) {
                ChannelsKt.cancelConsumed(receiveChannel, null);
                return null;
            }
            try {
                it = receiveChannel.iterator();
                i2 = 0;
                c252401.L$0 = receiveChannel;
                c252401.L$1 = it;
                c252401.I$0 = i;
                c252401.I$1 = i2;
                c252401.label = 1;
                objHasNext = it.hasNext(c252401);
                if (objHasNext != coroutine_suspended) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = c252401.I$1;
            i = c252401.I$0;
            ChannelIterator channelIterator = (ChannelIterator) c252401.L$1;
            receiveChannel2 = (ReceiveChannel) c252401.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                i2 = i5;
                receiveChannel = receiveChannel2;
                C252401 c2524012 = c252401;
                ChannelIterator channelIterator2 = channelIterator;
                if (!((Boolean) obj).booleanValue()) {
                    Object next = channelIterator2.next();
                    int i6 = i2 + 1;
                    if (i == i2) {
                        ChannelsKt.cancelConsumed(receiveChannel, null);
                        return next;
                    }
                    it = channelIterator2;
                    c252401 = c2524012;
                    i2 = i6;
                    c252401.L$0 = receiveChannel;
                    c252401.L$1 = it;
                    c252401.I$0 = i;
                    c252401.I$1 = i2;
                    c252401.label = 1;
                    objHasNext = it.hasNext(c252401);
                    if (objHasNext != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    C252401 c2524013 = c252401;
                    channelIterator2 = it;
                    obj = objHasNext;
                    c2524012 = c2524013;
                    if (!((Boolean) obj).booleanValue()) {
                        ChannelsKt.cancelConsumed(receiveChannel, null);
                        return null;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    throw th4;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005b A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #1 {all -> 0x0031, blocks: (B:12:0x002d, B:23:0x0053, B:25:0x005b, B:28:0x0064, B:29:0x006b), top: B:38:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064 A[Catch: all -> 0x0031, TRY_ENTER, TryCatch #1 {all -> 0x0031, blocks: (B:12:0x002d, B:23:0x0053, B:25:0x005b, B:28:0x0064, B:29:0x006b), top: B:38:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object first(ReceiveChannel receiveChannel, Continuation continuation) {
        C252431 c252431;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator channelIterator;
        if (continuation instanceof C252431) {
            c252431 = (C252431) continuation;
            int i = c252431.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252431.label = i - Integer.MIN_VALUE;
            } else {
                c252431 = new C252431(continuation);
            }
        }
        Object obj = c252431.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252431.label;
        if (i2 != 0) {
            if (i2 == 1) {
                channelIterator = (ChannelIterator) c252431.L$1;
                receiveChannel2 = (ReceiveChannel) c252431.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    if (((Boolean) obj).booleanValue()) {
                        throw new NoSuchElementException("ReceiveChannel is empty.");
                    }
                    Object next = channelIterator.next();
                    ChannelsKt.cancelConsumed(receiveChannel2, null);
                    return next;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        ChannelsKt.cancelConsumed(receiveChannel2, th);
                        throw th3;
                    }
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        try {
            ChannelIterator it = receiveChannel.iterator();
            c252431.L$0 = receiveChannel;
            c252431.L$1 = it;
            c252431.label = 1;
            Object objHasNext = it.hasNext(c252431);
            if (objHasNext == coroutine_suspended) {
                return coroutine_suspended;
            }
            receiveChannel2 = receiveChannel;
            channelIterator = it;
            obj = objHasNext;
            if (((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th4) {
            receiveChannel2 = receiveChannel;
            th = th4;
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object firstOrNull(ReceiveChannel receiveChannel, Continuation continuation) {
        C252441 c252441;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator channelIterator;
        if (continuation instanceof C252441) {
            c252441 = (C252441) continuation;
            int i = c252441.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252441.label = i - Integer.MIN_VALUE;
            } else {
                c252441 = new C252441(continuation);
            }
        }
        Object obj = c252441.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252441.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                c252441.L$0 = receiveChannel;
                c252441.L$1 = it;
                c252441.label = 1;
                Object objHasNext = it.hasNext(c252441);
                if (objHasNext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj = objHasNext;
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            channelIterator = (ChannelIterator) c252441.L$1;
            receiveChannel2 = (ReceiveChannel) c252441.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            ChannelsKt.cancelConsumed(receiveChannel2, null);
            return null;
        }
        Object next = channelIterator.next();
        ChannelsKt.cancelConsumed(receiveChannel2, null);
        return next;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0067, B:27:0x0070, B:29:0x007a, B:32:0x0084, B:21:0x0053, B:33:0x008b), top: B:44:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #1 {all -> 0x0037, blocks: (B:12:0x0033, B:25:0x0067, B:27:0x0070, B:29:0x007a, B:32:0x0084, B:21:0x0053, B:33:0x008b), top: B:44:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0064 -> B:25:0x0067). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object indexOf(ReceiveChannel receiveChannel, Object obj, Continuation continuation) {
        C252451 c252451;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator it;
        Ref.IntRef intRef;
        Object obj2;
        Object objHasNext;
        if (continuation instanceof C252451) {
            c252451 = (C252451) continuation;
            int i = c252451.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252451.label = i - Integer.MIN_VALUE;
            } else {
                c252451 = new C252451(continuation);
            }
        }
        Object obj3 = c252451.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252451.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj3);
            Ref.IntRef intRef2 = new Ref.IntRef();
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                intRef = intRef2;
                obj2 = obj;
                c252451.L$0 = obj2;
                c252451.L$1 = intRef;
                c252451.L$2 = receiveChannel2;
                c252451.L$3 = it;
                c252451.label = 1;
                objHasNext = it.hasNext(c252451);
                if (objHasNext != coroutine_suspended) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (ChannelIterator) c252451.L$3;
            receiveChannel2 = (ReceiveChannel) c252451.L$2;
            intRef = (Ref.IntRef) c252451.L$1;
            Object obj4 = c252451.L$0;
            try {
                ResultKt.throwOnFailure(obj3);
                if (((Boolean) obj3).booleanValue()) {
                    if (Intrinsics.areEqual(obj4, it.next())) {
                        Integer numBoxInt = Boxing.boxInt(intRef.element);
                        ChannelsKt.cancelConsumed(receiveChannel2, null);
                        return numBoxInt;
                    }
                    intRef.element++;
                    obj2 = obj4;
                    c252451.L$0 = obj2;
                    c252451.L$1 = intRef;
                    c252451.L$2 = receiveChannel2;
                    c252451.L$3 = it;
                    c252451.label = 1;
                    objHasNext = it.hasNext(c252451);
                    if (objHasNext != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj4 = obj2;
                    obj3 = objHasNext;
                    if (((Boolean) obj3).booleanValue()) {
                    }
                } else {
                    Unit unit = Unit.INSTANCE;
                    ChannelsKt.cancelConsumed(receiveChannel2, null);
                    return Boxing.boxInt(-1);
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        try {
            throw th;
        } catch (Throwable th4) {
            ChannelsKt.cancelConsumed(receiveChannel2, th);
            throw th4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0093 A[Catch: all -> 0x0036, TRY_LEAVE, TryCatch #0 {all -> 0x0036, blocks: (B:13:0x0032, B:37:0x008b, B:39:0x0093), top: B:51:0x0032 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x0087 -> B:37:0x008b). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object last(ReceiveChannel receiveChannel, Continuation continuation) {
        C252461 c252461;
        ReceiveChannel receiveChannel2;
        ChannelIterator channelIterator;
        Object next;
        ChannelIterator channelIterator2;
        Object objHasNext;
        if (continuation instanceof C252461) {
            c252461 = (C252461) continuation;
            int i = c252461.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252461.label = i - Integer.MIN_VALUE;
            } else {
                c252461 = new C252461(continuation);
            }
        }
        Object obj = c252461.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252461.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                c252461.L$0 = receiveChannel;
                c252461.L$1 = it;
                c252461.label = 1;
                Object objHasNext2 = it.hasNext(c252461);
                if (objHasNext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj = objHasNext2;
            } catch (Throwable th) {
                receiveChannel2 = receiveChannel;
                th = th;
                throw th;
            }
        } else if (i2 == 1) {
            channelIterator = (ChannelIterator) c252461.L$1;
            receiveChannel2 = (ReceiveChannel) c252461.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } else if (i2 == 2) {
            Object obj2 = c252461.L$2;
            channelIterator2 = (ChannelIterator) c252461.L$1;
            ReceiveChannel receiveChannel3 = (ReceiveChannel) c252461.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) obj).booleanValue()) {
                    next = channelIterator2.next();
                    receiveChannel = receiveChannel3;
                    c252461.L$0 = receiveChannel;
                    c252461.L$1 = channelIterator2;
                    c252461.L$2 = next;
                    c252461.label = 2;
                    objHasNext = channelIterator2.hasNext(c252461);
                    if (objHasNext != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    receiveChannel3 = receiveChannel;
                    obj2 = next;
                    obj = objHasNext;
                    if (!((Boolean) obj).booleanValue()) {
                        ChannelsKt.cancelConsumed(receiveChannel3, null);
                        return obj2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    throw th4;
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!((Boolean) obj).booleanValue()) {
            throw new NoSuchElementException("ReceiveChannel is empty.");
        }
        next = channelIterator.next();
        ReceiveChannel receiveChannel4 = receiveChannel2;
        channelIterator2 = channelIterator;
        receiveChannel = receiveChannel4;
        c252461.L$0 = receiveChannel;
        c252461.L$1 = channelIterator2;
        c252461.L$2 = next;
        c252461.label = 2;
        objHasNext = channelIterator2.hasNext(c252461);
        if (objHasNext != coroutine_suspended) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0071 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:12:0x0037, B:25:0x0075, B:27:0x007d, B:29:0x0087, B:30:0x008b, B:21:0x005f, B:31:0x0092), top: B:42:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0092 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {all -> 0x003b, blocks: (B:12:0x0037, B:25:0x0075, B:27:0x007d, B:29:0x0087, B:30:0x008b, B:21:0x005f, B:31:0x0092), top: B:42:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0072 -> B:25:0x0075). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object lastIndexOf(ReceiveChannel receiveChannel, Object obj, Continuation continuation) {
        C252471 c252471;
        Ref.IntRef intRef;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator it;
        Ref.IntRef intRef2;
        Object obj2;
        Object objHasNext;
        if (continuation instanceof C252471) {
            c252471 = (C252471) continuation;
            int i = c252471.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252471.label = i - Integer.MIN_VALUE;
            } else {
                c252471 = new C252471(continuation);
            }
        }
        Object obj3 = c252471.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252471.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj3);
            Ref.IntRef intRef3 = new Ref.IntRef();
            intRef3.element = -1;
            intRef = new Ref.IntRef();
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                intRef2 = intRef3;
                obj2 = obj;
                c252471.L$0 = obj2;
                c252471.L$1 = intRef2;
                c252471.L$2 = intRef;
                c252471.L$3 = receiveChannel2;
                c252471.L$4 = it;
                c252471.label = 1;
                objHasNext = it.hasNext(c252471);
                if (objHasNext != coroutine_suspended) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else if (i2 == 1) {
            it = (ChannelIterator) c252471.L$4;
            receiveChannel2 = (ReceiveChannel) c252471.L$3;
            intRef = (Ref.IntRef) c252471.L$2;
            intRef2 = (Ref.IntRef) c252471.L$1;
            Object obj4 = c252471.L$0;
            try {
                ResultKt.throwOnFailure(obj3);
                if (!((Boolean) obj3).booleanValue()) {
                    Unit unit = Unit.INSTANCE;
                    ChannelsKt.cancelConsumed(receiveChannel2, null);
                    return Boxing.boxInt(intRef2.element);
                }
                if (Intrinsics.areEqual(obj4, it.next())) {
                    intRef2.element = intRef.element;
                }
                intRef.element++;
                obj2 = obj4;
                c252471.L$0 = obj2;
                c252471.L$1 = intRef2;
                c252471.L$2 = intRef;
                c252471.L$3 = receiveChannel2;
                c252471.L$4 = it;
                c252471.label = 1;
                objHasNext = it.hasNext(c252471);
                if (objHasNext != coroutine_suspended) {
                    return coroutine_suspended;
                }
                obj4 = obj2;
                obj3 = objHasNext;
                if (!((Boolean) obj3).booleanValue()) {
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    throw th4;
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0097 A[Catch: all -> 0x0037, TRY_LEAVE, TryCatch #2 {all -> 0x0037, blocks: (B:13:0x0033, B:39:0x008f, B:41:0x0097), top: B:55:0x0033 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x008b -> B:39:0x008f). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object lastOrNull(ReceiveChannel receiveChannel, Continuation continuation) {
        C252481 c252481;
        ReceiveChannel receiveChannel2;
        ChannelIterator channelIterator;
        Object next;
        ChannelIterator channelIterator2;
        Object objHasNext;
        if (continuation instanceof C252481) {
            c252481 = (C252481) continuation;
            int i = c252481.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252481.label = i - Integer.MIN_VALUE;
            } else {
                c252481 = new C252481(continuation);
            }
        }
        Object obj = c252481.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252481.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                c252481.L$0 = receiveChannel;
                c252481.L$1 = it;
                c252481.label = 1;
                Object objHasNext2 = it.hasNext(c252481);
                if (objHasNext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj = objHasNext2;
            } catch (Throwable th) {
                receiveChannel2 = receiveChannel;
                th = th;
                throw th;
            }
        } else if (i2 == 1) {
            channelIterator = (ChannelIterator) c252481.L$1;
            receiveChannel2 = (ReceiveChannel) c252481.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = c252481.L$2;
            channelIterator2 = (ChannelIterator) c252481.L$1;
            ReceiveChannel receiveChannel3 = (ReceiveChannel) c252481.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) obj).booleanValue()) {
                    next = channelIterator2.next();
                    receiveChannel = receiveChannel3;
                    c252481.L$0 = receiveChannel;
                    c252481.L$1 = channelIterator2;
                    c252481.L$2 = next;
                    c252481.label = 2;
                    objHasNext = channelIterator2.hasNext(c252481);
                    if (objHasNext != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    receiveChannel3 = receiveChannel;
                    obj2 = next;
                    obj = objHasNext;
                    if (!((Boolean) obj).booleanValue()) {
                        ChannelsKt.cancelConsumed(receiveChannel3, null);
                        return obj2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            ChannelsKt.cancelConsumed(receiveChannel2, null);
            return null;
        }
        next = channelIterator.next();
        ReceiveChannel receiveChannel4 = receiveChannel2;
        channelIterator2 = channelIterator;
        receiveChannel = receiveChannel4;
        c252481.L$0 = receiveChannel;
        c252481.L$1 = channelIterator2;
        c252481.L$2 = next;
        c252481.label = 2;
        objHasNext = channelIterator2.hasNext(c252481);
        if (objHasNext != coroutine_suspended) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006c A[Catch: all -> 0x004a, TRY_LEAVE, TryCatch #2 {all -> 0x004a, blocks: (B:20:0x0046, B:29:0x0064, B:31:0x006c, B:41:0x0096, B:42:0x009d), top: B:53:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0096 A[Catch: all -> 0x004a, TRY_ENTER, TryCatch #2 {all -> 0x004a, blocks: (B:20:0x0046, B:29:0x0064, B:31:0x006c, B:41:0x0096, B:42:0x009d), top: B:53:0x0046 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object single(ReceiveChannel receiveChannel, Continuation continuation) {
        C252521 c252521;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator channelIterator;
        ReceiveChannel receiveChannel3;
        Object obj;
        if (continuation instanceof C252521) {
            c252521 = (C252521) continuation;
            int i = c252521.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252521.label = i - Integer.MIN_VALUE;
            } else {
                c252521 = new C252521(continuation);
            }
        }
        Object obj2 = c252521.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252521.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            try {
                ChannelIterator it = receiveChannel.iterator();
                c252521.L$0 = receiveChannel;
                c252521.L$1 = it;
                c252521.label = 1;
                Object objHasNext = it.hasNext(c252521);
                if (objHasNext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj2 = objHasNext;
                if (((Boolean) obj2).booleanValue()) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else if (i2 == 1) {
            channelIterator = (ChannelIterator) c252521.L$1;
            receiveChannel2 = (ReceiveChannel) c252521.L$0;
            try {
                ResultKt.throwOnFailure(obj2);
                if (((Boolean) obj2).booleanValue()) {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
                Object next = channelIterator.next();
                c252521.L$0 = receiveChannel2;
                c252521.L$1 = next;
                c252521.label = 2;
                Object objHasNext2 = channelIterator.hasNext(c252521);
                if (objHasNext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                receiveChannel3 = receiveChannel2;
                obj2 = objHasNext2;
                obj = next;
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        } else if (i2 == 2) {
            obj = c252521.L$1;
            receiveChannel3 = (ReceiveChannel) c252521.L$0;
            try {
                ResultKt.throwOnFailure(obj2);
            } catch (Throwable th4) {
                th = th4;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th;
                } catch (Throwable th5) {
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    throw th5;
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        if (!((Boolean) obj2).booleanValue()) {
            ChannelsKt.cancelConsumed(receiveChannel3, null);
            return obj;
        }
        throw new IllegalArgumentException("ReceiveChannel has more than one element.");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object singleOrNull(ReceiveChannel receiveChannel, Continuation continuation) {
        C252531 c252531;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator channelIterator;
        ReceiveChannel receiveChannel3;
        Object obj;
        if (continuation instanceof C252531) {
            c252531 = (C252531) continuation;
            int i = c252531.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252531.label = i - Integer.MIN_VALUE;
            } else {
                c252531 = new C252531(continuation);
            }
        }
        Object obj2 = c252531.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252531.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            try {
                ChannelIterator it = receiveChannel.iterator();
                c252531.L$0 = receiveChannel;
                c252531.L$1 = it;
                c252531.label = 1;
                Object objHasNext = it.hasNext(c252531);
                if (objHasNext == coroutine_suspended) {
                    return coroutine_suspended;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj2 = objHasNext;
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = c252531.L$1;
                receiveChannel3 = (ReceiveChannel) c252531.L$0;
                try {
                    ResultKt.throwOnFailure(obj2);
                    if (((Boolean) obj2).booleanValue()) {
                        ChannelsKt.cancelConsumed(receiveChannel3, null);
                        return obj;
                    }
                    ChannelsKt.cancelConsumed(receiveChannel3, null);
                    return null;
                } catch (Throwable th3) {
                    th = th3;
                    receiveChannel2 = receiveChannel3;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        ChannelsKt.cancelConsumed(receiveChannel2, th);
                        throw th4;
                    }
                }
            }
            channelIterator = (ChannelIterator) c252531.L$1;
            receiveChannel2 = (ReceiveChannel) c252531.L$0;
            try {
                ResultKt.throwOnFailure(obj2);
            } catch (Throwable th5) {
                th = th5;
                throw th;
            }
        }
        if (!((Boolean) obj2).booleanValue()) {
            ChannelsKt.cancelConsumed(receiveChannel2, null);
            return null;
        }
        Object next = channelIterator.next();
        c252531.L$0 = receiveChannel2;
        c252531.L$1 = next;
        c252531.label = 2;
        Object objHasNext2 = channelIterator.hasNext(c252531);
        if (objHasNext2 == coroutine_suspended) {
            return coroutine_suspended;
        }
        receiveChannel3 = receiveChannel2;
        obj2 = objHasNext2;
        obj = next;
        if (((Boolean) obj2).booleanValue()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:29:0x006a, B:21:0x004a, B:31:0x006f), top: B:40:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006f A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #0 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:29:0x006a, B:21:0x004a, B:31:0x006f), top: B:40:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object filterNotNullTo(ReceiveChannel receiveChannel, Collection collection, Continuation continuation) {
        C252411 c252411;
        ReceiveChannel receiveChannel2;
        Throwable th;
        ChannelIterator it;
        Collection collection2;
        Object objHasNext;
        if (continuation instanceof C252411) {
            c252411 = (C252411) continuation;
            int i = c252411.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252411.label = i - Integer.MIN_VALUE;
            } else {
                c252411 = new C252411(continuation);
            }
        }
        Object obj = c252411.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252411.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                collection2 = collection;
                c252411.L$0 = collection2;
                c252411.L$1 = receiveChannel2;
                c252411.L$2 = it;
                c252411.label = 1;
                objHasNext = it.hasNext(c252411);
                if (objHasNext != coroutine_suspended) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else if (i2 == 1) {
            it = (ChannelIterator) c252411.L$2;
            receiveChannel2 = (ReceiveChannel) c252411.L$1;
            Collection collection3 = (Collection) c252411.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) obj).booleanValue()) {
                    Unit unit = Unit.INSTANCE;
                    ChannelsKt.cancelConsumed(receiveChannel2, null);
                    return collection3;
                }
                Object next = it.next();
                if (next != null) {
                    collection3.add(next);
                }
                collection2 = collection3;
                c252411.L$0 = collection2;
                c252411.L$1 = receiveChannel2;
                c252411.L$2 = it;
                c252411.label = 1;
                objHasNext = it.hasNext(c252411);
                if (objHasNext != coroutine_suspended) {
                    return coroutine_suspended;
                }
                collection3 = collection2;
                obj = objHasNext;
                if (!((Boolean) obj).booleanValue()) {
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    throw th4;
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0062, code lost:
    
        r8 = r0;
        r0 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d A[Catch: all -> 0x0092, TryCatch #1 {all -> 0x0092, blocks: (B:25:0x0062, B:29:0x0075, B:31:0x007d, B:33:0x0083, B:39:0x009a, B:24:0x005e), top: B:48:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009a A[Catch: all -> 0x0092, TRY_LEAVE, TryCatch #1 {all -> 0x0092, blocks: (B:25:0x0062, B:29:0x0075, B:31:0x007d, B:33:0x0083, B:39:0x009a, B:24:0x005e), top: B:48:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object, kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object filterNotNullTo(ReceiveChannel receiveChannel, SendChannel sendChannel, Continuation continuation) {
        C252423 c252423;
        C252423 c2524232;
        ChannelIterator channelIterator;
        ChannelIterator it;
        if (continuation instanceof C252423) {
            c252423 = (C252423) continuation;
            int i = c252423.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252423.label = i - Integer.MIN_VALUE;
            } else {
                c252423 = new C252423(continuation);
            }
        }
        Object obj = c252423.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252423.label;
        if (i2 != 0) {
            try {
                if (i2 == 1) {
                    ChannelIterator channelIterator2 = (ChannelIterator) c252423.L$2;
                    ReceiveChannel receiveChannel2 = (ReceiveChannel) c252423.L$1;
                    SendChannel sendChannel2 = (SendChannel) c252423.L$0;
                    ResultKt.throwOnFailure(obj);
                    c2524232 = c252423;
                    channelIterator = channelIterator2;
                    receiveChannel = receiveChannel2;
                    sendChannel = sendChannel2;
                    C252423 c2524233 = c2524232;
                    if (!((Boolean) obj).booleanValue()) {
                        Unit unit = Unit.INSTANCE;
                        ChannelsKt.cancelConsumed(receiveChannel, null);
                        return sendChannel;
                    }
                    Object next = channelIterator.next();
                    if (next != null) {
                        c2524233.L$0 = sendChannel;
                        c2524233.L$1 = receiveChannel;
                        c2524233.L$2 = channelIterator;
                        c2524233.label = 2;
                        if (sendChannel.send(next, c2524233) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        it = channelIterator;
                        c252423 = c2524233;
                    }
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ChannelIterator channelIterator3 = (ChannelIterator) c252423.L$2;
                    ReceiveChannel receiveChannel3 = (ReceiveChannel) c252423.L$1;
                    SendChannel sendChannel3 = (SendChannel) c252423.L$0;
                    ResultKt.throwOnFailure(obj);
                    it = channelIterator3;
                    receiveChannel = receiveChannel3;
                    sendChannel = sendChannel3;
                }
            } catch (Throwable th) {
                th = th;
                try {
                    throw th;
                } catch (Throwable th2) {
                    ChannelsKt.cancelConsumed(sendChannel, th);
                    throw th2;
                }
            }
        } else {
            ResultKt.throwOnFailure(obj);
            try {
                it = receiveChannel.iterator();
            } catch (Throwable th3) {
                sendChannel = receiveChannel;
                th = th3;
                throw th;
            }
        }
        c252423.L$0 = sendChannel;
        c252423.L$1 = receiveChannel;
        c252423.L$2 = it;
        c252423.label = 1;
        Object objHasNext = it.hasNext(c252423);
        if (objHasNext == coroutine_suspended) {
            return coroutine_suspended;
        }
        c2524232 = c252423;
        channelIterator = it;
        obj = objHasNext;
        sendChannel = sendChannel;
        C252423 c25242332 = c2524232;
        if (!((Boolean) obj).booleanValue()) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0078 A[Catch: all -> 0x003b, TryCatch #2 {all -> 0x003b, blocks: (B:13:0x0034, B:28:0x0070, B:30:0x0078, B:33:0x008b, B:20:0x0051), top: B:46:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #2 {all -> 0x003b, blocks: (B:13:0x0034, B:28:0x0070, B:30:0x0078, B:33:0x008b, B:20:0x0051), top: B:46:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlinx.coroutines.channels.SendChannel] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r7v0, types: [C extends kotlinx.coroutines.channels.SendChannel<? super E>] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, kotlinx.coroutines.channels.ReceiveChannel] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0088 -> B:14:0x0037). Please report as a decompilation issue!!! */
    @PublishedApi
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends SendChannel<? super E>> Object toChannel(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        C252541 c252541;
        ChannelIterator<? extends E> it;
        ChannelIterator<? extends E> channelIterator;
        ?? r2;
        ?? r7;
        Object objHasNext;
        if (continuation instanceof C252541) {
            c252541 = (C252541) continuation;
            int i = c252541.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252541.label = i - Integer.MIN_VALUE;
            } else {
                c252541 = new C252541(continuation);
            }
        }
        Object obj = c252541.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252541.label;
        try {
        } catch (Throwable th) {
            th = th;
        }
        if (i2 != 0) {
            if (i2 == 1) {
                channelIterator = (ChannelIterator) c252541.L$2;
                boolean z = (C) ((ReceiveChannel) c252541.L$1);
                SendChannel sendChannel = (SendChannel) c252541.L$0;
                ResultKt.throwOnFailure(obj);
                r2 = sendChannel;
                c = z;
                if (((Boolean) obj).booleanValue()) {
                }
                throw th;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            channelIterator = (ChannelIterator) c252541.L$2;
            boolean z2 = (C) ((ReceiveChannel) c252541.L$1);
            SendChannel sendChannel2 = (SendChannel) c252541.L$0;
            ResultKt.throwOnFailure(obj);
            ?? r22 = sendChannel2;
            ?? r72 = z2;
            it = channelIterator;
            receiveChannel = (ReceiveChannel<? extends E>) r72;
            r7 = (C) r22;
            c252541.L$0 = r7;
            c252541.L$1 = receiveChannel;
            c252541.L$2 = it;
            c252541.label = 1;
            objHasNext = it.hasNext(c252541);
            if (objHasNext == coroutine_suspended) {
                return coroutine_suspended;
            }
            ?? r5 = r7;
            boolean z3 = (C) receiveChannel;
            channelIterator = it;
            obj = objHasNext;
            r2 = r5;
            c = z3;
            if (((Boolean) obj).booleanValue()) {
                Unit unit = Unit.INSTANCE;
                ChannelsKt.cancelConsumed((ReceiveChannel) c, null);
                return r2;
            }
            E next = channelIterator.next();
            c252541.L$0 = r2;
            c252541.L$1 = (Object) c;
            c252541.L$2 = channelIterator;
            c252541.label = 2;
            Object objSend = r2.send(next, c252541);
            r22 = r2;
            r72 = c;
            if (objSend == coroutine_suspended) {
                return coroutine_suspended;
            }
            it = channelIterator;
            receiveChannel = (ReceiveChannel<? extends E>) r72;
            r7 = (C) r22;
            c252541.L$0 = r7;
            c252541.L$1 = receiveChannel;
            c252541.L$2 = it;
            c252541.label = 1;
            objHasNext = it.hasNext(c252541);
            if (objHasNext == coroutine_suspended) {
            }
            try {
                throw th;
            } catch (Throwable th2) {
                ChannelsKt.cancelConsumed(c, th);
                throw th2;
            }
        }
        ResultKt.throwOnFailure(obj);
        try {
            it = receiveChannel.iterator();
            r7 = c;
            c252541.L$0 = r7;
            c252541.L$1 = receiveChannel;
            c252541.L$2 = it;
            c252541.label = 1;
            objHasNext = it.hasNext(c252541);
            if (objHasNext == coroutine_suspended) {
            }
        } catch (Throwable th3) {
            c = receiveChannel;
            th = th3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x006d), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x006d), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    @PublishedApi
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <E, C extends Collection<? super E>> Object toCollection(@NotNull ReceiveChannel<? extends E> receiveChannel, @NotNull C c, @NotNull Continuation<? super C> continuation) {
        C252551 c252551;
        ReceiveChannel<? extends E> receiveChannel2;
        Throwable th;
        ChannelIterator it;
        ?? r7;
        Object objHasNext;
        if (continuation instanceof C252551) {
            c252551 = (C252551) continuation;
            int i = c252551.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252551.label = i - Integer.MIN_VALUE;
            } else {
                c252551 = new C252551(continuation);
            }
        }
        Object obj = c252551.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252551.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                r7 = c;
                c252551.L$0 = r7;
                c252551.L$1 = receiveChannel2;
                c252551.L$2 = it;
                c252551.label = 1;
                objHasNext = it.hasNext(c252551);
                if (objHasNext != coroutine_suspended) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else if (i2 == 1) {
            it = (ChannelIterator) c252551.L$2;
            receiveChannel2 = (ReceiveChannel) c252551.L$1;
            Collection collection = (Collection) c252551.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                ?? r2 = collection;
                if (!((Boolean) obj).booleanValue()) {
                    r2.add(it.next());
                    r7 = r2;
                    c252551.L$0 = r7;
                    c252551.L$1 = receiveChannel2;
                    c252551.L$2 = it;
                    c252551.label = 1;
                    objHasNext = it.hasNext(c252551);
                    if (objHasNext != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r7;
                    obj = objHasNext;
                    if (!((Boolean) obj).booleanValue()) {
                        Unit unit = Unit.INSTANCE;
                        ChannelsKt.cancelConsumed(receiveChannel2, null);
                        return r2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    throw th4;
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x0077), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0077 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x005c, B:27:0x0064, B:21:0x004a, B:28:0x0077), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0059 -> B:25:0x005c). Please report as a decompilation issue!!! */
    @PublishedApi
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <K, V, M extends Map<? super K, ? super V>> Object toMap(@NotNull ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel, @NotNull M m, @NotNull Continuation<? super M> continuation) {
        C252562 c252562;
        ReceiveChannel<? extends Pair<? extends K, ? extends V>> receiveChannel2;
        Throwable th;
        ChannelIterator it;
        ?? r8;
        Object objHasNext;
        if (continuation instanceof C252562) {
            c252562 = (C252562) continuation;
            int i = c252562.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252562.label = i - Integer.MIN_VALUE;
            } else {
                c252562 = new C252562(continuation);
            }
        }
        Object obj = c252562.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252562.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                receiveChannel2 = receiveChannel;
                it = receiveChannel.iterator();
                r8 = m;
                c252562.L$0 = r8;
                c252562.L$1 = receiveChannel2;
                c252562.L$2 = it;
                c252562.label = 1;
                objHasNext = it.hasNext(c252562);
                if (objHasNext != coroutine_suspended) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else if (i2 == 1) {
            it = (ChannelIterator) c252562.L$2;
            receiveChannel2 = (ReceiveChannel) c252562.L$1;
            Map map = (Map) c252562.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                ?? r2 = map;
                if (!((Boolean) obj).booleanValue()) {
                    Pair pair = (Pair) it.next();
                    r2.put(pair.getFirst(), pair.getSecond());
                    r8 = r2;
                    c252562.L$0 = r8;
                    c252562.L$1 = receiveChannel2;
                    c252562.L$2 = it;
                    c252562.label = 1;
                    objHasNext = it.hasNext(c252562);
                    if (objHasNext != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r2 = r8;
                    obj = objHasNext;
                    if (!((Boolean) obj).booleanValue()) {
                        Unit unit = Unit.INSTANCE;
                        ChannelsKt.cancelConsumed(receiveChannel2, null);
                        return r2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    throw th4;
                }
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object any(ReceiveChannel receiveChannel, Continuation continuation) {
        C252371 c252371;
        if (continuation instanceof C252371) {
            c252371 = (C252371) continuation;
            int i = c252371.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252371.label = i - Integer.MIN_VALUE;
            } else {
                c252371 = new C252371(continuation);
            }
        }
        Object objHasNext = c252371.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252371.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objHasNext);
                ChannelIterator it = receiveChannel.iterator();
                c252371.L$0 = receiveChannel;
                c252371.label = 1;
                objHasNext = it.hasNext(c252371);
                if (objHasNext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                receiveChannel = (ReceiveChannel) c252371.L$0;
                ResultKt.throwOnFailure(objHasNext);
            }
            ChannelsKt.cancelConsumed(receiveChannel, null);
            return objHasNext;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0068 A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x0060, B:27:0x0068, B:28:0x0072), top: B:41:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072 A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #1 {all -> 0x0035, blocks: (B:12:0x0031, B:25:0x0060, B:27:0x0068, B:28:0x0072), top: B:41:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x005d -> B:25:0x0060). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object count(ReceiveChannel receiveChannel, Continuation continuation) {
        C252381 c252381;
        ReceiveChannel receiveChannel2;
        Throwable th;
        Ref.IntRef intRef;
        ReceiveChannel receiveChannel3;
        ChannelIterator it;
        Object objHasNext;
        if (continuation instanceof C252381) {
            c252381 = (C252381) continuation;
            int i = c252381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252381.label = i - Integer.MIN_VALUE;
            } else {
                c252381 = new C252381(continuation);
            }
        }
        Object obj = c252381.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252381.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                intRef = new Ref.IntRef();
                receiveChannel3 = receiveChannel;
                it = receiveChannel.iterator();
                c252381.L$0 = intRef;
                c252381.L$1 = receiveChannel3;
                c252381.L$2 = it;
                c252381.label = 1;
                objHasNext = it.hasNext(c252381);
                if (objHasNext != coroutine_suspended) {
                }
            } catch (Throwable th2) {
                receiveChannel2 = receiveChannel;
                th = th2;
                throw th;
            }
        } else if (i2 == 1) {
            it = (ChannelIterator) c252381.L$2;
            receiveChannel2 = (ReceiveChannel) c252381.L$1;
            intRef = (Ref.IntRef) c252381.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                if (!((Boolean) obj).booleanValue()) {
                    it.next();
                    intRef.element++;
                    receiveChannel3 = receiveChannel2;
                    try {
                        c252381.L$0 = intRef;
                        c252381.L$1 = receiveChannel3;
                        c252381.L$2 = it;
                        c252381.label = 1;
                        objHasNext = it.hasNext(c252381);
                        if (objHasNext != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        receiveChannel2 = receiveChannel3;
                        obj = objHasNext;
                        if (!((Boolean) obj).booleanValue()) {
                            Unit unit = Unit.INSTANCE;
                            ChannelsKt.cancelConsumed(receiveChannel2, null);
                            return Boxing.boxInt(intRef.element);
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        receiveChannel2 = receiveChannel3;
                        try {
                            throw th;
                        } catch (Throwable th4) {
                            ChannelsKt.cancelConsumed(receiveChannel2, th);
                            throw th4;
                        }
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #2 {all -> 0x00b9, blocks: (B:40:0x00a3, B:42:0x00ab, B:36:0x008e, B:26:0x0062), top: B:58:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x009f -> B:15:0x003d). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object maxWith(ReceiveChannel receiveChannel, Comparator comparator, Continuation continuation) {
        C252491 c252491;
        ReceiveChannel receiveChannel2;
        ChannelIterator channelIterator;
        Comparator comparator2;
        Object next;
        Comparator comparator3;
        ChannelIterator channelIterator2;
        Object objHasNext;
        if (continuation instanceof C252491) {
            c252491 = (C252491) continuation;
            int i = c252491.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252491.label = i - Integer.MIN_VALUE;
            } else {
                c252491 = new C252491(continuation);
            }
        }
        Object obj = c252491.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252491.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                c252491.L$0 = comparator;
                c252491.L$1 = receiveChannel;
                c252491.L$2 = it;
                c252491.label = 1;
                Object objHasNext2 = it.hasNext(c252491);
                if (objHasNext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj = objHasNext2;
                comparator2 = comparator;
            } catch (Throwable th) {
                receiveChannel2 = receiveChannel;
                th = th;
                throw th;
            }
        } else if (i2 == 1) {
            channelIterator = (ChannelIterator) c252491.L$2;
            receiveChannel2 = (ReceiveChannel) c252491.L$1;
            comparator2 = (Comparator) c252491.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = c252491.L$3;
            channelIterator2 = (ChannelIterator) c252491.L$2;
            ReceiveChannel receiveChannel3 = (ReceiveChannel) c252491.L$1;
            comparator3 = (Comparator) c252491.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                C252491 c2524912 = c252491;
                Object obj3 = obj2;
                receiveChannel = receiveChannel3;
                C252491 c2524913 = c2524912;
                if (!((Boolean) obj).booleanValue()) {
                    next = channelIterator2.next();
                    if (comparator3.compare(obj3, next) >= 0) {
                        next = obj3;
                    }
                    c252491 = c2524913;
                    c252491.L$0 = comparator3;
                    c252491.L$1 = receiveChannel;
                    c252491.L$2 = channelIterator2;
                    c252491.L$3 = next;
                    c252491.label = 2;
                    objHasNext = channelIterator2.hasNext(c252491);
                    if (objHasNext != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c2524912 = c252491;
                    obj3 = next;
                    obj = objHasNext;
                    C252491 c25249132 = c2524912;
                    if (!((Boolean) obj).booleanValue()) {
                        ChannelsKt.cancelConsumed(receiveChannel, null);
                        return obj3;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            ChannelsKt.cancelConsumed(receiveChannel2, null);
            return null;
        }
        next = channelIterator.next();
        comparator3 = comparator2;
        ReceiveChannel receiveChannel4 = receiveChannel2;
        channelIterator2 = channelIterator;
        receiveChannel = receiveChannel4;
        c252491.L$0 = comparator3;
        c252491.L$1 = receiveChannel;
        c252491.L$2 = channelIterator2;
        c252491.L$3 = next;
        c252491.label = 2;
        objHasNext = channelIterator2.hasNext(c252491);
        if (objHasNext != coroutine_suspended) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab A[Catch: all -> 0x00b9, TRY_LEAVE, TryCatch #2 {all -> 0x00b9, blocks: (B:40:0x00a3, B:42:0x00ab, B:36:0x008e, B:26:0x0062), top: B:58:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x009f -> B:15:0x003d). Please report as a decompilation issue!!! */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object minWith(ReceiveChannel receiveChannel, Comparator comparator, Continuation continuation) {
        C252501 c252501;
        ReceiveChannel receiveChannel2;
        ChannelIterator channelIterator;
        Comparator comparator2;
        Object next;
        Comparator comparator3;
        ChannelIterator channelIterator2;
        Object objHasNext;
        if (continuation instanceof C252501) {
            c252501 = (C252501) continuation;
            int i = c252501.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252501.label = i - Integer.MIN_VALUE;
            } else {
                c252501 = new C252501(continuation);
            }
        }
        Object obj = c252501.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252501.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                ChannelIterator it = receiveChannel.iterator();
                c252501.L$0 = comparator;
                c252501.L$1 = receiveChannel;
                c252501.L$2 = it;
                c252501.label = 1;
                Object objHasNext2 = it.hasNext(c252501);
                if (objHasNext2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                receiveChannel2 = receiveChannel;
                channelIterator = it;
                obj = objHasNext2;
                comparator2 = comparator;
            } catch (Throwable th) {
                receiveChannel2 = receiveChannel;
                th = th;
                throw th;
            }
        } else if (i2 == 1) {
            channelIterator = (ChannelIterator) c252501.L$2;
            receiveChannel2 = (ReceiveChannel) c252501.L$1;
            comparator2 = (Comparator) c252501.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = c252501.L$3;
            channelIterator2 = (ChannelIterator) c252501.L$2;
            ReceiveChannel receiveChannel3 = (ReceiveChannel) c252501.L$1;
            comparator3 = (Comparator) c252501.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                C252501 c2525012 = c252501;
                Object obj3 = obj2;
                receiveChannel = receiveChannel3;
                C252501 c2525013 = c2525012;
                if (!((Boolean) obj).booleanValue()) {
                    next = channelIterator2.next();
                    if (comparator3.compare(obj3, next) <= 0) {
                        next = obj3;
                    }
                    c252501 = c2525013;
                    c252501.L$0 = comparator3;
                    c252501.L$1 = receiveChannel;
                    c252501.L$2 = channelIterator2;
                    c252501.L$3 = next;
                    c252501.label = 2;
                    objHasNext = channelIterator2.hasNext(c252501);
                    if (objHasNext != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    c2525012 = c252501;
                    obj3 = next;
                    obj = objHasNext;
                    C252501 c25250132 = c2525012;
                    if (!((Boolean) obj).booleanValue()) {
                        ChannelsKt.cancelConsumed(receiveChannel, null);
                        return obj3;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                receiveChannel2 = receiveChannel3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    ChannelsKt.cancelConsumed(receiveChannel2, th);
                    throw th4;
                }
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            ChannelsKt.cancelConsumed(receiveChannel2, null);
            return null;
        }
        next = channelIterator.next();
        comparator3 = comparator2;
        ReceiveChannel receiveChannel4 = receiveChannel2;
        channelIterator2 = channelIterator;
        receiveChannel = receiveChannel4;
        c252501.L$0 = comparator3;
        c252501.L$1 = receiveChannel;
        c252501.L$2 = channelIterator2;
        c252501.L$3 = next;
        c252501.label = 2;
        objHasNext = channelIterator2.hasNext(c252501);
        if (objHasNext != coroutine_suspended) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Binary compatibility")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ Object none(ReceiveChannel receiveChannel, Continuation continuation) {
        C252511 c252511;
        if (continuation instanceof C252511) {
            c252511 = (C252511) continuation;
            int i = c252511.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c252511.label = i - Integer.MIN_VALUE;
            } else {
                c252511 = new C252511(continuation);
            }
        }
        Object objHasNext = c252511.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c252511.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objHasNext);
                ChannelIterator it = receiveChannel.iterator();
                c252511.L$0 = receiveChannel;
                c252511.label = 1;
                objHasNext = it.hasNext(c252511);
                if (objHasNext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                receiveChannel = (ReceiveChannel) c252511.L$0;
                ResultKt.throwOnFailure(objHasNext);
            }
            Boolean boolBoxBoolean = Boxing.boxBoolean(!((Boolean) objHasNext).booleanValue());
            ChannelsKt.cancelConsumed(receiveChannel, null);
            return boolBoxBoolean;
        } finally {
        }
    }
}
