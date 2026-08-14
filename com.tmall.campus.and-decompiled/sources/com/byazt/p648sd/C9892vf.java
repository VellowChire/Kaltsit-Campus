package com.byazt.p648sd;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.byazt.p295cb.C7321l;
import com.byazt.p356et.C7703w;
import com.byazt.p425hx.C8187vf;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p505ln.C8826qa;
import com.byazt.p513m.BaseException;
import com.byazt.p532mx.C9018t;
import com.byazt.p533my.C9030i;
import com.byazt.p535n.InterfaceC9056ju;
import com.byazt.p577p.C9431i;
import com.byazt.p620r.C9696t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.sd.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT, 16})
public class C9892vf implements InterfaceC9056ju {
    @Override // com.byazt.p535n.InterfaceC9056ju
    /* JADX INFO: renamed from: vf */
    public void mo33457vf(DownloadInfo downloadInfo) throws BaseException {
        if (downloadInfo == null || !m47802t(downloadInfo)) {
            return;
        }
        m47803vf(C7321l.getContext(), downloadInfo);
    }

    @Override // com.byazt.p535n.InterfaceC9056ju
    /* JADX INFO: renamed from: a */
    public boolean mo33456a(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            return C9030i.m42365a(C8187vf.m37102vf(downloadInfo.getId()));
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    private boolean m47802t(DownloadInfo downloadInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append(downloadInfo.getSavePath());
        String str = File.separator;
        sb.append(str);
        sb.append(downloadInfo.getName());
        String string = sb.toString();
        File file = new File(string);
        String strM45053vf = C9431i.m45053vf(C7321l.getContext(), C9696t.m46470vf(downloadInfo, file), string);
        boolean zRenameTo = false;
        if (!TextUtils.isEmpty(strM45053vf)) {
            String str2 = strM45053vf + ".apk";
            if (str2.equals(downloadInfo.getName())) {
                return true;
            }
            try {
                zRenameTo = file.renameTo(new File(downloadInfo.getSavePath() + str + str2));
                if (zRenameTo) {
                    downloadInfo.setName(str2);
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        return zRenameTo;
    }

    /* JADX INFO: renamed from: vf */
    private void m47803vf(Context context, final DownloadInfo downloadInfo) {
        String str = downloadInfo.getSavePath() + File.separator + downloadInfo.getName();
        Cursor cursorQuery = context.getContentResolver().query(MediaStore.Files.getContentUri("external"), new String[]{"_id"}, "_data=? ", new String[]{str}, null);
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            downloadInfo.safePutToDBJsonData("file_content_uri", ContentUris.withAppendedId(MediaStore.Files.getContentUri("external"), cursorQuery.getInt(cursorQuery.getColumnIndex("_id"))).toString());
        } else {
            MediaScannerConnection.scanFile(context, new String[]{str}, new String[]{AdBaseConstants.MIME_APK}, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.byazt.sd.vf.1
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public void onScanCompleted(String str2, Uri uri) {
                    if (uri != null) {
                        downloadInfo.safePutToDBJsonData("file_content_uri", uri.toString());
                        C9018t.m42251pw().mo32719vf(downloadInfo);
                    }
                }
            });
        }
        C7703w.m33546vf(cursorQuery);
    }
}
