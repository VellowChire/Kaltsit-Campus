package com.byazt.p399gv;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.io.FileFilter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.gv.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 35, 3})
public final class C8069ju {

    /* JADX INFO: renamed from: vf */
    public static Map<String, Field> f34835vf = new HashMap();

    /* JADX INFO: renamed from: vf */
    public static void m36171vf(String str, int i) {
        if (i > 0) {
            try {
                if (C9414td.f41929dt < 7500) {
                    m36162a(str, i);
                    return;
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
                return;
            }
        }
        Function<SparseArray<Object>, Object> functionM44958w = C9420y.m44864qa().m44958w(4);
        if (functionM44958w != null) {
            functionM44958w.apply(C9289dt.m43885vf().m43888vf(100).m43890vf(Void.class).m43889vf(0, str).m43889vf(1, Integer.valueOf(i)).m43887a());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m36162a(String str, int i) {
        try {
            File[] fileArrM36172vf = m36172vf(str);
            if (fileArrM36172vf != null) {
                for (File file : fileArrM36172vf) {
                    if (Integer.parseInt(file.getName().split("-")[1]) == i) {
                        C8068i.m36154a(file);
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static File[] m36172vf(String str) {
        return new File(C8821mj.m41059vf(C9390c.getContext(), false, null).getParent() + "/pangle_p/" + str).listFiles(new FileFilter() { // from class: com.byazt.gv.ju.1
            @Override // java.io.FileFilter
            public boolean accept(File file) {
                return file != null && file.getName().matches("^version-(\\d+)$");
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static int m36161a(String str) {
        if (TextUtils.equals("com.byted.pangle", str)) {
            return C9414td.f41929dt;
        }
        return m36169t(str, 101);
    }

    /* JADX INFO: renamed from: t */
    public static int m36168t(String str) {
        if (TextUtils.equals("com.byted.pangle", str)) {
            return 7611;
        }
        return m36169t(str, 103);
    }

    /* JADX INFO: renamed from: dt */
    public static List<Integer> m36164dt(String str) {
        if (C9414td.f41929dt < 7500) {
            File[] fileArrM36172vf = m36172vf(str);
            ArrayList arrayList = new ArrayList();
            if (fileArrM36172vf != null) {
                for (File file : fileArrM36172vf) {
                    arrayList.add(Integer.valueOf(Integer.parseInt(file.getName().split("-")[1])));
                }
            }
            return arrayList;
        }
        Object objM36163dt = m36163dt(str, 110);
        if (objM36163dt instanceof List) {
            return (List) objM36163dt;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static int m36166i(String str) {
        if (TextUtils.equals("com.byted.pangle", str)) {
            return C9414td.f41929dt;
        }
        return m36169t(str, 102);
    }

    /* JADX INFO: renamed from: t */
    public static int m36169t(String str, int i) {
        Object objM36163dt = m36163dt(str, i);
        if (objM36163dt instanceof Integer) {
            return ((Integer) objM36163dt).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: dt */
    private static Object m36163dt(String str, int i) {
        try {
            Function<SparseArray<Object>, Object> functionM44958w = C9420y.m44864qa().m44958w(4);
            if (functionM44958w != null) {
                return functionM44958w.apply(C9289dt.m43885vf().m43888vf(i).m43890vf(Integer.class).m43889vf(0, str).m43887a());
            }
            return null;
        } catch (Throwable th) {
            C8826qa.m41123a("ZeusUtil", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: w */
    public static boolean m36173w(String str) {
        Object objApply;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Function<SparseArray<Object>, Object> functionM44958w = C9420y.m44864qa().m44958w(4);
            if (functionM44958w != null && (objApply = functionM44958w.apply(C9289dt.m43885vf().m43888vf(5).m43890vf(Boolean.class).m43889vf(0, str).m43887a())) != null) {
                return ((Boolean) objApply).booleanValue();
            }
        } catch (Throwable th) {
            C8826qa.m41123a("ZeusUtil", th);
        }
        return false;
    }

    /* JADX INFO: renamed from: mj */
    public static JSONObject m36167mj(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Function<SparseArray<Object>, Object> functionM44958w = C9420y.m44864qa().m44958w(4);
            if (functionM44958w != null) {
                Object objApply = functionM44958w.apply(C9289dt.m43885vf().m43888vf(13).m43890vf(JSONObject.class).m43889vf(0, str).m43887a());
                if (objApply instanceof JSONObject) {
                    return (JSONObject) objApply;
                }
            }
        } catch (Throwable th) {
            C8826qa.m41123a("ZeusUtil", th);
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m36174y(String str) {
        Object objApply;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Function<SparseArray<Object>, Object> functionM44958w = C9420y.m44864qa().m44958w(4);
            if (functionM44958w != null && (objApply = functionM44958w.apply(C9289dt.m43885vf().m43888vf(105).m43890vf(Boolean.class).m43889vf(0, str).m43887a())) != null) {
                return ((Boolean) objApply).booleanValue();
            }
        } catch (Throwable th) {
            C8826qa.m41123a("ZeusUtil", th);
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static void m36170vf() {
        try {
            Function<SparseArray<Object>, Object> functionM44958w = C9420y.m44864qa().m44958w(4);
            if (functionM44958w != null) {
                functionM44958w.apply(C9289dt.m43885vf().m43888vf(109).m43890vf(Boolean.class).m43887a());
            }
        } catch (Throwable th) {
            C8826qa.m41123a("ZeusUtil", th);
        }
    }

    /* JADX INFO: renamed from: g */
    public static ClassLoader m36165g(String str) {
        try {
            Function<SparseArray<Object>, Object> functionM44958w = C9420y.m44864qa().m44958w(4);
            if (functionM44958w != null) {
                return (ClassLoader) functionM44958w.apply(C9289dt.m43885vf().m43888vf(4).m43890vf(ClassLoader.class).m43889vf(0, str).m43887a());
            }
            return null;
        } catch (Throwable th) {
            C8826qa.m41123a("ZeusUtil", th);
            return null;
        }
    }
}
