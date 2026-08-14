package com.taobao.tao.log;

import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import org.json.HTTP;

/* JADX INFO: loaded from: classes6.dex */
public class TLog {
    private static void log(LogLevel level, String module, String tag, String content) {
        if (TextUtils.isEmpty(content)) {
            return;
        }
        if (TextUtils.isEmpty(module)) {
            if (TextUtils.isEmpty(tag)) {
                module = "module";
            } else if (tag.contains(".")) {
                String strSubstring = tag.substring(0, tag.indexOf("."));
                tag = tag.substring(tag.indexOf(".") + 1);
                module = strSubstring;
            } else {
                module = tag;
            }
        }
        if (TextUtils.isEmpty(tag)) {
            tag = "tag";
        }
        TLogNative.writeCodeLog(level, module, tag, content);
    }

    public static void logv(String module, String tag, String content) {
        log(LogLevel.V, module, tag, content);
    }

    @Deprecated
    public static void logv(String tag, String content) {
        logv("", tag, content);
    }

    @Deprecated
    public static void logv(String tag, String... content) {
        if (content != null) {
            if (content.length == 1) {
                logv("", tag, content[0]);
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (String str : content) {
                sb.append(str);
                sb.append(TextNode.PADDING_TEXT);
            }
            logv("", tag, sb.toString());
        }
    }

    public static void logd(String module, String tag, String content) {
        log(LogLevel.D, module, tag, content);
    }

    @Deprecated
    public static void logd(String tag, String content) {
        logd("", tag, content);
    }

    @Deprecated
    public static void logd(String tag, String... content) {
        if (content != null) {
            if (content.length == 1) {
                logd("", tag, content[0]);
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (String str : content) {
                sb.append(str);
                sb.append(TextNode.PADDING_TEXT);
            }
            logd("", tag, sb.toString());
        }
    }

    public static void logi(String module, String tag, String content) {
        log(LogLevel.I, module, tag, content);
    }

    @Deprecated
    public static void logi(String tag, String content) {
        logi("", tag, content);
    }

    @Deprecated
    public static void logi(String tag, String... content) {
        if (content != null) {
            if (content.length == 1) {
                logi("", tag, content[0]);
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (String str : content) {
                sb.append(str);
                sb.append(TextNode.PADDING_TEXT);
            }
            logi("", tag, sb.toString());
        }
    }

    public static void logw(String module, String tag, String content) {
        log(LogLevel.W, module, tag, content);
    }

    @Deprecated
    public static void logw(String tag, String content) {
        logw("", tag, content);
    }

    @Deprecated
    public static void logw(String tag, String... content) {
        if (content != null) {
            if (content.length == 1) {
                logw("", tag, content[0]);
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (String str : content) {
                sb.append(str);
                sb.append(TextNode.PADDING_TEXT);
            }
            logw("", tag, sb.toString());
        }
    }

    public static void loge(String module, String tag, String content) {
        log(LogLevel.E, module, tag, content);
    }

    @Deprecated
    public static void loge(String tag, String content) {
        loge("", tag, content);
    }

    @Deprecated
    public static void loge(String tag, String... content) {
        if (content != null) {
            if (content.length == 1) {
                loge("", tag, content[0]);
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (String str : content) {
                sb.append(str);
                sb.append(TextNode.PADDING_TEXT);
            }
            loge("", tag, sb.toString());
        }
    }

    @Deprecated
    public static void logw(String tag, String content, Throwable e) {
        logw("", tag, content, e);
    }

    public static void logw(String module, String tag, String content, Throwable e) {
        String exceptionMsg;
        if (e == null) {
            exceptionMsg = content + "******* NULL == e *******";
        } else {
            exceptionMsg = getExceptionMsg(content, e);
        }
        log(LogLevel.W, module, tag, exceptionMsg);
    }

    @Deprecated
    public static void loge(String tag, String content, Throwable e) {
        loge("", tag, content, e);
    }

    public static void loge(String module, String tag, String content, Throwable e) {
        String exceptionMsg;
        if (e == null) {
            exceptionMsg = content + "******* NULL == e *******";
        } else {
            exceptionMsg = getExceptionMsg(content, e);
        }
        log(LogLevel.E, module, tag, exceptionMsg);
    }

    private static String getExceptionMsg(String content, Throwable e) {
        if (e == null) {
            return null;
        }
        int i = 0;
        if (!TextUtils.isEmpty(content) && content.length() > 10240) {
            content = String.format("%s...", content.substring(0, 10240));
        }
        StringBuilder sb = new StringBuilder();
        String message = e.getMessage();
        String name = e.getClass().getName();
        sb.append("\t");
        sb.append(content + "\t");
        sb.append(name);
        sb.append("  ");
        sb.append(message);
        sb.append(HTTP.CRLF);
        StackTraceElement[] stackTrace = e.getStackTrace();
        if (stackTrace != null) {
            while (true) {
                if (i >= stackTrace.length) {
                    break;
                }
                if (sb.length() >= 30720) {
                    sb.append(String.format("\t... total %d.\r\n", Integer.valueOf(stackTrace.length)));
                    break;
                }
                sb.append("\tat  ");
                sb.append(stackTrace[i]);
                sb.append(HTTP.CRLF);
                i++;
            }
        }
        return sb.toString();
    }

    public static void toLogcat(LogLevel level, String module, String tag, String content) {
        int iD;
        StringBuilder sb = new StringBuilder();
        if (content == null) {
            content = "";
        }
        if (TextUtils.isEmpty(module)) {
            sb.append(tag);
        } else {
            sb.append(module);
            sb.append(".");
            sb.append(tag);
        }
        String string = sb.toString();
        if (Build.VERSION.SDK_INT >= 30 && string.length() > 100) {
            string = string.substring(0, 100);
        }
        int i = C208751.$SwitchMap$com$taobao$tao$log$LogLevel[level.ordinal()];
        if (i == 1) {
            iD = Log.d(string, content);
        } else if (i == 2) {
            iD = Log.i(string, content);
        } else if (i == 3) {
            iD = Log.w(string, content);
        } else if (i == 4) {
            iD = Log.e(string, content);
        } else {
            iD = Log.v(string, content);
        }
        if (iD == -100) {
            try {
                Log.class.getMethod(level.getName().toLowerCase(), String.class, String.class).invoke(null, string, content);
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.taobao.tao.log.TLog$1 */
    public static /* synthetic */ class C208751 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$tao$log$LogLevel;

        static {
            int[] iArr = new int[LogLevel.values().length];
            $SwitchMap$com$taobao$tao$log$LogLevel = iArr;
            try {
                iArr[LogLevel.D.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$tao$log$LogLevel[LogLevel.I.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$tao$log$LogLevel[LogLevel.W.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$taobao$tao$log$LogLevel[LogLevel.E.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$taobao$tao$log$LogLevel[LogLevel.V.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }
}
