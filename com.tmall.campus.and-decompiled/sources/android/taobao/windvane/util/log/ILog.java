package android.taobao.windvane.util.log;

import androidx.exifinterface.media.ExifInterface;

/* JADX INFO: loaded from: classes.dex */
public interface ILog {
    /* JADX INFO: renamed from: d */
    void mo4d(String str, String str2);

    /* JADX INFO: renamed from: e */
    void mo5e(String str, String str2);

    /* JADX INFO: renamed from: e */
    void mo6e(String str, String str2, Throwable th);

    /* JADX INFO: renamed from: i */
    void mo7i(String str, String str2);

    /* JADX INFO: renamed from: v */
    void mo8v(String str, String str2);

    /* JADX INFO: renamed from: w */
    void mo9w(String str, String str2);

    /* JADX INFO: renamed from: w */
    void mo10w(String str, String str2, Throwable th);

    public enum LogLevelEnum {
        VERBOSE(0, "V"),
        DEBUG(1, "D"),
        INFO(2, "I"),
        WARNING(3, ExifInterface.LONGITUDE_WEST),
        ERROR(4, ExifInterface.LONGITUDE_EAST);

        private int LogLevel;
        private String LogLevelName;

        LogLevelEnum(int i, String str) {
            this.LogLevelName = str;
            this.LogLevel = i;
        }

        public String getLogLevelName() {
            return this.LogLevelName;
        }

        public int getLogLevel() {
            return this.LogLevel;
        }
    }
}
