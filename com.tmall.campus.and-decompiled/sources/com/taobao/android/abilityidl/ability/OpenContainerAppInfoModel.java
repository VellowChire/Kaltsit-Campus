package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.Map;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OpenContainer.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class OpenContainerAppInfoModel {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @JvmField
    @Nullable
    public String appID;

    @JvmStatic
    @Nullable
    public static final OpenContainerAppInfoModel createInstanceOrNull() {
        return Companion.createInstanceOrNull();
    }

    private OpenContainerAppInfoModel() {
    }

    public /* synthetic */ OpenContainerAppInfoModel(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public OpenContainerAppInfoModel(@Nullable Map<String, ? extends Object> map) {
        this();
        this.appID = MegaUtils.getStringValueOrDefault(map, "appID", null);
    }

    /* JADX INFO: compiled from: OpenContainer.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @Nullable
        public final OpenContainerAppInfoModel createInstanceOrNull() {
            return new OpenContainerAppInfoModel((DefaultConstructorMarker) null);
        }
    }
}
