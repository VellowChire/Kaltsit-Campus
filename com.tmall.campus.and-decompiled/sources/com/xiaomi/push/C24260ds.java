package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.service.C24457ar;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.List;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.xiaomi.push.ds */
/* JADX INFO: loaded from: classes8.dex */
public class C24260ds extends C24173aj.a {

    /* JADX INFO: renamed from: a */
    public Context f76330a;

    /* JADX INFO: renamed from: a */
    public SharedPreferences f76331a;

    /* JADX INFO: renamed from: a */
    public C24457ar f76332a;

    public C24260ds(Context context) {
        this.f76330a = context;
        this.f76331a = context.getSharedPreferences("mipush_extra", 0);
        this.f76332a = C24457ar.m86099a(context);
    }

    /* JADX INFO: renamed from: a */
    private boolean m84454a() {
        if (C24198bh.m84156e(this.f76330a)) {
            return false;
        }
        if ((C24198bh.m84158g(this.f76330a) || C24198bh.m84157f(this.f76330a)) && !m84456c()) {
            return true;
        }
        return (C24198bh.m84159h(this.f76330a) && !m84455b()) || C24198bh.m84160i(this.f76330a);
    }

    /* JADX INFO: renamed from: b */
    private boolean m84455b() {
        if (!this.f76332a.m86107a(EnumC24356hk.Upload3GSwitch.m85185a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f76331a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f76332a.m86100a(EnumC24356hk.Upload3GFrequency.m85185a(), 432000)));
    }

    /* JADX INFO: renamed from: c */
    private boolean m84456c() {
        if (!this.f76332a.m86107a(EnumC24356hk.Upload4GSwitch.m85185a(), true)) {
            return false;
        }
        return Math.abs((System.currentTimeMillis() / 1000) - this.f76331a.getLong("last_upload_data_timestamp", -1L)) > ((long) Math.max(86400, this.f76332a.m86100a(EnumC24356hk.Upload4GFrequency.m85185a(), 259200)));
    }

    @Override // com.xiaomi.push.C24173aj.a
    /* JADX INFO: renamed from: a */
    public String mo83747a() {
        return "1";
    }

    /* JADX INFO: renamed from: a */
    public final List<C24359hn> m84457a(File file) {
        RandomAccessFile randomAccessFile;
        FileInputStream fileInputStream;
        InterfaceC24251dj interfaceC24251djM84431a = C24252dk.m84430a().m84431a();
        String strMo83991a = interfaceC24251djM84431a == null ? "" : interfaceC24251djM84431a.mo83991a();
        FileLock fileLock = null;
        if (TextUtils.isEmpty(strMo83991a)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        byte[] bArr = new byte[4];
        synchronized (C24255dn.f76322a) {
            try {
                File file2 = new File(this.f76330a.getExternalFilesDir(null), "push_cdata.lock");
                C24532z.m86374a(file2);
                randomAccessFile = new RandomAccessFile(file2, "rw");
                try {
                    FileLock fileLockLock = randomAccessFile.getChannel().lock();
                    try {
                        fileInputStream = new FileInputStream(file);
                        while (fileInputStream.read(bArr) == 4) {
                            try {
                                int iM84019a = C24167ad.m84019a(bArr);
                                byte[] bArr2 = new byte[iM84019a];
                                if (fileInputStream.read(bArr2) != iM84019a) {
                                    break;
                                }
                                byte[] bArrM84436a = C24254dm.m84436a(strMo83991a, bArr2);
                                if (bArrM84436a != null && bArrM84436a.length != 0) {
                                    C24359hn c24359hn = new C24359hn();
                                    C24388ip.m85765a(c24359hn, bArrM84436a);
                                    arrayList.add(c24359hn);
                                    m84459a(c24359hn);
                                }
                            } catch (Exception unused) {
                                fileLock = fileLockLock;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused2) {
                                    }
                                }
                                C24532z.m86369a(fileInputStream);
                            } catch (Throwable th) {
                                th = th;
                                fileLock = fileLockLock;
                                if (fileLock != null && fileLock.isValid()) {
                                    try {
                                        fileLock.release();
                                    } catch (IOException unused3) {
                                    }
                                }
                                C24532z.m86369a(fileInputStream);
                                C24532z.m86369a(randomAccessFile);
                                throw th;
                            }
                        }
                        if (fileLockLock != null && fileLockLock.isValid()) {
                            try {
                                fileLockLock.release();
                            } catch (IOException unused4) {
                            }
                        }
                        C24532z.m86369a(fileInputStream);
                    } catch (Exception unused5) {
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream = null;
                    }
                } catch (Exception unused6) {
                    fileInputStream = null;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = null;
                }
            } catch (Exception unused7) {
                randomAccessFile = null;
                fileInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                randomAccessFile = null;
                fileInputStream = null;
            }
            C24532z.m86369a(randomAccessFile);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m84458a() {
        SharedPreferences.Editor editorEdit = this.f76331a.edit();
        editorEdit.putLong("last_upload_data_timestamp", System.currentTimeMillis() / 1000);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a */
    public final void m84459a(C24359hn c24359hn) {
        if (c24359hn.f77120a != EnumC24353hh.AppInstallList || c24359hn.f77121a.startsWith("same_")) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f76331a.edit();
        editorEdit.putLong("dc_job_result_time_4", c24359hn.f77119a);
        editorEdit.putString("dc_job_result_4", C24204bn.m84194a(c24359hn.f77121a));
        editorEdit.commit();
    }

    @Override // java.lang.Runnable
    public void run() {
        File file = new File(this.f76330a.getExternalFilesDir(null), "push_cdata.data");
        if (!C24198bh.m84155d(this.f76330a)) {
            if (file.length() > 1863680) {
                file.delete();
                return;
            }
            return;
        }
        if (!m84454a() && file.exists()) {
            List<C24359hn> listM84457a = m84457a(file);
            if (!C24168ae.m84021a(listM84457a)) {
                int size = listM84457a.size();
                if (size > 4000) {
                    listM84457a = listM84457a.subList(size + AVMDLDataLoader.AVMDLErrorIsInvalidRequestInfo, size);
                }
                C24370hy c24370hy = new C24370hy();
                c24370hy.m85384a(listM84457a);
                byte[] bArrM86375a = C24532z.m86375a(C24388ip.m85766a(c24370hy));
                C24377ie c24377ie = new C24377ie(BiddingConst.ADN_ID.OTHER, false);
                c24377ie.m85526c(EnumC24361hp.DataCollection.f77187a);
                c24377ie.m85513a(bArrM86375a);
                InterfaceC24251dj interfaceC24251djM84431a = C24252dk.m84430a().m84431a();
                if (interfaceC24251djM84431a != null) {
                    interfaceC24251djM84431a.mo83992a(c24377ie, EnumC24351hf.Notification, null);
                }
                m84458a();
            }
            file.delete();
        }
    }
}
