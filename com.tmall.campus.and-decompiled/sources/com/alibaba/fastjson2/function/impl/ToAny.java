package com.alibaba.fastjson2.function.impl;

import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.function.Function;
import com.alibaba.fastjson2.util.TypeUtils;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class ToAny implements Function {
    public Object defaultValue;
    public final Class targetClass;

    public ToAny(Class cls) {
        this(cls, null);
    }

    public ToAny(Class cls, Object obj) {
        this.targetClass = cls;
        this.defaultValue = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.alibaba.fastjson2.function.Function
    public Object apply(Object obj) {
        if (obj == null) {
            return this.defaultValue;
        }
        if (this.targetClass.isInstance(obj)) {
            return obj;
        }
        Class cls = this.targetClass;
        if (cls == String.class) {
            return obj.toString();
        }
        if (cls == BigDecimal.class) {
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue() ? BigDecimal.ONE : BigDecimal.ZERO;
            }
            if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof AtomicInteger) || (obj instanceof AtomicLong)) {
                return BigDecimal.valueOf(((Number) obj).longValue());
            }
            if ((obj instanceof Float) || (obj instanceof Double)) {
                return TypeUtils.toBigDecimal(((Number) obj).doubleValue());
            }
            if (obj instanceof BigInteger) {
                return new BigDecimal((BigInteger) obj);
            }
            if (obj instanceof String) {
                return new BigDecimal((String) obj);
            }
        } else if (cls == BigInteger.class) {
            if (obj instanceof Boolean) {
                return ((Boolean) obj).booleanValue() ? BigInteger.ONE : BigInteger.ZERO;
            }
            if ((obj instanceof Byte) || (obj instanceof Short) || (obj instanceof Integer) || (obj instanceof Long) || (obj instanceof AtomicInteger) || (obj instanceof AtomicLong) || (obj instanceof Float) || (obj instanceof Double)) {
                return BigInteger.valueOf(((Number) obj).longValue());
            }
            if (obj instanceof BigDecimal) {
                return ((BigDecimal) obj).toBigInteger();
            }
        } else {
            if (cls == Boolean.class) {
                if (obj instanceof Number) {
                    return Boolean.valueOf(((Number) obj).intValue() == 1);
                }
                if (obj instanceof String) {
                    switch ((String) obj) {
                        case "F":
                        case "N":
                        case "NO":
                        case "No":
                        case "no":
                        case "FALSE":
                        case "False":
                        case "false":
                            return Boolean.FALSE;
                        case "T":
                        case "Y":
                        case "YES":
                        case "Yes":
                        case "yes":
                        case "TRUE":
                        case "True":
                        case "true":
                            return Boolean.TRUE;
                        case "null":
                            return this.defaultValue;
                    }
                }
            } else if (cls == Byte.class) {
                if (obj instanceof Boolean) {
                    return Byte.valueOf(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
                }
                if (obj instanceof Number) {
                    return Byte.valueOf(((Number) obj).byteValue());
                }
            } else if (cls == Double.class) {
                if (obj instanceof Number) {
                    return Double.valueOf(((Number) obj).doubleValue());
                }
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return this.defaultValue;
                    }
                    return Double.valueOf(Double.parseDouble(str));
                }
                if (obj instanceof List) {
                    List list = (List) obj;
                    JSONArray jSONArray = new JSONArray(list.size());
                    for (int i = 0; i < list.size(); i++) {
                        jSONArray.add(apply(list.get(i)));
                    }
                    return jSONArray;
                }
                if (obj instanceof Boolean) {
                    return Double.valueOf(((Boolean) obj).booleanValue() ? 1.0d : 0.0d);
                }
            } else if (cls == Float.class) {
                if (obj instanceof Boolean) {
                    return Float.valueOf(((Boolean) obj).booleanValue() ? 1.0f : 0.0f);
                }
                if (obj instanceof Number) {
                    return Float.valueOf(((Number) obj).floatValue());
                }
            } else if (cls == Integer.class) {
                if (obj instanceof Boolean) {
                    return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                }
                if (obj instanceof Number) {
                    return Integer.valueOf(((Number) obj).intValue());
                }
            } else if (cls == Long.class) {
                if (obj instanceof Boolean) {
                    return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
                }
                if (obj instanceof Number) {
                    return Long.valueOf(((Number) obj).longValue());
                }
            } else if (cls == Short.class) {
                if (obj instanceof Boolean) {
                    return Short.valueOf(((Boolean) obj).booleanValue() ? (short) 1 : (short) 0);
                }
                if (obj instanceof Number) {
                    return Short.valueOf(((Number) obj).shortValue());
                }
            } else if (cls == Number.class) {
                if (obj instanceof Boolean) {
                    return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
                }
                if (obj instanceof Number) {
                    return obj;
                }
            }
        }
        throw new JSONException("can not cast to " + this.targetClass.getName() + TextNode.PADDING_TEXT + obj.getClass());
    }
}
