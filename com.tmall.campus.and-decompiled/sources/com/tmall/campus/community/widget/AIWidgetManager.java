package com.tmall.campus.community.widget;

import com.ali.user.mobile.app.constant.UTConstant;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.amap.api.services.district.DistrictSearchQuery;
import com.tmall.campus.community.widget.bean.AIFortuneInfo;
import com.tmall.campus.community.widget.bean.AIFortuneRequest;
import com.tmall.campus.community.widget.bean.AIQuestionInfo;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.LocalUrls;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.TimeZone;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AIWidgetManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b*\u0010+J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u001a\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u001d\u0010\u0017J\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b!\u0010\u0017R\u0014\u0010\"\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010#R\u0017\u0010&\u001a\u00020%8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006,"}, m86443d2 = {"Lcom/tmall/campus/community/widget/AIWidgetManager;", "", "", "needToPullQuestions", "()Z", "needToPullFortuneData", "", "", "data", "", "saveQuestionDataToStorage", "(Ljava/util/List;)V", "Lcom/tmall/campus/community/widget/bean/AIFortuneInfo;", "saveAIFortuneDataToStorage", "(Lcom/tmall/campus/community/widget/bean/AIFortuneInfo;)V", "getAIFortuneDataFromStorage", "()Lcom/tmall/campus/community/widget/bean/AIFortuneInfo;", "pickQuestionRandomly", "()Ljava/lang/String;", "Lkotlin/Pair;", "pickTwoQuestionsRandomly", "()Lkotlin/Pair;", "requestAIQuestions", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestAIFortune", "isSystemDarkMode", "key", "parseAIQuestions", "(Ljava/lang/String;)Ljava/util/List;", "getAIQuestions", "Lcom/tmall/campus/community/widget/bean/AIFortuneRequest;", "getFortuneRequestParam", "()Lcom/tmall/campus/community/widget/bean/AIFortuneRequest;", "getAIFortune", "API_QUERY_RESOURCE", "Ljava/lang/String;", "API_FORTUNE_DATA", "", "dp17", UTConstant.Args.UT_SUCCESS_F, "getDp17", "()F", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class AIWidgetManager {

    @NotNull
    public static final String API_FORTUNE_DATA;

    @NotNull
    public static final String API_QUERY_RESOURCE;

    @NotNull
    public static final AIWidgetManager INSTANCE = new AIWidgetManager();
    public static final float dp17;

    /* JADX INFO: renamed from: com.tmall.campus.community.widget.AIWidgetManager$getAIQuestions$1 */
    /* JADX INFO: compiled from: AIWidgetManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.widget.AIWidgetManager", m86453f = "AIWidgetManager.kt", m86454i = {}, m86455l = {198}, m86456m = "getAIQuestions", m86457n = {}, m86458s = {})
    public static final class C220221 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C220221(Continuation<? super C220221> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AIWidgetManager.this.getAIQuestions(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.widget.AIWidgetManager$requestAIFortune$1 */
    /* JADX INFO: compiled from: AIWidgetManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.widget.AIWidgetManager", m86453f = "AIWidgetManager.kt", m86454i = {}, m86455l = {255}, m86456m = "requestAIFortune", m86457n = {}, m86458s = {})
    public static final class C220241 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C220241(Continuation<? super C220241> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AIWidgetManager.this.requestAIFortune(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.widget.AIWidgetManager$requestAIQuestions$1 */
    /* JADX INFO: compiled from: AIWidgetManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.widget.AIWidgetManager", m86453f = "AIWidgetManager.kt", m86454i = {}, m86455l = {181}, m86456m = "requestAIQuestions", m86457n = {}, m86458s = {})
    public static final class C220251 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C220251(Continuation<? super C220251> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AIWidgetManager.this.requestAIQuestions(this);
        }
    }

    static {
        LocalUrls localUrls = LocalUrls.INSTANCE;
        API_QUERY_RESOURCE = localUrls.getResourceQueryUrl();
        API_FORTUNE_DATA = localUrls.getCAMPUS_CONTENT_HOST() + "/ai/fortunetelling/today_fate";
        dp17 = Resource.getDimens(R$dimen.dp_17);
    }

    public final float getDp17() {
        return dp17;
    }

    public final boolean needToPullQuestions() {
        if (parseAIQuestions("ai_questions").isEmpty()) {
            return true;
        }
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        String str = (String) kVPreferences.get("ai_question_check_date", "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("YYYY-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
        String str2 = simpleDateFormat.format(new Date(System.currentTimeMillis()));
        if (!Intrinsics.areEqual(str2, str)) {
            kVPreferences.put("ai_question_check_date", str2);
            kVPreferences.put("ai_question_today_fetched", Boolean.FALSE);
        }
        return !((Boolean) kVPreferences.get("ai_question_today_fetched", Boolean.FALSE)).booleanValue();
    }

    public final boolean needToPullFortuneData() {
        if (getFortuneRequestParam() == null) {
            return false;
        }
        if (getAIFortuneDataFromStorage() == null) {
            return true;
        }
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        String str = (String) kVPreferences.get("ai_fortune_check_date", "");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("YYYY-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+08"));
        String str2 = simpleDateFormat.format(new Date(System.currentTimeMillis()));
        if (!Intrinsics.areEqual(str2, str)) {
            kVPreferences.put("ai_fortune_check_date", str2);
            kVPreferences.put("ai_fortune_today_fetched", Boolean.FALSE);
        }
        return !((Boolean) kVPreferences.get("ai_fortune_today_fetched", Boolean.FALSE)).booleanValue();
    }

    public final void saveQuestionDataToStorage(@NotNull List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        kVPreferences.put("ai_questions", JSON.toJSONString(data));
        kVPreferences.put("short_ai_questions", JSON.toJSONString(data));
        kVPreferences.put("long_ai_questions", JSON.toJSONString(data));
    }

    public final void saveAIFortuneDataToStorage(@Nullable AIFortuneInfo data) {
        if (data == null) {
            return;
        }
        KVPreferences.INSTANCE.put("ai_fortune_telling_result", JSON.toJSONString(data));
    }

    @Nullable
    public final AIFortuneInfo getAIFortuneDataFromStorage() {
        try {
            String str = (String) KVPreferences.INSTANCE.get("ai_fortune_telling_result", "");
            if (StringsKt__StringsJVMKt.isBlank(str)) {
                return null;
            }
            return (AIFortuneInfo) JSON.parseObject(str, AIFortuneInfo.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final String pickQuestionRandomly() {
        try {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) parseAIQuestions("short_ai_questions"));
            if (!mutableList.isEmpty()) {
                String str = (String) mutableList.remove(RangesKt___RangesKt.random(CollectionsKt__CollectionsKt.getIndices(mutableList), Random.INSTANCE));
                KVPreferences.INSTANCE.put("short_ai_questions", JSON.toJSONString(mutableList));
                return str;
            }
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) parseAIQuestions("ai_questions"));
            String str2 = (String) mutableList2.remove(RangesKt___RangesKt.random(CollectionsKt__CollectionsKt.getIndices(mutableList2), Random.INSTANCE));
            KVPreferences.INSTANCE.put("short_ai_questions", JSON.toJSONString(mutableList2));
            return str2;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final Pair<String, String> pickTwoQuestionsRandomly() {
        try {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) parseAIQuestions("long_ai_questions"));
            if (mutableList.size() > 2) {
                IntRange indices = CollectionsKt__CollectionsKt.getIndices(mutableList);
                Random.Companion companion = Random.INSTANCE;
                String str = (String) mutableList.remove(RangesKt___RangesKt.random(indices, companion));
                String str2 = (String) mutableList.remove(RangesKt___RangesKt.random(CollectionsKt__CollectionsKt.getIndices(mutableList), companion));
                KVPreferences.INSTANCE.put("long_ai_questions", JSON.toJSONString(mutableList));
                return new Pair<>(str, str2);
            }
            List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) parseAIQuestions("ai_questions"));
            IntRange indices2 = CollectionsKt__CollectionsKt.getIndices(mutableList2);
            Random.Companion companion2 = Random.INSTANCE;
            String str3 = (String) mutableList2.remove(RangesKt___RangesKt.random(indices2, companion2));
            String str4 = (String) mutableList2.remove(RangesKt___RangesKt.random(CollectionsKt__CollectionsKt.getIndices(mutableList2), companion2));
            KVPreferences.INSTANCE.put("long_ai_questions", JSON.toJSONString(mutableList2));
            return new Pair<>(str3, str4);
        } catch (Exception unused) {
            return null;
        }
    }

    public final List<String> parseAIQuestions(String key) {
        try {
            String str = (String) KVPreferences.INSTANCE.get(key, "");
            if (StringsKt__StringsJVMKt.isBlank(str)) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            List<String> array = JSON.parseArray(str, String.class);
            Intrinsics.checkNotNullExpressionValue(array, "parseArray(...)");
            return array;
        } catch (Exception unused) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object requestAIQuestions(@NotNull Continuation<? super List<String>> continuation) {
        C220251 c220251;
        List listEmptyList;
        if (continuation instanceof C220251) {
            c220251 = (C220251) continuation;
            int i = c220251.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220251.label = i - Integer.MIN_VALUE;
            } else {
                c220251 = new C220251(continuation);
            }
        }
        Object aIQuestions = c220251.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220251.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(aIQuestions);
            c220251.label = 1;
            aIQuestions = getAIQuestions(c220251);
            if (aIQuestions == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(aIQuestions);
        }
        String str = (String) aIQuestions;
        if (StringsKt__StringsJVMKt.isBlank(str)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        try {
            AIQuestionInfo.ScheduleInfo data = ((AIQuestionInfo) JSON.parseObject(str, AIQuestionInfo.class)).getData();
            String questions = ((AIQuestionInfo.AIQuestions) JSON.parseObject(data != null ? data.getPlanData() : null, AIQuestionInfo.AIQuestions.class)).getQuestions();
            if (questions == null || (listEmptyList = StringsKt__StringsKt.split$default((CharSequence) questions, new String[]{"\n"}, false, 0, 6, (Object) null)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!(!listEmptyList.isEmpty())) {
                return listEmptyList;
            }
            KVPreferences.INSTANCE.put("ai_question_today_fetched", Boxing.boxBoolean(true));
            return listEmptyList;
        } catch (Exception unused) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.widget.AIWidgetManager$getAIQuestions$2 */
    /* JADX INFO: compiled from: AIWidgetManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.widget.AIWidgetManager$getAIQuestions$2", m86453f = "AIWidgetManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nAIWidgetManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIWidgetManager.kt\ncom/tmall/campus/community/widget/AIWidgetManager$getAIQuestions$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,320:1\n1#2:321\n*E\n"})
    public static final class C220232 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;

        public C220232(Continuation<? super C220232> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C220232(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super String> continuation) {
            return ((C220232) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x00f8  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x00fd  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            HttpURLConnection httpURLConnection;
            BufferedReader bufferedReader;
            Exception e;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = new StringBuilder();
            BufferedReader bufferedReader2 = null;
            try {
                URLConnection uRLConnectionOpenConnection = new URL(AIWidgetManager.API_QUERY_RESOURCE).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            } catch (Exception e2) {
                bufferedReader = null;
                e = e2;
                httpURLConnection = null;
            } catch (Throwable th) {
                th = th;
                httpURLConnection = null;
            }
            try {
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setRequestProperty("Content-Type", "application/json");
                httpURLConnection.setConnectTimeout(5000);
                OutputStream outputStream = httpURLConnection.getOutputStream();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", Boxing.boxInt(AppInfo.INSTANCE.getEnv() == 0 ? 2295 : 2236));
                String string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                byte[] bytes = string.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                outputStream.write(bytes);
                outputStream.flush();
                outputStream.close();
                WidgetLogger.INSTANCE.report("AIWidgetManager", "getAIQuestions", String.valueOf(httpURLConnection.getResponseCode()));
                if (httpURLConnection.getResponseCode() == 200) {
                    bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                    while (true) {
                        try {
                            try {
                                String line = bufferedReader.readLine();
                                if (line == null) {
                                    break;
                                }
                                sb.append(line);
                            } catch (Exception e3) {
                                e = e3;
                                WidgetLogger.INSTANCE.reportError("AIWidgetManager", "getAIQuestions", "exception: " + e.getMessage());
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                }
                                if (httpURLConnection != null) {
                                }
                                return sb.toString();
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader2 = bufferedReader;
                            if (bufferedReader2 != null) {
                                bufferedReader2.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    }
                    bufferedReader2 = bufferedReader;
                }
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
            } catch (Exception e4) {
                bufferedReader = null;
                e = e4;
            } catch (Throwable th3) {
                th = th3;
                if (bufferedReader2 != null) {
                }
                if (httpURLConnection != null) {
                }
                throw th;
            }
            httpURLConnection.disconnect();
            return sb.toString();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getAIQuestions(Continuation<? super String> continuation) {
        C220221 c220221;
        if (continuation instanceof C220221) {
            c220221 = (C220221) continuation;
            int i = c220221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220221.label = i - Integer.MIN_VALUE;
            } else {
                c220221 = new C220221(continuation);
            }
        }
        Object objWithContext = c220221.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220221.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C220232 c220232 = new C220232(null);
            c220221.label = 1;
            objWithContext = BuildersKt.withContext(io2, c220232, c220221);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    public final AIFortuneRequest getFortuneRequestParam() {
        AIFortuneRequest aIFortuneRequest;
        String province;
        String city;
        String area;
        String birthday;
        String gender;
        try {
            String str = (String) KVPreferences.INSTANCE.get("ai_fortune_request_params", "");
            if (!StringsKt__StringsJVMKt.isBlank(str) && (province = (aIFortuneRequest = (AIFortuneRequest) JSON.parseObject(str, AIFortuneRequest.class)).getProvince()) != null && !StringsKt__StringsJVMKt.isBlank(province) && (city = aIFortuneRequest.getCity()) != null && !StringsKt__StringsJVMKt.isBlank(city) && (area = aIFortuneRequest.getArea()) != null && !StringsKt__StringsJVMKt.isBlank(area) && (birthday = aIFortuneRequest.getBirthday()) != null && !StringsKt__StringsJVMKt.isBlank(birthday) && (gender = aIFortuneRequest.getGender()) != null && !StringsKt__StringsJVMKt.isBlank(gender)) {
                AIFortuneRequest.Bazi baZi = aIFortuneRequest.getBaZi();
                List<String> baZi2 = baZi != null ? baZi.getBaZi() : null;
                if (baZi2 != null && !baZi2.isEmpty()) {
                    AIFortuneRequest.Bazi baZi3 = aIFortuneRequest.getBaZi();
                    List<AIFortuneRequest.Dayun> daYunList = baZi3 != null ? baZi3.getDaYunList() : null;
                    if (daYunList != null && !daYunList.isEmpty()) {
                        AIFortuneRequest.Bazi baZi4 = aIFortuneRequest.getBaZi();
                        if ((baZi4 != null ? baZi4.getQiYun() : null) == null) {
                            return null;
                        }
                        return aIFortuneRequest;
                    }
                    return null;
                }
                return null;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object requestAIFortune(@NotNull Continuation<? super AIFortuneInfo> continuation) {
        C220241 c220241;
        if (continuation instanceof C220241) {
            c220241 = (C220241) continuation;
            int i = c220241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c220241.label = i - Integer.MIN_VALUE;
            } else {
                c220241 = new C220241(continuation);
            }
        }
        Object aIFortune = c220241.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c220241.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(aIFortune);
            c220241.label = 1;
            aIFortune = getAIFortune(c220241);
            if (aIFortune == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(aIFortune);
        }
        String str = (String) aIFortune;
        if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
            return null;
        }
        try {
            AIFortuneInfo aIFortuneInfo = (AIFortuneInfo) JSON.parseObject(str, AIFortuneInfo.class);
            AIFortuneInfo.AIFortuneData data = aIFortuneInfo.getData();
            List<String> inauspiciousActivities = data != null ? data.getInauspiciousActivities() : null;
            if (inauspiciousActivities != null && !inauspiciousActivities.isEmpty()) {
                AIFortuneInfo.AIFortuneData data2 = aIFortuneInfo.getData();
                List<String> auspiciousActivities = data2 != null ? data2.getAuspiciousActivities() : null;
                if (auspiciousActivities == null) {
                    return null;
                }
                if (auspiciousActivities.isEmpty()) {
                    return null;
                }
                return aIFortuneInfo;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.widget.AIWidgetManager$getAIFortune$2 */
    /* JADX INFO: compiled from: AIWidgetManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.widget.AIWidgetManager$getAIFortune$2", m86453f = "AIWidgetManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nAIWidgetManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIWidgetManager.kt\ncom/tmall/campus/community/widget/AIWidgetManager$getAIFortune$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,320:1\n1#2:321\n*E\n"})
    public static final class C220212 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        int label;

        public C220212(Continuation<? super C220212> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C220212(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super String> continuation) {
            return ((C220212) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            HttpURLConnection httpURLConnection;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                AIFortuneRequest fortuneRequestParam = AIWidgetManager.INSTANCE.getFortuneRequestParam();
                BufferedReader bufferedReader = null;
                if (fortuneRequestParam == null) {
                    return null;
                }
                StringBuilder sb = new StringBuilder();
                try {
                    URLConnection uRLConnectionOpenConnection = new URL(AIWidgetManager.API_FORTUNE_DATA).openConnection();
                    Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    try {
                        try {
                            httpURLConnection.setRequestMethod("POST");
                            httpURLConnection.setRequestProperty("Content-Type", "application/json");
                            httpURLConnection.setConnectTimeout(5000);
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put(DistrictSearchQuery.KEYWORDS_PROVINCE, fortuneRequestParam.getProvince());
                            jSONObject.put(DistrictSearchQuery.KEYWORDS_CITY, fortuneRequestParam.getCity());
                            jSONObject.put("area", fortuneRequestParam.getArea());
                            jSONObject.put("gender", fortuneRequestParam.getGender());
                            jSONObject.put("birthday", fortuneRequestParam.getBirthday());
                            jSONObject.put("baZi", JSON.toJSONString(fortuneRequestParam.getBaZi()));
                            String string = jSONObject.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            byte[] bytes = string.getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            outputStream.write(bytes);
                            outputStream.flush();
                            outputStream.close();
                            WidgetLogger widgetLogger = WidgetLogger.INSTANCE;
                            String responseMessage = httpURLConnection.getResponseMessage();
                            Intrinsics.checkNotNullExpressionValue(responseMessage, "getResponseMessage(...)");
                            widgetLogger.report("AIWidgetManager", "getAIFortune", String.valueOf(httpURLConnection.getResponseCode()), responseMessage);
                            if (httpURLConnection.getResponseCode() == 200) {
                                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                                while (true) {
                                    try {
                                        String line = bufferedReader2.readLine();
                                        if (line == null) {
                                            break;
                                        }
                                        sb.append(line);
                                    } catch (Exception e) {
                                        e = e;
                                        bufferedReader = bufferedReader2;
                                        WidgetLogger.INSTANCE.reportError("AIWidgetManager", "getAIFortune", "exception: " + e.getMessage());
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (httpURLConnection != null) {
                                        }
                                        return sb.toString();
                                    } catch (Throwable th) {
                                        th = th;
                                        bufferedReader = bufferedReader2;
                                        if (bufferedReader != null) {
                                            bufferedReader.close();
                                        }
                                        if (httpURLConnection != null) {
                                            httpURLConnection.disconnect();
                                        }
                                        throw th;
                                    }
                                }
                                bufferedReader = bufferedReader2;
                            }
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e3) {
                    e = e3;
                    httpURLConnection = null;
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = null;
                }
                httpURLConnection.disconnect();
                return sb.toString();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final Object getAIFortune(Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C220212(null), continuation);
    }

    public final boolean isSystemDarkMode() {
        return ((Number) KVPreferences.INSTANCE.get("system_ui_mode", 16)).intValue() == 32;
    }
}
