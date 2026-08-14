package com.taobao.monitor.performance.cpu;

import android.os.Process;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.nio.CharBuffer;

/* JADX INFO: loaded from: classes6.dex */
public class LinuxTaskTracker {
    public final String procName;
    public final String procStatPath;
    public final String threadTaskDirPath;
    public static final int PID = Process.myPid();
    public static long sJiffyHz = 0;
    public static final ThreadLocal<byte[]> TASK_BUFFER_REF = new ThreadLocal<>();

    public static byte[] getTaskLocalBuffers() {
        ThreadLocal<byte[]> threadLocal = TASK_BUFFER_REF;
        if (threadLocal.get() == null) {
            threadLocal.set(new byte[128]);
        }
        return threadLocal.get();
    }

    public LinuxTaskTracker(String str) {
        this.procName = str;
        StringBuilder sb = new StringBuilder();
        sb.append("/proc/");
        int i = PID;
        sb.append(i);
        sb.append("/stat");
        this.procStatPath = sb.toString();
        this.threadTaskDirPath = "/proc/" + i + "/task/";
    }

    @Nullable
    /* JADX INFO: renamed from: of */
    public TaskStat m78559of() {
        TaskStat taskStat = parse(PID, this.procStatPath, getTaskLocalBuffers());
        if (taskStat != null) {
            taskStat.name = this.procName;
        }
        return taskStat;
    }

    @Nullable
    public static TaskStat parse(long j, String str, byte[] bArr) {
        FileReader fileReader = new FileReader(str, bArr);
        try {
            try {
                int i = fileReader.read();
                TaskStat taskStat = new TaskStat();
                taskStat.f71295id = j;
                TaskStat taskStat2 = parse(taskStat, bArr, i);
                try {
                    fileReader.close();
                } catch (Exception unused) {
                }
                return taskStat2;
            } catch (Exception unused2) {
                return null;
            }
        } catch (Throwable unused3) {
            fileReader.close();
            return null;
        }
    }

    public static TaskStat parse(TaskStat taskStat, byte[] bArr, int i) {
        try {
            FileParser fileParser = new FileParser(bArr, i);
            fileParser.reset();
            fileParser.skipLeftBrace();
            CharBuffer toSymbol = fileParser.readToSymbol(DinamicTokenizer.TokenRPR, CharBuffer.allocate(16));
            fileParser.skipSpaces();
            CharBuffer word = fileParser.readWord(CharBuffer.allocate(1));
            for (int i2 = 0; i2 < 11; i2++) {
                fileParser.skipSpaces();
            }
            taskStat.name = String.valueOf(toSymbol);
            taskStat.stat = String.valueOf(word);
            taskStat.utime = readJiffy(fileParser);
            taskStat.stime = readJiffy(fileParser);
            taskStat.cutime = readJiffy(fileParser);
            taskStat.cstime = readJiffy(fileParser);
            return taskStat;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static long readJiffy(FileParser fileParser) {
        long number = fileParser.readNumber();
        fileParser.skipSpaces();
        return number;
    }

    public static TaskStat diff(TaskStat taskStat, @NonNull TaskStat taskStat2) {
        if (taskStat == null) {
            taskStat2.newAddFlag = true;
            taskStat2.diffJiffy = taskStat2.getJiffies();
            return taskStat2;
        }
        taskStat2.newAddFlag = false;
        taskStat2.diffJiffy = taskStat2.getJiffies() - taskStat.getJiffies();
        return taskStat2;
    }
}
