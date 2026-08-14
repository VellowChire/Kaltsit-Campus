package com.kwad.sdk;

import android.net.NetworkInfo;
import android.os.Environment;
import android.text.TextUtils;
import com.kwad.framework.filedownloader.AbstractC14297i;
import com.kwad.framework.filedownloader.C14317r;
import com.kwad.framework.filedownloader.InterfaceC14253a;
import com.kwad.framework.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.kwad.framework.filedownloader.p1066d.C14273d;
import com.kwad.sdk.crash.utils.C15326h;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15571az;
import com.kwad.sdk.utils.C15579be;
import com.kwad.sdk.utils.C15637y;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes5.dex */
public class DownloadTask implements Serializable {
    private static final long serialVersionUID = -7092669850073266500L;
    public int downloadType;
    private int mAllowedNetworkTypes;
    protected transient InterfaceC14253a mBaseDownloadTask;
    private String mDestinationDir;
    private String mDestinationFileName;
    private int mNotificationVisibility;
    private Map<String, String> mRequestHeaders;
    private Serializable mTag;
    private String mUrl;
    private boolean mUserPause;
    private boolean mWakeInstallApk;
    private transient List<AbstractC14386a> mDownloadListeners = new ArrayList();
    private boolean mIsCanceled = false;
    public boolean downloadEnablePause = false;
    private boolean notificationRemoved = false;

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.mDownloadListeners = new ArrayList();
    }

    public DownloadTask(DownloadRequest downloadRequest) {
        initDownloadRequestParams(downloadRequest);
        instantiateDownloadTask();
        initDownloadTaskParams();
    }

    public void submit() {
        try {
            if (this.mBaseDownloadTask.isRunning()) {
                return;
            }
            this.mBaseDownloadTask.start();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void initDownloadRequestParams(DownloadRequest downloadRequest) {
        this.mWakeInstallApk = downloadRequest.mInstallAfterDownload;
        this.mUrl = downloadRequest.mDownloadUrl;
        this.mAllowedNetworkTypes = downloadRequest.mAllowedNetworkTypes;
        this.mNotificationVisibility = downloadRequest.mNotificationVisibility;
        this.mDestinationDir = downloadRequest.mDestinationDir;
        this.mDestinationFileName = downloadRequest.mDestinationFileName;
        this.mRequestHeaders = downloadRequest.mRequestHeaders;
        this.mTag = downloadRequest.mTag;
        this.downloadEnablePause = downloadRequest.isDownloadEnablePause();
    }

    private void initDownloadTaskParams() {
        this.mBaseDownloadTask.mo65589i(this.mTag);
        this.mBaseDownloadTask.mo65586bu((this.mAllowedNetworkTypes ^ 2) == 0);
        for (Map.Entry<String, String> entry : this.mRequestHeaders.entrySet()) {
            this.mBaseDownloadTask.mo65583bU(entry.getKey());
            this.mBaseDownloadTask.mo65590y(entry.getKey(), entry.getValue());
        }
    }

    public void instantiateDownloadTask() {
        String path;
        C14317r.m66014BG();
        InterfaceC14253a interfaceC14253aMo65588cp = C14317r.m66019bV(this.mUrl).mo65584bs(true).mo65588cp(3);
        if (TextUtils.isEmpty(this.mDestinationFileName)) {
            path = this.mDestinationDir;
        } else {
            path = new File(this.mDestinationDir, this.mDestinationFileName).getPath();
        }
        this.mBaseDownloadTask = interfaceC14253aMo65588cp.mo65587c(path, TextUtils.isEmpty(this.mDestinationFileName)).mo65581a(new AbstractC14297i() { // from class: com.kwad.sdk.DownloadTask.1
            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: a */
            public final void mo65931a(InterfaceC14253a interfaceC14253a, String str, boolean z, int i, int i2) {
                DownloadTask.this.onConnected(interfaceC14253a, str, z, i, i2);
            }

            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: a */
            public final void mo64031a(InterfaceC14253a interfaceC14253a) {
                DownloadTask.this.onStarted(interfaceC14253a);
            }

            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: a */
            public final void mo64032a(InterfaceC14253a interfaceC14253a, int i, int i2) {
                DownloadTask.this.onPending(interfaceC14253a, i, i2);
            }

            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: b */
            public final void mo64035b(InterfaceC14253a interfaceC14253a, int i, int i2) {
                DownloadTask.this.onDownloading(interfaceC14253a, i, i2);
            }

            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: d */
            public final void mo65932d(InterfaceC14253a interfaceC14253a) {
                DownloadTask.this.onBlockCompleted(interfaceC14253a);
            }

            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: b */
            public final void mo64034b(InterfaceC14253a interfaceC14253a) {
                DownloadTask.this.onCompleted(interfaceC14253a);
            }

            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: c */
            public final void mo64037c(InterfaceC14253a interfaceC14253a, int i, int i2) {
                DownloadTask.this.onPause(interfaceC14253a, i, i2);
            }

            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: a */
            public final void mo64033a(InterfaceC14253a interfaceC14253a, Throwable th) {
                DownloadTask.this.onError(interfaceC14253a, th);
            }

            @Override // com.kwad.framework.filedownloader.AbstractC14297i
            /* JADX INFO: renamed from: c */
            public final void mo64036c(InterfaceC14253a interfaceC14253a) {
                DownloadTask.this.onWarn(interfaceC14253a);
            }
        });
    }

    public void cancel() {
        try {
            onCanceled(this.mBaseDownloadTask);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void pause() {
        this.mBaseDownloadTask.pause();
        notifyDownloadProgress(this.mBaseDownloadTask, true);
    }

    public void userPause() {
        this.mUserPause = true;
        pause();
    }

    public int downLoadProgress() {
        long smallFileTotalBytes = this.mBaseDownloadTask.getSmallFileTotalBytes();
        int smallFileSoFarBytes = smallFileTotalBytes != 0 ? (int) ((this.mBaseDownloadTask.getSmallFileSoFarBytes() * 100.0f) / smallFileTotalBytes) : 0;
        if (smallFileSoFarBytes != 100 || C15637y.m71445R(new File(this.mBaseDownloadTask.getTargetFilePath()))) {
            return smallFileSoFarBytes;
        }
        return 0;
    }

    public void installApk() {
        try {
            C14444c.m66614Ey().m66627g(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void resume(DownloadRequest downloadRequest) {
        if (C15562aq.isNetworkConnected(C14444c.m66614Ey().getContext())) {
            if (downloadRequest != null) {
                initDownloadRequestParams(downloadRequest);
                initDownloadTaskParams();
            }
            this.mUserPause = false;
            if (!this.mBaseDownloadTask.isRunning()) {
                try {
                    if (C14273d.m65736cX(this.mBaseDownloadTask.mo65569AH())) {
                        this.mBaseDownloadTask.mo65578Ax();
                    }
                    submit();
                    InterfaceC14253a interfaceC14253a = this.mBaseDownloadTask;
                    onResume(interfaceC14253a, interfaceC14253a.getSmallFileSoFarBytes(), this.mBaseDownloadTask.getSmallFileTotalBytes());
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            InterfaceC14253a interfaceC14253a2 = this.mBaseDownloadTask;
            onResume(interfaceC14253a2, interfaceC14253a2.getSmallFileSoFarBytes(), this.mBaseDownloadTask.getSmallFileTotalBytes());
        }
    }

    public InterfaceC14253a unwrap() {
        return this.mBaseDownloadTask;
    }

    public boolean isUserPause() {
        return this.mUserPause;
    }

    public boolean isRunning() {
        return this.mBaseDownloadTask.isRunning();
    }

    public boolean isPaused() {
        return this.mBaseDownloadTask.mo65569AH() == -2;
    }

    public boolean isError() {
        return this.mBaseDownloadTask.mo65569AH() == -1;
    }

    public boolean isCompleted() {
        return this.mBaseDownloadTask.mo65569AH() == -3;
    }

    public boolean isInvalid() {
        return this.mBaseDownloadTask.mo65569AH() == 0;
    }

    public boolean isCanceled() {
        return this.mIsCanceled;
    }

    public int getId() {
        return this.mBaseDownloadTask.getId();
    }

    public Object getTag() {
        return this.mBaseDownloadTask.getTag();
    }

    public String getTargetFilePath() {
        return this.mBaseDownloadTask.getTargetFilePath();
    }

    public String getFilename() {
        return this.mBaseDownloadTask.getFilename();
    }

    public String getPath() {
        return this.mBaseDownloadTask.getPath();
    }

    public int getSpeed() {
        return this.mBaseDownloadTask.getSpeed();
    }

    public int getSmallFileSoFarBytes() {
        return this.mBaseDownloadTask.getSmallFileSoFarBytes();
    }

    public int getStatus() {
        return this.mBaseDownloadTask.mo65569AH();
    }

    public long getStatusUpdateTime() {
        return this.mBaseDownloadTask.getStatusUpdateTime();
    }

    public int getSmallFileTotalBytes() {
        return this.mBaseDownloadTask.getSmallFileTotalBytes();
    }

    public int getAllowedNetworkTypes() {
        return this.mAllowedNetworkTypes;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public int getNotificationVisibility() {
        return this.mNotificationVisibility;
    }

    public String getDestinationDir() {
        return this.mDestinationDir;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDownloading(InterfaceC14253a interfaceC14253a, int i, int i2) {
        try {
            Iterator<AbstractC14386a> it = this.mDownloadListeners.iterator();
            while (it.hasNext()) {
                it.next().mo66296a(this, i, i2);
            }
            notifyDownloadProgress(this.mBaseDownloadTask, false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void onLowStorage(InterfaceC14253a interfaceC14253a) {
        try {
            Iterator<AbstractC14386a> it = this.mDownloadListeners.iterator();
            while (it.hasNext()) {
                it.next().mo66302f(this);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x002e, code lost:
    
        r4 = r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [long] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onConnected(InterfaceC14253a interfaceC14253a, String str, boolean z, int i, int i2) {
        long availableBytes;
        long j = i2;
        try {
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (new File(this.mDestinationDir).exists()) {
            availableBytes = C15326h.getAvailableBytes(this.mDestinationDir);
        } else {
            availableBytes = !C15579be.useStoragePermissionDisable() ? C15326h.getAvailableBytes(Environment.getExternalStorageDirectory().getPath()) : j;
        }
        j = (availableBytes > j ? 1 : (availableBytes == j ? 0 : -1));
        if (j < 0) {
            C14444c.m66614Ey().cancel(interfaceC14253a.getId());
            notifyDownloadCanceled();
            onLowStorage(interfaceC14253a);
            return;
        }
        try {
            Iterator<AbstractC14386a> it = this.mDownloadListeners.iterator();
            while (it.hasNext()) {
                it.next();
            }
            notifyDownloadProgress(interfaceC14253a, false);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBlockCompleted(InterfaceC14253a interfaceC14253a) {
        try {
            Iterator<AbstractC14386a> it = this.mDownloadListeners.iterator();
            while (it.hasNext()) {
                it.next();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onCompleted(InterfaceC14253a interfaceC14253a) {
        try {
            Iterator<AbstractC14386a> it = this.mDownloadListeners.iterator();
            while (it.hasNext()) {
                it.next().mo66295a(this);
            }
            notifyDownloadCompleted(interfaceC14253a);
            if (this.mWakeInstallApk) {
                installApk();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPending(InterfaceC14253a interfaceC14253a, int i, int i2) {
        try {
            Iterator<AbstractC14386a> it = this.mDownloadListeners.iterator();
            while (it.hasNext()) {
                it.next();
            }
            notifyDownloadPending();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onStarted(InterfaceC14253a interfaceC14253a) {
        try {
            Iterator<AbstractC14386a> it = this.mDownloadListeners.iterator();
            while (it.hasNext()) {
                it.next().mo66298b(this);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWarn(InterfaceC14253a interfaceC14253a) {
        try {
            Iterator<AbstractC14386a> it = this.mDownloadListeners.iterator();
            while (it.hasNext()) {
                it.next();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPause(InterfaceC14253a interfaceC14253a, int i, int i2) {
        try {
            Iterator<AbstractC14386a> it = this.mDownloadListeners.iterator();
            while (it.hasNext()) {
                it.next().mo66299c(this);
            }
            notifyDownloadProgress(interfaceC14253a, true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(InterfaceC14253a interfaceC14253a, Throwable th) {
        try {
            Iterator<AbstractC14386a> it = this.mDownloadListeners.iterator();
            while (it.hasNext()) {
                it.next().mo66297a(this, th);
            }
            notifyDownloadError(interfaceC14253a);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void onCanceled(InterfaceC14253a interfaceC14253a) {
        try {
            this.mIsCanceled = true;
            Iterator<AbstractC14386a> it = this.mDownloadListeners.iterator();
            while (it.hasNext()) {
                it.next().mo66300d(this);
            }
            interfaceC14253a.cancel();
            notifyDownloadCanceled();
            C14317r.m66014BG().m66024v(getId(), this.mBaseDownloadTask.getTargetFilePath());
            releaseDownloadTask();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void releaseDownloadTask() {
        this.mBaseDownloadTask.mo65581a(null);
        clearListener();
    }

    private void onResume(InterfaceC14253a interfaceC14253a, int i, int i2) {
        try {
            Iterator<AbstractC14386a> it = this.mDownloadListeners.iterator();
            while (it.hasNext()) {
                it.next().mo66301e(this);
            }
            notifyDownloadProgress(interfaceC14253a, true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void notifyDownloadPending() {
        if ((this.mNotificationVisibility & 2) != 0) {
            notify(this, new InterfaceC15341a<InterfaceC15329d>() { // from class: com.kwad.sdk.DownloadTask.2
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void accept(InterfaceC15329d interfaceC15329d) {
                    interfaceC15329d.mo68419i(DownloadTask.this);
                }
            });
        }
    }

    private void notifyDownloadCompleted(InterfaceC14253a interfaceC14253a) {
        if ((this.mNotificationVisibility & 2) != 0) {
            notify(this, new InterfaceC15341a<InterfaceC15329d>() { // from class: com.kwad.sdk.DownloadTask.3
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void accept(InterfaceC15329d interfaceC15329d) {
                    interfaceC15329d.mo68421k(DownloadTask.this);
                }
            });
        }
    }

    private void notifyDownloadProgress(InterfaceC14253a interfaceC14253a, final boolean z) {
        if ((interfaceC14253a.getSmallFileTotalBytes() == 0 && interfaceC14253a.getSmallFileSoFarBytes() == 0) || TextUtils.isEmpty(interfaceC14253a.getFilename()) || (this.mNotificationVisibility & 1) == 0) {
            return;
        }
        notify(this, new InterfaceC15341a<InterfaceC15329d>() { // from class: com.kwad.sdk.DownloadTask.4
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC15329d interfaceC15329d) {
                interfaceC15329d.mo68415a(DownloadTask.this, z);
            }
        });
    }

    private void notifyDownloadError(InterfaceC14253a interfaceC14253a) {
        if ((this.mNotificationVisibility & 1) != 0) {
            notify(this, new InterfaceC15341a<InterfaceC15329d>() { // from class: com.kwad.sdk.DownloadTask.5
                /* JADX INFO: Access modifiers changed from: private */
                @Override // com.kwad.sdk.p1151g.InterfaceC15341a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void accept(InterfaceC15329d interfaceC15329d) {
                    interfaceC15329d.mo68420j(DownloadTask.this);
                }
            });
        }
    }

    private void notify(DownloadTask downloadTask, InterfaceC15341a<InterfaceC15329d> interfaceC15341a) {
        InterfaceC15329d interfaceC15329dM66620EA = C14444c.m66614Ey().m66620EA();
        if (interfaceC15329dM66620EA == null) {
            return;
        }
        if (downloadTask.isCanceled()) {
            interfaceC15329dM66620EA.mo68417dn(downloadTask.getId());
        } else {
            interfaceC15341a.accept(interfaceC15329dM66620EA);
        }
    }

    private void notifyDownloadCanceled() {
        InterfaceC15329d interfaceC15329dM66620EA = C14444c.m66614Ey().m66620EA();
        if (interfaceC15329dM66620EA == null) {
            return;
        }
        interfaceC15329dM66620EA.mo68417dn(getId());
    }

    public void addListener(AbstractC14386a abstractC14386a) {
        if (abstractC14386a == null || this.mDownloadListeners.contains(abstractC14386a)) {
            return;
        }
        this.mDownloadListeners.add(abstractC14386a);
    }

    public void removeListener(AbstractC14386a abstractC14386a) {
        if (abstractC14386a != null) {
            this.mDownloadListeners.remove(abstractC14386a);
        }
    }

    public void clearListener() {
        this.mDownloadListeners.clear();
    }

    public boolean isErrorBecauseWifiRequired() {
        return this.mBaseDownloadTask.mo65576AO() && isError() && (this.mBaseDownloadTask.mo65571AJ() instanceof FileDownloadNetworkPolicyException);
    }

    public boolean isNotificationRemoved() {
        return this.notificationRemoved;
    }

    public void setNotificationRemoved(boolean z) {
        this.notificationRemoved = z;
    }

    public void setAllowedNetworkTypes(int i) {
        this.mAllowedNetworkTypes = i;
        this.mBaseDownloadTask.mo65586bu((i ^ 2) == 0);
    }

    public static class DownloadRequest implements Serializable {
        private static final long serialVersionUID = -3638290207248829674L;
        private int mAllowedNetworkTypes;
        private String mDestinationFileName;
        private String mDownloadUrl;
        private Serializable mTag;
        private final Map<String, String> mRequestHeaders = new HashMap();
        private boolean mInstallAfterDownload = true;

        @Deprecated
        private boolean mIsPhotoAdDownloadRequest = false;
        private int mNotificationVisibility = 0;
        public boolean downloadEnablePause = false;
        private String mDestinationDir = C14444c.m66614Ey().m66622Ez().getPath();

        public DownloadRequest(String str) {
            this.mAllowedNetworkTypes = 3;
            this.mDownloadUrl = str;
            NetworkInfo networkInfoM70994dz = C15562aq.m70994dz(C14444c.m66614Ey().getContext());
            if (networkInfoM70994dz != null && networkInfoM70994dz.getType() == 0) {
                this.mAllowedNetworkTypes = 3;
            } else {
                this.mAllowedNetworkTypes = 2;
            }
        }

        public String getDownloadUrl() {
            return this.mDownloadUrl;
        }

        public String getDestinationDir() {
            return this.mDestinationDir;
        }

        public String getDestinationFileName() {
            return this.mDestinationFileName;
        }

        public DownloadRequest setDestinationDir(String str) {
            this.mDestinationDir = str;
            return this;
        }

        public DownloadRequest setDestinationFileName(String str) {
            this.mDestinationFileName = str;
            return this;
        }

        public DownloadRequest setTag(Serializable serializable) {
            this.mTag = serializable;
            return this;
        }

        public Serializable getTag() {
            return this.mTag;
        }

        public boolean isPhotoAdDownloadRequest() {
            return this.mIsPhotoAdDownloadRequest;
        }

        public void setIsPhotoAdDownloadRequest() {
            this.mIsPhotoAdDownloadRequest = true;
        }

        public DownloadRequest addRequestHeader(String str, String str2) {
            C15571az.m71064hY(str);
            if (str.contains(SymbolExpUtil.SYMBOL_COLON)) {
                throw new IllegalArgumentException("header may not contain ':'");
            }
            if (str2 == null) {
                str2 = "";
            }
            this.mRequestHeaders.put(str, str2);
            return this;
        }

        public DownloadRequest setInstallAfterDownload(boolean z) {
            this.mInstallAfterDownload = z;
            return this;
        }

        public DownloadRequest setNotificationVisibility(int i) {
            this.mNotificationVisibility = i;
            return this;
        }

        public DownloadRequest setAllowedNetworkTypes(int i) {
            this.mAllowedNetworkTypes = i;
            return this;
        }

        public int getAllowedNetworkTypes() {
            return this.mAllowedNetworkTypes;
        }

        public boolean isDownloadEnablePause() {
            return this.downloadEnablePause;
        }

        public void setDownloadEnablePause(boolean z) {
            this.downloadEnablePause = z;
        }
    }
}
