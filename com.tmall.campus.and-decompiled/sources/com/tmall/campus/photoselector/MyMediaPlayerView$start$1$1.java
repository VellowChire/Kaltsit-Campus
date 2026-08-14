package com.tmall.campus.photoselector;

import android.net.Uri;
import com.tmall.campus.route.IUserCenter;
import com.tmall.campus.utils.UserCookieKV;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MyMediaPlayerView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.photoselector.MyMediaPlayerView$start$1$1", m86453f = "MyMediaPlayerView.kt", m86454i = {}, m86455l = {31, 35}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
public final class MyMediaPlayerView$start$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ IUserCenter $it;
    final /* synthetic */ String $path;
    Object L$0;
    int label;
    final /* synthetic */ MyMediaPlayerView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyMediaPlayerView$start$1$1(IUserCenter iUserCenter, MyMediaPlayerView myMediaPlayerView, String str, Continuation<? super MyMediaPlayerView$start$1$1> continuation) {
        super(2, continuation);
        this.$it = iUserCenter;
        this.this$0 = myMediaPlayerView;
        this.$path = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new MyMediaPlayerView$start$1$1(this.$it, this.this$0, this.$path, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((MyMediaPlayerView$start$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        UserCookieKV userCookieKV;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            userCookieKV = UserCookieKV.INSTANCE;
            IUserCenter iUserCenter = this.$it;
            this.L$0 = userCookieKV;
            this.label = 1;
            obj = iUserCenter.getUID(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            userCookieKV = (UserCookieKV) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        String str = (String) obj;
        if (str == null) {
            str = "";
        }
        String cookie = userCookieKV.getCookie(str);
        HashMap map = new HashMap();
        map.put("Cookie", "dd_sid=" + cookie);
        MainCoroutineDispatcher main = Dispatchers.getMain();
        C226001 c226001 = new C226001(this.this$0, this.$path, map, null);
        this.L$0 = null;
        this.label = 2;
        if (BuildersKt.withContext(main, c226001, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.photoselector.MyMediaPlayerView$start$1$1$1 */
    /* JADX INFO: compiled from: MyMediaPlayerView.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.photoselector.MyMediaPlayerView$start$1$1$1", m86453f = "MyMediaPlayerView.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C226001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Map<String, String> $headers;
        final /* synthetic */ String $path;
        int label;
        final /* synthetic */ MyMediaPlayerView this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C226001(MyMediaPlayerView myMediaPlayerView, String str, Map<String, String> map, Continuation<? super C226001> continuation) {
            super(2, continuation);
            this.this$0 = myMediaPlayerView;
            this.$path = str;
            this.$headers = map;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C226001(this.this$0, this.$path, this.$headers, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C226001) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws IOException {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.this$0.getMediaPlayer().setDataSource(this.this$0.getContext(), Uri.parse(this.$path), this.$headers);
            this.this$0.getMediaPlayer().prepareAsync();
            return Unit.INSTANCE;
        }
    }
}
