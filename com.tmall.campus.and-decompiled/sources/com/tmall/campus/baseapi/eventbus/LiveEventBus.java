package com.tmall.campus.baseapi.eventbus;

import android.os.Looper;
import androidx.annotation.MainThread;
import androidx.annotation.RestrictTo;
import androidx.collection.LruCache;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.ali.user.mobile.app.constant.UTConstant;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.tbabilitykit.TAKOpenUrlAbilityImpl;
import com.taobao.android.weex_framework.util.AtomString;
import com.varbto.utils.api.UtilConst;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LiveEventBus.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001:\t%&'()*+,-B\t\b\u0002¢\u0006\u0004\b#\u0010$J'\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u0006\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\u000bJ3\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0014J+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u00012\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0012\u0010\u0016Jk\u0010\u001c\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00180\u001b2\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00032\u001a\u0010\u0019\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\u00172\u001a\u0010\u001a\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJa\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00010\u00182\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00032\u0006\u0010\u000f\u001a\u00020\u000e2\u001a\u0010\u0019\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\u00172\u001a\u0010\u001a\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00010\u00182\u0006\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010!R(\u0010\u0019\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\"R(\u0010\u001a\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\"¨\u0006."}, m86443d2 = {"Lcom/tmall/campus/baseapi/eventbus/LiveEventBus;", "", "T", "Ljava/lang/Class;", "clazz", "Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$Bus;", DAttrConstant.VIEW_EVENT_FLAG, "(Ljava/lang/Class;)Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$Bus;", "", "eventKey", "Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveBus;", "(Ljava/lang/String;)Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveBus;", "", "value", "", AtomString.ATOM_EXT_sticky, TAKOpenUrlAbilityImpl.TYPE_OPEN_URL_METHOD_POST, "", "send", "(Ljava/lang/String;IZZ)V", "(Ljava/lang/String;ZZZ)V", "event", "(Ljava/lang/Object;ZZ)V", "Landroidx/collection/LruCache;", "Lcom/tmall/campus/baseapi/eventbus/EventLiveData;", "eventMap", "stickyEventMap", "Lkotlin/Pair;", "getLiveData", "(Ljava/lang/Class;Landroidx/collection/LruCache;Landroidx/collection/LruCache;)Lkotlin/Pair;", "createAndPutLiveData", "(Ljava/lang/Class;ZLandroidx/collection/LruCache;Landroidx/collection/LruCache;)Lcom/tmall/campus/baseapi/eventbus/EventLiveData;", "getSingleLiveData", "(Ljava/lang/Object;Z)Lcom/tmall/campus/baseapi/eventbus/EventLiveData;", "Landroidx/collection/LruCache;", "<init>", "()V", "Bus", "PrimitiveBooleanEvent", "PrimitiveBus", "PrimitiveCharEvent", "PrimitiveDoubleEvent", "PrimitiveFloatEvent", "PrimitiveIntEvent", "PrimitiveLongEvent", "PrimitiveStringEvent", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class LiveEventBus {

    @NotNull
    public static final LiveEventBus INSTANCE = new LiveEventBus();

    @NotNull
    public static final LruCache<Class<?>, EventLiveData<?>> eventMap = new LruCache<>(200);

    @NotNull
    public static final LruCache<Class<?>, EventLiveData<?>> stickyEventMap = new LruCache<>(200);

    public final Pair<EventLiveData<Object>, EventLiveData<Object>> getLiveData(Class<?> clazz, LruCache<Class<?>, EventLiveData<?>> eventMap2, LruCache<Class<?>, EventLiveData<?>> stickyEventMap2) {
        EventLiveData<?> eventLiveDataCreateAndPutLiveData = eventMap2.get(clazz);
        if (eventLiveDataCreateAndPutLiveData == null) {
            eventLiveDataCreateAndPutLiveData = createAndPutLiveData(clazz, false, eventMap2, stickyEventMap2);
        }
        Intrinsics.checkNotNull(eventLiveDataCreateAndPutLiveData, "null cannot be cast to non-null type com.tmall.campus.baseapi.eventbus.EventLiveData<kotlin.Any>");
        EventLiveData<?> eventLiveDataCreateAndPutLiveData2 = stickyEventMap2.get(clazz);
        if (eventLiveDataCreateAndPutLiveData2 == null) {
            eventLiveDataCreateAndPutLiveData2 = createAndPutLiveData(clazz, true, eventMap2, stickyEventMap2);
        }
        Intrinsics.checkNotNull(eventLiveDataCreateAndPutLiveData2, "null cannot be cast to non-null type com.tmall.campus.baseapi.eventbus.EventLiveData<kotlin.Any>");
        return TuplesKt.m86450to(eventLiveDataCreateAndPutLiveData, eventLiveDataCreateAndPutLiveData2);
    }

    public final EventLiveData<Object> createAndPutLiveData(Class<?> clazz, boolean sticky, LruCache<Class<?>, EventLiveData<?>> eventMap2, LruCache<Class<?>, EventLiveData<?>> stickyEventMap2) {
        EventLiveData<?> eventLiveData = new EventLiveData<>(sticky);
        if (sticky) {
            stickyEventMap2.put(clazz, eventLiveData);
        } else {
            eventMap2.put(clazz, eventLiveData);
        }
        return eventLiveData;
    }

    @NotNull
    /* JADX INFO: renamed from: on */
    public final <T> Bus<T> m78653on(@NotNull Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        return new Bus<>(clazz, eventMap, stickyEventMap);
    }

    @NotNull
    /* JADX INFO: renamed from: on */
    public final PrimitiveBus m78654on(@NotNull String eventKey) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        return new PrimitiveBus(eventKey, eventMap, stickyEventMap);
    }

    public static /* synthetic */ void send$default(LiveEventBus liveEventBus, String str, int i, boolean z, boolean z2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = true;
        }
        if ((i2 & 8) != 0) {
            z2 = false;
        }
        liveEventBus.send(str, i, z, z2);
    }

    @MainThread
    public final void send(@NotNull String eventKey, int value, boolean sticky, boolean post) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        send(new PrimitiveIntEvent(eventKey, false, value, 2, null), sticky, post);
    }

    public static /* synthetic */ void send$default(LiveEventBus liveEventBus, String str, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        liveEventBus.send(str, z, z2, z3);
    }

    @MainThread
    public final void send(@NotNull String eventKey, boolean value, boolean sticky, boolean post) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        send(new PrimitiveBooleanEvent(eventKey, false, value, 2, null), sticky, post);
    }

    public static /* synthetic */ void send$default(LiveEventBus liveEventBus, Object obj, boolean z, boolean z2, int i, Object obj2) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        liveEventBus.send(obj, z, z2);
    }

    @MainThread
    public final void send(@NotNull Object event, boolean sticky, boolean post) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            synchronized (this) {
                INSTANCE.getSingleLiveData(event, sticky).postValue(event);
                Unit unit = Unit.INSTANCE;
            }
        } else if (post) {
            getSingleLiveData(event, sticky).postValue(event);
        } else {
            getSingleLiveData(event, sticky).setValue(event);
        }
    }

    public final EventLiveData<Object> getSingleLiveData(Object event, boolean sticky) {
        Pair<EventLiveData<Object>, EventLiveData<Object>> liveData = getLiveData(event.getClass(), eventMap, stickyEventMap);
        return sticky ? liveData.component2() : liveData.component1();
    }

    /* JADX INFO: compiled from: LiveEventBus.kt */
    @Metadata(m86442d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BK\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u001a\u0010\u0005\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006\u0012\u001a\u0010\b\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006¢\u0006\u0002\u0010\tJ2\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\u0005\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\b\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m86443d2 = {"Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$Bus;", "T", "", "clazz", "Ljava/lang/Class;", "liveDataMap", "Landroidx/collection/LruCache;", "Lcom/tmall/campus/baseapi/eventbus/EventLiveData;", "stickyEventMap", "(Ljava/lang/Class;Landroidx/collection/LruCache;Landroidx/collection/LruCache;)V", "observe", "", "owner", "Landroidx/lifecycle/LifecycleOwner;", "ownerKey", "", "forever", "", "observer", "Landroidx/lifecycle/Observer;", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Bus<T> {

        @NotNull
        public final Class<T> clazz;

        @NotNull
        public final LruCache<Class<?>, EventLiveData<?>> liveDataMap;

        @NotNull
        public final LruCache<Class<?>, EventLiveData<?>> stickyEventMap;

        public Bus(@NotNull Class<T> clazz, @NotNull LruCache<Class<?>, EventLiveData<?>> liveDataMap, @NotNull LruCache<Class<?>, EventLiveData<?>> stickyEventMap) {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(liveDataMap, "liveDataMap");
            Intrinsics.checkNotNullParameter(stickyEventMap, "stickyEventMap");
            this.clazz = clazz;
            this.liveDataMap = liveDataMap;
            this.stickyEventMap = stickyEventMap;
        }

        public static /* synthetic */ void observe$default(Bus bus, LifecycleOwner lifecycleOwner, String str, boolean z, Observer observer, int i, Object obj) {
            if ((i & 2) != 0) {
                str = null;
            }
            if ((i & 4) != 0) {
                z = false;
            }
            bus.observe(lifecycleOwner, str, z, observer);
        }

        public final void observe(@NotNull LifecycleOwner owner, @Nullable String ownerKey, boolean forever, @NotNull Observer<T> observer) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(observer, "observer");
            Pair liveData = LiveEventBus.INSTANCE.getLiveData(this.clazz, this.liveDataMap, this.stickyEventMap);
            Intrinsics.checkNotNull(liveData, "null cannot be cast to non-null type kotlin.Pair<com.tmall.campus.baseapi.eventbus.EventLiveData<T of com.tmall.campus.baseapi.eventbus.LiveEventBus.Bus>, com.tmall.campus.baseapi.eventbus.EventLiveData<T of com.tmall.campus.baseapi.eventbus.LiveEventBus.Bus>>");
            EventLiveData eventLiveData = (EventLiveData) liveData.component1();
            EventLiveData eventLiveData2 = (EventLiveData) liveData.component2();
            if (ownerKey == null) {
                ownerKey = EventLiveData.INSTANCE.getKey(owner);
            }
            if (forever) {
                eventLiveData.observeForever(owner, ownerKey, observer);
                eventLiveData2.observeForever(owner, ownerKey, observer);
            } else {
                eventLiveData.observe(owner, ownerKey, observer);
                eventLiveData2.observe(owner, ownerKey, observer);
            }
        }
    }

    /* JADX INFO: compiled from: LiveEventBus.kt */
    @Metadata(m86442d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u001a\u0010\u0017\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u0014\u0012\u001a\u0010\u0019\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u0014¢\u0006\u0004\b\u001a\u0010\u001bJA\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0000\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\r\u0010\u000eJA\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\u000b\u001a\n\u0012\u0006\b\u0000\u0012\u00020\u000f0\tH\u0007¢\u0006\u0004\b\u0010\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00048\u0007¢\u0006\f\n\u0004\b\u0006\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R(\u0010\u0017\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R(\u0010\u0019\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0015\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018¨\u0006\u001c"}, m86443d2 = {"Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveBus;", "", "Landroidx/lifecycle/LifecycleOwner;", "owner", "", "ownerKey", "eventKey", "", "forever", "Landroidx/lifecycle/Observer;", "Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveIntEvent;", "observer", "", "observeInt", "(Landroidx/lifecycle/LifecycleOwner;Ljava/lang/String;Ljava/lang/String;ZLandroidx/lifecycle/Observer;)V", "Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveBooleanEvent;", "observeBoolean", "Ljava/lang/String;", "getEventKey", "()Ljava/lang/String;", "Landroidx/collection/LruCache;", "Ljava/lang/Class;", "Lcom/tmall/campus/baseapi/eventbus/EventLiveData;", "liveDataMap", "Landroidx/collection/LruCache;", "stickyEventMap", "<init>", "(Ljava/lang/String;Landroidx/collection/LruCache;Landroidx/collection/LruCache;)V", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class PrimitiveBus {

        @NotNull
        public final String eventKey;

        @NotNull
        public final LruCache<Class<?>, EventLiveData<?>> liveDataMap;

        @NotNull
        public final LruCache<Class<?>, EventLiveData<?>> stickyEventMap;

        public PrimitiveBus(@NotNull String eventKey, @NotNull LruCache<Class<?>, EventLiveData<?>> liveDataMap, @NotNull LruCache<Class<?>, EventLiveData<?>> stickyEventMap) {
            Intrinsics.checkNotNullParameter(eventKey, "eventKey");
            Intrinsics.checkNotNullParameter(liveDataMap, "liveDataMap");
            Intrinsics.checkNotNullParameter(stickyEventMap, "stickyEventMap");
            this.eventKey = eventKey;
            this.liveDataMap = liveDataMap;
            this.stickyEventMap = stickyEventMap;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        @NotNull
        public final String getEventKey() {
            return this.eventKey;
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public final void observeInt(@NotNull LifecycleOwner owner, @Nullable String ownerKey, @NotNull String eventKey, boolean forever, @NotNull Observer<? super PrimitiveIntEvent> observer) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(eventKey, "eventKey");
            Intrinsics.checkNotNullParameter(observer, "observer");
            Pair liveData = LiveEventBus.INSTANCE.getLiveData(PrimitiveIntEvent.class, this.liveDataMap, this.stickyEventMap);
            Intrinsics.checkNotNull(liveData, "null cannot be cast to non-null type kotlin.Pair<com.tmall.campus.baseapi.eventbus.EventLiveData<com.tmall.campus.baseapi.eventbus.LiveEventBus.PrimitiveIntEvent>, com.tmall.campus.baseapi.eventbus.EventLiveData<com.tmall.campus.baseapi.eventbus.LiveEventBus.PrimitiveIntEvent>>");
            EventLiveData eventLiveData = (EventLiveData) liveData.component1();
            EventLiveData eventLiveData2 = (EventLiveData) liveData.component2();
            StringBuilder sb = new StringBuilder();
            if (ownerKey == null) {
                ownerKey = EventLiveData.INSTANCE.getKey(owner);
            }
            sb.append(ownerKey);
            sb.append('_');
            sb.append(eventKey);
            String string = sb.toString();
            if (forever) {
                eventLiveData.observeForever(owner, string, observer);
                eventLiveData2.observeForever(owner, string, observer);
            } else {
                eventLiveData.observe(owner, string, observer);
                eventLiveData2.observe(owner, string, observer);
            }
        }

        @RestrictTo({RestrictTo.Scope.LIBRARY})
        public final void observeBoolean(@NotNull LifecycleOwner owner, @Nullable String ownerKey, @NotNull String eventKey, boolean forever, @NotNull Observer<? super PrimitiveBooleanEvent> observer) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(eventKey, "eventKey");
            Intrinsics.checkNotNullParameter(observer, "observer");
            Pair liveData = LiveEventBus.INSTANCE.getLiveData(PrimitiveBooleanEvent.class, this.liveDataMap, this.stickyEventMap);
            Intrinsics.checkNotNull(liveData, "null cannot be cast to non-null type kotlin.Pair<com.tmall.campus.baseapi.eventbus.EventLiveData<com.tmall.campus.baseapi.eventbus.LiveEventBus.PrimitiveBooleanEvent>, com.tmall.campus.baseapi.eventbus.EventLiveData<com.tmall.campus.baseapi.eventbus.LiveEventBus.PrimitiveBooleanEvent>>");
            EventLiveData eventLiveData = (EventLiveData) liveData.component1();
            EventLiveData eventLiveData2 = (EventLiveData) liveData.component2();
            StringBuilder sb = new StringBuilder();
            if (ownerKey == null) {
                ownerKey = EventLiveData.INSTANCE.getKey(owner);
            }
            sb.append(ownerKey);
            sb.append('_');
            sb.append(eventKey);
            String string = sb.toString();
            if (forever) {
                eventLiveData.observeForever(owner, string, observer);
                eventLiveData2.observeForever(owner, string, observer);
            } else {
                eventLiveData.observe(owner, string, observer);
                eventLiveData2.observe(owner, string, observer);
            }
        }
    }

    /* JADX INFO: compiled from: LiveEventBus.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveStringEvent;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "eventKey", "Ljava/lang/String;", "getEventKey", AtomString.ATOM_EXT_sticky, "Z", "getSticky", "()Z", "stringValue", "getStringValue", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final /* data */ class PrimitiveStringEvent {

        @NotNull
        public final String eventKey;
        public final boolean sticky;

        @NotNull
        public final String stringValue;

        public PrimitiveStringEvent() {
            this(null, false, null, 7, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimitiveStringEvent)) {
                return false;
            }
            PrimitiveStringEvent primitiveStringEvent = (PrimitiveStringEvent) other;
            return Intrinsics.areEqual(this.eventKey, primitiveStringEvent.eventKey) && this.sticky == primitiveStringEvent.sticky && Intrinsics.areEqual(this.stringValue, primitiveStringEvent.stringValue);
        }

        public int hashCode() {
            return (((this.eventKey.hashCode() * 31) + Boolean.hashCode(this.sticky)) * 31) + this.stringValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimitiveStringEvent(eventKey=" + this.eventKey + ", sticky=" + this.sticky + ", stringValue=" + this.stringValue + DinamicTokenizer.TokenRPR;
        }

        public PrimitiveStringEvent(@NotNull String eventKey, boolean z, @NotNull String stringValue) {
            Intrinsics.checkNotNullParameter(eventKey, "eventKey");
            Intrinsics.checkNotNullParameter(stringValue, "stringValue");
            this.eventKey = eventKey;
            this.sticky = z;
            this.stringValue = stringValue;
        }

        public /* synthetic */ PrimitiveStringEvent(String str, boolean z, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? "" : str2);
        }

        @NotNull
        public final String getEventKey() {
            return this.eventKey;
        }

        @NotNull
        public final String getStringValue() {
            return this.stringValue;
        }
    }

    /* JADX INFO: compiled from: LiveEventBus.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveIntEvent;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "eventKey", "Ljava/lang/String;", "getEventKey", AtomString.ATOM_EXT_sticky, "Z", "getSticky", "()Z", "intValue", "I", "getIntValue", "<init>", "(Ljava/lang/String;ZI)V", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final /* data */ class PrimitiveIntEvent {

        @NotNull
        public final String eventKey;
        public final int intValue;
        public final boolean sticky;

        public PrimitiveIntEvent() {
            this(null, false, 0, 7, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimitiveIntEvent)) {
                return false;
            }
            PrimitiveIntEvent primitiveIntEvent = (PrimitiveIntEvent) other;
            return Intrinsics.areEqual(this.eventKey, primitiveIntEvent.eventKey) && this.sticky == primitiveIntEvent.sticky && this.intValue == primitiveIntEvent.intValue;
        }

        public int hashCode() {
            return (((this.eventKey.hashCode() * 31) + Boolean.hashCode(this.sticky)) * 31) + Integer.hashCode(this.intValue);
        }

        @NotNull
        public String toString() {
            return "PrimitiveIntEvent(eventKey=" + this.eventKey + ", sticky=" + this.sticky + ", intValue=" + this.intValue + DinamicTokenizer.TokenRPR;
        }

        public PrimitiveIntEvent(@NotNull String eventKey, boolean z, int i) {
            Intrinsics.checkNotNullParameter(eventKey, "eventKey");
            this.eventKey = eventKey;
            this.sticky = z;
            this.intValue = i;
        }

        public /* synthetic */ PrimitiveIntEvent(String str, boolean z, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? false : z, (i2 & 4) != 0 ? 0 : i);
        }

        @NotNull
        public final String getEventKey() {
            return this.eventKey;
        }

        public final int getIntValue() {
            return this.intValue;
        }
    }

    /* JADX INFO: compiled from: LiveEventBus.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveLongEvent;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "eventKey", "Ljava/lang/String;", "getEventKey", AtomString.ATOM_EXT_sticky, "Z", "getSticky", "()Z", "", "longValue", "J", "getLongValue", "()J", "<init>", "(Ljava/lang/String;ZJ)V", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final /* data */ class PrimitiveLongEvent {

        @NotNull
        public final String eventKey;
        public final long longValue;
        public final boolean sticky;

        public PrimitiveLongEvent() {
            this(null, false, 0L, 7, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimitiveLongEvent)) {
                return false;
            }
            PrimitiveLongEvent primitiveLongEvent = (PrimitiveLongEvent) other;
            return Intrinsics.areEqual(this.eventKey, primitiveLongEvent.eventKey) && this.sticky == primitiveLongEvent.sticky && this.longValue == primitiveLongEvent.longValue;
        }

        public int hashCode() {
            return (((this.eventKey.hashCode() * 31) + Boolean.hashCode(this.sticky)) * 31) + Long.hashCode(this.longValue);
        }

        @NotNull
        public String toString() {
            return "PrimitiveLongEvent(eventKey=" + this.eventKey + ", sticky=" + this.sticky + ", longValue=" + this.longValue + DinamicTokenizer.TokenRPR;
        }

        public PrimitiveLongEvent(@NotNull String eventKey, boolean z, long j) {
            Intrinsics.checkNotNullParameter(eventKey, "eventKey");
            this.eventKey = eventKey;
            this.sticky = z;
            this.longValue = j;
        }

        public /* synthetic */ PrimitiveLongEvent(String str, boolean z, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? 0L : j);
        }

        @NotNull
        public final String getEventKey() {
            return this.eventKey;
        }

        public final long getLongValue() {
            return this.longValue;
        }
    }

    /* JADX INFO: compiled from: LiveEventBus.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveFloatEvent;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "eventKey", "Ljava/lang/String;", "getEventKey", AtomString.ATOM_EXT_sticky, "Z", "getSticky", "()Z", "", "floatValue", UTConstant.Args.UT_SUCCESS_F, "getFloatValue", "()F", "<init>", "(Ljava/lang/String;ZF)V", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final /* data */ class PrimitiveFloatEvent {

        @NotNull
        public final String eventKey;
        public final float floatValue;
        public final boolean sticky;

        public PrimitiveFloatEvent() {
            this(null, false, 0.0f, 7, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimitiveFloatEvent)) {
                return false;
            }
            PrimitiveFloatEvent primitiveFloatEvent = (PrimitiveFloatEvent) other;
            return Intrinsics.areEqual(this.eventKey, primitiveFloatEvent.eventKey) && this.sticky == primitiveFloatEvent.sticky && Float.compare(this.floatValue, primitiveFloatEvent.floatValue) == 0;
        }

        public int hashCode() {
            return (((this.eventKey.hashCode() * 31) + Boolean.hashCode(this.sticky)) * 31) + Float.hashCode(this.floatValue);
        }

        @NotNull
        public String toString() {
            return "PrimitiveFloatEvent(eventKey=" + this.eventKey + ", sticky=" + this.sticky + ", floatValue=" + this.floatValue + DinamicTokenizer.TokenRPR;
        }

        public PrimitiveFloatEvent(@NotNull String eventKey, boolean z, float f) {
            Intrinsics.checkNotNullParameter(eventKey, "eventKey");
            this.eventKey = eventKey;
            this.sticky = z;
            this.floatValue = f;
        }

        public /* synthetic */ PrimitiveFloatEvent(String str, boolean z, float f, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? 0.0f : f);
        }

        @NotNull
        public final String getEventKey() {
            return this.eventKey;
        }

        public final float getFloatValue() {
            return this.floatValue;
        }
    }

    /* JADX INFO: compiled from: LiveEventBus.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveDoubleEvent;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "eventKey", "Ljava/lang/String;", "getEventKey", AtomString.ATOM_EXT_sticky, "Z", "getSticky", "()Z", "", "doubleValue", "D", "getDoubleValue", "()D", "<init>", "(Ljava/lang/String;ZD)V", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final /* data */ class PrimitiveDoubleEvent {
        public final double doubleValue;

        @NotNull
        public final String eventKey;
        public final boolean sticky;

        public PrimitiveDoubleEvent() {
            this(null, false, 0.0d, 7, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimitiveDoubleEvent)) {
                return false;
            }
            PrimitiveDoubleEvent primitiveDoubleEvent = (PrimitiveDoubleEvent) other;
            return Intrinsics.areEqual(this.eventKey, primitiveDoubleEvent.eventKey) && this.sticky == primitiveDoubleEvent.sticky && Double.compare(this.doubleValue, primitiveDoubleEvent.doubleValue) == 0;
        }

        public int hashCode() {
            return (((this.eventKey.hashCode() * 31) + Boolean.hashCode(this.sticky)) * 31) + Double.hashCode(this.doubleValue);
        }

        @NotNull
        public String toString() {
            return "PrimitiveDoubleEvent(eventKey=" + this.eventKey + ", sticky=" + this.sticky + ", doubleValue=" + this.doubleValue + DinamicTokenizer.TokenRPR;
        }

        public PrimitiveDoubleEvent(@NotNull String eventKey, boolean z, double d) {
            Intrinsics.checkNotNullParameter(eventKey, "eventKey");
            this.eventKey = eventKey;
            this.sticky = z;
            this.doubleValue = d;
        }

        public /* synthetic */ PrimitiveDoubleEvent(String str, boolean z, double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? 0.0d : d);
        }

        @NotNull
        public final String getEventKey() {
            return this.eventKey;
        }

        public final double getDoubleValue() {
            return this.doubleValue;
        }
    }

    /* JADX INFO: compiled from: LiveEventBus.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0013\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0013\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveBooleanEvent;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "eventKey", "Ljava/lang/String;", "getEventKey", AtomString.ATOM_EXT_sticky, "Z", "getSticky", "()Z", "booleanValue", "getBooleanValue", "<init>", "(Ljava/lang/String;ZZ)V", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final /* data */ class PrimitiveBooleanEvent {
        public final boolean booleanValue;

        @NotNull
        public final String eventKey;
        public final boolean sticky;

        public PrimitiveBooleanEvent() {
            this(null, false, false, 7, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimitiveBooleanEvent)) {
                return false;
            }
            PrimitiveBooleanEvent primitiveBooleanEvent = (PrimitiveBooleanEvent) other;
            return Intrinsics.areEqual(this.eventKey, primitiveBooleanEvent.eventKey) && this.sticky == primitiveBooleanEvent.sticky && this.booleanValue == primitiveBooleanEvent.booleanValue;
        }

        public int hashCode() {
            return (((this.eventKey.hashCode() * 31) + Boolean.hashCode(this.sticky)) * 31) + Boolean.hashCode(this.booleanValue);
        }

        @NotNull
        public String toString() {
            return "PrimitiveBooleanEvent(eventKey=" + this.eventKey + ", sticky=" + this.sticky + ", booleanValue=" + this.booleanValue + DinamicTokenizer.TokenRPR;
        }

        public PrimitiveBooleanEvent(@NotNull String eventKey, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(eventKey, "eventKey");
            this.eventKey = eventKey;
            this.sticky = z;
            this.booleanValue = z2;
        }

        public /* synthetic */ PrimitiveBooleanEvent(String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
        }

        @NotNull
        public final String getEventKey() {
            return this.eventKey;
        }

        public final boolean getBooleanValue() {
            return this.booleanValue;
        }
    }

    /* JADX INFO: compiled from: LiveEventBus.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\f\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000f\u001a\u00020\t\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u000f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/baseapi/eventbus/LiveEventBus$PrimitiveCharEvent;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "eventKey", "Ljava/lang/String;", "getEventKey", AtomString.ATOM_EXT_sticky, "Z", "getSticky", "()Z", "", "charValue", UtilConst.CRASH_CAT_C, "getCharValue", "()C", "<init>", "(Ljava/lang/String;ZC)V", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static final /* data */ class PrimitiveCharEvent {
        public final char charValue;

        @NotNull
        public final String eventKey;
        public final boolean sticky;

        public PrimitiveCharEvent() {
            this(null, false, (char) 0, 7, null);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimitiveCharEvent)) {
                return false;
            }
            PrimitiveCharEvent primitiveCharEvent = (PrimitiveCharEvent) other;
            return Intrinsics.areEqual(this.eventKey, primitiveCharEvent.eventKey) && this.sticky == primitiveCharEvent.sticky && this.charValue == primitiveCharEvent.charValue;
        }

        public int hashCode() {
            return (((this.eventKey.hashCode() * 31) + Boolean.hashCode(this.sticky)) * 31) + Character.hashCode(this.charValue);
        }

        @NotNull
        public String toString() {
            return "PrimitiveCharEvent(eventKey=" + this.eventKey + ", sticky=" + this.sticky + ", charValue=" + this.charValue + DinamicTokenizer.TokenRPR;
        }

        public PrimitiveCharEvent(@NotNull String eventKey, boolean z, char c) {
            Intrinsics.checkNotNullParameter(eventKey, "eventKey");
            this.eventKey = eventKey;
            this.sticky = z;
            this.charValue = c;
        }

        public /* synthetic */ PrimitiveCharEvent(String str, boolean z, char c, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? ' ' : c);
        }

        @NotNull
        public final String getEventKey() {
            return this.eventKey;
        }

        public final char getCharValue() {
            return this.charValue;
        }
    }
}
