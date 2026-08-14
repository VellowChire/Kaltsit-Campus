package com.tmall.campus.profile.p1496ui.notification;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.profile.ProfileUpdater;
import com.tmall.campus.profile.bean.ProfileReqItem;
import com.tmall.campus.user.biz.ProfileKeysInfo;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: NotificationViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0010\u001a\u00020\u0011J\b\u0010\u0012\u001a\u00020\u0011H\u0014J\u0012\u0010\u0013\u001a\u00020\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u000e\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0005J\u000e\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0005J\b\u0010\u0019\u001a\u00020\u001aH\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0017\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/profile/ui/notification/NotificationViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "detailSwitch", "Landroidx/lifecycle/MutableLiveData;", "", "getDetailSwitch", "()Landroidx/lifecycle/MutableLiveData;", "initialDetailSwitch", "initialPrivateSwitch", "otherConfigList", "", "Lcom/tmall/campus/user/biz/ProfileKeysInfo$ProfileItemInfo;", "getOtherConfigList", "privateSwitch", "getPrivateSwitch", "initSwitchFromConfig", "", "onCleared", "parseConfig", WeexContainerFragment.KEY_CONFIG, "Lcom/tmall/campus/user/biz/ProfileKeysInfo;", "updateDetailsSwitch", "switch", "updatePrivateSwitch", "updateSwitchToServer", "Lkotlinx/coroutines/Job;", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nNotificationViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NotificationViewModel.kt\ncom/tmall/campus/profile/ui/notification/NotificationViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,95:1\n1#2:96\n*E\n"})
public final class NotificationViewModel extends ViewModel {
    public boolean initialDetailSwitch;
    public boolean initialPrivateSwitch;

    @NotNull
    public final MutableLiveData<Boolean> privateSwitch = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Boolean> detailSwitch = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<List<ProfileKeysInfo.ProfileItemInfo>> otherConfigList = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<Boolean> getPrivateSwitch() {
        return this.privateSwitch;
    }

    @NotNull
    public final MutableLiveData<Boolean> getDetailSwitch() {
        return this.detailSwitch;
    }

    @NotNull
    public final MutableLiveData<List<ProfileKeysInfo.ProfileItemInfo>> getOtherConfigList() {
        return this.otherConfigList;
    }

