package com.amap.api.col.p0933l;

import android.content.Context;
import com.amap.api.maps.offlinemap.OfflineMapCity;
import com.amap.api.maps.offlinemap.OfflineMapProvince;
import com.ubixnow.ooooo.o0O0o;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.bc */
/* JADX INFO: compiled from: OfflineMapDownloadList.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3835bc {

    /* JADX INFO: renamed from: a */
    public ArrayList<OfflineMapProvince> f6034a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public C3846bn f6035b;

    /* JADX INFO: renamed from: c */
    public Context f6036c;

    /* JADX INFO: renamed from: a */
    public static boolean m3496a(int i) {
        return i == 4;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3497a(int i, int i2) {
        return i2 != 1 || i <= 2 || i >= 98;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3499b(int i) {
        return i == 0 || i == 2 || i == 3 || i == 1 || i == 102 || i == 101 || i == 103 || i == -1;
    }

    public C3835bc(Context context) {
        this.f6036c = context;
        this.f6035b = C3846bn.m3561a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m3505a(C3841bi c3841bi) {
        C3846bn c3846bn = this.f6035b;
        if (c3846bn == null || c3841bi == null) {
            return;
        }
        c3846bn.m3567a(c3841bi);
    }

    /* JADX INFO: renamed from: b */
    public final void m3510b(C3841bi c3841bi) {
        C3846bn c3846bn = this.f6035b;
        if (c3846bn != null) {
            c3846bn.m3571b(c3841bi);
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m3498a(OfflineMapProvince offlineMapProvince) {
        if (offlineMapProvince == null) {
            return false;
        }
        Iterator<OfflineMapCity> it = offlineMapProvince.getCityList().iterator();
        while (it.hasNext()) {
            if (it.next().getState() != 4) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<OfflineMapProvince> m3501a() {
        ArrayList<OfflineMapProvince> arrayList = new ArrayList<>();
        synchronized (this.f6034a) {
            try {
                Iterator<OfflineMapProvince> it = this.f6034a.iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final OfflineMapCity m3500a(String str) {
        if (str == null || "".equals(str)) {
            return null;
        }
        synchronized (this.f6034a) {
            try {
                Iterator<OfflineMapProvince> it = this.f6034a.iterator();
                while (it.hasNext()) {
                    for (OfflineMapCity offlineMapCity : it.next().getCityList()) {
                        if (offlineMapCity.getCode().equals(str)) {
                            return offlineMapCity;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final OfflineMapCity m3507b(String str) {
        if (str == null || "".equals(str)) {
            return null;
        }
        synchronized (this.f6034a) {
            try {
                Iterator<OfflineMapProvince> it = this.f6034a.iterator();
                while (it.hasNext()) {
                    for (OfflineMapCity offlineMapCity : it.next().getCityList()) {
                        if (offlineMapCity.getCity().trim().equalsIgnoreCase(str.trim())) {
                            return offlineMapCity;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final OfflineMapProvince m3511c(String str) {
        if (str == null || "".equals(str)) {
            return null;
        }
        synchronized (this.f6034a) {
            try {
                for (OfflineMapProvince offlineMapProvince : this.f6034a) {
                    if (offlineMapProvince.getProvinceName().trim().equalsIgnoreCase(str.trim())) {
                        return offlineMapProvince;
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final ArrayList<OfflineMapCity> m3508b() {
        ArrayList<OfflineMapCity> arrayList = new ArrayList<>();
        synchronized (this.f6034a) {
            try {
                Iterator<OfflineMapProvince> it = this.f6034a.iterator();
                while (it.hasNext()) {
                    Iterator<OfflineMapCity> it2 = it.next().getCityList().iterator();
                    while (it2.hasNext()) {
                        arrayList.add(it2.next());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m3506a(List<OfflineMapProvince> list) {
        OfflineMapProvince next;
        OfflineMapCity next2;
        synchronized (this.f6034a) {
            try {
                if (this.f6034a.size() > 0) {
                    for (int i = 0; i < this.f6034a.size(); i++) {
                        OfflineMapProvince offlineMapProvince = this.f6034a.get(i);
                        Iterator<OfflineMapProvince> it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                            if (offlineMapProvince.getPinyin().equals(next.getPinyin())) {
                                break;
                            }
                            if (offlineMapProvince.getPinyin().equals("quanguogaiyaotu") || offlineMapProvince.getProvinceCode().equals("000001") || offlineMapProvince.getProvinceCode().equals(o0O0o.OooO0O0)) {
                                if (next.getPinyin().equals("quanguogaiyaotu")) {
                                    break;
                                }
                            }
                        }
                        if (next != null) {
                            m3495a(offlineMapProvince, next);
                            ArrayList<OfflineMapCity> cityList = offlineMapProvince.getCityList();
                            ArrayList<OfflineMapCity> cityList2 = next.getCityList();
                            for (int i2 = 0; i2 < cityList.size(); i2++) {
                                OfflineMapCity offlineMapCity = cityList.get(i2);
                                Iterator<OfflineMapCity> it2 = cityList2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next2 = it2.next();
                                        if (offlineMapCity.getPinyin().equals(next2.getPinyin())) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                                if (next2 != null) {
                                    m3494a(offlineMapCity, next2);
                                }
                            }
                        }
                    }
                } else {
                    Iterator<OfflineMapProvince> it3 = list.iterator();
                    while (it3.hasNext()) {
                        this.f6034a.add(it3.next());
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3494a(OfflineMapCity offlineMapCity, OfflineMapCity offlineMapCity2) {
        offlineMapCity.setUrl(offlineMapCity2.getUrl());
        offlineMapCity.setVersion(offlineMapCity2.getVersion());
        offlineMapCity.setSize(offlineMapCity2.getSize());
        offlineMapCity.setCode(offlineMapCity2.getCode());
        offlineMapCity.setPinyin(offlineMapCity2.getPinyin());
        offlineMapCity.setJianpin(offlineMapCity2.getJianpin());
    }

    /* JADX INFO: renamed from: a */
    public static void m3495a(OfflineMapProvince offlineMapProvince, OfflineMapProvince offlineMapProvince2) {
        offlineMapProvince.setUrl(offlineMapProvince2.getUrl());
        offlineMapProvince.setVersion(offlineMapProvince2.getVersion());
        offlineMapProvince.setSize(offlineMapProvince2.getSize());
        offlineMapProvince.setPinyin(offlineMapProvince2.getPinyin());
        offlineMapProvince.setJianpin(offlineMapProvince2.getJianpin());
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList<OfflineMapCity> m3512c() {
        ArrayList<OfflineMapCity> arrayList;
        synchronized (this.f6034a) {
            try {
                arrayList = new ArrayList<>();
                for (OfflineMapProvince offlineMapProvince : this.f6034a) {
                    if (offlineMapProvince != null) {
                        for (OfflineMapCity offlineMapCity : offlineMapProvince.getCityList()) {
                            if (offlineMapCity.getState() == 4 || offlineMapCity.getState() == 7) {
                                arrayList.add(offlineMapCity);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: d */
    public final ArrayList<OfflineMapProvince> m3513d() {
        ArrayList<OfflineMapProvince> arrayList;
        synchronized (this.f6034a) {
            try {
                arrayList = new ArrayList<>();
                for (OfflineMapProvince offlineMapProvince : this.f6034a) {
                    if (offlineMapProvince != null && (offlineMapProvince.getState() == 4 || offlineMapProvince.getState() == 7)) {
                        arrayList.add(offlineMapProvince);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList<OfflineMapCity> m3514e() {
        ArrayList<OfflineMapCity> arrayList;
        synchronized (this.f6034a) {
            try {
                arrayList = new ArrayList<>();
                for (OfflineMapProvince offlineMapProvince : this.f6034a) {
                    if (offlineMapProvince != null) {
                        for (OfflineMapCity offlineMapCity : offlineMapProvince.getCityList()) {
                            if (m3499b(offlineMapCity.getState())) {
                                arrayList.add(offlineMapCity);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: f */
    public final ArrayList<OfflineMapProvince> m3515f() {
        ArrayList<OfflineMapProvince> arrayList;
        synchronized (this.f6034a) {
            try {
                arrayList = new ArrayList<>();
                for (OfflineMapProvince offlineMapProvince : this.f6034a) {
                    if (offlineMapProvince != null && m3499b(offlineMapProvince.getState())) {
                        arrayList.add(offlineMapProvince);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m3502a(C3829ax c3829ax) {
        String pinyin = c3829ax.getPinyin();
        synchronized (this.f6034a) {
            try {
                Iterator<OfflineMapProvince> it = this.f6034a.iterator();
                loop0: while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    OfflineMapProvince next = it.next();
                    if (next != null) {
                        for (OfflineMapCity offlineMapCity : next.getCityList()) {
                            if (offlineMapCity.getPinyin().trim().equals(pinyin.trim())) {
                                m3503a(c3829ax, offlineMapCity);
                                m3504a(c3829ax, next);
                                break loop0;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3503a(C3829ax c3829ax, OfflineMapCity offlineMapCity) {
        int iM3640b = c3829ax.m3401c().m3640b();
        if (c3829ax.m3401c().equals(c3829ax.f5982a)) {
            m3510b(c3829ax.m3418t());
        } else {
            if (c3829ax.m3401c().equals(c3829ax.f5987f)) {
                c3829ax.getCity();
                m3509b(c3829ax);
                c3829ax.m3418t().m3540b();
            }
            if (m3497a(c3829ax.getcompleteCode(), c3829ax.m3401c().m3640b())) {
                m3505a(c3829ax.m3418t());
            }
        }
        offlineMapCity.setState(iM3640b);
        offlineMapCity.setCompleteCode(c3829ax.getcompleteCode());
    }

    /* JADX INFO: renamed from: b */
    public final void m3509b(C3829ax c3829ax) {
        File[] fileArrListFiles = new File(C3908dx.m3980c(this.f6036c)).listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.isFile() && file.exists() && file.getName().contains(c3829ax.getAdcode()) && file.getName().endsWith(".zip.tmp.dt")) {
                file.delete();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m3504a(C3829ax c3829ax, OfflineMapProvince offlineMapProvince) {
        C3841bi c3841bi;
        int iM3640b = c3829ax.m3401c().m3640b();
        if (iM3640b == 6) {
            offlineMapProvince.setState(iM3640b);
            offlineMapProvince.setCompleteCode(0);
            m3510b(new C3841bi(offlineMapProvince, this.f6036c));
            try {
                C3854bv.m3622b(offlineMapProvince.getProvinceCode(), this.f6036c);
                return;
            } catch (IOException e) {
                e.printStackTrace();
                return;
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        if (m3496a(iM3640b) && m3498a(offlineMapProvince)) {
            if (c3829ax.getPinyin().equals(offlineMapProvince.getPinyin())) {
                offlineMapProvince.setState(iM3640b);
                offlineMapProvince.setCompleteCode(c3829ax.getcompleteCode());
                offlineMapProvince.setVersion(c3829ax.getVersion());
                offlineMapProvince.setUrl(c3829ax.getUrl());
                c3841bi = new C3841bi(offlineMapProvince, this.f6036c);
                c3841bi.m3539a(c3829ax.m3391a());
                c3841bi.m3551d(c3829ax.getCode());
            } else {
                offlineMapProvince.setState(iM3640b);
                offlineMapProvince.setCompleteCode(100);
                c3841bi = new C3841bi(offlineMapProvince, this.f6036c);
            }
            c3841bi.m3540b();
            m3505a(c3841bi);
            c3841bi.m3548c();
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m3516g() {
        m3517h();
        this.f6035b = null;
        this.f6036c = null;
    }

    /* JADX INFO: renamed from: h */
    public final void m3517h() {
        ArrayList<OfflineMapProvince> arrayList = this.f6034a;
        if (arrayList != null) {
            synchronized (arrayList) {
                this.f6034a.clear();
            }
        }
    }
}
