package com.byazt.p340e;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.InterfaceC9007fo;
import com.byazt.p645s.C9876a;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p734w.C10386g;
import com.byazt.p803z.DownloadStatus;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.e.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C7611z implements InterfaceC9007fo {

    /* JADX INFO: renamed from: vf */
    public final SparseArray<DownloadInfo> f32449vf = new SparseArray<>();

    /* JADX INFO: renamed from: a */
    public final SparseArray<List<C9876a>> f32447a = new SparseArray<>();

    /* JADX INFO: renamed from: t */
    public final SparseArray<Map<Long, C10386g>> f32448t = new SparseArray<>();

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public void mo32687a(int i, List<C9876a> list) {
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public void mo32689a(C9876a c9876a) {
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public boolean mo32693dt() {
        return false;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: i */
    public boolean mo32698i() {
        return false;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32713vf(int i, int i2, int i3, int i4) {
    }

    /* JADX INFO: renamed from: vf */
    public SparseArray<DownloadInfo> m32953vf() {
        return this.f32449vf;
    }

    /* JADX INFO: renamed from: w */
    public SparseArray<List<C9876a>> m32954w() {
        return this.f32447a;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: mj */
    public DownloadInfo mo32702mj(int i) {
        DownloadInfo downloadInfoMo32683a = mo32683a(i);
        if (downloadInfoMo32683a != null) {
            downloadInfoMo32683a.setStatus(2);
        }
        return downloadInfoMo32683a;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public synchronized DownloadInfo mo32683a(int i) {
        DownloadInfo downloadInfo;
        try {
            downloadInfo = this.f32449vf.get(i);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            downloadInfo = null;
        }
        return downloadInfo;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public synchronized List<DownloadInfo> mo32712vf(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        try {
            int size = this.f32449vf.size();
            for (int i = 0; i < size; i++) {
                DownloadInfo downloadInfoValueAt = this.f32449vf.valueAt(i);
                if (str != null && str.equals(downloadInfoValueAt.getUrl())) {
                    arrayList.add(downloadInfoValueAt);
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return arrayList;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public synchronized List<DownloadInfo> mo32686a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.f32449vf.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f32449vf.size(); i++) {
            DownloadInfo downloadInfo = this.f32449vf.get(this.f32449vf.keyAt(i));
            if (downloadInfo != null && !TextUtils.isEmpty(downloadInfo.getMimeType()) && downloadInfo.getMimeType().equals(str) && DownloadStatus.isFailedStatus(downloadInfo.getStatus())) {
                arrayList.add(downloadInfo);
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public synchronized List<DownloadInfo> mo32706t(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.f32449vf.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f32449vf.size(); i++) {
            DownloadInfo downloadInfo = this.f32449vf.get(this.f32449vf.keyAt(i));
            if (downloadInfo != null && !TextUtils.isEmpty(downloadInfo.getMimeType()) && downloadInfo.getMimeType().equals(str) && downloadInfo.getStatus() == -3) {
                arrayList.add(downloadInfo);
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public synchronized List<DownloadInfo> mo32691dt(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (this.f32449vf.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f32449vf.size(); i++) {
            DownloadInfo downloadInfo = this.f32449vf.get(this.f32449vf.keyAt(i));
            if (downloadInfo != null && !TextUtils.isEmpty(downloadInfo.getMimeType()) && downloadInfo.getMimeType().equals(str) && DownloadStatus.isUnCompletedStatus(downloadInfo.getStatus())) {
                arrayList.add(downloadInfo);
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public synchronized List<DownloadInfo> mo32685a() {
        if (this.f32449vf.size() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(this.f32449vf.size());
        for (int i = 0; i < this.f32449vf.size(); i++) {
            DownloadInfo downloadInfoValueAt = this.f32449vf.valueAt(i);
            if (downloadInfoValueAt != null) {
                arrayList.add(downloadInfoValueAt);
            }
        }
        return arrayList;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public synchronized List<C9876a> mo32705t(int i) {
        return this.f32447a.get(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public synchronized void mo32692dt(int i) {
        this.f32447a.remove(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public void mo32717vf(C9876a c9876a) {
        int iM47599z = c9876a.m47599z();
        List<C9876a> arrayList = this.f32447a.get(iM47599z);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.f32447a.put(iM47599z, arrayList);
        }
        arrayList.add(c9876a);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public synchronized void mo32715vf(int i, int i2, long j) {
        List<C9876a> listMo32705t = mo32705t(i);
        if (listMo32705t == null) {
            return;
        }
        for (C9876a c9876a : listMo32705t) {
            if (c9876a != null && c9876a.m47587tn() == i2) {
                c9876a.m47570a(j);
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002b, code lost:
    
        if (r0.m47582mj() == null) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
    
        r3 = r0.m47582mj().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if (r3.hasNext() == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
    
        r5 = r3.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        if (r5 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0047, code lost:
    
        if (r5.m47587tn() != r4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0049, code lost:
    
        r5.m47570a(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x004d, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0051, code lost:
    
        return;
     */
    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void mo32714vf(int i, int i2, int i3, long j) {
        List<C9876a> listMo32705t = mo32705t(i);
        if (listMo32705t == null) {
            return;
        }
        Iterator<C9876a> it = listMo32705t.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C9876a next = it.next();
            if (next != null && next.m47587tn() == i3 && !next.m47597w()) {
                break;
            }
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public synchronized DownloadInfo mo32709vf(int i, int i2) {
        DownloadInfo downloadInfoMo32683a;
        downloadInfoMo32683a = mo32683a(i);
        if (downloadInfoMo32683a != null) {
            downloadInfoMo32683a.setChunkCount(i2);
        }
        return downloadInfoMo32683a;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public synchronized boolean mo32719vf(DownloadInfo downloadInfo) {
        boolean z = true;
        if (downloadInfo == null) {
            return true;
        }
        if (this.f32449vf.get(downloadInfo.getId()) == null) {
            z = false;
        }
        this.f32449vf.put(downloadInfo.getId(), downloadInfo);
        return z;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: i */
    public synchronized boolean mo32699i(int i) {
        this.f32449vf.remove(i);
        return true;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: w */
    public boolean mo32721w(int i) {
        mo32699i(i);
        mo32692dt(i);
        mo32700ju(i);
        return true;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public synchronized void mo32707t() {
        this.f32449vf.clear();
        this.f32447a.clear();
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public DownloadInfo mo32711vf(int i, long j, String str, String str2) {
        DownloadInfo downloadInfoMo32683a = mo32683a(i);
        if (downloadInfoMo32683a != null) {
            downloadInfoMo32683a.setTotalBytes(j);
            downloadInfoMo32683a.seteTag(str);
            if (TextUtils.isEmpty(downloadInfoMo32683a.getName()) && !TextUtils.isEmpty(str2)) {
                downloadInfoMo32683a.setName(str2);
            }
            downloadInfoMo32683a.setStatus(3);
        }
        return downloadInfoMo32683a;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public DownloadInfo mo32710vf(int i, long j) {
        DownloadInfo downloadInfoMo32683a = mo32683a(i);
        if (downloadInfoMo32683a != null) {
            downloadInfoMo32683a.setCurBytes(j, false);
            if (downloadInfoMo32683a.getStatus() != -3 && downloadInfoMo32683a.getStatus() != -2 && !DownloadStatus.isFailedStatus(downloadInfoMo32683a.getStatus()) && downloadInfoMo32683a.getStatus() != -4) {
                downloadInfoMo32683a.setStatus(4);
            }
        }
        return downloadInfoMo32683a;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public DownloadInfo mo32684a(int i, long j) {
        DownloadInfo downloadInfoMo32683a = mo32683a(i);
        if (downloadInfoMo32683a != null) {
            downloadInfoMo32683a.setCurBytes(j, false);
            downloadInfoMo32683a.setStatus(-1);
            downloadInfoMo32683a.setFirstDownload(false);
        }
        return downloadInfoMo32683a;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: y */
    public DownloadInfo mo32722y(int i) {
        DownloadInfo downloadInfoMo32683a = mo32683a(i);
        if (downloadInfoMo32683a != null) {
            downloadInfoMo32683a.setStatus(5);
            downloadInfoMo32683a.setFirstDownload(false);
        }
        return downloadInfoMo32683a;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: t */
    public DownloadInfo mo32704t(int i, long j) {
        DownloadInfo downloadInfoMo32683a = mo32683a(i);
        if (downloadInfoMo32683a != null) {
            downloadInfoMo32683a.setCurBytes(j, false);
            downloadInfoMo32683a.setStatus(-3);
            downloadInfoMo32683a.setFirstDownload(false);
            downloadInfoMo32683a.setFirstSuccess(false);
        }
        return downloadInfoMo32683a;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: dt */
    public DownloadInfo mo32690dt(int i, long j) {
        DownloadInfo downloadInfoMo32683a = mo32683a(i);
        if (downloadInfoMo32683a != null) {
            downloadInfoMo32683a.setCurBytes(j, false);
            downloadInfoMo32683a.setStatus(-2);
        }
        return downloadInfoMo32683a;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: g */
    public DownloadInfo mo32695g(int i) {
        DownloadInfo downloadInfoMo32683a = mo32683a(i);
        if (downloadInfoMo32683a != null) {
            downloadInfoMo32683a.setStatus(1);
        }
        return downloadInfoMo32683a;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: fo */
    public DownloadInfo mo32694fo(int i) {
        DownloadInfo downloadInfoMo32683a = mo32683a(i);
        if (downloadInfoMo32683a != null) {
            downloadInfoMo32683a.setStatus(-7);
        }
        return downloadInfoMo32683a;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: a */
    public void mo32688a(DownloadInfo downloadInfo) {
        mo32719vf(downloadInfo);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public synchronized void mo32716vf(int i, List<C9876a> list) {
        if (list == null) {
            return;
        }
        mo32692dt(i);
        for (C9876a c9876a : list) {
            if (c9876a != null) {
                mo32717vf(c9876a);
                if (c9876a.m47597w()) {
                    Iterator<C9876a> it = c9876a.m47582mj().iterator();
                    while (it.hasNext()) {
                        mo32717vf(it.next());
                    }
                }
            }
        }
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: h */
    public synchronized List<C10386g> mo32697h(int i) {
        Map<Long, C10386g> map = this.f32448t.get(i);
        if (map != null && !map.isEmpty()) {
            return new ArrayList(map.values());
        }
        return null;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: l */
    public synchronized Map<Long, C10386g> mo32701l(int i) {
        return this.f32448t.get(i);
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: vf */
    public synchronized boolean mo32718vf(int i, Map<Long, C10386g> map) {
        this.f32448t.put(i, map);
        return false;
    }

    @Override // com.byazt.p532mx.InterfaceC9007fo
    /* JADX INFO: renamed from: ju */
    public synchronized void mo32700ju(int i) {
        this.f32448t.remove(i);
    }
}
