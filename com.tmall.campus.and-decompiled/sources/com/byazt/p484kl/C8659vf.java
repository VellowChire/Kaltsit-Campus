package com.byazt.p484kl;

import android.text.TextUtils;
import com.byazt.bct.C7158vf;
import com.byazt.enx.C7658t;
import com.byazt.eyk.C7723a;
import com.byazt.hzt.C8197vf;
import com.byazt.p427hz.C8196w;
import com.byazt.p451iy.C8470a;
import com.byazt.p451iy.C8471t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p611qp.InterfaceC9643vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p800yx.C11023vf;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.kl.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1161, 16})
public class C8659vf implements InterfaceC9643vf {

    /* JADX INFO: renamed from: vf */
    public String f38319vf = "video_reward_full";

    /* JADX INFO: renamed from: a */
    public String f38313a = "video_brand";

    /* JADX INFO: renamed from: t */
    public String f38318t = "video_splash";

    /* JADX INFO: renamed from: dt */
    public String f38314dt = "video_default";

    /* JADX INFO: renamed from: i */
    public String f38316i = null;

    /* JADX INFO: renamed from: w */
    public String f38320w = null;

    /* JADX INFO: renamed from: mj */
    public String f38317mj = null;

    /* JADX INFO: renamed from: y */
    public String f38321y = null;

    /* JADX INFO: renamed from: g */
    public String f38315g = null;

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public void setRootDir(String str) {
        this.f38316i = str;
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public String getOtherCacheDir() {
        if (this.f38315g == null) {
            this.f38315g = this.f38316i + File.separator + this.f38314dt;
            File file = new File(this.f38315g);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f38315g;
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public String getRewardFullCacheDir() {
        if (this.f38320w == null) {
            this.f38320w = this.f38316i + File.separator + this.f38319vf;
            File file = new File(this.f38320w);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f38320w;
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public String getBrandCacheDir() {
        if (this.f38317mj == null) {
            this.f38317mj = this.f38316i + File.separator + this.f38313a;
            File file = new File(this.f38317mj);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f38317mj;
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public String getSplashCacheDir() {
        if (this.f38321y == null) {
            this.f38321y = this.f38316i + File.separator + this.f38318t;
            File file = new File(this.f38321y);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f38321y;
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public synchronized void clearCache() {
        try {
            C7723a.m33730vf("Exec clear video cache ");
            C7723a.m33730vf(this.f38316i);
            Set<String> setM40072a = null;
            for (C8197vf c8197vf : m40073vf()) {
                File[] fileArrM37232vf = c8197vf.m37232vf();
                if (fileArrM37232vf != null && fileArrM37232vf.length >= c8197vf.m37231a()) {
                    if (setM40072a == null) {
                        setM40072a = m40072a();
                    }
                    int iM37231a = c8197vf.m37231a() - 2;
                    if (iM37231a < 0) {
                        iM37231a = 0;
                    }
                    m40074vf(c8197vf.m37232vf(), iM37231a, setM40072a);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public boolean isVideoCached(InterfaceC9639ju interfaceC9639ju) {
        if (TextUtils.isEmpty(interfaceC9639ju.getCacheParentDir()) || TextUtils.isEmpty(interfaceC9639ju.getFileNameKey())) {
            return false;
        }
        return new File(interfaceC9639ju.getCacheParentDir(), interfaceC9639ju.getFileNameKey()).exists();
    }

    @Override // com.byazt.p611qp.InterfaceC9643vf
    public long getCachedSize(InterfaceC9639ju interfaceC9639ju) {
        if (TextUtils.isEmpty(interfaceC9639ju.getCacheParentDir()) || TextUtils.isEmpty(interfaceC9639ju.getFileNameKey())) {
            return 0L;
        }
        return C7658t.m33243vf(interfaceC9639ju.getCacheParentDir(), interfaceC9639ju.getFileNameKey());
    }

    /* JADX INFO: renamed from: vf */
    private static void m40074vf(File[] fileArr, int i, Set<String> set) {
        if (i >= 0 && fileArr != null) {
            try {
                if (fileArr.length > i) {
                    List listAsList = Arrays.asList(fileArr);
                    Collections.sort(listAsList, new Comparator<File>() { // from class: com.byazt.kl.vf.1
                        @Override // java.util.Comparator
                        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
                        public int compare(File file, File file2) {
                            long jLastModified = file2.lastModified() - file.lastModified();
                            if (jLastModified == 0) {
                                return 0;
                            }
                            return jLastModified < 0 ? -1 : 1;
                        }
                    });
                    while (i < listAsList.size()) {
                        File file = (File) listAsList.get(i);
                        if (set != null && !set.contains(file.getAbsolutePath())) {
                            ((File) listAsList.get(i)).delete();
                        }
                        i++;
                    }
                }
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private List<C8197vf> m40073vf() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C8197vf(new File(getRewardFullCacheDir()).listFiles(), C11023vf.m53812t()));
        arrayList.add(new C8197vf(new File(getSplashCacheDir()).listFiles(), C11023vf.m53809a()));
        arrayList.add(new C8197vf(new File(getBrandCacheDir()).listFiles(), C11023vf.m53810dt()));
        arrayList.add(new C8197vf(new File(getOtherCacheDir()).listFiles(), C11023vf.m53811i()));
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private Set<String> m40072a() {
        HashSet hashSet = new HashSet();
        for (C7158vf c7158vf : C7158vf.f29856vf.values()) {
            if (c7158vf != null && c7158vf.m29278vf() != null) {
                C8196w c8196wM29278vf = c7158vf.m29278vf();
                hashSet.add(C7658t.m33241a(c8196wM29278vf.getCacheParentDir(), c8196wM29278vf.getFileNameKey()).getAbsolutePath());
                hashSet.add(C7658t.m33242t(c8196wM29278vf.getCacheParentDir(), c8196wM29278vf.getFileNameKey()).getAbsolutePath());
            }
        }
        for (C8470a c8470a : C8471t.f37299vf.values()) {
            if (c8470a != null && c8470a.m38773vf() != null) {
                InterfaceC9639ju interfaceC9639juM38773vf = c8470a.m38773vf();
                hashSet.add(C7658t.m33241a(interfaceC9639juM38773vf.getCacheParentDir(), interfaceC9639juM38773vf.getFileNameKey()).getAbsolutePath());
                hashSet.add(C7658t.m33242t(interfaceC9639juM38773vf.getCacheParentDir(), interfaceC9639juM38773vf.getFileNameKey()).getAbsolutePath());
            }
        }
        return hashSet;
    }
}
