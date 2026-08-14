package com.byazt.p353ep;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.byazt.hel.C8116dt;
import com.byazt.p341eb.C7613dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ep.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TTMP_DNS_PARSE_TIMEOUT, 15})
public class C7672t implements C8116dt.vf {

    /* JADX INFO: renamed from: vf */
    public C7613dt f32715vf = new C7613dt();

    @Override // com.byazt.hel.C8116dt.vf
    public void init() {
    }

    @Override // com.byazt.hel.C8116dt.vf
    public void injectContext(Context context) {
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getTableName() {
        return this.f32715vf.m32976vf();
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getType(Uri uri) {
        return this.f32715vf.getType(uri);
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return this.f32715vf.query(uri, strArr, str, strArr2, str2);
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Uri insert(Uri uri, ContentValues contentValues) {
        return this.f32715vf.insert(uri, contentValues);
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int delete(Uri uri, String str, String[] strArr) {
        return this.f32715vf.delete(uri, str, strArr);
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return this.f32715vf.update(uri, contentValues, str, strArr);
    }
}
