package com.tmall.campus.profile;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.profile.api.ProfileApiService;
import com.tmall.campus.profile.bean.ProfileReqItem;
import com.tmall.campus.profile.bean.ProfileReqResult;
import com.tmall.campus.user.biz.ProfileKeysInfo;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ProfileUpdater.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000f\u001a\u00020\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m86443d2 = {"Lcom/tmall/campus/profile/ProfileUpdater;", "", "Lcom/tmall/campus/user/biz/ProfileKeysInfo;", "getProfileConfig", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "updates", "", "updateProfileCache", "(Ljava/util/Map;)V", "", "Lcom/tmall/campus/profile/bean/ProfileReqItem;", "reqList", "", "setProfileConfigs", "(Ljava/util/List;)Z", "key", "value", "setSingleProfileConfig", "(Ljava/lang/String;Ljava/lang/String;)Z", "<init>", "()V", "biz_profile_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nProfileUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProfileUpdater.kt\ncom/tmall/campus/profile/ProfileUpdater\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,86:1\n1549#2:87\n1620#2,3:88\n1549#2:91\n1620#2,3:92\n*S KotlinDebug\n*F\n+ 1 ProfileUpdater.kt\ncom/tmall/campus/profile/ProfileUpdater\n*L\n40#1:87\n40#1:88,3\n48#1:91\n48#1:92,3\n*E\n"})
public final class ProfileUpdater {

    @NotNull
    public static final ProfileUpdater INSTANCE = new ProfileUpdater();

    @Nullable
    public final Object getProfileConfig(@NotNull Continuation<? super ProfileKeysInfo> continuation) {
        APIResponse<ProfileKeysInfo> aPIResponseExecute;
        try {
            String jSONString = JSON.toJSONString(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"imMessageNotice", "imMessageShowDetail"}));
            ProfileApiService profileApiService = (ProfileApiService) APICenter.get().create(ProfileApiService.class);
            Intrinsics.checkNotNull(jSONString);
            APICall<ProfileKeysInfo> profileConfig = profileApiService.getProfileConfig(jSONString);
            ProfileKeysInfo profileKeysInfoBody = (profileConfig == null || (aPIResponseExecute = profileConfig.execute()) == null) ? null : aPIResponseExecute.body();
            if (profileKeysInfoBody != null) {
                KVPreferences.INSTANCE.put("profileConfig", JSON.toJSONString(profileKeysInfoBody));
            }
            return profileKeysInfoBody;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void updateProfileCache(@NotNull Map<String, String> updates) {
        ArrayList arrayList;
        List<ProfileKeysInfo.ProfileItemInfo> otherProfileItemList;
        List<ProfileKeysInfo.ProfileItemInfo> profileItemList;
        Intrinsics.checkNotNullParameter(updates, "updates");
        try {
            String str = (String) KVPreferences.INSTANCE.get("profileConfig", "");
            if (str.length() > 0) {
                ProfileKeysInfo profileKeysInfo = (ProfileKeysInfo) JSON.parseObject(str, ProfileKeysInfo.class);
                ArrayList arrayList2 = null;
                if (profileKeysInfo == null || (profileItemList = profileKeysInfo.getProfileItemList()) == null) {
                    arrayList = null;
                } else {
                    List<ProfileKeysInfo.ProfileItemInfo> list = profileItemList;
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (ProfileKeysInfo.ProfileItemInfo profileItemInfo : list) {
                        String str2 = updates.get(profileItemInfo != null ? profileItemInfo.getProfileKey() : null);
                        if (str2 != null) {
                            profileItemInfo = new ProfileKeysInfo.ProfileItemInfo(profileItemInfo != null ? profileItemInfo.getProfileId() : null, profileItemInfo != null ? profileItemInfo.getProfileKey() : null, str2, profileItemInfo != null ? profileItemInfo.getProfileName() : null);
                        }
                        arrayList.add(profileItemInfo);
                    }
                }
                if (profileKeysInfo != null && (otherProfileItemList = profileKeysInfo.getOtherProfileItemList()) != null) {
                    List<ProfileKeysInfo.ProfileItemInfo> list2 = otherProfileItemList;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                    for (ProfileKeysInfo.ProfileItemInfo profileItemInfo2 : list2) {
                        String str3 = updates.get(profileItemInfo2 != null ? profileItemInfo2.getProfileKey() : null);
                        if (str3 != null) {
                            profileItemInfo2 = new ProfileKeysInfo.ProfileItemInfo(profileItemInfo2 != null ? profileItemInfo2.getProfileId() : null, profileItemInfo2 != null ? profileItemInfo2.getProfileKey() : null, str3, profileItemInfo2 != null ? profileItemInfo2.getProfileName() : null);
                        }
                        arrayList3.add(profileItemInfo2);
                    }
                    arrayList2 = arrayList3;
                }
                KVPreferences.INSTANCE.put("profileConfig", JSON.toJSONString(new ProfileKeysInfo(arrayList, arrayList2)));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean setProfileConfigs(@NotNull List<ProfileReqItem> reqList) {
        APIResponse<ProfileReqResult> aPIResponseExecute;
        ProfileReqResult profileReqResultBody;
        Boolean result;
        Intrinsics.checkNotNullParameter(reqList, "reqList");
        try {
            ProfileApiService profileApiService = (ProfileApiService) APICenter.get().create(ProfileApiService.class);
            String jSONString = JSON.toJSONString(reqList);
            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            APICall<ProfileReqResult> aPICallUpdateProfileKeys = profileApiService.updateProfileKeys(jSONString);
            if (aPICallUpdateProfileKeys == null || (aPIResponseExecute = aPICallUpdateProfileKeys.execute()) == null || (profileReqResultBody = aPIResponseExecute.body()) == null || (result = profileReqResultBody.getResult()) == null) {
                return false;
            }
            return result.booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean setSingleProfileConfig(@NotNull String key, @NotNull String value) {
        APIResponse<ProfileReqResult> aPIResponseExecute;
        ProfileReqResult profileReqResultBody;
        Boolean result;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            APICall<ProfileReqResult> aPICallUpdateProfileConfig = ((ProfileApiService) APICenter.get().create(ProfileApiService.class)).updateProfileConfig(key, value);
            if (aPICallUpdateProfileConfig == null || (aPIResponseExecute = aPICallUpdateProfileConfig.execute()) == null || (profileReqResultBody = aPIResponseExecute.body()) == null || (result = profileReqResultBody.getResult()) == null) {
                return false;
            }
            return result.booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }
}
