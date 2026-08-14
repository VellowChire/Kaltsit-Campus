package com.taobao.android.virtual_thread.adapter.utils;

import com.taobao.android.virtual_thread.logger.Logger;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class Switcher {
    private final Map<String, ?> map;

    public Switcher(Map<String, ?> map) {
        this.map = map;
    }

    public int value(String str, int i) {
        Object obj = this.map.get(str);
        if (obj != null) {
            try {
                if (obj instanceof String) {
                    return Integer.parseInt((String) obj);
                }
                if (obj instanceof Integer) {
                    return ((Integer) obj).intValue();
                }
            } catch (Exception e) {
                Logger.printThrowable(e);
            }
        }
        return i;
    }

    public long value(String str, long j) {
        Object obj = this.map.get(str);
        if (obj != null) {
            try {
                if (obj instanceof String) {
                    return Long.parseLong((String) obj);
                }
                if (obj instanceof Long) {
                    return ((Long) obj).longValue();
                }
            } catch (Exception e) {
                Logger.printThrowable(e);
            }
        }
        return j;
    }

    public double value(String str, double d) {
        Object obj = this.map.get(str);
        if (obj != null) {
            try {
                if (obj instanceof String) {
                    return Double.parseDouble((String) obj);
                }
                if (obj instanceof Double) {
                    return ((Double) obj).doubleValue();
                }
            } catch (Exception e) {
                Logger.printThrowable(e);
            }
        }
        return d;
    }

    public float value(String str, float f) {
        Object obj = this.map.get(str);
        if (obj != null) {
            try {
                if (obj instanceof String) {
                    return Float.parseFloat((String) obj);
                }
                if (obj instanceof Float) {
                    return ((Float) obj).floatValue();
                }
            } catch (Exception e) {
                Logger.printThrowable(e);
            }
        }
        return f;
    }

    public String value(String str, String str2) {
        Object obj = this.map.get(str);
        return (obj == null || !(obj instanceof String)) ? str2 : (String) obj;
    }

    public boolean value(String str, boolean z) {
        Object obj = this.map.get(str);
        if (obj != null) {
            try {
                if (obj instanceof String) {
                    return Boolean.parseBoolean((String) obj);
                }
                if (obj instanceof Boolean) {
                    return ((Boolean) obj).booleanValue();
                }
            } catch (Exception e) {
                Logger.printThrowable(e);
            }
        }
        return z;
    }
}
