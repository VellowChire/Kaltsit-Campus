package com.taobao.downloader.download.impl2;

import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.downloader.download.IDownloader;
import com.taobao.downloader.download.IListener;
import com.taobao.downloader.download.impl2.OutputContext;
import com.taobao.downloader.download.protocol.DLConnection;
import com.taobao.downloader.download.protocol.DLInputStream;
import com.taobao.downloader.request.task.SingleTask;
import com.taobao.downloader.util.FileUtil;
import com.taobao.downloader.util.LogUtil;
import com.taobao.downloader.util.MonitorUtil;
import com.taobao.downloader.util.Switcher;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class DefaultDownloader2 implements IDownloader {
    public InputContext inputContext;
    public int mStatus;
    public OutputContext outputContext;

    @Override // com.taobao.downloader.download.IDownloader
    public void download(SingleTask singleTask, IListener iListener) {
        int status;
        OutputContext outputContext;
        this.inputContext = new InputContext(singleTask);
        this.outputContext = new OutputContext(iListener);
        try {
            status = getStatus();
        } finally {
            try {
            } finally {
            }
        }
        if (status > 0) {
            this.outputContext.errorInfo.addErrorInfo(-20, status, "");
        } else {
            try {
                this.inputContext.prepareDownload();
            } catch (Throwable th) {
                this.outputContext.errorInfo.addErrorInfo(-10, 0, singleTask.item.url).urlError = true;
                LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "prepare download exception", th);
            }
            if (this.inputContext.hitFileCache()) {
                outputContext = this.outputContext;
                outputContext.successCode = 11;
                outputContext.callback(this.inputContext);
            } else if (this.inputContext.hitTmpCache()) {
                InputContext inputContext = this.inputContext;
                if (FileUtil.mvFile(inputContext.tempFile, inputContext.downloadFile)) {
                    this.outputContext.successCode = 11;
                } else {
                    this.outputContext.errorInfo.addErrorInfo(-11, this.inputContext.downloadFile.getParentFile().canWrite() ? 104 : 105, "rename tmp file error").ioError = true;
                }
            } else {
                doNetworkDownload();
                return;
            }
        }
        outputContext = this.outputContext;
        outputContext.callback(this.inputContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.taobao.downloader.download.impl2.DefaultDownloader2] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.taobao.downloader.download.protocol.DLInputStream] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v4, types: [long] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [com.taobao.downloader.download.protocol.DLInputStream] */
    /* JADX WARN: Type inference failed for: r8v8, types: [com.taobao.downloader.download.protocol.DLInputStream] */
    /* JADX WARN: Type inference failed for: r8v9 */
    public final boolean doNetworkDownload() throws Throwable {
        Throwable th;
        DLConnection connection;
        ?? r8;
        RandomAccessFile randomAccessFile = null;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            connection = getConnection();
            try {
                MonitorUtil.DownloadStat downloadStat = this.outputContext.downloadStat;
                ?? CurrentTimeMillis = downloadStat.connectTime + (System.currentTimeMillis() - jCurrentTimeMillis);
                downloadStat.connectTime = CurrentTimeMillis;
                if (connection == null) {
                    if (connection != null) {
                        try {
                            connection.disConnect();
                        } catch (Throwable th2) {
                            LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th2);
                        }
                    }
                    return false;
                }
                try {
                    try {
                        CurrentTimeMillis = connection.getInputStream();
                        if (CurrentTimeMillis == 0) {
                            try {
                                throw new IOException("inputstream is null");
                            } catch (IOException e) {
                                e = e;
                                LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "conn.getinputstream exception", e);
                                this.outputContext.errorInfo.addErrorInfo(-12, 205, connection.getErrorMsg()).connectError = true;
                                if (CurrentTimeMillis != 0) {
                                    try {
                                        CurrentTimeMillis.close();
                                    } catch (Throwable th3) {
                                        LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th3);
                                    }
                                }
                                try {
                                    connection.disConnect();
                                } catch (Throwable th4) {
                                    LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th4);
                                }
                                return false;
                            }
                        }
                        try {
                            RandomAccessFile randomAccessFile2 = this.inputContext.getRandomAccessFile();
                            if (randomAccessFile2 == null) {
                                throw new FileNotFoundException("outputStream is null");
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            boolean zSaveData = saveData(CurrentTimeMillis, randomAccessFile2);
                            this.outputContext.downloadStat.downloadTime += System.currentTimeMillis() - jCurrentTimeMillis2;
                            if (!zSaveData) {
                                if (randomAccessFile2 != null) {
                                    try {
                                        randomAccessFile2.close();
                                    } catch (IOException e2) {
                                        LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", e2);
                                    }
                                }
                                if (CurrentTimeMillis != 0) {
                                    try {
                                        CurrentTimeMillis.close();
                                    } catch (Throwable th5) {
                                        LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th5);
                                    }
                                }
                                try {
                                    connection.disConnect();
                                } catch (Throwable th6) {
                                    LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th6);
                                }
                                return false;
                            }
                            if (!this.inputContext.hitTmpCache()) {
                                this.inputContext.tempFile.delete();
                                this.outputContext.errorInfo.addErrorInfo(this.inputContext.getFileErrorCode(), 106, "download invalid");
                                if (randomAccessFile2 != null) {
                                    try {
                                        randomAccessFile2.close();
                                    } catch (IOException e3) {
                                        LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", e3);
                                    }
                                }
                                if (CurrentTimeMillis != 0) {
                                    try {
                                        CurrentTimeMillis.close();
                                    } catch (Throwable th7) {
                                        LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th7);
                                    }
                                }
                                try {
                                    connection.disConnect();
                                } catch (Throwable th8) {
                                    LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th8);
                                }
                                return false;
                            }
                            InputContext inputContext = this.inputContext;
                            if (FileUtil.mvFile(inputContext.tempFile, inputContext.downloadFile)) {
                                this.outputContext.successCode = 10;
                                if (randomAccessFile2 != null) {
                                    try {
                                        randomAccessFile2.close();
                                    } catch (IOException e4) {
                                        LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", e4);
                                    }
                                }
                                if (CurrentTimeMillis != 0) {
                                    try {
                                        CurrentTimeMillis.close();
                                    } catch (Throwable th9) {
                                        LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th9);
                                    }
                                }
                                try {
                                    connection.disConnect();
                                } catch (Throwable th10) {
                                    LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th10);
                                }
                                return true;
                            }
                            this.outputContext.errorInfo.addErrorInfo(-11, this.inputContext.downloadFile.getParentFile().canWrite() ? 104 : 105, "rename tmp file error").ioError = true;
                            if (randomAccessFile2 != null) {
                                try {
                                    randomAccessFile2.close();
                                } catch (IOException e5) {
                                    LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", e5);
                                }
                            }
                            if (CurrentTimeMillis != 0) {
                                try {
                                    CurrentTimeMillis.close();
                                } catch (Throwable th11) {
                                    LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th11);
                                }
                            }
                            try {
                                connection.disConnect();
                            } catch (Throwable th12) {
                                LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th12);
                            }
                            return false;
                        } catch (FileNotFoundException e6) {
                            LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "getRandomAccessFile", e6);
                            this.outputContext.errorInfo.addErrorInfo(-11, 103, connection.getErrorMsg()).ioError = true;
                            if (0 != 0) {
                                try {
                                    randomAccessFile.close();
                                } catch (IOException e7) {
                                    LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", e7);
                                }
                            }
                            if (CurrentTimeMillis != 0) {
                                try {
                                    CurrentTimeMillis.close();
                                } catch (Throwable th13) {
                                    LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th13);
                                }
                            }
                            try {
                                connection.disConnect();
                            } catch (Throwable th14) {
                                LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th14);
                            }
                            return false;
                        }
                    } catch (IOException e8) {
                        e = e8;
                        CurrentTimeMillis = 0;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    r8 = CurrentTimeMillis;
                }
            } catch (Throwable th16) {
                th = th16;
                r8 = 0;
            }
        } catch (Throwable th17) {
            th = th17;
            connection = null;
            r8 = 0;
        }
        if (0 != 0) {
            try {
                randomAccessFile.close();
            } catch (IOException e9) {
                LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", e9);
            }
        }
        if (r8 != 0) {
            try {
                r8.close();
            } catch (Throwable th18) {
                LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th18);
            }
        }
        if (connection == null) {
            throw th;
        }
        try {
            connection.disConnect();
            throw th;
        } catch (Throwable th19) {
            LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "on exception", th19);
            throw th;
        }
    }

    public final DLConnection getConnection() {
        InputContext inputContext = this.inputContext;
        DLConnection connection = Switcher.getConnection(inputContext.mTask.item, inputContext.mConfig);
        LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "use connction {}", this.inputContext.mTask.item.url, connection.getClass().getSimpleName());
        try {
            InputContext inputContext2 = this.inputContext;
            connection.openConnection(inputContext2.url, inputContext2.mConfig);
            connection.addRequestProperty(HttpHeaderConstant.F_REFER, "download_" + this.inputContext.mTask.param.bizId);
            long previousFileSize = this.inputContext.getPreviousFileSize();
            if (0 != previousFileSize) {
                String str = "bytes=" + previousFileSize + "-";
                LogUtil.debug(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "add request property range {}", str);
                connection.addRequestProperty("Range", str);
                this.outputContext.downloadStat.range = true;
            } else {
                this.outputContext.downloadStat.range = false;
            }
            try {
                connection.connect();
                try {
                    int statusCode = connection.getStatusCode();
                    if (this.inputContext.isHttpStatusCodeOk(connection.getDownloadLength(), statusCode)) {
                        return connection;
                    }
                    this.outputContext.errorInfo.addErrorInfo(-12, statusCode, connection.getErrorMsg()).connectError = true;
                    return null;
                } catch (Exception e) {
                    LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "conn.getstatuscode exception", e);
                    this.outputContext.errorInfo.addErrorInfo(-12, 204, connection.getErrorMsg()).connectError = true;
                    return null;
                }
            } catch (IOException e2) {
                LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "conn.conn exception", e2);
                this.outputContext.errorInfo.addErrorInfo(-12, 203, connection.getErrorMsg()).connectError = true;
                return null;
            }
        } catch (IOException e3) {
            LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "conn.open exception", e3);
            this.outputContext.errorInfo.addErrorInfo(-12, 202, connection.getErrorMsg()).connectError = true;
            return null;
        }
    }

    public final boolean saveData(DLInputStream dLInputStream, RandomAccessFile randomAccessFile) {
        if (dLInputStream == null || randomAccessFile == null) {
            OutputContext.ErrorInfo errorInfo = this.outputContext.errorInfo;
            StringBuilder sb = new StringBuilder();
            sb.append("savedataParam:");
            sb.append(dLInputStream == null);
            sb.append("|");
            sb.append(randomAccessFile == null);
            errorInfo.addErrorInfo(-19, 0, sb.toString());
            return false;
        }
        this.outputContext.mDownloadSize = this.inputContext.tempFile.length();
        FileChannel channel = randomAccessFile.getChannel();
        try {
            channel.position(randomAccessFile.length());
            byte[] bArr = new byte[Switcher.getDLReadBufferSize()];
            while (true) {
                int status = getStatus();
                if (status > 0) {
                    this.outputContext.errorInfo.addErrorInfo(-20, status, "");
                    return false;
                }
                try {
                    int i = dLInputStream.read(bArr);
                    if (-1 == i) {
                        return true;
                    }
                    this.outputContext.hasReadData = true;
                    try {
                        channel.write(ByteBuffer.wrap(bArr, 0, i));
                        OutputContext outputContext = this.outputContext;
                        long j = i;
                        outputContext.mDownloadSize += j;
                        outputContext.downloadStat.traffic += j;
                        outputContext.updateProgress();
                    } catch (IOException e) {
                        LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "fc.write exception", e);
                        this.outputContext.errorInfo.addErrorInfo(-11, 102, getErrorMsg(e)).ioError = true;
                        return false;
                    }
                } catch (Exception e2) {
                    LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "input.read exception", e2);
                    this.outputContext.errorInfo.addErrorInfo(-12, 201, getErrorMsg(e2)).readStreamError = true;
                    return false;
                }
            }
        } catch (IOException e3) {
            LogUtil.error(DXMonitorConstant.DX_MONITOR_DOWNLOADER, "fc.position exception", e3);
            this.outputContext.errorInfo.addErrorInfo(-11, 101, getErrorMsg(e3)).ioError = true;
            return false;
        }
    }

    public final String getErrorMsg(Throwable th) {
        if ((th instanceof RuntimeException) && th.getMessage() != null && th.getMessage().length() < 20) {
            return th.getClass().getSimpleName() + SymbolExpUtil.SYMBOL_COLON + th.getMessage();
        }
        return th.getClass().getSimpleName();
    }

    public final int getStatus() {
        int i = this.mStatus;
        if (i <= 0) {
            return 0;
        }
        if ((i & 1) == 1) {
            return 1;
        }
        if ((i & 2) != 2) {
            return 0;
        }
        if (this.inputContext.tempFile.exists()) {
            this.inputContext.tempFile.delete();
        }
        return 2;
    }
}
