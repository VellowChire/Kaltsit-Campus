package com.tmall.campus.home.plugin;

import android.app.Activity;
import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.util.Log;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.home.main.bean.CalendarSwitch;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.DialogExtensionsKt;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.R$string;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.JumpPathUtils;
import com.tmall.campus.utils.CalendarUtil;
import com.tmall.campus.utils.bean.CalendarInfo;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import com.tmall.campus.webview.annotations.Version;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: CalendarBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(1)
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 !2\u00020\u0001:\u0001!B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J\b\u0010\t\u001a\u00020\nH\u0002J\u0018\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bH\u0002J&\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0002J\u000e\u0010\u0012\u001a\u00020\nH\u0082@¢\u0006\u0002\u0010\u0013J\u001c\u0010\u0014\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u001c\u0010\u0015\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J\u001c\u0010\u0016\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0002J0\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\rH\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\nH\u0002¨\u0006\""}, m86443d2 = {"Lcom/tmall/campus/home/plugin/CalendarBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", "addScheduleToCalendar", "", "calendarInfo", "Lcom/tmall/campus/utils/bean/CalendarInfo;", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "checkPermission", "", "deleteAllCalendarEvents", "bizId", "", IMUSWeexWatchAdapter.RECORD_EXECUTE, "action", "params", "getBizId", "getCalendarPermission", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCalendarSwitch", "removeCalendar", "setCalendarSwitch", "showPermissionGuideDialog", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "title", "content", "positive", "negative", "switchWVResult", "Landroid/taobao/windvane/jsbridge/WVResult;", "switchValue", "Companion", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CalendarBridge extends WVApiPlugin {
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -1772776478) {
                if (iHashCode != -844632812) {
                    if (iHashCode == 95520008 && action.equals("getCalendarSwitch")) {
                        getCalendarSwitch(params, callback);
                        return true;
                    }
                } else if (action.equals("setCalendarSwitch")) {
                    setCalendarSwitch(params, callback);
                    return true;
                }
            } else if (action.equals("removeCalendar")) {
                removeCalendar(params, callback);
                return true;
            }
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.plugin.CalendarBridge$getCalendarSwitch$1 */
    /* JADX INFO: compiled from: CalendarBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.plugin.CalendarBridge$getCalendarSwitch$1", m86453f = "CalendarBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C223121(String str, WVCallBackContext wVCallBackContext, Continuation<? super C223121> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CalendarBridge.this.new C223121(this.$params, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223121) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String bizId;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    bizId = CalendarBridge.this.getBizId(this.$params);
                } catch (Exception e) {
                    WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
                }
                if (bizId != null && !StringsKt__StringsJVMKt.isBlank(bizId)) {
                    if (!CalendarBridge.this.checkPermission()) {
                        WindVaneExtensionsKt.safeSuccess(this.$callback, CalendarBridge.this.switchWVResult(false));
                        return Unit.INSTANCE;
                    }
                    String str = (String) KVPreferences.INSTANCE.get("calendar_switch" + bizId, "");
                    if (StringsKt__StringsJVMKt.isBlank(str)) {
                        WindVaneExtensionsKt.safeSuccess(this.$callback, CalendarBridge.this.switchWVResult(false));
                        return Unit.INSTANCE;
                    }
                    CalendarSwitch calendarSwitch = (CalendarSwitch) JSON.parseObject(str, CalendarSwitch.class);
                    Long eventId = calendarSwitch.getEventId();
                    CalendarUtil calendarUtil = CalendarUtil.INSTANCE;
                    if (!calendarUtil.isEventExists(eventId)) {
                        WindVaneExtensionsKt.safeSuccess(this.$callback, CalendarBridge.this.switchWVResult(false));
                        return Unit.INSTANCE;
                    }
                    if (!calendarUtil.isEventExists(eventId) || calendarSwitch.getCalendarEndTime() == null || System.currentTimeMillis() <= calendarSwitch.getCalendarEndTime().longValue()) {
                        WindVaneExtensionsKt.safeSuccess(this.$callback, CalendarBridge.this.switchWVResult(true));
                        return Unit.INSTANCE;
                    }
                    calendarUtil.deleteEvents(eventId);
                    WindVaneExtensionsKt.safeSuccess(this.$callback, CalendarBridge.this.switchWVResult(false));
                    return Unit.INSTANCE;
                }
                WindVaneExtensionsKt.safeError$default(this.$callback, "invalid params!", null, null, 6, null);
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void getCalendarSwitch(String params, WVCallBackContext callback) {
        if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C223121(params, callback, null), 2, null);
        }
    }

    public final void setCalendarSwitch(String params, WVCallBackContext callback) {
        CalendarInfo calendarInfo = (CalendarInfo) JSON.parseObject(params, CalendarInfo.class);
        if (calendarInfo.isValid()) {
            if (callback != null) {
                WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C223141(calendarInfo, callback, null), 2, null);
            }
        } else if (callback != null) {
            WindVaneExtensionsKt.safeError$default(callback, "invalid params!", null, null, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.plugin.CalendarBridge$setCalendarSwitch$1 */
    /* JADX INFO: compiled from: CalendarBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.plugin.CalendarBridge$setCalendarSwitch$1", m86453f = "CalendarBridge.kt", m86454i = {}, m86455l = {110}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223141 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CalendarInfo $calendarInfo;
        final /* synthetic */ WVCallBackContext $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C223141(CalendarInfo calendarInfo, WVCallBackContext wVCallBackContext, Continuation<? super C223141> continuation) {
            super(2, continuation);
            this.$calendarInfo = calendarInfo;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CalendarBridge.this.new C223141(this.$calendarInfo, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!CalendarBridge.this.checkPermission()) {
                    CalendarBridge calendarBridge = CalendarBridge.this;
                    this.label = 1;
                    obj = calendarBridge.getCalendarPermission(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    CalendarBridge calendarBridge2 = CalendarBridge.this;
                    CalendarInfo calendarInfo = this.$calendarInfo;
                    Intrinsics.checkNotNullExpressionValue(calendarInfo, "$calendarInfo");
                    calendarBridge2.addScheduleToCalendar(calendarInfo, this.$callback);
                    return Unit.INSTANCE;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                CalendarBridge calendarBridge3 = CalendarBridge.this;
                CalendarInfo calendarInfo2 = this.$calendarInfo;
                Intrinsics.checkNotNullExpressionValue(calendarInfo2, "$calendarInfo");
                calendarBridge3.addScheduleToCalendar(calendarInfo2, this.$callback);
            } else {
                WindVaneExtensionsKt.safeError$default(this.$callback, "permission deny", null, null, 6, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void removeCalendar(String params, WVCallBackContext callback) {
        String bizId = getBizId(params);
        if (bizId == null || StringsKt__StringsJVMKt.isBlank(bizId)) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError$default(callback, "invalid params!", null, null, 6, null);
            }
        } else if (callback != null) {
            WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C223131(bizId, callback, null), 2, null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.home.plugin.CalendarBridge$removeCalendar$1 */
    /* JADX INFO: compiled from: CalendarBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.home.plugin.CalendarBridge$removeCalendar$1", m86453f = "CalendarBridge.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C223131 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $bizId;
        final /* synthetic */ WVCallBackContext $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C223131(String str, WVCallBackContext wVCallBackContext, Continuation<? super C223131> continuation) {
            super(2, continuation);
            this.$bizId = str;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return CalendarBridge.this.new C223131(this.$bizId, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C223131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception e) {
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (CalendarBridge.this.checkPermission()) {
                    CalendarBridge.this.deleteAllCalendarEvents(this.$bizId, this.$callback);
                    return Unit.INSTANCE;
                }
                CalendarBridge calendarBridge = CalendarBridge.this;
                this.label = 1;
                obj = calendarBridge.getCalendarPermission(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) obj).booleanValue()) {
                CalendarBridge.this.deleteAllCalendarEvents(this.$bizId, this.$callback);
            } else {
                WindVaneExtensionsKt.safeError$default(this.$callback, "permission deny", null, null, 6, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final Object getCalendarPermission(Continuation<? super Boolean> continuation) {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        PermissionState permissionState = RTPermissions.getPermissionState((Activity) context, new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"});
        if (permissionState == PermissionState.ALLOWED) {
            return Boxing.boxBoolean(true);
        }
        if (permissionState == PermissionState.DENY) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            showPermissionGuideDialog(context2, Resource.getString(R$string.calendar_guide_title), Resource.getString(com.tmall.campus.home.R$string.calendar_guide_content), Resource.getString(com.tmall.campus.home.R$string.calendar_permission_open), Resource.getString(com.tmall.campus.home.R$string.calendar_permission_cancel));
            return Boxing.boxBoolean(false);
        }
        final CompletableDeferred completableDeferredCompletableDeferred$default = CompletableDeferredKt.CompletableDeferred$default(null, 1, null);
        RTPermissions.requestCalendar(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.home.plugin.CalendarBridge.getCalendarPermission.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                completableDeferredCompletableDeferred$default.complete(Boolean.valueOf(z));
            }
        });
        return completableDeferredCompletableDeferred$default.await(continuation);
    }

    public final WVResult switchWVResult(boolean switchValue) {
        HashMap map = new HashMap();
        WVResult wVResult = new WVResult();
        map.put("switchValue", Boolean.valueOf(switchValue));
        wVResult.addData("data", new JSONObject((Map<?, ?>) map));
        return wVResult;
    }

    public final void showPermissionGuideDialog(final Context context, String title, String content, String positive, String negative) {
        DialogExtensionsKt.showAlertDialog$default(context, title, content, positive, negative, new Function0<Unit>() { // from class: com.tmall.campus.home.plugin.CalendarBridge.showPermissionGuideDialog.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                JumpPathUtils.openSettings(context);
            }
        }, null, 64, null);
    }

    public final String getBizId(String params) {
        String strOptString;
        if (params == null || StringsKt__StringsJVMKt.isBlank(params) || (strOptString = new JSONObject(params).optString("bizId")) == null || StringsKt__StringsJVMKt.isBlank(strOptString)) {
            return null;
        }
        return strOptString;
    }

    public final boolean checkPermission() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return RTPermissions.checkPermission(context, new String[]{"android.permission.WRITE_CALENDAR", "android.permission.READ_CALENDAR"});
    }

    public final void addScheduleToCalendar(CalendarInfo calendarInfo, WVCallBackContext callback) {
        try {
            KVPreferences kVPreferences = KVPreferences.INSTANCE;
            String str = (String) kVPreferences.get("calendar_switch" + calendarInfo.getBizId(), "");
            if (!StringsKt__StringsJVMKt.isBlank(str)) {
                CalendarSwitch calendarSwitch = (CalendarSwitch) JSON.parseObject(str, CalendarSwitch.class);
                CalendarUtil calendarUtil = CalendarUtil.INSTANCE;
                if (calendarUtil.isEventExists(calendarSwitch.getEventId())) {
                    calendarUtil.deleteEvents(calendarSwitch.getEventId());
                }
            }
            CalendarUtil calendarUtil2 = CalendarUtil.INSTANCE;
            Uri uriAddCalendar = calendarUtil2.addCalendar(calendarInfo);
            if (uriAddCalendar != null) {
                long id = ContentUris.parseId(uriAddCalendar);
                if (calendarUtil2.setReminder(id)) {
                    String bizId = calendarInfo.getBizId();
                    Intrinsics.checkNotNull(bizId);
                    Long lValueOf = Long.valueOf(id);
                    Long calendarEndTime = calendarInfo.getCalendarEndTime();
                    Intrinsics.checkNotNull(calendarEndTime);
                    kVPreferences.put("calendar_switch" + calendarInfo.getBizId(), JSON.toJSONString(new CalendarSwitch(bizId, lValueOf, calendarEndTime)));
                    Log.d("Calendar", "Calendar:Event created successfully with ID: " + id);
                    WindVaneExtensionsKt.safeSuccess(callback, new WVResult());
                    return;
                }
            }
            WindVaneExtensionsKt.safeError$default(callback, "Failed to create Calendar", null, null, 6, null);
        } catch (Exception e) {
            WindVaneExtensionsKt.safeError(callback, e.getMessage());
        }
    }

    public final void deleteAllCalendarEvents(String bizId, WVCallBackContext callback) {
        try {
            KVPreferences kVPreferences = KVPreferences.INSTANCE;
            String str = (String) kVPreferences.get("calendar_switch" + bizId, "");
            if (!StringsKt__StringsJVMKt.isBlank(str)) {
                CalendarSwitch calendarSwitch = (CalendarSwitch) JSON.parseObject(str, CalendarSwitch.class);
                CalendarUtil calendarUtil = CalendarUtil.INSTANCE;
                if (!calendarUtil.isEventExists(calendarSwitch.getEventId())) {
                    WindVaneExtensionsKt.safeSuccess(callback, new WVResult());
                    return;
                }
                calendarUtil.deleteEvents(calendarSwitch.getEventId());
                kVPreferences.remove("calendar_switch" + bizId);
            }
            WindVaneExtensionsKt.safeSuccess(callback, new WVResult());
        } catch (Exception e) {
            WindVaneExtensionsKt.safeError(callback, e.getMessage());
        }
    }
}
