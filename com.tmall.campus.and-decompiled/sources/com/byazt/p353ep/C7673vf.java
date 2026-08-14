package com.byazt.p353ep;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.byazt.hel.C8116dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.pgv.C9471vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ep.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TTMP_DNS_PARSE_TIMEOUT, 16})
public class C7673vf implements C8116dt.vf {

    /* JADX INFO: renamed from: vf */
    public C9471vf f32716vf;

    @Override // com.byazt.hel.C8116dt.vf
    public void init() {
    }

    public C7673vf(C9471vf c9471vf) {
        this.f32716vf = c9471vf;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public void injectContext(Context context) {
        C9471vf c9471vf = this.f32716vf;
        if (c9471vf != null) {
            c9471vf.m45181vf(context);
        }
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getTableName() {
        C9471vf c9471vf = this.f32716vf;
        if (c9471vf != null) {
            return c9471vf.m45180vf();
        }
        return null;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getType(Uri uri) {
        C9471vf c9471vf = this.f32716vf;
        if (c9471vf != null) {
            return c9471vf.getType(uri);
        }
        return null;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        C9471vf c9471vf = this.f32716vf;
        if (c9471vf != null) {
            return c9471vf.query(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Uri insert(Uri uri, ContentValues contentValues) {
        C9471vf c9471vf = this.f32716vf;
        if (c9471vf != null) {
            return c9471vf.insert(uri, contentValues);
        }
        return null;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int delete(Uri uri, String str, String[] strArr) {
        C9471vf c9471vf = this.f32716vf;
        if (c9471vf != null) {
            return c9471vf.delete(uri, str, strArr);
        }
        return 0;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        C9471vf c9471vf = this.f32716vf;
        if (c9471vf != null) {
            return c9471vf.update(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
