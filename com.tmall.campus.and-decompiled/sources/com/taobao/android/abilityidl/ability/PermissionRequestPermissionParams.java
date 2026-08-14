package com.taobao.android.abilityidl.ability;

import com.alibaba.ability.MegaUtils;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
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
public final class PermissionRequestPermissionParams {

    @JvmField
    @NotNull
    public String bizName;

    @JvmField
    @Nullable
    public String message;

    @JvmField
    @NotNull
    public List<String> permissions;

    @JvmField
    public int timeInterval;

    public PermissionRequestPermissionParams() {
        this.permissions = CollectionsKt__CollectionsKt.emptyList();
        this.bizName = "";
        this.timeInterval = 1;
    }

    public PermissionRequestPermissionParams(@Nullable Map<String, ? extends Object> map) {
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
                String strCast2Enum = PermissionType.Companion.cast2Enum((String) (next instanceof String ? next : null));
                if (strCast2Enum == null) {
                    throw new RuntimeException("permissions 参数类型错误， 必须是 List<PermissionType> 类型！");
                }
                arrayList.add(strCast2Enum);
            } else {
                this.permissions = arrayList;
                String stringValueOrDefault = MegaUtils.getStringValueOrDefault(map, ProtocolConst.KEY_BIZNAME, null);
                if (stringValueOrDefault == null) {
                    throw new RuntimeException("bizName 参数必传！");
                }
                this.bizName = stringValueOrDefault;
                this.message = MegaUtils.getStringValueOrDefault(map, "message", null);
                Integer intValueOrDefault = MegaUtils.getIntValueOrDefault(map, "timeInterval", 1);
                this.timeInterval = intValueOrDefault != null ? intValueOrDefault.intValue() : 1;
                return;
            }
        }
    }
}
