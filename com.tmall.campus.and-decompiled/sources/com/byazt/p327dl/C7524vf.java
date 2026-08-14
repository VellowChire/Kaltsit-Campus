package com.byazt.p327dl;

import android.text.TextUtils;
import com.byazt.p481ki.InterfaceC8616a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.xlh.InterfaceC10751t;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: com.byazt.dl.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1604, 16})
public class C7524vf implements InterfaceC8616a {

    /* JADX INFO: renamed from: vf */
    public static volatile C7524vf f31930vf;

    /* JADX INFO: renamed from: vf */
    public static C7524vf m32199vf() {
        if (f31930vf == null) {
            synchronized (C7524vf.class) {
                try {
                    if (f31930vf == null) {
                        f31930vf = new C7524vf();
                    }
                } finally {
                }
            }
        }
        return f31930vf;
    }

    @Override // com.byazt.p481ki.InterfaceC8616a
    /* JADX INFO: renamed from: a */
    public String mo32200a() {
        return "ugen_render";
    }

    @Override // com.byazt.p481ki.InterfaceC8616a
    /* JADX INFO: renamed from: vf */
    public String mo32201vf(String str, String str2) {
        int i = C10726dt.m52709vf(str2, mo32200a()).get(str, 0);
        if (i == 0 && (str.equals("h5_render_success") || str.equals("h5_render_fail") || str.equals("native_render_success") || str.equals("native_render_fail"))) {
            return "0";
        }
        return String.valueOf(i);
    }

    @Override // com.byazt.p481ki.InterfaceC8616a
    /* JADX INFO: renamed from: vf */
    public void mo32202vf(String str, String str2, String str3) {
        InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(str3, mo32200a());
        synchronized (interfaceC10751tM52709vf) {
            try {
                if (str.equals("h5_render_success") || str.equals("h5_render_fail")) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet(interfaceC10751tM52709vf.get("key_h5_render_result_list", new HashSet()));
                    if (linkedHashSet.size() >= 100) {
                        Iterator it = linkedHashSet.iterator();
                        while (it.hasNext()) {
                            String str4 = (String) it.next();
                            if (TextUtils.isEmpty(str4)) {
                                it.remove();
                            } else {
                                if ((System.currentTimeMillis() - Long.parseLong(str4.substring(0, str4.length() - 1))) / 3600000.0d <= 168.0d && linkedHashSet.size() < 100) {
                                    break;
                                }
                                it.remove();
                                if (str4.endsWith("0")) {
                                    interfaceC10751tM52709vf.put("h5_render_success", interfaceC10751tM52709vf.get("h5_render_success", 0) - 1);
                                } else if (str4.endsWith("1")) {
                                    interfaceC10751tM52709vf.put("h5_render_fail", interfaceC10751tM52709vf.get("h5_render_fail", 0) - 1);
                                }
                            }
                        }
                    }
                    if (str.equals("h5_render_success")) {
                        interfaceC10751tM52709vf.put("h5_render_success", interfaceC10751tM52709vf.get("h5_render_success", 0) + 1);
                    } else {
                        interfaceC10751tM52709vf.put("h5_render_fail", interfaceC10751tM52709vf.get("h5_render_fail", 0) + 1);
                    }
                    linkedHashSet.add(str2);
                    interfaceC10751tM52709vf.put("key_h5_render_result_list", new HashSet(new ArrayList(linkedHashSet)));
                }
                if (str.equals("native_render_success") || str.equals("native_render_fail")) {
                    LinkedHashSet linkedHashSet2 = new LinkedHashSet(interfaceC10751tM52709vf.get("native_key_render_result_list", new HashSet()));
                    if (linkedHashSet2.size() >= 100) {
                        Iterator it2 = linkedHashSet2.iterator();
                        while (it2.hasNext()) {
                            String str5 = (String) it2.next();
                            if (TextUtils.isEmpty(str5)) {
                                it2.remove();
                            } else {
                                if ((System.currentTimeMillis() - Long.parseLong(str5.substring(0, str5.length() - 1))) / 3600000.0d <= 168.0d && linkedHashSet2.size() < 100) {
                                    break;
                                }
                                it2.remove();
                                if (str5.endsWith("0")) {
                                    interfaceC10751tM52709vf.put("native_render_success", interfaceC10751tM52709vf.get("native_render_success", 0) - 1);
                                } else if (str5.endsWith("1")) {
                                    interfaceC10751tM52709vf.put("native_render_fail", interfaceC10751tM52709vf.get("native_render_fail", 0) - 1);
                                }
                            }
                        }
                    }
                    if (str.equals("native_render_success")) {
                        interfaceC10751tM52709vf.put("native_render_success", interfaceC10751tM52709vf.get("native_render_success", 0) + 1);
                    } else {
                        interfaceC10751tM52709vf.put("native_render_fail", interfaceC10751tM52709vf.get("native_render_fail", 0) + 1);
                    }
                    linkedHashSet2.add(str2);
                    interfaceC10751tM52709vf.put("native_key_render_result_list", new HashSet(new ArrayList(linkedHashSet2)));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
