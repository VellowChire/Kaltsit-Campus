package com.huawei.agconnect.core.p842a;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.huawei.agconnect.core.Service;
import com.huawei.agconnect.core.ServiceDiscovery;
import com.huawei.agconnect.core.ServiceRegistrar;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.huawei.agconnect.core.a.f */
/* JADX INFO: loaded from: classes4.dex */
public class C12451f {

    /* JADX INFO: renamed from: a */
    private Context f52799a;

    /* JADX INFO: renamed from: com.huawei.agconnect.core.a.f$a */
    public static class a implements Comparator<Map.Entry<String, Integer>>, Serializable {
        private a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Map.Entry<String, Integer> entry, Map.Entry<String, Integer> entry2) {
            return entry.getValue().intValue() - entry2.getValue().intValue();
        }
    }

    public C12451f(Context context) {
        this.f52799a = context;
    }

    /* JADX INFO: renamed from: a */
    private <T extends ServiceRegistrar> T m56103a(String str) {
        StringBuilder sb;
        String string;
        try {
            Class<?> cls = Class.forName(str);
            if (ServiceRegistrar.class.isAssignableFrom(cls)) {
                return (T) Class.forName(str).newInstance();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(cls);
            sb2.append(" must extends from ServiceRegistrar.");
            Log.e("ServiceRegistrarParser", sb2.toString());
            return null;
        } catch (ClassNotFoundException e) {
            string = "Can not found service class, " + e.getMessage();
            Log.e("ServiceRegistrarParser", string);
            return null;
        } catch (IllegalAccessException e2) {
            e = e2;
            sb = new StringBuilder();
            sb.append("instantiate service class exception ");
            sb.append(e.getLocalizedMessage());
            string = sb.toString();
            Log.e("ServiceRegistrarParser", string);
            return null;
        } catch (InstantiationException e3) {
            e = e3;
            sb = new StringBuilder();
            sb.append("instantiate service class exception ");
            sb.append(e.getLocalizedMessage());
            string = sb.toString();
            Log.e("ServiceRegistrarParser", string);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private Bundle m56104b() {
        ServiceInfo serviceInfo;
        PackageManager packageManager = this.f52799a.getPackageManager();
        if (packageManager == null) {
            return null;
        }
        try {
            serviceInfo = packageManager.getServiceInfo(new ComponentName(this.f52799a, (Class<?>) ServiceDiscovery.class), 128);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("ServiceRegistrarParser", "get ServiceDiscovery exception." + e.getLocalizedMessage());
        }
        if (serviceInfo != null) {
            return serviceInfo.metaData;
        }
        Log.e("ServiceRegistrarParser", "Can not found ServiceDiscovery service.");
        return null;
    }

    /* JADX INFO: renamed from: c */
    private List<String> m56105c() {
        StringBuilder sb;
        ArrayList arrayList = new ArrayList();
        Bundle bundleM56104b = m56104b();
        if (bundleM56104b == null) {
            return arrayList;
        }
        HashMap map = new HashMap(10);
        for (String message : bundleM56104b.keySet()) {
            if ("com.huawei.agconnect.core.ServiceRegistrar".equals(bundleM56104b.getString(message))) {
                String[] strArrSplit = message.split(SymbolExpUtil.SYMBOL_COLON);
                if (strArrSplit.length == 2) {
                    try {
                        map.put(strArrSplit[0], Integer.valueOf(strArrSplit[1]));
                    } catch (NumberFormatException e) {
                        sb = new StringBuilder();
                        sb.append("registrar configuration format error:");
                        message = e.getMessage();
                        sb.append(message);
                        Log.e("ServiceRegistrarParser", sb.toString());
                    }
                } else if (strArrSplit.length == 1) {
                    map.put(strArrSplit[0], 1000);
                } else {
                    sb = new StringBuilder();
                    sb.append("registrar configuration error, ");
                    sb.append(message);
                    Log.e("ServiceRegistrarParser", sb.toString());
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(map.entrySet());
        Collections.sort(arrayList2, new a());
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getKey());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public List<Service> m56106a() {
        Log.i("ServiceRegistrarParser", "getServices");
        List<String> listM56105c = m56105c();
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = listM56105c.iterator();
        while (it.hasNext()) {
            ServiceRegistrar serviceRegistrarM56103a = m56103a(it.next());
            if (serviceRegistrarM56103a != null) {
                serviceRegistrarM56103a.initialize(this.f52799a);
                List<Service> services = serviceRegistrarM56103a.getServices(this.f52799a);
                if (services != null) {
                    arrayList.addAll(services);
                }
            }
        }
        Log.i("ServiceRegistrarParser", "services:" + Integer.valueOf(arrayList.size()));
        return arrayList;
    }
}
