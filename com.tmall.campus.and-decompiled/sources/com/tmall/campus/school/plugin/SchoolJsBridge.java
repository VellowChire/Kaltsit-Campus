package com.tmall.campus.school.plugin;

import android.content.Context;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.baseschool.api.CampusDBRepository;
import com.tmall.campus.baseschool.bean.CampusInfo;
import com.tmall.campus.baseschool.p1485db.entity.CampusEntity;
import com.tmall.campus.school.CampusExtensionsKt;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.campus.webview.annotations.Version;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: SchoolJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001c\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/school/plugin/SchoolJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "", "params", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "getCampusInfo", "", "updateCurCampus", "Companion", "biz_school_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class SchoolJsBridge extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (Intrinsics.areEqual(action, "getInfo")) {
            getCampusInfo(callback);
            return true;
        }
        if (Intrinsics.areEqual(action, "updateCurCampus")) {
            updateCurCampus(params, callback);
            return true;
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.school.plugin.SchoolJsBridge$getCampusInfo$1 */
    /* JADX INFO: compiled from: SchoolJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.school.plugin.SchoolJsBridge$getCampusInfo$1", m86453f = "SchoolJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C228351 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C228351(WVCallBackContext wVCallBackContext, Continuation<? super C228351> continuation) {
            super(2, continuation);
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C228351(this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C228351) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) KVPreferences.INSTANCE.get("campus", "");
            if (str.length() == 0) {
                WindVaneExtensionsKt.safeSuccess(this.$callback, (JSONObject) null);
                return Unit.INSTANCE;
            }
            CampusInfo campusInfo = SchoolUtils.INSTANCE.parseCampusInfo(str);
            if (campusInfo == null) {
                WindVaneExtensionsKt.safeSuccess(this.$callback, (JSONObject) null);
                return Unit.INSTANCE;
            }
            WindVaneExtensionsKt.safeSuccess(this.$callback, new JSONObject(JSON.toJSONString(campusInfo)));
            return Unit.INSTANCE;
        }
    }

    public final void getCampusInfo(WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, null, null, new C228351(callback, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.school.plugin.SchoolJsBridge$updateCurCampus$1 */
    /* JADX INFO: compiled from: SchoolJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.school.plugin.SchoolJsBridge$updateCurCampus$1", m86453f = "SchoolJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C228361 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C228361(String str, WVCallBackContext wVCallBackContext, Continuation<? super C228361> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C228361(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C228361) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String string;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                string = JSON.parseObject(this.$params).getString("campusId");
            } catch (Exception e) {
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            if (string != null && string.length() != 0) {
                CampusDBRepository campusDBRepository = CampusDBRepository.INSTANCE;
                Intrinsics.checkNotNull(string);
                final WVCallBackContext wVCallBackContext = this.$callback;
                campusDBRepository.queryCampusById(string, new Function1<CampusEntity, Unit>() { // from class: com.tmall.campus.school.plugin.SchoolJsBridge.updateCurCampus.1.1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(CampusEntity campusEntity) {
                        invoke2(campusEntity);
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@Nullable CampusEntity campusEntity) {
                        if (campusEntity != null) {
                            SchoolUtils schoolUtils = SchoolUtils.INSTANCE;
                            Context context = wVCallBackContext.getWebview().getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            schoolUtils.updateCurrentCampus(context, CampusExtensionsKt.toCampusInfo(campusEntity));
                            WindVaneExtensionsKt.safeSuccess(wVCallBackContext, (JSONObject) null);
                            return;
                        }
                        WindVaneExtensionsKt.safeError$default(wVCallBackContext, "the campus was not found!", null, null, 6, null);
                    }
                });
                return Unit.INSTANCE;
            }
            WindVaneExtensionsKt.safeError$default(this.$callback, "empty campusId!", null, null, 6, null);
            return Unit.INSTANCE;
        }
    }

    public final void updateCurCampus(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, null, null, new C228361(params, callback, null), 3, null);
        }
    }
}
