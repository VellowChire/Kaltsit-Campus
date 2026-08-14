package com.tmall.campus.p1499ui.util;

import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.tmall.campus.utils.DateUtil;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BeanUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0001J\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0001J1\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\u0001H\u0002¢\u0006\u0002\u0010\r¨\u0006\u000e"}, m86443d2 = {"Lcom/tmall/campus/ui/util/BeanUtils;", "", "()V", "beanListToMap", "", "", "bean", "beanToMap", "processFields", ProtocolConst.KEY_FIELDS, "", "Ljava/lang/reflect/Field;", "beanInstance", "([Ljava/lang/reflect/Field;Ljava/lang/Object;)Ljava/util/Map;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class BeanUtils {

    @NotNull
    public static final BeanUtils INSTANCE = new BeanUtils();

    @NotNull
    public final Map<String, String> beanToMap(@NotNull Object bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        HashMap map = new HashMap();
        try {
            Field[] declaredFields = bean.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                field.setAccessible(true);
                if (field.get(bean) != null) {
                    String name = field.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    map.put(name, field.get(bean).toString());
                }
            }
            map.put("timeUserTrack", DateUtil.INSTANCE.getCurrentTime());
        } catch (IllegalAccessException e) {
            e.printStackTrace();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return map;
    }

    @Nullable
    public final Map<String, String> beanListToMap(@NotNull Object bean) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        try {
            Field[] declaredFields = bean.getClass().getDeclaredFields();
            BeanUtils beanUtils = INSTANCE;
            Intrinsics.checkNotNull(declaredFields);
            return beanUtils.processFields(declaredFields, bean);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final Map<String, String> processFields(Field[] fields, Object beanInstance) {
        String string;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Field field : fields) {
            try {
                field.setAccessible(true);
                String name = field.getName();
                try {
                    Object obj = field.get(beanInstance);
                    if (obj != null) {
                        if (obj instanceof List) {
                            if (true ^ ((Collection) obj).isEmpty()) {
                                string = CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.filterNotNull((Iterable) obj), ", ", "[", "]", 0, null, new Function1<Object, CharSequence>() { // from class: com.tmall.campus.ui.util.BeanUtils$processFields$stringValue$1
                                    /* JADX WARN: Can't rename method to resolve collision */
                                    @Override // kotlin.jvm.functions.Function1
                                    @NotNull
                                    public final CharSequence invoke(@NotNull Object item) {
                                        Intrinsics.checkNotNullParameter(item, "item");
                                        return String.valueOf(BeanUtils.INSTANCE.beanListToMap(item));
                                    }
                                }, 24, null);
                            } else {
                                string = "[]";
                            }
                        } else {
                            string = obj.toString();
                        }
                        Intrinsics.checkNotNull(name);
                        linkedHashMap.put(name, string);
                    }
                } catch (IllegalAccessException e) {
                    e = e;
                    e.printStackTrace();
                }
            } catch (IllegalAccessException e2) {
                e = e2;
            }
        }
        return linkedHashMap;
    }
}
