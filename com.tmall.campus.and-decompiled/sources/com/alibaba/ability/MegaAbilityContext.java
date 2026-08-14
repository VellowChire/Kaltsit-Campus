package com.alibaba.ability;

import android.app.Activity;
import android.content.Context;
import com.alibaba.ability.env.AbilityContext;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MegaAbilityContext.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m86443d2 = {"Lcom/alibaba/ability/MegaAbilityContext;", "", "Companion", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class MegaAbilityContext {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MegaAbilityContext.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u0010\u0010\u0005\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/alibaba/ability/MegaAbilityContext$Companion;", "", "()V", "BUSINESS_ID", "", AtomString.ATOM_EXT_create, "Lcom/alibaba/ability/env/AbilityContext;", "activity", "Landroid/app/Activity;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "megability_interface_withMetaRelease"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AbilityContext create() {
            return create((Activity) null);
        }

        @NotNull
        public final AbilityContext create(@Nullable Activity activity) {
            if (!(activity instanceof Context)) {
                activity = null;
            }
            return create((Context) activity);
        }

        @NotNull
        public final AbilityContext create(@Nullable Context context) {
            AbilityEnv abilityEnv = new AbilityEnv("mega_native", null, 2, null);
            abilityEnv.setAdapter(new AbilityHubAdapter(abilityEnv));
            abilityEnv.withContext(context);
            Unit unit = Unit.INSTANCE;
            return new AbilityContext(abilityEnv);
        }
    }
}
