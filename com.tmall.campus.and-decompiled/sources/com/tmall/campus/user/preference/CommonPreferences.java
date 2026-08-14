package com.tmall.campus.user.preference;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.user.biz.CommonStatus;
import com.tmall.campus.user.biz.PreferenceInfo;
import com.tmall.campus.user.biz.ProfileKeysInfo;
import com.tmall.campus.user.biz.UserApiService;
import com.tmall.campus.user.biz.UserDataSpace;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommonPreferences.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u0011J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J%\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0015j\b\u0012\u0004\u0012\u00020\u0002`\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/user/preference/CommonPreferences;", "", "", "profileKeys", "Lkotlinx/coroutines/Job;", "getCommonPreference", "(Ljava/lang/String;)Lkotlinx/coroutines/Job;", "profileId", "profileKey", "", "profileValue", "updateCommonSwitchStatus", "(Ljava/lang/String;Ljava/lang/String;Z)Lkotlinx/coroutines/Job;", "", "loadCommonPreference", "(Ljava/lang/String;)V", "loadAdPreferenceCache", "()V", "loadMobileNetPreferenceCache", "getProfileKeysParam", "(Ljava/lang/String;)Ljava/lang/String;", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "keyList", "Ljava/util/ArrayList;", "<init>", "campus_user_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class CommonPreferences {

    @NotNull
    public static final CommonPreferences INSTANCE = new CommonPreferences();

    @NotNull
    public static final ArrayList<String> keyList = CollectionsKt__CollectionsKt.arrayListOf("openProfileAdvertisement", "vidAutoplayOnMobileNet");

    /* JADX INFO: renamed from: com.tmall.campus.user.preference.CommonPreferences$getCommonPreference$1 */
    /* JADX INFO: compiled from: CommonPreferences.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.preference.CommonPreferences$getCommonPreference$1", m86453f = "CommonPreferences.kt", m86454i = {}, m86455l = {24}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nCommonPreferences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonPreferences.kt\ncom/tmall/campus/user/preference/CommonPreferences$getCommonPreference$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,120:1\n1855#2,2:121\n*S KotlinDebug\n*F\n+ 1 CommonPreferences.kt\ncom/tmall/campus/user/preference/CommonPreferences$getCommonPreference$1\n*L\n30#1:121,2\n*E\n"})
    public static final class C230111 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $profileKeys;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230111(String str, Continuation<? super C230111> continuation) {
            super(2, continuation);
            this.$profileKeys = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230111(this.$profileKeys, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230111) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            APIResponse<ProfileKeysInfo> aPIResponseExecute;
            ProfileKeysInfo profileKeysInfoBody;
            String profileValue;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    UserCenter userCenter = UserCenter.INSTANCE;
                    this.label = 1;
                    obj = userCenter.isLogin(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (!((Boolean) obj).booleanValue()) {
                return Unit.INSTANCE;
            }
            APICall<ProfileKeysInfo> profileKeys = ((UserApiService) APICenter.get().create(UserApiService.class)).getProfileKeys(this.$profileKeys);
            if (profileKeys != null && (aPIResponseExecute = profileKeys.execute()) != null && (profileKeysInfoBody = aPIResponseExecute.body()) != null) {
                List<ProfileKeysInfo.ProfileItemInfo> profileItemList = profileKeysInfoBody.getProfileItemList();
                if (profileItemList != null && !profileItemList.isEmpty()) {
                    for (ProfileKeysInfo.ProfileItemInfo profileItemInfo : profileKeysInfoBody.getProfileItemList()) {
                        PreferenceInfo preferenceInfo = new PreferenceInfo(profileItemInfo != null ? profileItemInfo.getProfileId() : null, (profileItemInfo == null || (profileValue = profileItemInfo.getProfileValue()) == null) ? null : StringsKt__StringsKt.toBooleanStrictOrNull(profileValue));
                        String profileKey = profileItemInfo != null ? profileItemInfo.getProfileKey() : null;
                        if (Intrinsics.areEqual(profileKey, "openProfileAdvertisement")) {
                            UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
                            userDataSpace.storeAdPreferenceInfo(preferenceInfo);
                            userDataSpace.getAdPreferenceInfo().postValue(preferenceInfo);
                        } else if (Intrinsics.areEqual(profileKey, "vidAutoplayOnMobileNet")) {
                            UserDataSpace userDataSpace2 = UserDataSpace.INSTANCE;
                            userDataSpace2.storeMobilePreferenceInfo(preferenceInfo);
                            userDataSpace2.getMobilePreferenceInfo().postValue(preferenceInfo);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Job getCommonPreference(@NotNull String profileKeys) {
        Intrinsics.checkNotNullParameter(profileKeys, "profileKeys");
        return BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new C230111(profileKeys, null), 2, null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.user.preference.CommonPreferences$updateCommonSwitchStatus$1 */
    /* JADX INFO: compiled from: CommonPreferences.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.user.preference.CommonPreferences$updateCommonSwitchStatus$1", m86453f = "CommonPreferences.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nCommonPreferences.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommonPreferences.kt\ncom/tmall/campus/user/preference/CommonPreferences$updateCommonSwitchStatus$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,120:1\n1#2:121\n*E\n"})
    public static final class C230121 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $profileId;
        final /* synthetic */ String $profileKey;
        final /* synthetic */ boolean $profileValue;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230121(String str, boolean z, String str2, Continuation<? super C230121> continuation) {
            super(2, continuation);
            this.$profileId = str;
            this.$profileValue = z;
            this.$profileKey = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230121(this.$profileId, this.$profileValue, this.$profileKey, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C230121) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            APICall<CommonStatus> aPICallUpdateProfileKeys;
            APIResponse<CommonStatus> aPIResponseExecute;
            CommonStatus commonStatusBody;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                aPICallUpdateProfileKeys = ((UserApiService) APICenter.get().create(UserApiService.class)).updateProfileKeys(this.$profileId, String.valueOf(this.$profileValue));
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (aPICallUpdateProfileKeys != null && (aPIResponseExecute = aPICallUpdateProfileKeys.execute()) != null && (commonStatusBody = aPIResponseExecute.body()) != null) {
                if (Intrinsics.areEqual(commonStatusBody.getResult(), Boxing.boxBoolean(true))) {
                    String str = this.$profileKey;
                    if (Intrinsics.areEqual(str, "openProfileAdvertisement")) {
                        UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
                        PreferenceInfo value = userDataSpace.getAdPreferenceInfo().getValue();
                        if (value != null) {
                            value.setProfileId(this.$profileId);
                        }
                        if (value != null) {
                            value.setPreference(Boxing.boxBoolean(this.$profileValue));
                        }
                        if (value != null) {
                            userDataSpace.storeAdPreferenceInfo(value);
                        }
                        userDataSpace.getAdPreferenceInfo().postValue(value);
                    } else if (Intrinsics.areEqual(str, "vidAutoplayOnMobileNet")) {
                        UserDataSpace userDataSpace2 = UserDataSpace.INSTANCE;
                        PreferenceInfo value2 = userDataSpace2.getMobilePreferenceInfo().getValue();
                        if (value2 != null) {
                            value2.setProfileId(this.$profileId);
                        }
                        if (value2 != null) {
                            value2.setPreference(Boxing.boxBoolean(this.$profileValue));
                        }
                        if (value2 != null) {
                            userDataSpace2.storeMobilePreferenceInfo(value2);
                        }
                        userDataSpace2.getMobilePreferenceInfo().postValue(value2);
                    }
                }
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    @NotNull
    public final Job updateCommonSwitchStatus(@NotNull String profileId, @NotNull String profileKey, boolean profileValue) {
        Intrinsics.checkNotNullParameter(profileId, "profileId");
        Intrinsics.checkNotNullParameter(profileKey, "profileKey");
        return BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getIO(), null, new C230121(profileId, profileValue, profileKey, null), 2, null);
    }

    public static /* synthetic */ void loadCommonPreference$default(CommonPreferences commonPreferences, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        commonPreferences.loadCommonPreference(str);
    }

    public final void loadCommonPreference(@Nullable String profileKey) {
        if (profileKey == null || StringsKt__StringsJVMKt.isBlank(profileKey)) {
            loadAdPreferenceCache();
            loadMobileNetPreferenceCache();
        } else if (Intrinsics.areEqual(profileKey, "openProfileAdvertisement")) {
            loadAdPreferenceCache();
        } else if (Intrinsics.areEqual(profileKey, "vidAutoplayOnMobileNet")) {
            loadMobileNetPreferenceCache();
        }
        getCommonPreference(getProfileKeysParam(profileKey));
    }

    public final void loadAdPreferenceCache() {
        UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
        PreferenceInfo lastAdvertisePreferenceInfo = userDataSpace.getLastAdvertisePreferenceInfo();
        if (lastAdvertisePreferenceInfo != null) {
            userDataSpace.getAdPreferenceInfo().postValue(lastAdvertisePreferenceInfo);
        }
    }

    public final void loadMobileNetPreferenceCache() {
        UserDataSpace userDataSpace = UserDataSpace.INSTANCE;
        PreferenceInfo lastMobileNetPreferenceInfo = userDataSpace.getLastMobileNetPreferenceInfo();
        if (lastMobileNetPreferenceInfo != null) {
            userDataSpace.getMobilePreferenceInfo().postValue(lastMobileNetPreferenceInfo);
        }
    }

    public final String getProfileKeysParam(String profileKey) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (profileKey == null || StringsKt__StringsJVMKt.isBlank(profileKey)) {
            arrayList = keyList;
        } else {
            arrayList.add(profileKey);
        }
        String jSONString = JSON.toJSONString(arrayList);
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        return jSONString;
    }
}
