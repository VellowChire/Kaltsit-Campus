package com.tmall.campus.user.biz;

import androidx.lifecycle.MutableLiveData;
import com.alibaba.fastjson.JSON;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.Login;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.user.R$string;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.UserLogger;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UserDataSpace.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bJ\u0010\u001dJ\u001d\u0010\u0005\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0003H\u0086@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\n¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0003¢\u0006\u0004\b#\u0010\u001dJ\u0015\u0010%\u001a\u00020\u00032\u0006\u0010$\u001a\u00020\r¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b'\u0010\tJ\r\u0010(\u001a\u00020\u0003¢\u0006\u0004\b(\u0010\u001dJ\u000f\u0010)\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b)\u0010\tJ\u000f\u0010-\u001a\u00020*H\u0000¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b2\u00101J\r\u00104\u001a\u000203¢\u0006\u0004\b4\u00105R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001f\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0007098\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001f\u0010>\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n098\u0006¢\u0006\f\n\u0004\b>\u0010;\u001a\u0004\b?\u0010=R\u001c\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010;R\u001d\u0010@\u001a\b\u0012\u0004\u0012\u00020\r098\u0006¢\u0006\f\n\u0004\b@\u0010;\u001a\u0004\bA\u0010=R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0013098\u0006¢\u0006\f\n\u0004\b\u0014\u0010;\u001a\u0004\bB\u0010=R\u001f\u0010C\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0017098\u0006¢\u0006\f\n\u0004\bC\u0010;\u001a\u0004\bD\u0010=R\u001f\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u0017098\u0006¢\u0006\f\n\u0004\bE\u0010;\u001a\u0004\bF\u0010=R\u001f\u0010H\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010G098\u0006¢\u0006\f\n\u0004\bH\u0010;\u001a\u0004\bI\u0010=¨\u0006K"}, m86443d2 = {"Lcom/tmall/campus/user/biz/UserDataSpace;", "", "Lkotlin/Function0;", "", AtomString.ATOM_EXT_block, "launchAppScope", "(Lkotlin/jvm/functions/Function0;)V", "Lcom/tmall/campus/user/biz/UserInfo;", "generateDefaultUserInfo", "()Lcom/tmall/campus/user/biz/UserInfo;", "Lcom/tmall/campus/user/biz/FlowerInfo;", "getLastFlowerInfo", "()Lcom/tmall/campus/user/biz/FlowerInfo;", "", "getLastUnClaimedFlowers", "()Ljava/lang/Integer;", Constants.KEY_USER_ID, "storageUserInfo", "(Lcom/tmall/campus/user/biz/UserInfo;)V", "Lcom/tmall/campus/user/biz/UserPreferenceInfo;", "userPreferenceInfo", "storeUserPreferenceInfo", "(Lcom/tmall/campus/user/biz/UserPreferenceInfo;)V", "Lcom/tmall/campus/user/biz/PreferenceInfo;", "preferenceInfo", "storeAdPreferenceInfo", "(Lcom/tmall/campus/user/biz/PreferenceInfo;)V", "storeMobilePreferenceInfo", "clearAll", "()V", "setupFlowNotifies", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "flowerInfo", "updateFlowerStorage", "(Lcom/tmall/campus/user/biz/FlowerInfo;)V", "setUnClaimFlowersRead", "flowers", "updateUnClaimFlowersStorage", "(I)V", "getCacheUserInfo", "loadCacheUserInfo", "generateUserFromCacheOrDefault", "", "getDefaultNick$campus_user_release", "()Ljava/lang/String;", "getDefaultNick", "getLastUserPreferenceInfo", "()Lcom/tmall/campus/user/biz/UserPreferenceInfo;", "getLastAdvertisePreferenceInfo", "()Lcom/tmall/campus/user/biz/PreferenceInfo;", "getLastMobileNetPreferenceInfo", "", "getLastMobileNetSwitch", "()Z", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isFlowerInfoSetup", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Landroidx/lifecycle/MutableLiveData;", "currentUserInfo", "Landroidx/lifecycle/MutableLiveData;", "getCurrentUserInfo", "()Landroidx/lifecycle/MutableLiveData;", "currentFlowerInfo", "getCurrentFlowerInfo", "unclaimedFlowers", "getUnclaimedFlowers", "getUserPreferenceInfo", "adPreferenceInfo", "getAdPreferenceInfo", "mobilePreferenceInfo", "getMobilePreferenceInfo", "Lcom/tmall/campus/user/biz/CertificationResult;", "communityAuthInfo", "getCommunityAuthInfo", "<init>", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class UserDataSpace {

    @NotNull
    public static final UserDataSpace INSTANCE = new UserDataSpace();

    @NotNull
    public static final AtomicBoolean isFlowerInfoSetup = new AtomicBoolean(false);

    @NotNull
    public static final MutableLiveData<UserInfo> currentUserInfo = new MutableLiveData<>();

    @NotNull
    public static final MutableLiveData<FlowerInfo> currentFlowerInfo = new MutableLiveData<>();

    @NotNull
    public static final MutableLiveData<FlowerInfo> flowerInfo = new MutableLiveData<>();

    @NotNull
    public static final MutableLiveData<Integer> unclaimedFlowers = new MutableLiveData<>();

    @NotNull
    public static final MutableLiveData<UserPreferenceInfo> userPreferenceInfo = new MutableLiveData<>();

    @NotNull
    public static final MutableLiveData<PreferenceInfo> adPreferenceInfo = new MutableLiveData<>();

    @NotNull
    public static final MutableLiveData<PreferenceInfo> mobilePreferenceInfo = new MutableLiveData<>();

    @NotNull
    public static final MutableLiveData<CertificationResult> communityAuthInfo = new MutableLiveData<>();

    @NotNull
    public final MutableLiveData<UserInfo> getCurrentUserInfo() {
        return currentUserInfo;
    }

    @NotNull
    public final MutableLiveData<FlowerInfo> getCurrentFlowerInfo() {
        return currentFlowerInfo;
    }

    @NotNull
    public final MutableLiveData<Integer> getUnclaimedFlowers() {
        return unclaimedFlowers;
    }

    @NotNull
    public final MutableLiveData<UserPreferenceInfo> getUserPreferenceInfo() {
        return userPreferenceInfo;
    }

    @NotNull
    public final MutableLiveData<PreferenceInfo> getAdPreferenceInfo() {
        return adPreferenceInfo;
    }

    @NotNull
    public final MutableLiveData<PreferenceInfo> getMobilePreferenceInfo() {
        return mobilePreferenceInfo;
    }

    @NotNull
    public final MutableLiveData<CertificationResult> getCommunityAuthInfo() {
        return communityAuthInfo;
    }

    public final void storageUserInfo(@NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        KVPreferences.INSTANCE.put(Constants.KEY_USER_ID, JSON.toJSONString(userInfo));
    }

    public final void storeUserPreferenceInfo(@NotNull UserPreferenceInfo userPreferenceInfo2) {
        Intrinsics.checkNotNullParameter(userPreferenceInfo2, "userPreferenceInfo");
        KVPreferences.INSTANCE.put("user_preference", JSON.toJSONString(userPreferenceInfo2));
    }

    public final void storeAdPreferenceInfo(@NotNull PreferenceInfo preferenceInfo) {
        Intrinsics.checkNotNullParameter(preferenceInfo, "preferenceInfo");
        KVPreferences.INSTANCE.put("advertisement_preference", JSON.toJSONString(preferenceInfo));
    }

    public final void storeMobilePreferenceInfo(@NotNull PreferenceInfo preferenceInfo) {
        Intrinsics.checkNotNullParameter(preferenceInfo, "preferenceInfo");
        KVPreferences.INSTANCE.put("mobile_net_preference", JSON.toJSONString(preferenceInfo));
    }

    public final void clearAll() {
        currentUserInfo.postValue(null);
        flowerInfo.postValue(null);
        MutableLiveData<Integer> mutableLiveData = unclaimedFlowers;
        mutableLiveData.postValue(0);
        userPreferenceInfo.postValue(null);
        adPreferenceInfo.postValue(null);
        mobilePreferenceInfo.postValue(null);
        communityAuthInfo.postValue(null);
        KVPreferences kVPreferences = KVPreferences.INSTANCE;
        kVPreferences.remove(Constants.KEY_USER_ID);
        kVPreferences.remove("user_preference");
        kVPreferences.remove("recommend_set");
        kVPreferences.remove("advertisement_preference");
        kVPreferences.remove("flowers");
        kVPreferences.remove("flowers_unclaimed");
        currentFlowerInfo.postValue(null);
        updateFlowerStorage(null);
        mutableLiveData.postValue(0);
        updateUnClaimFlowersStorage(0);
    }

    @Nullable
    public final Object setupFlowNotifies(@NotNull Continuation<? super Unit> continuation) {
        if (!isFlowerInfoSetup.compareAndSet(false, true)) {
            return Unit.INSTANCE;
        }
        Object objWithContext = BuildersKt.withContext(Dispatchers.getMain(), new C229962(getLastFlowerInfo(), getLastUnClaimedFlowers(), null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.biz.UserDataSpace$setupFlowNotifies$2 */
    /* JADX INFO: compiled from: UserDataSpace.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.biz.UserDataSpace$setupFlowNotifies$2", m86453f = "UserDataSpace.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229962 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ FlowerInfo $lastFlowerInfo;
        final /* synthetic */ Integer $lastUnClaimedFlowers;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C229962(FlowerInfo flowerInfo, Integer num, Continuation<? super C229962> continuation) {
            super(2, continuation);
            this.$lastFlowerInfo = flowerInfo;
            this.$lastUnClaimedFlowers = num;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C229962(this.$lastFlowerInfo, this.$lastUnClaimedFlowers, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C229962) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
            userDataSpace.getCurrentFlowerInfo().setValue(this.$lastFlowerInfo);
            userDataSpace.getUnclaimedFlowers().setValue(this.$lastUnClaimedFlowers);
            return Unit.INSTANCE;
        }
    }

    public final void updateFlowerStorage(@Nullable final FlowerInfo flowerInfo2) {
        launchAppScope(new Function0<Unit>() { // from class: com.tmall.campus.user.biz.UserDataSpace.updateFlowerStorage.1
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
                FlowerInfo flowerInfo3 = flowerInfo2;
                String jSONString = flowerInfo3 != null ? JSON.toJSONString(flowerInfo3) : null;
                if (jSONString != null) {
                    KVPreferences.INSTANCE.put("flowers", jSONString);
                } else {
                    KVPreferences.INSTANCE.remove("flowers");
                }
            }
        });
    }

    public final void setUnClaimFlowersRead() {
        MutableLiveData<Integer> mutableLiveData = unclaimedFlowers;
        Integer value = mutableLiveData.getValue();
        if (value != null && value.intValue() == 0) {
            return;
        }
        mutableLiveData.postValue(0);
        updateUnClaimFlowersStorage(0);
    }

    public final void updateUnClaimFlowersStorage(final int flowers) {
        launchAppScope(new Function0<Unit>() { // from class: com.tmall.campus.user.biz.UserDataSpace.updateUnClaimFlowersStorage.1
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
                KVPreferences.INSTANCE.put("flowers_unclaimed", Integer.valueOf(Math.max(0, flowers)));
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.biz.UserDataSpace$launchAppScope$1 */
    /* JADX INFO: compiled from: UserDataSpace.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.biz.UserDataSpace$launchAppScope$1", m86453f = "UserDataSpace.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229951 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C229951(Function0<Unit> function0, Continuation<? super C229951> continuation) {
            super(2, continuation);
            this.$block = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C229951(this.$block, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C229951) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$block.invoke();
            return Unit.INSTANCE;
        }
    }

    public final void launchAppScope(Function0<Unit> block) {
        CoroutineExtensionsKt.launch$default(AppInfo.getAppContext(), (CoroutineContext) null, (CoroutineStart) null, new C229951(block, null), 3, (Object) null);
    }

    @Nullable
    public final UserInfo getCacheUserInfo() {
        try {
            return (UserInfo) JSON.parseObject((String) KVPreferences.INSTANCE.get(Constants.KEY_USER_ID, ""), UserInfo.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void loadCacheUserInfo() {
        UserInfo cacheUserInfo;
        if (Login.checkSessionValid() && (cacheUserInfo = getCacheUserInfo()) != null) {
            currentUserInfo.postValue(cacheUserInfo);
            UserLogger.INSTANCE.m78665d("cache user info loaded");
        }
    }

    @Nullable
    public final UserInfo generateUserFromCacheOrDefault() {
        try {
            return (UserInfo) JSON.parseObject((String) KVPreferences.INSTANCE.get(Constants.KEY_USER_ID, ""), UserInfo.class);
        } catch (Exception unused) {
            return generateDefaultUserInfo();
        }
    }

    public final UserInfo generateDefaultUserInfo() {
        String defaultAvatar = UserCenter.INSTANCE.getDefaultAvatar();
        String loginPhone = Login.getLoginPhone();
        String defaultNick$campus_user_release = getDefaultNick$campus_user_release();
        UserLogger.INSTANCE.m78665d("generate local user info");
        return new UserInfo(null, null, defaultNick$campus_user_release, loginPhone, null, null, null, defaultAvatar, Boolean.TRUE, null, null, null, true, null, null, null, null, null);
    }

    @NotNull
    public final String getDefaultNick$campus_user_release() {
        String string = AppInfo.getAppContext().getString(R$string.user_default_nick);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return ConfigUtils.readStringConfig("user_default_nick", string);
    }

    public final FlowerInfo getLastFlowerInfo() {
        try {
            return (FlowerInfo) JSON.parseObject((String) KVPreferences.INSTANCE.get("flowers", ""), FlowerInfo.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Nullable
    public final UserPreferenceInfo getLastUserPreferenceInfo() {
        try {
            return (UserPreferenceInfo) JSON.parseObject((String) KVPreferences.INSTANCE.get("user_preference", ""), UserPreferenceInfo.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final PreferenceInfo getLastAdvertisePreferenceInfo() {
        try {
            return (PreferenceInfo) JSON.parseObject((String) KVPreferences.INSTANCE.get("advertisement_preference", ""), PreferenceInfo.class);
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final PreferenceInfo getLastMobileNetPreferenceInfo() {
        try {
            return (PreferenceInfo) JSON.parseObject((String) KVPreferences.INSTANCE.get("mobile_net_preference", ""), PreferenceInfo.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final boolean getLastMobileNetSwitch() {
        try {
            Boolean preference = ((PreferenceInfo) JSON.parseObject((String) KVPreferences.INSTANCE.get("mobile_net_preference", ""), PreferenceInfo.class)).getPreference();
            if (preference != null) {
                return preference.booleanValue();
            }
            return true;
        } catch (Exception unused) {
            return true;
        }
    }

    public final Integer getLastUnClaimedFlowers() {
        try {
            return (Integer) KVPreferences.INSTANCE.get("flowers_unclaimed", 0);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
