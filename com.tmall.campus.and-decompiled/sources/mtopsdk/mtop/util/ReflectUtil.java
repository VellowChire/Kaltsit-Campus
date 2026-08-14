package mtopsdk.mtop.util;

import com.alibaba.fastjson.JSON;
import com.alipay.sdk.p048m.p087u.C3781i;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.IMTOPDataObject;
import mtopsdk.mtop.domain.MtopRequest;

/* JADX INFO: loaded from: classes8.dex */
public class ReflectUtil {
    private static final String API_NAME = "API_NAME";
    private static final String NEED_ECODE = "NEED_ECODE";
    private static final String NEED_SESSION = "NEED_SESSION";
    private static final String ORIGINALJSON = "ORIGINALJSON";
    private static final String SERIAL_VERSION_UID = "serialVersionUID";
    private static final String TAG = "mtopsdk.ReflectUtil";
    private static final String VERSION = "VERSION";

    public static MtopRequest convertToMtopRequest(Object obj) {
        MtopRequest mtopRequest = new MtopRequest();
        if (obj != null) {
            parseParams(mtopRequest, obj);
        }
        return mtopRequest;
    }

    public static MtopRequest convertToMtopRequest(IMTOPDataObject iMTOPDataObject) {
        MtopRequest mtopRequest = new MtopRequest();
        if (iMTOPDataObject != null) {
            parseParams(mtopRequest, iMTOPDataObject);
        }
        return mtopRequest;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void parseParams(MtopRequest mtopRequest, Object obj) {
        try {
            HashMap map = new HashMap();
            Class<?> cls = obj.getClass();
            HashSet<Field> hashSet = new HashSet();
            hashSet.addAll(Arrays.asList(cls.getFields()));
            hashSet.addAll(Arrays.asList(cls.getDeclaredFields()));
            for (Field field : hashSet) {
                String name = field.getName();
                if (!name.contains("$") && !name.equals(SERIAL_VERSION_UID) && !name.equals(ORIGINALJSON)) {
                    field.setAccessible(true);
                    byte b = 0;
                    switch (name.hashCode()) {
                        case -513196083:
                            b = name.equals(NEED_SESSION) ? (byte) 3 : (byte) -1;
                            break;
                        case 397645513:
                            if (name.equals(NEED_ECODE)) {
                                b = 2;
                                break;
                            }
                            break;
                        case 1069590712:
                            if (name.equals(VERSION)) {
                                b = 1;
                                break;
                            }
                            break;
                        case 1779423664:
                            if (name.equals(API_NAME)) {
                                break;
                            }
                            break;
                        default:
                            break;
                    }
                    if (b == 0) {
                        Object obj2 = field.get(obj);
                        if (obj2 != null) {
                            mtopRequest.setApiName(obj2.toString());
                        }
                    } else if (b == 1) {
                        Object obj3 = field.get(obj);
                        if (obj3 != null) {
                            mtopRequest.setVersion(obj3.toString());
                        }
                    } else if (b == 2) {
                        mtopRequest.setNeedEcode(field.getBoolean(obj));
                    } else if (b == 3) {
                        mtopRequest.setNeedSession(field.getBoolean(obj));
                    } else {
                        Object obj4 = field.get(obj);
                        if (obj4 != null) {
                            if (obj4 instanceof String) {
                                map.put(name, obj4.toString());
                            } else {
                                map.put(name, JSON.toJSONString(obj4));
                            }
                        }
                    }
                }
            }
            mtopRequest.dataParams = map;
            mtopRequest.setData(convertMapToDataStr(map));
        } catch (Exception e) {
            TBSdkLog.m86613e(TAG, "parseParams failed.", e);
        }
    }

    public static String convertMapToDataStr(Map<String, String> map) {
        StringBuilder sb = new StringBuilder(64);
        sb.append("{");
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && value != null) {
                    try {
                        sb.append(JSON.toJSONString(key));
                        sb.append(SymbolExpUtil.SYMBOL_COLON);
                        sb.append(JSON.toJSONString(value));
                        sb.append(SymbolExpUtil.SYMBOL_COMMA);
                    } catch (Throwable th) {
                        StringBuilder sb2 = new StringBuilder(64);
                        sb2.append("[convertMapToDataStr] convert key=");
                        sb2.append(key);
                        sb2.append(",value=");
                        sb2.append(value);
                        sb2.append(" to dataStr error.");
                        TBSdkLog.m86613e(TAG, sb2.toString(), th);
                    }
                }
            }
            int length = sb.length();
            if (length > 1) {
                sb.deleteCharAt(length - 1);
            }
        }
        sb.append(C3781i.f5608d);
        return sb.toString();
    }

    @Deprecated
    public static String converMapToDataStr(Map<String, String> map) {
        return convertMapToDataStr(map);
    }

    @Deprecated
    public static Map<String, String> parseDataParams(IMTOPDataObject iMTOPDataObject) {
        if (iMTOPDataObject == null) {
            return new HashMap();
        }
        return parseFields(iMTOPDataObject, iMTOPDataObject.getClass());
    }

    @Deprecated
    private static Map<String, String> parseDataParams(Object obj) {
        if (obj == null) {
            return new HashMap();
        }
        return parseFields(obj, obj.getClass());
    }

    @Deprecated
    private static Map<String, String> parseFields(Object obj, Class<?> cls) {
        HashMap map = new HashMap();
        parseFieldsToMap(obj, cls.getDeclaredFields(), map, false);
        parseFieldsToMap(obj, cls.getFields(), map, true);
        return map;
    }

    @Deprecated
    private static void parseFieldsToMap(Object obj, Field[] fieldArr, HashMap<String, String> map, boolean z) {
        Object obj2;
        if (fieldArr == null || fieldArr.length == 0) {
            return;
        }
        String name = null;
        for (Field field : fieldArr) {
            try {
                name = field.getName();
            } catch (Throwable th) {
                TBSdkLog.m86610e(TAG, "[parseFieldsToMap]get biz param error through reflection.---" + th.toString());
                obj2 = null;
            }
            if (!excludeField(name, map, z)) {
                field.setAccessible(true);
                obj2 = field.get(obj);
                if (obj2 != null) {
                    try {
                        if (obj2 instanceof String) {
                            map.put(name, obj2.toString());
                        } else {
                            map.put(name, JSON.toJSONString(obj2));
                        }
                    } catch (Throwable th2) {
                        TBSdkLog.m86610e(TAG, "[parseFieldsToMap]transform biz param to json string error.---" + th2.toString());
                    }
                }
            }
        }
    }

    @Deprecated
    private static boolean excludeField(String str, HashMap<String, String> map, boolean z) {
        if (str.contains("$") || API_NAME.equals(str) || VERSION.equals(str) || NEED_ECODE.equals(str) || NEED_SESSION.equals(str) || SERIAL_VERSION_UID.equalsIgnoreCase(str) || ORIGINALJSON.equalsIgnoreCase(str)) {
            return true;
        }
        if (z) {
            return map.containsKey(str);
        }
        return false;
    }

    @Deprecated
    public static void parseUrlParams(MtopRequest mtopRequest, Object obj) {
        if (obj != null) {
            Object fieldValueByName = getFieldValueByName(API_NAME, obj);
            if (fieldValueByName != null) {
                mtopRequest.setApiName(fieldValueByName.toString());
            }
            Object fieldValueByName2 = getFieldValueByName(VERSION, obj);
            if (fieldValueByName2 != null) {
                mtopRequest.setVersion(fieldValueByName2.toString());
            }
            if (needEcode(obj)) {
                mtopRequest.setNeedEcode(true);
            }
            if (needSession(obj)) {
                mtopRequest.setNeedSession(true);
            }
        }
    }

    @Deprecated
    public static Object getFieldValueByName(String str, Object obj) {
        if (obj != null && str != null) {
            for (Field field : obj.getClass().getDeclaredFields()) {
                field.setAccessible(true);
                if (field.getName().equals(str)) {
                    try {
                        return field.get(obj);
                    } catch (IllegalAccessException e) {
                        TBSdkLog.m86610e(TAG, e.toString());
                    } catch (IllegalArgumentException e2) {
                        TBSdkLog.m86610e(TAG, e2.toString());
                    }
                }
            }
        }
        return null;
    }

    @Deprecated
    public static boolean needEcode(Object obj) {
        Object fieldValueByName = getFieldValueByName(NEED_ECODE, obj);
        Boolean bool = Boolean.FALSE;
        if (fieldValueByName != null) {
            bool = (Boolean) fieldValueByName;
        }
        return bool.booleanValue();
    }

    @Deprecated
    public static boolean needSession(Object obj) {
        Object fieldValueByName = getFieldValueByName(NEED_SESSION, obj);
        Boolean bool = Boolean.FALSE;
        if (fieldValueByName != null) {
            bool = (Boolean) fieldValueByName;
        }
        return bool.booleanValue();
    }

    @Deprecated
    public static boolean needJsonType(Object obj) {
        Object fieldValueByName = getFieldValueByName(ORIGINALJSON, obj);
        Boolean bool = Boolean.FALSE;
        if (fieldValueByName != null) {
            bool = (Boolean) fieldValueByName;
        }
        return bool.booleanValue();
    }
}
