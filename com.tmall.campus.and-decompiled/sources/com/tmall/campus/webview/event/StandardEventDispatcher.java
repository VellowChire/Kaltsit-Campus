package com.tmall.campus.webview.event;

import android.taobao.windvane.service.WVEventContext;
import android.taobao.windvane.service.WVEventListener;
import android.taobao.windvane.service.WVEventResult;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: StandardEventDispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J9\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0016\u0010\u000f\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00110\u0010\"\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0012J$\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0014\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00070\u0006J$\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00052\u0014\u0010\u0015\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00070\u0006J\u000e\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0005R(\u0010\u0003\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\b\u001a\u001c\u0012\u0004\u0012\u00020\u0005\u0012\u0012\u0012\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00070\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/webview/event/StandardEventDispatcher;", "Landroid/taobao/windvane/service/WVEventListener;", "()V", "eventMap", "Ljava/util/WeakHashMap;", "", "Lkotlin/Function1;", "", "onceEventMap", "onEvent", "Landroid/taobao/windvane/service/WVEventResult;", "id", "", AtomString.ATOM_EXT_context, "Landroid/taobao/windvane/service/WVEventContext;", "obj", "", "", "(ILandroid/taobao/windvane/service/WVEventContext;[Ljava/lang/Object;)Landroid/taobao/windvane/service/WVEventResult;", "registerEventListener", "event", "listener", "registerOnceEventListener", "sendWebCancelEvent", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class StandardEventDispatcher implements WVEventListener {

    @NotNull
    public static final StandardEventDispatcher INSTANCE = new StandardEventDispatcher();

    @NotNull
    public static final WeakHashMap<String, Function1<String, Unit>> eventMap = new WeakHashMap<>();

    @NotNull
    public static final WeakHashMap<String, Function1<String, Unit>> onceEventMap = new WeakHashMap<>();

    @Override // android.taobao.windvane.service.WVEventListener
    @Nullable
    public WVEventResult onEvent(int id, @Nullable WVEventContext context, @NotNull Object... obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        if (id != 3005) {
            return null;
        }
        Object obj2 = obj[0];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        JSONObject jSONObject = new JSONObject((String) obj2);
        String string = jSONObject.getString("event");
        String string2 = jSONObject.getString(RemoteMessageConst.MessageBody.PARAM);
        Function1<String, Unit> function1Remove = onceEventMap.remove(string);
        if (function1Remove != null) {
            function1Remove.invoke(string2);
        }
        Function1<String, Unit> function1 = eventMap.get(string);
        if (function1 == null) {
            return null;
        }
        function1.invoke(string2);
        return null;
    }

    public final void registerOnceEventListener(@NotNull String event, @NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        onceEventMap.put(event, listener);
    }

    public final void registerEventListener(@NotNull String event, @NotNull Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        eventMap.put(event, listener);
    }

    public final void sendWebCancelEvent(@NotNull String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Function1<String, Unit> function1Remove = eventMap.remove(event);
        if (function1Remove != null) {
            function1Remove.invoke(null);
        }
    }
}
