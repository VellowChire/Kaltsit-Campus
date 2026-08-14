package com.tmall.campus.baseapi.eventbus;

import android.os.SystemClock;
import androidx.annotation.MainThread;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.taobao.android.abilitykit.ability.EngineStorageAbility;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: EventLiveData.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 ;*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003;<=B\u0011\u0012\b\b\u0002\u0010#\u001a\u00020\"¢\u0006\u0004\b9\u0010:J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\n\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\tH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u000eJ\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0015\u0010\u0006J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u0006J1\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u000e\u0010\n\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\tH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\n\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00042\u000e\u0010\n\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\tH\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ7\u0010\u001c\u001a\u00020\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u000e\u0010\n\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\tH\u0007¢\u0006\u0004\b\u001c\u0010\u001aJ\u001f\u0010\u000b\u001a\u00020\u00042\u000e\u0010\n\u001a\n\u0012\u0006\b\u0000\u0012\u00028\u00000\tH\u0016¢\u0006\u0004\b\u000b\u0010\u001dJ\u0011\u0010\u001e\u001a\u00020\u0017*\u00020\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010'\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0006\u0012\u0004\u0018\u00010&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R&\u0010)\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010(R \u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020*0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010(R\"\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\"0%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010(R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R0\u00102\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u000700j\b\u0012\u0004\u0012\u00020\u0007`10%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010(R(\u00104\u001a\u0004\u0018\u00010\"2\b\u00103\u001a\u0004\u0018\u00010\"8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0016\u00108\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010$¨\u0006>"}, m86443d2 = {"Lcom/tmall/campus/baseapi/eventbus/EventLiveData;", "T", "Landroidx/lifecycle/MutableLiveData;", "value", "", "setValueForAll", "(Ljava/lang/Object;)V", "Lcom/tmall/campus/baseapi/eventbus/EventLiveData$KeyWrapper;", "keyWrapper", "Landroidx/lifecycle/Observer;", "observer", "removeObserver", "(Lcom/tmall/campus/baseapi/eventbus/EventLiveData$KeyWrapper;Landroidx/lifecycle/Observer;)V", "onObserve", "(Lcom/tmall/campus/baseapi/eventbus/EventLiveData$KeyWrapper;)V", "", "key", "getObserverWrapper", "(Ljava/lang/String;Landroidx/lifecycle/Observer;)Landroidx/lifecycle/Observer;", "onClear", EngineStorageAbility.API_REMOVE, "postValue", "setValue", "Landroidx/lifecycle/LifecycleOwner;", "owner", "observe", "(Landroidx/lifecycle/LifecycleOwner;Ljava/lang/String;Landroidx/lifecycle/Observer;)V", "(Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V", "observeForever", "(Landroidx/lifecycle/Observer;)V", "get", "(Landroidx/lifecycle/LifecycleOwner;)Landroidx/lifecycle/LifecycleOwner;", AtomString.ATOM_toString, "()Ljava/lang/String;", "", AtomString.ATOM_EXT_sticky, "Z", "Landroidx/collection/ArrayMap;", "", "tempValueMap", "Landroidx/collection/ArrayMap;", "foreverObserverMap", "", "callMap", "isObservedMap", "Ljava/util/concurrent/atomic/AtomicInteger;", "callCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "keyMap", "<set-?>", "lastIsCall", "Ljava/lang/Boolean;", "getLastIsCall", "()Ljava/lang/Boolean;", "invokePostValueFromCall", "<init>", "(Z)V", "Companion", "KeyWrapper", "OnDestroyLifecycleObserver", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nEventLiveData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLiveData.kt\ncom/tmall/campus/baseapi/eventbus/EventLiveData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,349:1\n1864#2,3:350\n1864#2,3:353\n1864#2,3:356\n*S KotlinDebug\n*F\n+ 1 EventLiveData.kt\ncom/tmall/campus/baseapi/eventbus/EventLiveData\n*L\n282#1:350,3\n303#1:353,3\n322#1:356,3\n*E\n"})
public final class EventLiveData<T> extends MutableLiveData<T> {