    public final void initSwitchFromConfig() {
        String str = (String) KVPreferences.INSTANCE.get("profileConfig", "");
        parseConfig(str.length() > 0 ? (ProfileKeysInfo) JSON.parseObject(str, ProfileKeysInfo.class) : null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C227011(null), 3, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.notification.NotificationViewModel$initSwitchFromConfig$1 */
    /* JADX INFO: compiled from: NotificationViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.notification.NotificationViewModel$initSwitchFromConfig$1", m86453f = "NotificationViewModel.kt", m86454i = {}, m86455l = {33}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C227011(Continuation<? super C227011> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NotificationViewModel.this.new C227011(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227011) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            NotificationViewModel notificationViewModel;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationViewModel notificationViewModel2 = NotificationViewModel.this;
                ProfileUpdater profileUpdater = ProfileUpdater.INSTANCE;
                this.L$0 = notificationViewModel2;
                this.label = 1;
                Object profileConfig = profileUpdater.getProfileConfig(this);
                if (profileConfig == coroutine_suspended) {
                    return coroutine_suspended;
                }
                notificationViewModel = notificationViewModel2;
                obj = profileConfig;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                notificationViewModel = (NotificationViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            notificationViewModel.parseConfig((ProfileKeysInfo) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void parseConfig(ProfileKeysInfo config) {
        Object next;
        String profileValue;
        Boolean booleanStrictOrNull;
        boolean zBooleanValue;
        List<ProfileKeysInfo.ProfileItemInfo> listEmptyList;
        List<ProfileKeysInfo.ProfileItemInfo> otherProfileItemList;
        List<ProfileKeysInfo.ProfileItemInfo> profileItemList;
        String profileValue2;
        Boolean booleanStrictOrNull2;
        boolean zBooleanValue2 = false;
        Object obj = null;
        if (config != null) {
            try {
                List<ProfileKeysInfo.ProfileItemInfo> profileItemList2 = config.getProfileItemList();
                if (profileItemList2 != null) {
                    Iterator<T> it = profileItemList2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        ProfileKeysInfo.ProfileItemInfo profileItemInfo = (ProfileKeysInfo.ProfileItemInfo) next;
                        if (Intrinsics.areEqual(profileItemInfo != null ? profileItemInfo.getProfileKey() : null, "imMessageNotice")) {
                            break;
                        }
                    }
                    ProfileKeysInfo.ProfileItemInfo profileItemInfo2 = (ProfileKeysInfo.ProfileItemInfo) next;
                    zBooleanValue = (profileItemInfo2 == null || (profileValue = profileItemInfo2.getProfileValue()) == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(profileValue)) == null) ? false : booleanStrictOrNull.booleanValue();
                }
            } catch (Exception e) {
                e.printStackTrace();
                MutableLiveData<Boolean> mutableLiveData = this.privateSwitch;
                Boolean bool = Boolean.FALSE;
                mutableLiveData.postValue(bool);
                this.detailSwitch.postValue(bool);
                this.otherConfigList.postValue(CollectionsKt__CollectionsKt.emptyList());
                return;
            }
        }
        if (config != null && (profileItemList = config.getProfileItemList()) != null) {
            Iterator<T> it2 = profileItemList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                ProfileKeysInfo.ProfileItemInfo profileItemInfo3 = (ProfileKeysInfo.ProfileItemInfo) next2;
                if (Intrinsics.areEqual(profileItemInfo3 != null ? profileItemInfo3.getProfileKey() : null, "imMessageShowDetail")) {
                    obj = next2;
                    break;
                }
            }
            ProfileKeysInfo.ProfileItemInfo profileItemInfo4 = (ProfileKeysInfo.ProfileItemInfo) obj;
            if (profileItemInfo4 != null && (profileValue2 = profileItemInfo4.getProfileValue()) != null && (booleanStrictOrNull2 = StringsKt__StringsKt.toBooleanStrictOrNull(profileValue2)) != null) {
                zBooleanValue2 = booleanStrictOrNull2.booleanValue();
            }
        }
        this.privateSwitch.postValue(Boolean.valueOf(zBooleanValue));
        this.detailSwitch.postValue(Boolean.valueOf(zBooleanValue2));
        this.initialPrivateSwitch = zBooleanValue;
        this.initialDetailSwitch = zBooleanValue2;
        if (config == null || (otherProfileItemList = config.getOtherProfileItemList()) == null || (listEmptyList = CollectionsKt___CollectionsKt.filterNotNull(otherProfileItemList)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (Intrinsics.areEqual(listEmptyList, this.otherConfigList.getValue())) {
            return;
        }
        this.otherConfigList.postValue(listEmptyList);
    }

    public final void updatePrivateSwitch(boolean z) {
        this.privateSwitch.postValue(Boolean.valueOf(z));
    }

    public final void updateDetailsSwitch(boolean z) {
        this.detailSwitch.postValue(Boolean.valueOf(z));
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        updateSwitchToServer();
        super.onCleared();
    }

    /* JADX INFO: renamed from: com.tmall.campus.profile.ui.notification.NotificationViewModel$updateSwitchToServer$1 */
    /* JADX INFO: compiled from: NotificationViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.profile.ui.notification.NotificationViewModel$updateSwitchToServer$1", m86453f = "NotificationViewModel.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227021 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C227021(Continuation<? super C227021> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return NotificationViewModel.this.new C227021(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227021) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Boolean value = NotificationViewModel.this.getPrivateSwitch().getValue();
            if (value == null) {
                value = Boxing.boxBoolean(false);
            }
            boolean zBooleanValue = value.booleanValue();
            Boolean value2 = NotificationViewModel.this.getDetailSwitch().getValue();
            if (value2 == null) {
                value2 = Boxing.boxBoolean(false);
            }
            boolean zBooleanValue2 = value2.booleanValue();
            if (zBooleanValue != NotificationViewModel.this.initialPrivateSwitch || zBooleanValue2 != NotificationViewModel.this.initialDetailSwitch) {
                List<ProfileReqItem> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ProfileReqItem[]{new ProfileReqItem("imMessageNotice", String.valueOf(zBooleanValue)), new ProfileReqItem("imMessageShowDetail", String.valueOf(zBooleanValue2))});
                ProfileUpdater profileUpdater = ProfileUpdater.INSTANCE;
                if (profileUpdater.setProfileConfigs(listListOf)) {
                    profileUpdater.updateProfileCache(MapsKt__MapsKt.mapOf(TuplesKt.m86450to("imMessageNotice", String.valueOf(zBooleanValue)), TuplesKt.m86450to("imMessageShowDetail", String.valueOf(zBooleanValue2))));
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final Job updateSwitchToServer() {
        return CoroutineExtensionsKt.launch$default(AppInfo.getAppContext(), (CoroutineContext) null, (CoroutineStart) null, new C227021(null), 3, (Object) null);
    }
}
