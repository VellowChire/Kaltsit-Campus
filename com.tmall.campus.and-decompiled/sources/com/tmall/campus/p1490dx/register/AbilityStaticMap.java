package com.tmall.campus.p1490dx.register;

import com.alibaba.ability.IAbility;
import com.alibaba.ability.builder.AbilityBuilder;
import com.alibaba.ability.builder.AbilityBuilderBox;
import com.alibaba.ability.builder.ApiSpec;
import com.alibaba.ability.builder.IAbilityBuilder;
import com.alibaba.ability.builder.ReflexAbilityBuilder;
import com.alibaba.ability.impl.akhub.AkHubAbility;
import com.alibaba.ability.map.IMapBuilder;
import com.taobao.android.abilitykit.ability.EngineMsgAbility;
import com.taobao.android.abilitykit.ability.EngineStorageAbility;
import com.taobao.android.abilitykit.utils.AKConst;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.weex_framework.common.expection.WXExceptionConfig;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AbilityStaticMap.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\t\nB\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/dx/register/AbilityStaticMap;", "Lcom/alibaba/ability/map/IMapBuilder;", "Lcom/alibaba/ability/builder/AbilityBuilderBox;", "", "", "buildMap", "()Ljava/util/Map;", "<init>", "()V", "Companion", "InvalidBuilder", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAbilityStaticMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbilityStaticMap.kt\ncom/tmall/campus/dx/register/AbilityStaticMap\n*L\n1#1,819:1\n791#1,4:820\n791#1,4:824\n791#1,4:828\n791#1,4:832\n791#1,4:836\n791#1,4:840\n791#1,4:844\n791#1,4:848\n791#1,4:852\n791#1,4:856\n791#1,4:860\n791#1,4:864\n791#1,4:868\n791#1,4:872\n791#1,4:876\n791#1,4:880\n791#1,4:884\n*S KotlinDebug\n*F\n+ 1 AbilityStaticMap.kt\ncom/tmall/campus/dx/register/AbilityStaticMap\n*L\n23#1:820,4\n35#1:824,4\n43#1:828,4\n58#1:832,4\n73#1:836,4\n84#1:840,4\n117#1:844,4\n129#1:848,4\n146#1:852,4\n158#1:856,4\n183#1:860,4\n196#1:864,4\n210#1:868,4\n223#1:872,4\n235#1:876,4\n247#1:880,4\n263#1:884,4\n*E\n"})
public final class AbilityStaticMap implements IMapBuilder<AbilityBuilderBox> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Pair<String, AbilityBuilderBox> sInvalidPair = new Pair<>("", new AbilityBuilderBox(new InvalidBuilder(1, MapsKt__MapsKt.emptyMap()), null, 2, null));

    @Override // com.alibaba.ability.map.IMapBuilder
    @NotNull
    public Map<String, AbilityBuilderBox> buildMap() {
        Pair<String, AbilityBuilderBox> sInvalidPair2;
        Object obj;
        Pair<String, AbilityBuilderBox> sInvalidPair3;
        Pair<String, AbilityBuilderBox> sInvalidPair4;
        Pair<String, AbilityBuilderBox> sInvalidPair5;
        Pair<String, AbilityBuilderBox> sInvalidPair6;
        Pair<String, AbilityBuilderBox> sInvalidPair7;
        Object obj2;
        Pair<String, AbilityBuilderBox> sInvalidPair8;
        Pair<String, AbilityBuilderBox> sInvalidPair9;
        Pair<String, AbilityBuilderBox> sInvalidPair10;
        Pair<String, AbilityBuilderBox> sInvalidPair11;
        Pair<String, AbilityBuilderBox> sInvalidPair12;
        Pair<String, AbilityBuilderBox> sInvalidPair13;
        Pair<String, AbilityBuilderBox> sInvalidPair14;
        Pair<String, AbilityBuilderBox> sInvalidPair15;
        Pair<String, AbilityBuilderBox> sInvalidPair16;
        Pair<String, AbilityBuilderBox> sInvalidPair17;
        Pair<String, AbilityBuilderBox> sInvalidPair18;
        Pair[] pairArr = new Pair[19];
        try {
            sInvalidPair2 = TuplesKt.m86450to("clipboard", new AbilityBuilderBox(new ReflexAbilityBuilder("com.alibaba.ability.impl.clipboard.ClipboardAbility", 3, MapsKt__MapsKt.mapOf(TuplesKt.m86450to("set", new ApiSpec(2)), TuplesKt.m86450to("get", new ApiSpec(2))), null, 8, null), null, 2, null));
        } catch (NoClassDefFoundError unused) {
            sInvalidPair2 = INSTANCE.getSInvalidPair();
        }
        pairArr[0] = sInvalidPair2;
        try {
            obj = "show";
            try {
                sInvalidPair3 = TuplesKt.m86450to("abilityHub", new AbilityBuilderBox(new AbilityBuilder(AkHubAbility.class, 3, null, 4, null), null, 2, null));
            } catch (NoClassDefFoundError unused2) {
                sInvalidPair3 = INSTANCE.getSInvalidPair();
            }
        } catch (NoClassDefFoundError unused3) {
            obj = "show";
        }
        pairArr[1] = sInvalidPair3;
        try {
            sInvalidPair4 = TuplesKt.m86450to("mtop", new AbilityBuilderBox(new ReflexAbilityBuilder("com.alibaba.ability.impl.mtop.MtopAbility", 3, MapsKt__MapsKt.mapOf(TuplesKt.m86450to("send", new ApiSpec(2)), TuplesKt.m86450to("requestData", new ApiSpec(2)), TuplesKt.m86450to("isSupportAccountSite", new ApiSpec(2)), TuplesKt.m86450to("prefetchData", new ApiSpec(2)), TuplesKt.m86450to("requestStream", new ApiSpec(2))), null, 8, null), null, 2, null));
        } catch (NoClassDefFoundError unused4) {
            sInvalidPair4 = INSTANCE.getSInvalidPair();
        }
        pairArr[2] = sInvalidPair4;
        try {
            sInvalidPair5 = TuplesKt.m86450to(WXExceptionConfig.KEY_MTOP, new AbilityBuilderBox(new ReflexAbilityBuilder("com.alibaba.ability.impl.mtop.MtopAbility", 3, MapsKt__MapsKt.mapOf(TuplesKt.m86450to("send", new ApiSpec(2)), TuplesKt.m86450to("requestData", new ApiSpec(2)), TuplesKt.m86450to("isSupportAccountSite", new ApiSpec(2)), TuplesKt.m86450to("prefetchData", new ApiSpec(2)), TuplesKt.m86450to("requestStream", new ApiSpec(2))), null, 8, null), null, 2, null));
        } catch (NoClassDefFoundError unused5) {
            sInvalidPair5 = INSTANCE.getSInvalidPair();
        }
        pairArr[3] = sInvalidPair5;
        try {
            sInvalidPair6 = TuplesKt.m86450to("telephone", new AbilityBuilderBox(new ReflexAbilityBuilder("com.alibaba.ability.impl.telephone.TelePhoneAbility", 3, MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("call", new ApiSpec(2))), null, 8, null), null, 2, null));
        } catch (NoClassDefFoundError unused6) {
            sInvalidPair6 = INSTANCE.getSInvalidPair();
        }
        pairArr[4] = sInvalidPair6;
        try {
            sInvalidPair7 = TuplesKt.m86450to("Tel", new AbilityBuilderBox(new ReflexAbilityBuilder("com.alibaba.ability.impl.telephone.TelePhoneAbility", 3, MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("call", new ApiSpec(2))), null, 8, null), null, 2, null));
        } catch (NoClassDefFoundError unused7) {
            sInvalidPair7 = INSTANCE.getSInvalidPair();
        }
        pairArr[5] = sInvalidPair7;
        pairArr[6] = TuplesKt.m86450to("EngineStorage", new AbilityBuilderBox(new AbilityBuilder(EngineStorageAbility.class, 3, MapsKt__MapsKt.mapOf(TuplesKt.m86450to("get", new ApiSpec(2)), TuplesKt.m86450to("set", new ApiSpec(2)), TuplesKt.m86450to(EngineStorageAbility.API_REMOVE, new ApiSpec(2)))), SetsKt__SetsJVMKt.setOf("dx")));
        pairArr[7] = TuplesKt.m86450to("DXEngineMessageCenter", new AbilityBuilderBox(new AbilityBuilder(EngineMsgAbility.class, 3, MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to(EngineMsgAbility.UNSUBSCRIBE_, new ApiSpec(2)))), SetsKt__SetsJVMKt.setOf("dx")));
        try {
            obj2 = obj;
            try {
                sInvalidPair8 = TuplesKt.m86450to("Alert", new AbilityBuilderBox(new ReflexAbilityBuilder("com.tmall.campus.dx.impl.AlertAbility", 3, MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to(obj2, new ApiSpec(1))), "com.taobao.android.abilityidl.ability.AlertAbilityWrapper"), null, 2, null));
            } catch (NoClassDefFoundError unused8) {
                sInvalidPair8 = INSTANCE.getSInvalidPair();
            }
        } catch (NoClassDefFoundError unused9) {
            obj2 = obj;
        }
        pairArr[8] = sInvalidPair8;
        try {
            sInvalidPair9 = TuplesKt.m86450to("navigator", new AbilityBuilderBox(new ReflexAbilityBuilder("com.tmall.campus.dx.impl.NavigatorAbility", 3, MapsKt__MapsKt.mapOf(TuplesKt.m86450to("openURL", new ApiSpec(1)), TuplesKt.m86450to("openExternalURL", new ApiSpec(1)), TuplesKt.m86450to("close", new ApiSpec(1)), TuplesKt.m86450to(AtomString.ATOM_EXT_replace, new ApiSpec(1)), TuplesKt.m86450to("setSystemBackBlockListener", new ApiSpec(1)), TuplesKt.m86450to("removeSystemBackBlockListener", new ApiSpec(1))), "com.taobao.android.abilityidl.ability.NavigatorAbilityWrapper"), null, 2, null));
        } catch (NoClassDefFoundError unused10) {
            sInvalidPair9 = INSTANCE.getSInvalidPair();
        }
        pairArr[9] = sInvalidPair9;
        try {
            sInvalidPair10 = TuplesKt.m86450to("toast", new AbilityBuilderBox(new ReflexAbilityBuilder("com.tmall.campus.dx.impl.ToastAbility", 3, MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to(obj2, new ApiSpec(1))), "com.taobao.android.abilityidl.ability.ToastAbilityWrapper"), null, 2, null));
        } catch (NoClassDefFoundError unused11) {
            sInvalidPair10 = INSTANCE.getSInvalidPair();
        }
        pairArr[10] = sInvalidPair10;
        try {
            sInvalidPair11 = TuplesKt.m86450to("screen", new AbilityBuilderBox(new ReflexAbilityBuilder("com.alibaba.ability.impl.screen.ScreenAbility", 3, MapsKt__MapsKt.mapOf(TuplesKt.m86450to("keepOn", new ApiSpec(1)), TuplesKt.m86450to("getOrientation", new ApiSpec(2)), TuplesKt.m86450to("getInfo", new ApiSpec(2)), TuplesKt.m86450to("getStatusBarHeight", new ApiSpec(2)), TuplesKt.m86450to("getBrightness", new ApiSpec(2)), TuplesKt.m86450to("requestBrightness", new ApiSpec(2)), TuplesKt.m86450to("setBrightness", new ApiSpec(1)), TuplesKt.m86450to("setCaptureEnabledForAndroid", new ApiSpec(1)), TuplesKt.m86450to("setCaptureEnabled", new ApiSpec(1)), TuplesKt.m86450to("setOrientation", new ApiSpec(1)), TuplesKt.m86450to("setCaptureListener", new ApiSpec(2)), TuplesKt.m86450to("unsetCaptureListener", new ApiSpec(2)), TuplesKt.m86450to("setOrientationListener", new ApiSpec(2)), TuplesKt.m86450to("unsetOrientationListener", new ApiSpec(2))), "com.taobao.android.abilityidl.ability.ScreenAbilityWrapper"), null, 2, null));
        } catch (NoClassDefFoundError unused12) {
            sInvalidPair11 = INSTANCE.getSInvalidPair();
        }
        pairArr[11] = sInvalidPair11;
        try {
            sInvalidPair12 = TuplesKt.m86450to(DXRecyclerLayout.LOAD_MORE_LOADING_STRING, new AbilityBuilderBox(new ReflexAbilityBuilder("com.tmall.campus.dx.impl.LoadingAbility", 3, MapsKt__MapsKt.mapOf(TuplesKt.m86450to(obj2, new ApiSpec(1)), TuplesKt.m86450to(AKConst.API_HIDE, new ApiSpec(1))), "com.taobao.android.abilityidl.ability.LoadingAbilityWrapper"), null, 2, null));
        } catch (NoClassDefFoundError unused13) {
            sInvalidPair12 = INSTANCE.getSInvalidPair();
        }
        pairArr[12] = sInvalidPair12;
        try {
            sInvalidPair13 = TuplesKt.m86450to("kvStorage", new AbilityBuilderBox(new ReflexAbilityBuilder("com.tmall.campus.dx.impl.KVStorageAbility", 3, MapsKt__MapsKt.mapOf(TuplesKt.m86450to("setItem", new ApiSpec(2)), TuplesKt.m86450to("getItem", new ApiSpec(2)), TuplesKt.m86450to("removeItem", new ApiSpec(2))), "com.taobao.android.abilityidl.ability.KVStorageAbilityWrapper"), null, 2, null));
        } catch (NoClassDefFoundError unused14) {
            sInvalidPair13 = INSTANCE.getSInvalidPair();
        }
        pairArr[13] = sInvalidPair13;
        try {
            sInvalidPair14 = TuplesKt.m86450to("location", new AbilityBuilderBox(new ReflexAbilityBuilder("com.tmall.campus.dx.impl.LocationAbility", 3, MapsKt__MapsKt.mapOf(TuplesKt.m86450to("request", new ApiSpec(2)), TuplesKt.m86450to("getCache", new ApiSpec(2))), "com.taobao.android.abilityidl.ability.LocationAbilityWrapper"), null, 2, null));
        } catch (NoClassDefFoundError unused15) {
            sInvalidPair14 = INSTANCE.getSInvalidPair();
        }
        pairArr[14] = sInvalidPair14;
        try {
            sInvalidPair15 = TuplesKt.m86450to("user", new AbilityBuilderBox(new ReflexAbilityBuilder("com.alibaba.ability.impl.user.UserAbility", 3, MapsKt__MapsKt.mapOf(TuplesKt.m86450to("isLogin", new ApiSpec(2)), TuplesKt.m86450to("login", new ApiSpec(1))), null, 8, null), null, 2, null));
        } catch (NoClassDefFoundError unused16) {
            sInvalidPair15 = INSTANCE.getSInvalidPair();
        }
        pairArr[15] = sInvalidPair15;
        try {
            sInvalidPair16 = TuplesKt.m86450to("ScanCode", new AbilityBuilderBox(new ReflexAbilityBuilder("com.tmall.campus.dx.impl.ScanCodeAbility", 3, MapsKt__MapsJVMKt.mapOf(TuplesKt.m86450to("scan", new ApiSpec(1))), "com.taobao.android.abilityidl.ability.ScanCodeAbilityWrapper"), null, 2, null));
        } catch (NoClassDefFoundError unused17) {
            sInvalidPair16 = INSTANCE.getSInvalidPair();
        }
        pairArr[16] = sInvalidPair16;
        try {
            sInvalidPair17 = TuplesKt.m86450to("Orange", new AbilityBuilderBox(new ReflexAbilityBuilder("com.alibaba.ability.impl.orange.OrangeAbility", 3, MapsKt__MapsKt.mapOf(TuplesKt.m86450to("get", new ApiSpec(2)), TuplesKt.m86450to("getStandardGroup", new ApiSpec(2)), TuplesKt.m86450to("getCustomGroup", new ApiSpec(2)), TuplesKt.m86450to("getIndexAndConfigs", new ApiSpec(2)), TuplesKt.m86450to("downloadConfigWithParams", new ApiSpec(2))), "com.taobao.android.abilityidl.ability.OrangeAbilityWrapper"), null, 2, null));
        } catch (NoClassDefFoundError unused18) {
            sInvalidPair17 = INSTANCE.getSInvalidPair();
        }
        pairArr[17] = sInvalidPair17;
        try {
            sInvalidPair18 = TuplesKt.m86450to("OrangeListener", new AbilityBuilderBox(new ReflexAbilityBuilder("com.alibaba.ability.impl.orange.OrangeListenerAbility", 3, MapsKt__MapsKt.mapOf(TuplesKt.m86450to("setListener", new ApiSpec(2)), TuplesKt.m86450to("unsetListener", new ApiSpec(2))), "com.taobao.android.abilityidl.ability.OrangeListenerAbilityWrapper"), null, 2, null));
        } catch (NoClassDefFoundError unused19) {
            sInvalidPair18 = INSTANCE.getSInvalidPair();
        }
        pairArr[18] = sInvalidPair18;
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    /* JADX INFO: compiled from: AbilityStaticMap.kt */
    @Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R&\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00120\u00118\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/dx/register/AbilityStaticMap$InvalidBuilder;", "Lcom/alibaba/ability/builder/IAbilityBuilder;", "Lcom/alibaba/ability/IAbility;", "build", "()Lcom/alibaba/ability/IAbility;", "", "api", "", "canIUse", "(Ljava/lang/String;)Z", "", "lifeCycle", "I", "getLifeCycle", "()I", "setLifeCycle", "(I)V", "", "Lcom/alibaba/ability/builder/ApiSpec;", "apiSpecs", "Ljava/util/Map;", "getApiSpecs", "()Ljava/util/Map;", "<init>", "(ILjava/util/Map;)V", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0})
    public static final class InvalidBuilder implements IAbilityBuilder {

        @NotNull
        public final Map<String, ApiSpec> apiSpecs;
        public int lifeCycle;

        @Override // com.alibaba.ability.builder.IAbilityBuilder
        @Nullable
        public IAbility build() {
            return null;
        }

        @Override // com.alibaba.ability.builder.IAbilityBuilder
        public boolean canIUse(@NotNull String api) {
            Intrinsics.checkNotNullParameter(api, "api");
            return true;
        }

        public InvalidBuilder(int i, @NotNull Map<String, ApiSpec> apiSpecs) {
            Intrinsics.checkNotNullParameter(apiSpecs, "apiSpecs");
            this.lifeCycle = i;
            this.apiSpecs = apiSpecs;
        }

        @Override // com.alibaba.ability.builder.IAbilityBuilder
        public int getApiThreadMode(@NotNull String str) {
            return IAbilityBuilder.DefaultImpls.getApiThreadMode(this, str);
        }

        @Override // com.alibaba.ability.builder.IAbilityBuilder
        public int getLifeCycle() {
            return this.lifeCycle;
        }
    }

    /* JADX INFO: compiled from: AbilityStaticMap.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R(\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0002\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m86443d2 = {"Lcom/tmall/campus/dx/register/AbilityStaticMap$Companion;", "", "()V", "sInvalidPair", "Lkotlin/Pair;", "", "Lcom/alibaba/ability/builder/AbilityBuilderBox;", "getSInvalidPair$annotations", "getSInvalidPair", "()Lkotlin/Pair;", "campus_dx_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final Pair<String, AbilityBuilderBox> getSInvalidPair() {
            return AbilityStaticMap.sInvalidPair;
        }
    }
}