    @NotNull
    public final AtomicInteger callCount;

    @NotNull
    public final ArrayMap<String, Integer> callMap;

    @NotNull
    public final ArrayMap<KeyWrapper, Observer<T>> foreverObserverMap;
    public volatile boolean invokePostValueFromCall;

    @NotNull
    public ArrayMap<String, Boolean> isObservedMap;

    @NotNull
    public final ArrayMap<String, ArrayList<KeyWrapper>> keyMap;

    @Nullable
    public Boolean lastIsCall;
    public final boolean sticky;

    @NotNull
    public final ArrayMap<String, Object> tempValueMap;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Object UNSET = new Object();

    @NotNull
    public static final Object NULL = new Object();

    @NotNull
    public static final Object CALL = new Object();

    public EventLiveData() {
        this(false, 1, null);
    }

    public EventLiveData(boolean z) {
        this.sticky = z;
        this.tempValueMap = new ArrayMap<>(2);
        this.foreverObserverMap = new ArrayMap<>(2);
        this.callMap = new ArrayMap<>(2);
        this.isObservedMap = new ArrayMap<>(2);
        this.callCount = new AtomicInteger(0);
        this.keyMap = new ArrayMap<>(2);
    }

    public /* synthetic */ EventLiveData(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z);
    }

    /* JADX INFO: compiled from: EventLiveData.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\b\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/baseapi/eventbus/EventLiveData$Companion;", "", "()V", "CALL", "NULL", "TAG", "", "UNSET", "getKey", "owner", "Landroidx/lifecycle/LifecycleOwner;", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @JvmStatic
        @NotNull
        public final String getKey(@Nullable LifecycleOwner owner) {
            if (owner != null) {
                String qualifiedName = Reflection.getOrCreateKotlinClass(owner.getClass()).getQualifiedName();
                return qualifiedName == null ? owner.getClass().getName() : qualifiedName;
            }
            return String.valueOf(SystemClock.currentThreadTimeMillis());
        }
    }

    @Nullable
    public final Boolean getLastIsCall() {
        return this.lastIsCall;
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public void postValue(@Nullable T value) {
        this.invokePostValueFromCall = false;
        super.postValue(value);
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public void setValue(@Nullable T value) {
        this.lastIsCall = Boolean.valueOf(this.invokePostValueFromCall);
        this.invokePostValueFromCall = false;
        setValueForAll(value);
        super.setValue(value);
    }

    public final void setValueForAll(T value) {
        for (Map.Entry<String, Object> entry : this.tempValueMap.entrySet()) {
            if (Intrinsics.areEqual(this.isObservedMap.getOrDefault(entry.getKey(), Boolean.FALSE), Boolean.TRUE) || this.sticky) {
                entry.setValue(value == null ? NULL : value);
            }
        }
    }

    @MainThread
    public final void observe(@NotNull LifecycleOwner owner, @NotNull String key, @NotNull Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(observer, "observer");
        onObserve(new KeyWrapper(key, owner, observer));
        super.observe(get(owner), getObserverWrapper(key, observer));
    }

    @Override // androidx.lifecycle.LiveData
    public void observe(@NotNull LifecycleOwner owner, @NotNull Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        observe(owner, INSTANCE.getKey(owner), observer);
    }

    /* JADX INFO: renamed from: com.tmall.campus.baseapi.eventbus.EventLiveData$observe$1 */
    /* JADX INFO: compiled from: EventLiveData.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m86443d2 = {"<anonymous>", "", "T", AdvanceSetting.NETWORK_TYPE, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Object;)V"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 176)
    @SourceDebugExtension({"SMAP\nEventLiveData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLiveData.kt\ncom/tmall/campus/baseapi/eventbus/EventLiveData$observe$1\n*L\n1#1,349:1\n*E\n"})
    public final class C214281<T> implements Observer {
        public final /* synthetic */ Function1<T, Unit> $block;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(T t) {
            this.$block.invoke(t);
        }
    }

    @Override // androidx.lifecycle.LiveData
    @MainThread
    public void observeForever(@NotNull Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        observeForever(null, observer.toString(), observer);
    }

    @MainThread
    public final void observeForever(@Nullable LifecycleOwner owner, @Nullable String key, @NotNull Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (key == null) {
            key = INSTANCE.getKey(owner);
        }
        KeyWrapper keyWrapper = new KeyWrapper(key, owner, observer);
        onObserve(keyWrapper);
        Observer<T> observerWrapper = getObserverWrapper(key, observer);
        this.foreverObserverMap.put(keyWrapper, observerWrapper);
        super.observeForever(observerWrapper);
    }

    /* JADX INFO: renamed from: com.tmall.campus.baseapi.eventbus.EventLiveData$observeForever$2 */
    /* JADX INFO: compiled from: EventLiveData.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m86443d2 = {"<anonymous>", "", "T", AdvanceSetting.NETWORK_TYPE, "kotlin.jvm.PlatformType", "onChanged", "(Ljava/lang/Object;)V"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 176)
    @SourceDebugExtension({"SMAP\nEventLiveData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventLiveData.kt\ncom/tmall/campus/baseapi/eventbus/EventLiveData$observeForever$2\n*L\n1#1,349:1\n*E\n"})
    public final class C214292<T> implements Observer {
        public final /* synthetic */ Function1<T, Unit> $block;
        public final /* synthetic */ EventLiveData<T> this$0;

        @Override // androidx.lifecycle.Observer
        public final void onChanged(T t) {
            if (!Intrinsics.areEqual(this.this$0.getLastIsCall(), Boolean.FALSE)) {
                throw new IllegalArgumentException("observeNonNull unSupport observe Call, use observe".toString());
            }
            this.$block.invoke(t);
        }
    }

    public final void removeObserver(KeyWrapper keyWrapper, Observer<? super T> observer) {
        super.removeObserver(observer);
        remove(keyWrapper);
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObserver(@NotNull Observer<? super T> observer) {
        T next;
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.removeObserver(observer);
        Set<KeyWrapper> setKeySet = this.foreverObserverMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = (T) null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((KeyWrapper) next).getObserver(), observer)) {
                    break;
                }
            }
        }
        KeyWrapper keyWrapper = next;
        if (keyWrapper != null) {
            this.foreverObserverMap.remove(keyWrapper);
        }
    }

    @NotNull
    public final LifecycleOwner get(@NotNull LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "<this>");
        if (lifecycleOwner instanceof Fragment) {
            Fragment fragment = (Fragment) lifecycleOwner;
            if (fragment.getView() != null) {
                lifecycleOwner = fragment.getViewLifecycleOwner();
            }
        }
        Intrinsics.checkNotNull(lifecycleOwner);
        return lifecycleOwner;
    }

    public final void onObserve(KeyWrapper keyWrapper) {
        Object value;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        String key = keyWrapper.getKey();
        LifecycleOwner lifecycleOwner2 = keyWrapper.getLifecycleOwner();
        if (this.keyMap.get(key) == null) {
            this.keyMap.put(key, new ArrayList<>(4));
        }
        ArrayList<KeyWrapper> arrayList = this.keyMap.get(key);
        if (arrayList != null) {
            arrayList.add(keyWrapper);
        }
        if (lifecycleOwner2 != null && (lifecycleOwner = get(lifecycleOwner2)) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new OnDestroyLifecycleObserver(keyWrapper, this));
        }
        ArrayMap<String, Boolean> arrayMap = this.isObservedMap;
        Boolean bool = Boolean.TRUE;
        arrayMap.put(key, bool);
        if (this.tempValueMap.get(key) == null) {
            ArrayMap<String, Object> arrayMap2 = this.tempValueMap;
            if (!this.sticky || getValue() == null) {
                value = UNSET;
            } else {
                value = getValue();
            }
            arrayMap2.put(key, value);
        }
        if (Intrinsics.areEqual(this.lastIsCall, Boolean.FALSE) && this.sticky && getValue() == null) {
            this.tempValueMap.put(key, NULL);
        }
        if (Intrinsics.areEqual(this.lastIsCall, bool) && this.callCount.get() > 0 && this.sticky) {
            Integer orDefault = this.callMap.getOrDefault(key, 0);
            Intrinsics.checkNotNullExpressionValue(orDefault, "getOrDefault(...)");
            if (orDefault.intValue() < this.callCount.get()) {
                this.tempValueMap.put(key, CALL);
            }
        }
    }

    public final Observer<T> getObserverWrapper(final String key, final Observer<? super T> observer) {
        return new Observer() { // from class: com.tmall.campus.baseapi.eventbus.EventLiveData$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                EventLiveData.getObserverWrapper$lambda$3(this.f$0, key, observer, obj);
            }
        };
    }

    public static final void getObserverWrapper$lambda$3(EventLiveData this$0, String key, Observer observer, Object obj) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(key, "$key");
        Intrinsics.checkNotNullParameter(observer, "$observer");
        Object obj2 = this$0.tempValueMap.get(key);
        Object obj3 = UNSET;
        if (obj2 == obj3) {
            return;
        }
        observer.onChanged(this$0.getValue());
        if (this$0.tempValueMap.get(key) == CALL) {
            this$0.callMap.put(key, Integer.valueOf(this$0.callCount.get()));
        }
        this$0.tempValueMap.put(key, obj3);
    }

    public final void onClear(KeyWrapper keyWrapper) {
        Observer<T> observer = this.foreverObserverMap.get(keyWrapper);
        if (observer != null) {
            removeObserver(keyWrapper, observer);
        } else {
            remove(keyWrapper);
        }
    }

    /* JADX INFO: compiled from: EventLiveData.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/baseapi/eventbus/EventLiveData$OnDestroyLifecycleObserver;", "T", "Landroidx/lifecycle/LifecycleObserver;", "keyWrapper", "Lcom/tmall/campus/baseapi/eventbus/EventLiveData$KeyWrapper;", "livaData", "Lcom/tmall/campus/baseapi/eventbus/EventLiveData;", "(Lcom/tmall/campus/baseapi/eventbus/EventLiveData$KeyWrapper;Lcom/tmall/campus/baseapi/eventbus/EventLiveData;)V", "onDestroyView", "", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class OnDestroyLifecycleObserver<T> implements LifecycleObserver {

        @NotNull
        public final KeyWrapper keyWrapper;

        @NotNull
        public final EventLiveData<T> livaData;

        public OnDestroyLifecycleObserver(@NotNull KeyWrapper keyWrapper, @NotNull EventLiveData<T> livaData) {
            Intrinsics.checkNotNullParameter(keyWrapper, "keyWrapper");
            Intrinsics.checkNotNullParameter(livaData, "livaData");
            this.keyWrapper = keyWrapper;
            this.livaData = livaData;
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public final void onDestroyView() {
            this.livaData.onClear(this.keyWrapper);
        }
    }

    /* JADX INFO: compiled from: EventLiveData.kt */
    @Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/baseapi/eventbus/EventLiveData$KeyWrapper;", "", "", AtomString.ATOM_toString, "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "key", "Ljava/lang/String;", "getKey", "Landroidx/lifecycle/LifecycleOwner;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "getLifecycleOwner", "()Landroidx/lifecycle/LifecycleOwner;", "Landroidx/lifecycle/Observer;", "observer", "Landroidx/lifecycle/Observer;", "getObserver", "()Landroidx/lifecycle/Observer;", "<init>", "(Ljava/lang/String;Landroidx/lifecycle/LifecycleOwner;Landroidx/lifecycle/Observer;)V", "campus_baseapi_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final /* data */ class KeyWrapper {

        @NotNull
        public final String key;

        @Nullable
        public final LifecycleOwner lifecycleOwner;

        @Nullable
        public final Observer<?> observer;

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KeyWrapper)) {
                return false;
            }
            KeyWrapper keyWrapper = (KeyWrapper) other;
            return Intrinsics.areEqual(this.key, keyWrapper.key) && Intrinsics.areEqual(this.lifecycleOwner, keyWrapper.lifecycleOwner) && Intrinsics.areEqual(this.observer, keyWrapper.observer);
        }

        public int hashCode() {
            int iHashCode = this.key.hashCode() * 31;
            LifecycleOwner lifecycleOwner = this.lifecycleOwner;
            int iHashCode2 = (iHashCode + (lifecycleOwner == null ? 0 : lifecycleOwner.hashCode())) * 31;
            Observer<?> observer = this.observer;
            return iHashCode2 + (observer != null ? observer.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "KeyWrapper(key=" + this.key + ", lifecycleOwner=" + this.lifecycleOwner + ", observer=" + this.observer + DinamicTokenizer.TokenRPR;
        }

        public KeyWrapper(@NotNull String key, @Nullable LifecycleOwner lifecycleOwner, @Nullable Observer<?> observer) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.key = key;
            this.lifecycleOwner = lifecycleOwner;
            this.observer = observer;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }

        @Nullable
        public final LifecycleOwner getLifecycleOwner() {
            return this.lifecycleOwner;
        }

        @Nullable
        public final Observer<?> getObserver() {
            return this.observer;
        }
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\ntempValueMap = ");
        int i = 0;
        if (!this.tempValueMap.isEmpty()) {
            Set<String> setKeySet = this.tempValueMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            int i2 = 0;
            for (T t : setKeySet) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str = (String) t;
                if (i2 == 0) {
                    sb.append("{");
                }
                sb.append(str);
                sb.append(SymbolExpUtil.SYMBOL_COLON);
                sb.append(this.tempValueMap.get(str));
                if (i2 == this.tempValueMap.keySet().size() - 1) {
                    sb.append(C3781i.f5608d);
                } else {
                    sb.append(", ");
                }
                i2 = i3;
            }
        } else {
            sb.append("{}");
        }
        sb.append("\nforeverObserverMap = ");
        if (this.foreverObserverMap.keySet().isEmpty()) {
            sb.append("{}");
        } else {
            Set<KeyWrapper> setKeySet2 = this.foreverObserverMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet2, "<get-keys>(...)");
            int i4 = 0;
            for (Object obj : setKeySet2) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                KeyWrapper keyWrapper = (KeyWrapper) obj;
                if (i4 == 0) {
                    sb.append("{");
                }
                sb.append(keyWrapper);
                sb.append(SymbolExpUtil.SYMBOL_COLON);
                sb.append(this.foreverObserverMap.get(keyWrapper));
                if (i4 == this.foreverObserverMap.keySet().size() - 1) {
                    sb.append(C3781i.f5608d);
                } else {
                    sb.append(", ");
                }
                i4 = i5;
            }
        }
        sb.append("\nisObservedMap = ");
        if (this.isObservedMap.isEmpty()) {
            sb.append("{}");
        } else {
            Set<String> setKeySet3 = this.isObservedMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet3, "<get-keys>(...)");
            for (T t2 : setKeySet3) {
                int i6 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                String str2 = (String) t2;
                if (i == 0) {
                    sb.append("{");
                }
                sb.append(str2);
                sb.append(SymbolExpUtil.SYMBOL_COLON);
                sb.append(this.isObservedMap.get(str2));
                if (i == this.isObservedMap.keySet().size() - 1) {
                    sb.append(C3781i.f5608d);
                } else {
                    sb.append(", ");
                }
                i = i6;
            }
        }
        return super.toString() + ":\n" + ((Object) sb);
    }

    public final void remove(KeyWrapper keyWrapper) {
        this.foreverObserverMap.remove(keyWrapper);
        ArrayList<KeyWrapper> arrayList = this.keyMap.get(keyWrapper.getKey());
        if (arrayList != null) {
            arrayList.remove(keyWrapper);
        }
        ArrayList<KeyWrapper> arrayList2 = this.keyMap.get(keyWrapper.getKey());
        if (arrayList2 == null || arrayList2.isEmpty()) {
            this.tempValueMap.remove(keyWrapper.getKey());
            this.callMap.remove(keyWrapper.getKey());
            this.isObservedMap.remove(keyWrapper.getKey());
        }
    }
}
