package com.byazt.yhc;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.byazt.yhc.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 603, 63})
public class C10908a extends AbstractC10909vf {

    /* JADX INFO: renamed from: a */
    public int f49503a;

    /* JADX INFO: renamed from: t */
    public volatile boolean f49504t;

    /* JADX INFO: renamed from: vf */
    public int f49505vf;

    public C10908a(int i, int i2) {
        this.f49505vf = 15;
        this.f49503a = 3;
        if (i <= 0) {
            throw new IllegalArgumentException("Max count must be positive number!");
        }
        this.f49505vf = i;
        this.f49503a = i2;
    }

    @Override // com.byazt.yhc.AbstractC10909vf
    /* JADX INFO: renamed from: vf */
    public boolean mo53218vf(long j, int i) {
        return i <= this.f49505vf;
    }

    @Override // com.byazt.yhc.AbstractC10909vf
    /* JADX INFO: renamed from: vf */
    public boolean mo53219vf(File file, long j, int i) {
        return i <= this.f49503a;
    }

    @Override // com.byazt.yhc.AbstractC10909vf
    /* JADX INFO: renamed from: vf */
    public void mo36563vf(List<File> list) {
        if (this.f49504t) {
            m53216dt(list);
            this.f49504t = false;
        } else {
            m53217t(list);
        }
    }

    /* JADX INFO: renamed from: t */
    private void m53217t(List<File> list) {
        long jM53222a = m53222a(list);
        int size = list.size();
        if (mo53218vf(jM53222a, size)) {
            return;
        }
        for (File file : list) {
            long length = file.length();
            if (file.delete()) {
                size--;
                jM53222a -= length;
                C8826qa.m41136vf("TotalCountLruDiskFile", "Cache file " + file + " is deleted because it exceeds cache limit");
            } else {
                C8826qa.m41136vf("TotalCountLruDiskFile", "Error deleting file " + file + " for trimming cache");
            }
            if (mo53219vf(file, jM53222a, size)) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m53216dt(List<File> list) {
        if (list != null) {
            try {
                if (list.size() == 0) {
                    return;
                }
                long jM53222a = m53222a(list);
                int size = list.size();
                boolean zMo53218vf = mo53218vf(jM53222a, size);
                if (zMo53218vf) {
                    C8826qa.m41136vf("splashLoadAd", "不满足删除条件，不执行删除操作(true)".concat(String.valueOf(zMo53218vf)));
                    return;
                }
                TreeMap treeMap = new TreeMap();
                for (File file : list) {
                    treeMap.put(Long.valueOf(file.lastModified()), file);
                }
                for (Map.Entry entry : treeMap.entrySet()) {
                    if (entry != null && !zMo53218vf) {
                        C8826qa.m41125dt("splashLoadAd", "LRUDeleteFile deleting fileTime ".concat(String.valueOf(((Long) entry.getKey()).longValue())));
                        File file2 = (File) entry.getValue();
                        long length = file2.length();
                        if (file2.delete()) {
                            size--;
                            jM53222a -= length;
                            C8826qa.m41136vf("splashLoadAd", "删除 一个 Cache file 当前总个数：".concat(String.valueOf(size)));
                        } else {
                            C8826qa.m41125dt("splashLoadAd", "Error deleting file " + file2 + " for trimming cache");
                        }
                        if (mo53219vf(file2, jM53222a, size)) {
                            C8826qa.m41136vf("splashLoadAd", "停止删除 当前总个数 totalCount：" + size + " 最大值存储上限个数 maxCount " + this.f49505vf + " 最小个数 " + this.f49503a);
                            return;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
