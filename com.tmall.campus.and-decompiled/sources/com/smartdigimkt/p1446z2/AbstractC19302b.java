package com.smartdigimkt.p1446z2;

import android.os.Bundle;
import android.util.Log;
import com.smartdigimkt.sdk.core.bridge.entity.BaseInfoEntity;
import com.smartdigimkt.sdk.core.bridge.entity.BiddingResultInfoEntity;
import com.smartdigimkt.sdk.core.bridge.entity.DataField;
import com.smartdigimkt.sdk.core.bridge.entity.OfferInfoEntity;
import com.smartdigimkt.sdk.core.bridge.entity.RequestInfoEntity;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.smartdigimkt.z2.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19302b {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap f71123a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a */
    public static BaseInfoEntity m78403a(Bundle bundle, Class cls) {
        try {
            BaseInfoEntity baseInfoEntity = (BaseInfoEntity) cls.getDeclaredConstructor(null).newInstance(null);
            for (C19301a c19301a : m78405a(cls)) {
                Object objM78404a = m78404a(bundle, c19301a.f71122b, c19301a.f71121a.getType());
                if (objM78404a != null) {
                    try {
                        if (objM78404a instanceof Bundle) {
                            objM78404a = m78403a((Bundle) objM78404a, c19301a.f71121a.getType());
                        }
                        c19301a.f71121a.set(baseInfoEntity, objM78404a);
                    } catch (Throwable th) {
                        Log.e("EntityParser", "parse() >>> field set failed.", th);
                    }
                }
            }
            return baseInfoEntity;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static List m78405a(Class cls) {
        List list = (List) f71123a.get(cls);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : cls.getDeclaredFields()) {
            DataField dataField = (DataField) field.getAnnotation(DataField.class);
            if (dataField != null) {
                field.setAccessible(true);
                arrayList.add(new C19301a(field, dataField.value()));
            }
        }
        f71123a.put(cls, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static Object m78404a(Bundle bundle, String str, Class cls) {
        if (cls == String.class) {
            return bundle.getString(str);
        }
        if (cls == String[].class) {
            return bundle.getStringArray(str);
        }
        if (cls != Integer.TYPE && cls != Integer.class) {
            if (cls != Boolean.TYPE && cls != Boolean.class) {
                if (cls != Long.TYPE && cls != Long.class) {
                    if (cls != Double.TYPE && cls != Double.class) {
                        if (cls != Float.TYPE && cls != Float.class) {
                            if (cls != Byte.TYPE && cls != Byte.class) {
                                if (cls != Short.TYPE && cls != Short.class) {
                                    if (cls != Bundle.class && cls != RequestInfoEntity.class && cls != OfferInfoEntity.class) {
                                        if (cls == BiddingResultInfoEntity.class) {
                                            return bundle.getBundle(str);
                                        }
                                        Log.e("EntityParser", "getFromBundle() >>> unsupported type: " + cls);
                                        return null;
                                    }
                                    return bundle.getBundle(str);
                                }
                                return Short.valueOf(bundle.getShort(str));
                            }
                            return Byte.valueOf(bundle.getByte(str));
                        }
                        return Float.valueOf(bundle.getFloat(str));
                    }
                    return Double.valueOf(bundle.getDouble(str));
                }
                return Long.valueOf(bundle.getLong(str));
            }
            return Boolean.valueOf(bundle.getBoolean(str));
        }
        return Integer.valueOf(bundle.getInt(str));
    }
}
