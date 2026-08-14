package com.tmall.campus.community.post;

import com.alibaba.fastjson.JSON;
import com.alibaba.wireless.security.SecExceptionCode;
import com.taobao.android.weex_framework.module.builtin.stream.WXStreamModule;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.post.bean.AIChunkInfo;
import com.tmall.campus.community.post.bean.AIChunkInfoMapper;
import com.tmall.campus.community.post.bean.AIChunkResponse;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.BaseMapper;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import mtopsdk.network.impl.ResponseProtocolType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: AIPostGenerator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/community/post/AIPostGenerator;", "", "", "keywords", "style", "Lkotlinx/coroutines/flow/Flow;", "Lcom/tmall/campus/community/post/bean/AIChunkInfo;", "generateAIPost", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/flow/Flow;", "Lorg/json/JSONObject;", "combineRequest", "(Ljava/lang/String;Ljava/lang/String;)Lorg/json/JSONObject;", "Lcom/tmall/campus/community/post/bean/AIChunkInfoMapper;", "mapper", "Lcom/tmall/campus/community/post/bean/AIChunkInfoMapper;", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AIPostGenerator {

    @NotNull
    public static final AIPostGenerator INSTANCE = new AIPostGenerator();

    @NotNull
    public static final AIChunkInfoMapper mapper = new AIChunkInfoMapper();

    /* JADX INFO: renamed from: com.tmall.campus.community.post.AIPostGenerator$generateAIPost$1 */
    /* JADX INFO: compiled from: AIPostGenerator.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/tmall/campus/community/post/bean/AIChunkInfo;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.AIPostGenerator$generateAIPost$1", m86453f = "AIPostGenerator.kt", m86454i = {}, m86455l = {58}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C217241 extends SuspendLambda implements Function2<FlowCollector<? super AIChunkInfo>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $keywords;
        final /* synthetic */ String $style;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217241(String str, String str2, Continuation<? super C217241> continuation) {
            super(2, continuation);
            this.$keywords = str;
            this.$style = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C217241 c217241 = new C217241(this.$keywords, this.$style, continuation);
            c217241.L$0 = obj;
            return c217241;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull FlowCollector<? super AIChunkInfo> flowCollector, @Nullable Continuation<? super Unit> continuation) {
            return ((C217241) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.tmall.campus.community.post.AIPostGenerator$generateAIPost$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: AIPostGenerator.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.community.post.AIPostGenerator$generateAIPost$1$1", m86453f = "AIPostGenerator.kt", m86454i = {1, 1, 1, 1, 1, 2, 2, 3}, m86455l = {81, 92, 103, 112, 120}, m86456m = "invokeSuspend", m86457n = {"$this$withContext", "isDone", "requestObject", "input", "inputLine", "requestObject", "input", "input"}, m86458s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$0"})
        @SourceDebugExtension({"SMAP\nAIPostGenerator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIPostGenerator.kt\ncom/tmall/campus/community/post/AIPostGenerator$generateAIPost$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,159:1\n1#2:160\n*E\n"})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ FlowCollector<AIChunkInfo> $$this$flow;
            final /* synthetic */ String $keywords;
            final /* synthetic */ String $style;
            private /* synthetic */ Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass1(String str, String str2, FlowCollector<? super AIChunkInfo> flowCollector, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$keywords = str;
                this.$style = str2;
                this.$$this$flow = flowCollector;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$keywords, this.$style, this.$$this$flow, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Removed duplicated region for block: B:47:0x0120 A[Catch: all -> 0x0146, Exception -> 0x014a, TryCatch #3 {Exception -> 0x014a, blocks: (B:45:0x0118, B:47:0x0120, B:49:0x0126, B:57:0x014c, B:59:0x0150, B:64:0x0171), top: B:81:0x0118 }] */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0150 A[Catch: all -> 0x0146, Exception -> 0x014a, TryCatch #3 {Exception -> 0x014a, blocks: (B:45:0x0118, B:47:0x0120, B:49:0x0126, B:57:0x014c, B:59:0x0150, B:64:0x0171), top: B:81:0x0118 }] */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0171 A[Catch: all -> 0x0146, Exception -> 0x014a, TRY_LEAVE, TryCatch #3 {Exception -> 0x014a, blocks: (B:45:0x0118, B:47:0x0120, B:49:0x0126, B:57:0x014c, B:59:0x0150, B:64:0x0171), top: B:81:0x0118 }] */
            /* JADX WARN: Removed duplicated region for block: B:69:0x01b2 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:70:0x01b3  */
            /* JADX WARN: Type inference failed for: r12v5, types: [T, java.lang.String] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x0141 -> B:52:0x0144). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
                BufferedReader bufferedReader;
                CoroutineScope coroutineScope;
                Ref.ObjectRef objectRef;
                JSONObject jSONObject;
                Ref.BooleanRef booleanRef;
                BufferedReader bufferedReader2;
                ?? line;
                BufferedReader bufferedReader3;
                MainCoroutineDispatcher main;
                AnonymousClass5 anonymousClass5;
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                } catch (Exception e) {
                    AIPostTracker.INSTANCE.reportError(this.$keywords, this.$style, String.valueOf(e.getMessage()));
                    MainCoroutineDispatcher main2 = Dispatchers.getMain();
                    AnonymousClass6 anonymousClass6 = new AnonymousClass6(this.$$this$flow, null);
                    this.L$0 = null;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.L$4 = null;
                    this.label = 5;
                    if (BuildersKt.withContext(main2, anonymousClass6, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineScope coroutineScope2 = (CoroutineScope) this.L$0;
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    URLConnection uRLConnectionOpenConnection = new URL("https://api.minimax.chat/v1/text/chatcompletion_pro?GroupId=1837474834917901213").openConnection();
                    Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setChunkedStreamingMode(0);
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setRequestProperty("Authorization", "Bearer eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJHcm91cE5hbWUiOiJjaGFvcyIsIlVzZXJOYW1lIjoiY2hhb3MiLCJBY2NvdW50IjoiIiwiU3ViamVjdElEIjoiMTgzNzQ3NDgzNDkyNjI4OTgyMSIsIlBob25lIjoiMTg3OTI0NTI4MTAiLCJHcm91cElEIjoiMTgzNzQ3NDgzNDkxNzkwMTIxMyIsIlBhZ2VOYW1lIjoiIiwiTWFpbCI6IiIsIkNyZWF0ZVRpbWUiOiIyMDI0LTEwLTI1IDEzOjM5OjQ5IiwiaXNzIjoibWluaW1heCJ9.PCoALuI4LEkOiPDIw0qIEW622Lfw8pkSuq-YnzbD6H07Zdx03Rad1-pR_ac8UVPFQ0IADZ4gtD_L4ORYDEuEWtWoJbMhtziO9TdcuOWjuacSjYjo-FjG-kRx8cNXiiMmqpVUvdn36g3-cvTAQywp4pmeb-gBOvzH1tXooNcgO_nmAA6AaJ5m823js3ikKHR1iI2MOBHGznl0V_6qmSIgprA3x6cnE7qJaS2mL1S-xovlwCeU_XRszHOzPpGx4cToI_L7iOl9zbX3QwW840-jG7N5A8AK7xX1GomTwlwJfx4qEfQtelkjdP9wUqasvaDpFnEWQcBUArcXkldLWV9zGA");
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    JSONObject jSONObjectCombineRequest = AIPostGenerator.INSTANCE.combineRequest(this.$keywords, this.$style);
                    String string = jSONObjectCombineRequest.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    byte[] bytes = string.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    outputStream.write(bytes);
                    outputStream.flush();
                    outputStream.close();
                    if (httpURLConnection.getResponseCode() != 200) {
                        MainCoroutineDispatcher main3 = Dispatchers.getMain();
                        C262881 c262881 = new C262881(this.$$this$flow, null);
                        this.label = 1;
                        if (BuildersKt.withContext(main3, c262881, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                        coroutineScope = coroutineScope2;
                        objectRef = new Ref.ObjectRef();
                        jSONObject = jSONObjectCombineRequest;
                        booleanRef = booleanRef2;
                        line = bufferedReader.readLine();
                        objectRef.element = line;
                        if (line == 0) {
                        }
                        if (!booleanRef.element) {
                        }
                    }
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                bufferedReader3 = (BufferedReader) this.L$1;
                                jSONObject = (JSONObject) this.L$0;
                                try {
                                    ResultKt.throwOnFailure(obj);
                                    bufferedReader = bufferedReader3;
                                    bufferedReader.close();
                                } catch (Exception e2) {
                                    e = e2;
                                    bufferedReader = bufferedReader3;
                                    AIPostTracker aIPostTracker = AIPostTracker.INSTANCE;
                                    String string2 = jSONObject.toString();
                                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                    aIPostTracker.reportError(string2, String.valueOf(e.getMessage()));
                                    main = Dispatchers.getMain();
                                    anonymousClass5 = new AnonymousClass5(this.$$this$flow, null);
                                    this.L$0 = bufferedReader;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.L$4 = null;
                                    this.label = 4;
                                    if (BuildersKt.withContext(main, anonymousClass5, this) == coroutine_suspended) {
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedReader2 = bufferedReader3;
                                }
                                return Unit.INSTANCE;
                            }
                            if (i != 4) {
                                if (i != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                                return Unit.INSTANCE;
                            }
                            bufferedReader2 = (BufferedReader) this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            bufferedReader2.close();
                            throw th;
                        }
                        objectRef = (Ref.ObjectRef) this.L$4;
                        BufferedReader bufferedReader4 = (BufferedReader) this.L$3;
                        JSONObject jSONObject2 = (JSONObject) this.L$2;
                        Ref.BooleanRef booleanRef3 = (Ref.BooleanRef) this.L$1;
                        coroutineScope = (CoroutineScope) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            booleanRef = booleanRef3;
                            bufferedReader = bufferedReader4;
                            jSONObject = jSONObject2;
                            try {
                                try {
                                    line = bufferedReader.readLine();
                                    objectRef.element = line;
                                } catch (Exception e3) {
                                    e = e3;
                                    AIPostTracker aIPostTracker2 = AIPostTracker.INSTANCE;
                                    String string22 = jSONObject.toString();
                                    Intrinsics.checkNotNullExpressionValue(string22, "toString(...)");
                                    aIPostTracker2.reportError(string22, String.valueOf(e.getMessage()));
                                    main = Dispatchers.getMain();
                                    anonymousClass5 = new AnonymousClass5(this.$$this$flow, null);
                                    this.L$0 = bufferedReader;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.L$4 = null;
                                    this.label = 4;
                                    if (BuildersKt.withContext(main, anonymousClass5, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    bufferedReader2 = bufferedReader;
                                    bufferedReader2.close();
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                bufferedReader2 = bufferedReader;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            bufferedReader = bufferedReader4;
                            jSONObject = jSONObject2;
                            AIPostTracker aIPostTracker22 = AIPostTracker.INSTANCE;
                            String string222 = jSONObject.toString();
                            Intrinsics.checkNotNullExpressionValue(string222, "toString(...)");
                            aIPostTracker22.reportError(string222, String.valueOf(e.getMessage()));
                            main = Dispatchers.getMain();
                            anonymousClass5 = new AnonymousClass5(this.$$this$flow, null);
                            this.L$0 = bufferedReader;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.label = 4;
                            if (BuildersKt.withContext(main, anonymousClass5, this) == coroutine_suspended) {
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            bufferedReader2 = bufferedReader4;
                        }
                        if (line == 0 && CoroutineScopeKt.isActive(coroutineScope)) {
                            MainCoroutineDispatcher main4 = Dispatchers.getMain();
                            AnonymousClass3 anonymousClass3 = new AnonymousClass3(objectRef, booleanRef, this.$$this$flow, null);
                            this.L$0 = coroutineScope;
                            this.L$1 = booleanRef;
                            this.L$2 = jSONObject;
                            this.L$3 = bufferedReader;
                            this.L$4 = objectRef;
                            this.label = 2;
                            if (BuildersKt.withContext(main4, anonymousClass3, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            line = bufferedReader.readLine();
                            objectRef.element = line;
                            if (line == 0) {
                            }
                            if (!booleanRef.element) {
                            }
                        } else {
                            if (!booleanRef.element) {
                                MainCoroutineDispatcher main5 = Dispatchers.getMain();
                                AnonymousClass4 anonymousClass4 = new AnonymousClass4(jSONObject, this.$$this$flow, null);
                                this.L$0 = jSONObject;
                                this.L$1 = bufferedReader;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.L$4 = null;
                                this.label = 3;
                                if (BuildersKt.withContext(main5, anonymousClass4, this) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                bufferedReader3 = bufferedReader;
                                bufferedReader = bufferedReader3;
                                bufferedReader.close();
                                return Unit.INSTANCE;
                            }
                            AIPostTracker.INSTANCE.reportSuccess();
                            bufferedReader.close();
                            return Unit.INSTANCE;
                        }
                        bufferedReader2.close();
                        return Unit.INSTANCE;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.post.AIPostGenerator$generateAIPost$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: AIPostGenerator.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.post.AIPostGenerator$generateAIPost$1$1$1", m86453f = "AIPostGenerator.kt", m86454i = {}, m86455l = {82}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class C262881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ FlowCollector<AIChunkInfo> $$this$flow;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C262881(FlowCollector<? super AIChunkInfo> flowCollector, Continuation<? super C262881> continuation) {
                    super(2, continuation);
                    this.$$this$flow = flowCollector;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new C262881(this.$$this$flow, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((C262881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowCollector<AIChunkInfo> flowCollector = this.$$this$flow;
                        AIChunkInfo aIChunkInfo = new AIChunkInfo(false, null, null);
                        this.label = 1;
                        if (flowCollector.emit(aIChunkInfo, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.post.AIPostGenerator$generateAIPost$1$1$3, reason: invalid class name */
            /* JADX INFO: compiled from: AIPostGenerator.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.post.AIPostGenerator$generateAIPost$1$1$3", m86453f = "AIPostGenerator.kt", m86454i = {}, m86455l = {98}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ FlowCollector<AIChunkInfo> $$this$flow;
                final /* synthetic */ Ref.ObjectRef<String> $inputLine;
                final /* synthetic */ Ref.BooleanRef $isDone;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public AnonymousClass3(Ref.ObjectRef<String> objectRef, Ref.BooleanRef booleanRef, FlowCollector<? super AIChunkInfo> flowCollector, Continuation<? super AnonymousClass3> continuation) {
                    super(2, continuation);
                    this.$inputLine = objectRef;
                    this.$isDone = booleanRef;
                    this.$$this$flow = flowCollector;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass3(this.$inputLine, this.$isDone, this.$$this$flow, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    String str;
                    String strSubstring;
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        String str2 = this.$inputLine.element;
                        if (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) ResponseProtocolType.DATA, false, 2, (Object) null) && (str = this.$inputLine.element) != null && str.length() > 6) {
                            String str3 = this.$inputLine.element;
                            if (str3 != null) {
                                strSubstring = str3.substring(6);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            } else {
                                strSubstring = null;
                            }
                            AIChunkResponse aIChunkResponse = (AIChunkResponse) JSON.parseObject(strSubstring, AIChunkResponse.class);
                            AIChunkInfoMapper aIChunkInfoMapper = AIPostGenerator.mapper;
                            Intrinsics.checkNotNull(aIChunkResponse);
                            AIChunkInfo aIChunkInfo = (AIChunkInfo) BaseMapper.transform$default(aIChunkInfoMapper, aIChunkResponse, 0, 2, null);
                            if (Intrinsics.areEqual(aIChunkInfo.getDone(), Boxing.boxBoolean(true))) {
                                this.$isDone.element = true;
                            }
                            FlowCollector<AIChunkInfo> flowCollector = this.$$this$flow;
                            this.label = 1;
                            if (flowCollector.emit(aIChunkInfo, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.post.AIPostGenerator$generateAIPost$1$1$4, reason: invalid class name */
            /* JADX INFO: compiled from: AIPostGenerator.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.post.AIPostGenerator$generateAIPost$1$1$4", m86453f = "AIPostGenerator.kt", m86454i = {}, m86455l = {105}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ FlowCollector<AIChunkInfo> $$this$flow;
                final /* synthetic */ JSONObject $requestObject;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public AnonymousClass4(JSONObject jSONObject, FlowCollector<? super AIChunkInfo> flowCollector, Continuation<? super AnonymousClass4> continuation) {
                    super(2, continuation);
                    this.$requestObject = jSONObject;
                    this.$$this$flow = flowCollector;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass4(this.$requestObject, this.$$this$flow, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        AIPostTracker aIPostTracker = AIPostTracker.INSTANCE;
                        String string = this.$requestObject.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        aIPostTracker.reportInterrupt(string);
                        FlowCollector<AIChunkInfo> flowCollector = this.$$this$flow;
                        AIChunkInfo aIChunkInfo = new AIChunkInfo(false, null, null);
                        this.label = 1;
                        if (flowCollector.emit(aIChunkInfo, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.post.AIPostGenerator$generateAIPost$1$1$5, reason: invalid class name */
            /* JADX INFO: compiled from: AIPostGenerator.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.post.AIPostGenerator$generateAIPost$1$1$5", m86453f = "AIPostGenerator.kt", m86454i = {}, m86455l = {113}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ FlowCollector<AIChunkInfo> $$this$flow;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public AnonymousClass5(FlowCollector<? super AIChunkInfo> flowCollector, Continuation<? super AnonymousClass5> continuation) {
                    super(2, continuation);
                    this.$$this$flow = flowCollector;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass5(this.$$this$flow, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowCollector<AIChunkInfo> flowCollector = this.$$this$flow;
                        AIChunkInfo aIChunkInfo = new AIChunkInfo(false, null, null);
                        this.label = 1;
                        if (flowCollector.emit(aIChunkInfo, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.post.AIPostGenerator$generateAIPost$1$1$6, reason: invalid class name */
            /* JADX INFO: compiled from: AIPostGenerator.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.post.AIPostGenerator$generateAIPost$1$1$6", m86453f = "AIPostGenerator.kt", m86454i = {}, m86455l = {SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            public static final class AnonymousClass6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ FlowCollector<AIChunkInfo> $$this$flow;
                int label;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public AnonymousClass6(FlowCollector<? super AIChunkInfo> flowCollector, Continuation<? super AnonymousClass6> continuation) {
                    super(2, continuation);
                    this.$$this$flow = flowCollector;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass6(this.$$this$flow, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass6) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowCollector<AIChunkInfo> flowCollector = this.$$this$flow;
                        AIChunkInfo aIChunkInfo = new AIChunkInfo(false, null, null);
                        this.label = 1;
                        if (flowCollector.emit(aIChunkInfo, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                CoroutineDispatcher io2 = Dispatchers.getIO();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$keywords, this.$style, flowCollector, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Flow<AIChunkInfo> generateAIPost(@NotNull String keywords, @NotNull String style) {
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        Intrinsics.checkNotNullParameter(style, "style");
        return FlowKt.flow(new C217241(keywords, style, null));
    }

    public final JSONObject combineRequest(String keywords, String style) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("sender_type", "BOT");
        jSONObject.put("sender_name", "文案大师");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("sender_type", "USER");
        jSONObject2.put("sender_name", "用户");
        jSONObject2.put("text", keywords);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("bot_name", "文案大师");
        jSONObject3.put("content", Resource.getString(R$string.ai_bot_content, style));
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(jSONObject3);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("model", "abab6.5s-chat");
        jSONObject4.put("tokens_to_generate", 2048);
        jSONObject4.put("temperature", 0.91d);
        jSONObject4.put("top_p", 0.95d);
        jSONObject4.put(WXStreamModule.MODULE_NAME, true);
        jSONObject4.put("reply_constraints", jSONObject);
        jSONObject4.put("messages", jSONArray);
        jSONObject4.put("bot_setting", jSONArray2);
        jSONObject4.put("sample_messages", new JSONArray());
        jSONObject4.put("plugins", new JSONArray());
        return jSONObject4;
    }
}
