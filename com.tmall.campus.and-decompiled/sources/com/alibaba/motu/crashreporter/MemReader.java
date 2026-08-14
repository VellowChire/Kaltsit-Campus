package com.alibaba.motu.crashreporter;

import android.os.Process;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class MemReader {
    public static final int PID = Process.myPid();
    public static final String[] CORES = {"FDSize", "VmPeak", "VmSize", "VmHWM", "VmRSS", "VmData", "VmStk", "VmExe", "VmLib", "VmSwap", "Threads"};

    public static String readMemContent() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new FileReader(new File("/proc/" + PID + "/status")));
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                if (inCores(line)) {
                    String strReplace = line.replace("\t", "").replace(TextNode.PADDING_TEXT, "");
                    sb.append(" ,");
                    sb.append(strReplace);
                }
            }
            String string = sb.toString();
            try {
                bufferedReader.close();
            } catch (IOException unused2) {
            }
            return string;
        } catch (Throwable unused3) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException unused4) {
                }
            }
            return null;
        }
    }

    public static boolean inCores(String str) {
        for (String str2 : CORES) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }
}
