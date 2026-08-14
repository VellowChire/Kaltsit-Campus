package com.alibaba.ability.impl.uttracker;

import com.alibaba.ability.MegaUtils;
import com.alibaba.ability.base.AbsBaseAbility;
import com.alibaba.ability.callback.AbilityCallback;
import com.alibaba.ability.env.IAbilityContext;
import com.alibaba.ability.result.ErrorResult;
import com.alibaba.ability.result.ExecuteResult;
import com.alibaba.ability.result.ExecutingResult;
import com.alibaba.ability.result.FinishResult;
import com.alibaba.fastjson.JSONObject;
import com.p1580ut.mini.UTPageHitHelper;
import com.p1580ut.mini.UTTracker;
import com.p1580ut.mini.module.trackerlistener.UTTrackerListenerMgr;
import com.taobao.android.abilitykit.ability.EngineMsgAbility;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UTTrackerAbility.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class UTTrackerAbility extends AbsBaseAbility {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public AbilityCallback mCallback;
    public UTTrackerListenerImpl mUtListener;
    public AtomicBoolean mHasRegistered = new AtomicBoolean(false);
    public final Map<String, Map<String, List<String>>> mUtTrackMap = new LinkedHashMap();

    /* JADX INFO: compiled from: UTTrackerAbility.kt */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // com.alibaba.ability.IAbility
    @Nullable
    public ExecuteResult execute(@NotNull String api, @NotNull IAbilityContext context, @NotNull Map<String, ? extends Object> params, @NotNull AbilityCallback callback) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int iHashCode = api.hashCode();
        if (iHashCode != -1357795536) {
            if (iHashCode == 514841930) {
                if (api.equals("subscribe")) {
                    List<? extends Object> listValue = MegaUtils.getListValue(params, "utTrackers");
                    if (listValue == null || listValue.isEmpty()) {
                        callback.errorCallback(ErrorResult.StandardError.INSTANCE.paramsInvalid("The param utTrackers is error, please check it."));
                    } else {
                        subscribe(callback, listValue);
                    }
                    return null;
                }
            } else if (iHashCode == 583281361 && api.equals(EngineMsgAbility.UNSUBSCRIBE_)) {
                if (this.mHasRegistered.compareAndSet(true, false)) {
                    clean();
                    return new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("success", Boolean.TRUE))), null, 2, null);
                }
                return new ErrorResult("1001", "Please invoke ut.track first", (Map) null, 4, (DefaultConstructorMarker) null);
            }
        } else if (api.equals("getPageName")) {
            getCurrentPageName(0, callback, -1L);
            return null;
        }
        return ErrorResult.StandardError.INSTANCE.apiNotFound("Api not found");
    }

    public final void clean() {
        UTTrackerListenerMgr.getInstance().unregisterListener(this.mUtListener);
        this.mUtListener = null;
        this.mCallback = null;
        this.mUtTrackMap.clear();
    }

    public final void getCurrentPageName(final int i, final AbilityCallback abilityCallback, long j) {
        if (i >= 20) {
            abilityCallback.errorCallback(new ErrorResult("1003", "The utTracker.getPageName is timeout, please try again.", (Map) null, 4, (DefaultConstructorMarker) null));
        } else {
            MegaUtils.runOnMain(new Runnable() { // from class: com.alibaba.ability.impl.uttracker.UTTrackerAbility.getCurrentPageName.2
                @Override // java.lang.Runnable
                public final void run() {
                    UTPageHitHelper uTPageHitHelper = UTPageHitHelper.getInstance();
                    Intrinsics.checkNotNullExpressionValue(uTPageHitHelper, "UTPageHitHelper.getInstance()");
                    String currentPageName = uTPageHitHelper.getCurrentPageName();
                    if (currentPageName == null) {
                        UTTrackerAbility.this.getCurrentPageName(i + 1, abilityCallback, 50L);
                    } else {
                        abilityCallback.finishCallback(new FinishResult(new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("pageName", currentPageName))), null, 2, null));
                    }
                }
            }, j);
        }
    }

    public final void subscribe(AbilityCallback abilityCallback, final List<? extends Object> list) {
        if (this.mHasRegistered.compareAndSet(false, true)) {
            this.mCallback = abilityCallback;
            this.mUtListener = new UTTrackerListenerImpl(new UTListener(this));
            MegaUtils.runOnNonMain(new Runnable() { // from class: com.alibaba.ability.impl.uttracker.UTTrackerAbility.subscribe.1
                @Override // java.lang.Runnable
                public final void run() {
                    Set<Map.Entry<String, Object>> setEntrySet;
                    List list2 = list;
                    ArrayList<Map> arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    Iterator it = list2.iterator();
                    while (true) {
                        Object obj = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (next instanceof Map) {
                            obj = next;
                        }
                        arrayList.add((Map) obj);
                    }
                    for (Map map : arrayList) {
                        String stringValue = MegaUtils.getStringValue(map, "pageName", "");
                        if (stringValue == null) {
                            stringValue = "";
                        }
                        Map<String, Object> mapValue = MegaUtils.getMapValue(map, "arg1AndKeys");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (mapValue != null && (setEntrySet = mapValue.entrySet()) != null) {
                            Set<Map.Entry<String, Object>> set = setEntrySet;
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(set, 10));
                            Iterator<T> it2 = set.iterator();
                            while (it2.hasNext()) {
                                Map.Entry entry = (Map.Entry) it2.next();
                                Object value = entry.getValue();
                                if (!(value instanceof List)) {
                                    value = null;
                                }
                                List listEmptyList = (List) value;
                                if (listEmptyList == null) {
                                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                arrayList2.add((List) linkedHashMap.put(entry.getKey(), listEmptyList));
                            }
                        }
                        if (!Intrinsics.areEqual(stringValue, "")) {
                            UTTrackerAbility.this.mUtTrackMap.put(stringValue, linkedHashMap);
                        }
                    }
                    UTTrackerListenerMgr.getInstance().registerListener(UTTrackerAbility.this.mUtListener);
                }
            });
            return;
        }
        abilityCallback.errorCallback(new ErrorResult("1002", "A tracker already exists", (Map) null, 4, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: compiled from: UTTrackerAbility.kt */
    public static final class UTListener implements IUTListener {
        public final WeakReference<UTTrackerAbility> mWkAbility;

        @Override // com.alibaba.ability.impl.uttracker.IUTListener
        public void updatePageName(@Nullable UTTracker uTTracker, @Nullable Object obj, @Nullable String str) {
        }

        public UTListener(@NotNull UTTrackerAbility ability) {
            Intrinsics.checkNotNullParameter(ability, "ability");
            this.mWkAbility = new WeakReference<>(ability);
        }

        @Override // com.alibaba.ability.impl.uttracker.IUTListener
        public void send(@Nullable UTTracker uTTracker, @Nullable final Map<String, String> map) {
            final String str;
            Map map2;
            Map map3;
            Set setKeySet;
            String str2;
            final String str3 = "";
            if (map == null || (str = map.get("ARG1")) == null) {
                str = "";
            }
            if (map != null && (str2 = map.get("PAGE")) != null) {
                str3 = str2;
            }
            UTTrackerAbility uTTrackerAbility = this.mWkAbility.get();
            if (uTTrackerAbility == null || (map2 = uTTrackerAbility.mUtTrackMap) == null || (map3 = (Map) map2.get(str3)) == null || (setKeySet = map3.keySet()) == null || !setKeySet.contains(str)) {
                return;
            }
            MegaUtils.runOnNonMain(new Runnable() { // from class: com.alibaba.ability.impl.uttracker.UTTrackerAbility$UTListener$send$1
                @Override // java.lang.Runnable
                public final void run() {
                    String str4;
                    String str5;
                    String str6;
                    Map map4;
                    Map map5;
                    List<String> list;
                    String str7;
                    Map map6 = map;
                    if (map6 == null || (str4 = (String) map6.get("ARG2")) == null) {
                        str4 = "";
                    }
                    Map map7 = map;
                    if (map7 == null || (str5 = (String) map7.get("ARG3")) == null) {
                        str5 = "";
                    }
                    Map map8 = map;
                    if (map8 == null || (str6 = (String) map8.get("EVENTID")) == null) {
                        str6 = "";
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("ARG1", str);
                    linkedHashMap.put("ARG2", str4);
                    linkedHashMap.put("ARG3", str5);
                    linkedHashMap.put("EVENTID", str6);
                    linkedHashMap.put("PAGE", str3);
                    UTTrackerAbility uTTrackerAbility2 = (UTTrackerAbility) this.this$0.mWkAbility.get();
                    if (uTTrackerAbility2 != null && (map4 = uTTrackerAbility2.mUtTrackMap) != null && (map5 = (Map) map4.get(str3)) != null && (list = (List) map5.get(str)) != null) {
                        for (String str8 : list) {
                            Map map9 = map;
                            if (map9 == null || (str7 = (String) map9.get(str8)) == null) {
                                str7 = "";
                            }
                            linkedHashMap.put(str8, str7);
                        }
                    }
                    final JSONObject jSONObject = new JSONObject((Map<String, Object>) MapsKt__MapsKt.mutableMapOf(TuplesKt.m86450to("pageName", str3), TuplesKt.m86450to("utData", new JSONObject(linkedHashMap))));
                    MegaUtils.runOnMain$default(new Runnable() { // from class: com.alibaba.ability.impl.uttracker.UTTrackerAbility$UTListener$send$1.3
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbilityCallback abilityCallback;
                            UTTrackerAbility uTTrackerAbility3 = (UTTrackerAbility) UTTrackerAbility$UTListener$send$1.this.this$0.mWkAbility.get();
                            if (uTTrackerAbility3 == null || (abilityCallback = uTTrackerAbility3.mCallback) == null) {
                                return;
                            }
                            abilityCallback.ongoingCallback(new ExecutingResult(jSONObject, "onUTTrigger"));
                        }
                    }, 0L, 2, null);
                }
            });
        }
    }

    @Override // com.alibaba.ability.base.AbsBaseAbility
    public void onDestroy() {
        super.onDestroy();
        try {
            if (this.mHasRegistered.compareAndSet(true, false)) {
                clean();
            }
        } catch (Throwable unused) {
        }
    }
}
