package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Permission.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class PermissionRequestParams {

    @JvmField
    @NotNull
    public String description;

    @JvmField
    @NotNull
    public List<String> permissions;

    @JvmField
    @NotNull
    public String privacyID;

    @JvmField
    public int silenceTime;

    public PermissionRequestParams() {
        this.permissions = CollectionsKt__CollectionsKt.emptyList();
        this.privacyID = "";
        this.description = "";
        this.silenceTime = 1;
    }

    public PermissionRequestParams(@Nullable Map<String, ? extends Object> map) {
        this();
        List<Object> listValueOrDefault = MegaUtils.getListValueOrDefault(map, "permissions");
        if (listValueOrDefault == null) {
            throw new RuntimeException("permissions 参数必传！");
        }
        List<Object> list = listValueOrDefault;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                String strCast2Enum = PermissionKeyType.Companion.cast2Enum((String) (next instanceof String ? next : null));
                if (strCast2Enum == null) {
                    throw new RuntimeException("permissions 参数类型错误， 必须是 List<PermissionKeyType> 类型！");
                }
                arrayList.add(strCast2Enum);
            } else {
                this.permissions = arrayList;
                String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, "privacyID", null);
                if (stringValueOrDefault == null) {
                    throw new RuntimeException("privacyID 参数必传！");
                }
                this.privacyID = stringValueOrDefault;
                String stringValueOrDefault2 = MegaUtils.getStringValueOrDefault(map, "description", null);
                if (stringValueOrDefault2 == null) {
                    throw new RuntimeException("description 参数必传！");
                }
                this.description = stringValueOrDefault2;
                Integer intValueOrDefault = MegaUtils.getIntValueOrDefault(map, "silenceTime", 1);
                this.silenceTime = intValueOrDefault != null ? intValueOrDefault.intValue() : 1;
                return;
            }
        }
    }
}
