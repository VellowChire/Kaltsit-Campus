package com.taobao.android.dinamic.tempate;

import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamic.tempate.manager.LayoutFileManager;
import com.taobao.android.dinamic.tempate.manager.TemplatePerfInfo;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes6.dex */
public class SerialTaskManager {
    private static final String TAG = "SerialTaskManager";
    private volatile DownLoadTask mActive;
    final ArrayDeque<DownLoadTask> mTasks = new ArrayDeque<>();

    public interface LayoutFileLoadListener {
        void onFinished(DownloadResult downloadResult);
    }

    public synchronized void execute(DownLoadTask downLoadTask) {
        downLoadTask.taskManager = this;
        this.mTasks.offer(downLoadTask);
        if (this.mActive == null) {
            scheduleNext();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void scheduleNext() {
        DownLoadTask downLoadTaskPoll = this.mTasks.poll();
        this.mActive = downLoadTaskPoll;
        if (downLoadTaskPoll != null) {
            this.mActive.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    public static final class DownLoadTask extends AsyncTask<Void, DownloadResult, DownloadResult> {
        private ArrayList<DinamicTemplate> alreadyExistTemplates;
        private ArrayList<DinamicTemplate> failedTemplates;
        private ArrayList<DinamicTemplate> finishedTemplates;
        private long interval;
        private TimerTask intervalRun;
        private volatile boolean isFinished;
        private final LayoutFileManager layoutFileManager;
        LayoutFileLoadListener listener;
        String module;
        private SerialTaskManager taskManager;
        List<DinamicTemplate> templates;
        private Timer timer;
        private ArrayList<DinamicTemplate> totalFailedTemplates;
        private ArrayList<DinamicTemplate> totalFinishedTemplates;

        public DownLoadTask(LayoutFileManager layoutFileManager) {
            this.interval = C3774b.f5560a;
            this.finishedTemplates = new ArrayList<>();
            this.failedTemplates = new ArrayList<>();
            this.totalFinishedTemplates = new ArrayList<>();
            this.totalFailedTemplates = new ArrayList<>();
            this.alreadyExistTemplates = new ArrayList<>();
            this.intervalRun = new TimerTask() { // from class: com.taobao.android.dinamic.tempate.SerialTaskManager.DownLoadTask.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    synchronized (DownLoadTask.this) {
                        if (DownLoadTask.this.isFinished) {
                            return;
                        }
                        try {
                            if (DownLoadTask.this.finishedTemplates.size() > 0 || DownLoadTask.this.failedTemplates.size() > 0) {
                                DownLoadTask downLoadTask = DownLoadTask.this;
                                downLoadTask.publishProgress(downLoadTask.buildResult());
                                DownLoadTask.this.finishedTemplates.clear();
                                DownLoadTask.this.failedTemplates.clear();
                            }
                        } catch (Exception e) {
                            DinamicLog.m78464e(SerialTaskManager.TAG, e, "callback onFinished is error");
                        }
                    }
                }
            };
            this.layoutFileManager = layoutFileManager;
        }

        public DownLoadTask(LayoutFileManager layoutFileManager, int i) {
            this.interval = C3774b.f5560a;
            this.finishedTemplates = new ArrayList<>();
            this.failedTemplates = new ArrayList<>();
            this.totalFinishedTemplates = new ArrayList<>();
            this.totalFailedTemplates = new ArrayList<>();
            this.alreadyExistTemplates = new ArrayList<>();
            this.intervalRun = new TimerTask() { // from class: com.taobao.android.dinamic.tempate.SerialTaskManager.DownLoadTask.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    synchronized (DownLoadTask.this) {
                        if (DownLoadTask.this.isFinished) {
                            return;
                        }
                        try {
                            if (DownLoadTask.this.finishedTemplates.size() > 0 || DownLoadTask.this.failedTemplates.size() > 0) {
                                DownLoadTask downLoadTask = DownLoadTask.this;
                                downLoadTask.publishProgress(downLoadTask.buildResult());
                                DownLoadTask.this.finishedTemplates.clear();
                                DownLoadTask.this.failedTemplates.clear();
                            }
                        } catch (Exception e) {
                            DinamicLog.m78464e(SerialTaskManager.TAG, e, "callback onFinished is error");
                        }
                    }
                }
            };
            this.layoutFileManager = layoutFileManager;
            this.interval = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public DownloadResult buildResult() {
            DownloadResult downloadResult = new DownloadResult();
            downloadResult.isFinished = this.isFinished;
            downloadResult.finishedTemplates = (ArrayList) this.finishedTemplates.clone();
            downloadResult.failedTemplates = (ArrayList) this.failedTemplates.clone();
            downloadResult.totalFinishedTemplates = (ArrayList) this.totalFinishedTemplates.clone();
            downloadResult.totalFailedTemplates = (ArrayList) this.totalFailedTemplates.clone();
            downloadResult.alreadyExistTemplates = (ArrayList) this.alreadyExistTemplates.clone();
            return downloadResult;
        }

        @Override // android.os.AsyncTask
        public DownloadResult doInBackground(Void... voidArr) {
            byte[] templateById;
            List<DinamicTemplate> list = this.templates;
            if (list == null || list.isEmpty()) {
                this.isFinished = true;
                return buildResult();
            }
            HashSet hashSet = new HashSet();
            for (DinamicTemplate dinamicTemplate : this.templates) {
                if (dinamicTemplate == null || TextUtils.isEmpty(dinamicTemplate.templateUrl) || TextUtils.isEmpty(dinamicTemplate.name) || TextUtils.isEmpty(dinamicTemplate.version)) {
                    this.failedTemplates.add(dinamicTemplate);
                    this.totalFailedTemplates.add(dinamicTemplate);
                } else {
                    LayoutFileRequest layoutFileRequestCheckNeedDownload = checkNeedDownload(dinamicTemplate);
                    if (layoutFileRequestCheckNeedDownload == null) {
                        this.alreadyExistTemplates.add(dinamicTemplate);
                    } else {
                        hashSet.add(layoutFileRequestCheckNeedDownload);
                    }
                }
            }
            if (!hashSet.isEmpty()) {
                Timer timer = new Timer();
                this.timer = timer;
                TimerTask timerTask = this.intervalRun;
                long j = this.interval;
                timer.schedule(timerTask, j, j);
                ArrayList arrayList = new ArrayList(hashSet);
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    LayoutFileRequest layoutFileRequest = (LayoutFileRequest) arrayList.get(i);
                    try {
                        templateById = this.layoutFileManager.getTemplateById(layoutFileRequest.dinamicTemplate, layoutFileRequest.layoutKey, layoutFileRequest.url, new TemplatePerfInfo(this.module));
                    } catch (Throwable th) {
                        DinamicLog.m78463e(SerialTaskManager.TAG, "remote getTemplate", th);
                        templateById = null;
                    }
                    synchronized (this) {
                        if (templateById == null) {
                            try {
                                this.totalFailedTemplates.add(layoutFileRequest.dinamicTemplate);
                                this.failedTemplates.add(layoutFileRequest.dinamicTemplate);
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        } else {
                            this.totalFinishedTemplates.add(layoutFileRequest.dinamicTemplate);
                            this.finishedTemplates.add(layoutFileRequest.dinamicTemplate);
                        }
                        if (i == size - 1) {
                            this.isFinished = true;
                            this.timer.cancel();
                        }
                    }
                }
            } else {
                this.isFinished = true;
            }
            return buildResult();
        }

        @Override // android.os.AsyncTask
        public void onPostExecute(DownloadResult downloadResult) {
            try {
                try {
                    this.listener.onFinished(downloadResult);
                } catch (Exception e) {
                    DinamicLog.m78464e(SerialTaskManager.TAG, e, "callback onFinished is error");
                }
            } finally {
                this.taskManager.scheduleNext();
            }
        }

        @Override // android.os.AsyncTask
        public void onProgressUpdate(DownloadResult... downloadResultArr) {
            try {
                this.listener.onFinished(downloadResultArr[0]);
            } catch (Exception e) {
                DinamicLog.m78464e(SerialTaskManager.TAG, e, "callback onFinished is error");
            }
        }

        private LayoutFileRequest checkNeedDownload(@Nullable DinamicTemplate dinamicTemplate) {
            String templateKey = getTemplateKey(dinamicTemplate);
            if (TextUtils.isEmpty(templateKey) || this.layoutFileManager.readLocalLayoutFileAndUpdateDB(templateKey) != null) {
                return null;
            }
            LayoutFileRequest layoutFileRequest = new LayoutFileRequest();
            layoutFileRequest.layoutKey = templateKey;
            layoutFileRequest.url = dinamicTemplate.templateUrl;
            layoutFileRequest.dinamicTemplate = dinamicTemplate;
            return layoutFileRequest;
        }

        public String getTemplateKey(DinamicTemplate dinamicTemplate) {
            return dinamicTemplate.name + "_" + dinamicTemplate.version;
        }
    }

    public static final class LayoutFileRequest {
        public DinamicTemplate dinamicTemplate;
        public String layoutKey;
        public String url;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || LayoutFileRequest.class != obj.getClass()) {
                return false;
            }
            return TextUtils.equals(this.layoutKey, ((LayoutFileRequest) obj).layoutKey);
        }

        public int hashCode() {
            String str = this.layoutKey;
            if (str == null) {
                return -1;
            }
            return str.hashCode();
        }
    }
}
