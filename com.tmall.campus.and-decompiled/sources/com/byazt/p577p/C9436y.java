package com.byazt.p577p;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.PrintStream;

/* JADX INFO: renamed from: com.byazt.p.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 751, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9436y extends Exception {

    /* JADX INFO: renamed from: a */
    public int f42099a;

    /* JADX INFO: renamed from: t */
    public int f42100t;

    /* JADX INFO: renamed from: vf */
    public Throwable f42101vf;

    public C9436y(String str, InterfaceC9432mj interfaceC9432mj, Throwable th) {
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder();
        String str4 = "";
        if (str == null) {
            str2 = "";
        } else {
            str2 = str + TextNode.PADDING_TEXT;
        }
        sb.append(str2);
        if (interfaceC9432mj == null) {
            str3 = "";
        } else {
            str3 = "(position:" + interfaceC9432mj.mo45056dt() + ") ";
        }
        sb.append(str3);
        if (th != null) {
            str4 = "caused by: " + th;
        }
        sb.append(str4);
        super(sb.toString());
        this.f42099a = -1;
        this.f42100t = -1;
        if (interfaceC9432mj != null) {
            this.f42099a = interfaceC9432mj.mo45057t();
            this.f42100t = interfaceC9432mj.mo45058w();
        }
        this.f42101vf = th;
    }

    @Override // java.lang.Throwable
    public void printStackTrace() {
        if (this.f42101vf == null) {
            super.printStackTrace();
            return;
        }
        PrintStream printStream = System.err;
        synchronized (printStream) {
            printStream.println(super.getMessage() + "; nested exception is:");
            C8826qa.m41139vf(this.f42101vf);
        }
    }
}
