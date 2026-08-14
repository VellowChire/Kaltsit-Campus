package com.kwad.components.core.innerEc.live.comment;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.live.base.QLiveMessage;
import com.kwad.components.core.innerEc.live.p999i.C13719f;
import com.kwad.components.core.innerEc.live.widget.C13748m;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.p1084c.p1085a.C14445a;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.comment.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13681a {
    /* JADX INFO: renamed from: a */
    public static CharSequence m63696a(Context context, QLiveMessage qLiveMessage) {
        C13748m c13748m = new C13748m(context, new SpannableStringBuilder());
        if (!TextUtils.isEmpty(qLiveMessage.user.userName)) {
            C13748m.a aVarM63766a = C13719f.m63766a(qLiveMessage.user.userName + "：", context);
            aVarM63766a.m63892bk(C14385R.color.ksad_color_FFDA73);
            c13748m.m63881a(aVarM63766a);
        }
        C13748m.a aVarM63766a2 = C13719f.m63766a(qLiveMessage.content, context);
        aVarM63766a2.m63892bk(TextUtils.isEmpty(qLiveMessage.user.userName) ? C14385R.color.ksad_color_FFDA73 : C14385R.color.ksad_color_FEFEFE);
        c13748m.m63881a(aVarM63766a2);
        return C13637f.m63451a(C14962b.m68046LW().getApplication(), c13748m.m63882ti(), C14445a.m66635a(context, 10.0f));
    }
}
