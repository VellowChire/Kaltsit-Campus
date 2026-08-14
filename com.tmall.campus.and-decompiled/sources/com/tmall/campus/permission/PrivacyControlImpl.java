package com.tmall.campus.permission;

import android.content.Context;
import com.alibaba.android.intl.privacy.interfaces.PrivacyControlInterface;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PrivacyControlImpl.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016J\f\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\bH\u0016J\f\u0010\t\u001a\u0006\u0012\u0002\b\u00030\bH\u0016J\f\u0010\n\u001a\u0006\u0012\u0002\b\u00030\bH\u0016J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/permission/PrivacyControlImpl;", "Lcom/alibaba/android/intl/privacy/interfaces/PrivacyControlInterface;", "()V", "agreePrivacy", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "getDefaultMainActivityClass", "Ljava/lang/Class;", "getPrivacyDialogActivityClass", "getPrivacyStartupActivityClass", "isNeedShowPrivacyDialog", "", "Companion", "campus_permission_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PrivacyControlImpl implements PrivacyControlInterface {
    @Override // com.alibaba.android.intl.privacy.interfaces.PrivacyControlInterface
    @NotNull
    public Class<?> getPrivacyDialogActivityClass() {
        return CPrivacyDialogActivity.class;
    }

    @Override // com.alibaba.android.intl.privacy.interfaces.PrivacyControlInterface
    @NotNull
    public Class<?> getPrivacyStartupActivityClass() {
        return CPrivacyStartupActivity.class;
    }

    @Override // com.alibaba.android.intl.privacy.interfaces.PrivacyControlInterface
    public void agreePrivacy(@Nullable Context context) {
        KVPreferences.INSTANCE.put("AGREE_PRIVACY", Boolean.TRUE);
    }

    @Override // com.alibaba.android.intl.privacy.interfaces.PrivacyControlInterface
    public boolean isNeedShowPrivacyDialog(@Nullable Context context) {
        return !((Boolean) KVPreferences.INSTANCE.get("AGREE_PRIVACY", Boolean.FALSE)).booleanValue();
    }

    @Override // com.alibaba.android.intl.privacy.interfaces.PrivacyControlInterface
    @NotNull
    public Class<?> getDefaultMainActivityClass() {
        return RTPermissions.INSTANCE.getLauncherActivityClass$campus_permission_release();
    }
}
