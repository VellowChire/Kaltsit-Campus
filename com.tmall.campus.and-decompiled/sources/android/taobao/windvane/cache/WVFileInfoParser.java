package android.taobao.windvane.cache;

import android.taobao.windvane.util.TaoLog;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes.dex */
public class WVFileInfoParser {
    public static WVFileInfo getFileInfo(byte[] bArr, int i, int i2) {
        try {
            return getFileInfo(new String(bArr, i, i2, "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static WVFileInfo getFileInfo(String str) {
        if (str.length() > 60 && str.charAt(13) == '~' && str.charAt(27) == '~' && str.charAt(60) == '~') {
            WVFileInfo wVFileInfo = new WVFileInfo();
            String[] strArrSplit = str.split("~");
            if (7 != strArrSplit.length) {
                return null;
            }
            try {
                wVFileInfo.expireTime = Long.parseLong(strArrSplit[0]);
                try {
                    wVFileInfo.lastModified = Long.parseLong(strArrSplit[1]);
                    wVFileInfo.fileName = strArrSplit[2];
                    wVFileInfo.sha256ToHex = strArrSplit[3];
                    wVFileInfo.mimeType = strArrSplit[4];
                    wVFileInfo.etag = strArrSplit[5];
                    wVFileInfo.encoding = strArrSplit[6];
                    return wVFileInfo;
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    return null;
                }
            } catch (NumberFormatException e2) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public static WVFileInfo updateFileInfo(int i, WVFileInfo wVFileInfo, FileChannel fileChannel) {
        if (TaoLog.getLogStatus()) {
            TaoLog.m17d("FileInfoParser", "updateFileInfo filename:" + wVFileInfo.fileName + "operation:" + i);
        }
        if (i == 1) {
            refreshFileInfo(wVFileInfo, fileChannel);
        } else if (i == 2) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (wVFileInfo.expireTime == 0) {
                wVFileInfo.expireTime = jCurrentTimeMillis + 300000;
            }
            refreshFileInfo(wVFileInfo, fileChannel);
        } else if (i == 3) {
            wVFileInfo.valid = false;
            refreshFileInfo(wVFileInfo, fileChannel);
        } else if (i == 4) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (wVFileInfo.expireTime == 0) {
                wVFileInfo.expireTime = jCurrentTimeMillis2 + 300000;
            }
            try {
                wVFileInfo.pos = fileChannel.size();
            } catch (IOException e) {
                TaoLog.m19e("FileInfoParser", "updateFileInfo setPos error:" + wVFileInfo.fileName + ". fChannel.size():" + e.getMessage());
            }
            refreshFileInfo(wVFileInfo, fileChannel);
        }
        return wVFileInfo;
    }

    public static void refreshFileInfo(WVFileInfo wVFileInfo, FileChannel fileChannel) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        byte[] bArrComposeFileInfoStr = wVFileInfo.composeFileInfoStr();
        if (bArrComposeFileInfoStr == null) {
            return;
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrComposeFileInfoStr.length + 1);
        byteBufferAllocate.put(bArrComposeFileInfoStr);
        byteBufferAllocate.put((byte) 10);
        byteBufferAllocate.position(0);
        try {
            fileChannel.write(byteBufferAllocate, wVFileInfo.pos);
        } catch (IOException e) {
            TaoLog.m19e("FileInfoParser", "refreshFileInfo: write error. " + e.getMessage());
        }
        if (TaoLog.getLogStatus()) {
            TaoLog.m17d("FileInfoParser", "refreshFileInfo time cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }
}
