package com.smartdigimkt.p1419v;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.smartdigimkt.p1308d0.C17629b;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1343i3.AbstractC18074c;

/* JADX INFO: renamed from: com.smartdigimkt.v.c0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C19052c0 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra;
        String stringExtra2;
        String action = intent.getAction();
        if (action != null) {
            stringExtra = intent.getStringExtra("receiver_extra_offer_id");
            stringExtra2 = intent.getStringExtra("receiver_extra_click_id");
            switch (action) {
                case "at_offer_action_1":
                    AbstractC18074c abstractC18074c = (AbstractC18074c) C19054d0.m77966a(context.getApplicationContext()).f70256b.get(stringExtra);
                    if (abstractC18074c != null) {
                        C17639l c17639l = new C17639l();
                        C17629b c17629b = new C17629b();
                        c17639l.f65420i = c17629b;
                        c17629b.f65380a = stringExtra2;
                        AbstractC19070p.m77974a(18, abstractC18074c, c17639l);
                        break;
                    }
                    break;
                case "at_offer_action_2":
                    AbstractC18074c abstractC18074c2 = (AbstractC18074c) C19054d0.m77966a(context.getApplicationContext()).f70256b.get(stringExtra);
                    if (abstractC18074c2 != null) {
                        C17639l c17639l2 = new C17639l();
                        C17629b c17629b2 = new C17629b();
                        c17639l2.f65420i = c17629b2;
                        c17629b2.f65380a = stringExtra2;
                        AbstractC19070p.m77974a(19, abstractC18074c2, c17639l2);
                        break;
                    }
                    break;
                case "at_offer_action_3":
                    AbstractC18074c abstractC18074c3 = (AbstractC18074c) C19054d0.m77966a(context.getApplicationContext()).f70256b.get(stringExtra);
                    if (abstractC18074c3 != null) {
                        C17639l c17639l3 = new C17639l();
                        C17629b c17629b3 = new C17629b();
                        c17639l3.f65420i = c17629b3;
                        c17629b3.f65380a = stringExtra2;
                        AbstractC19070p.m77974a(20, abstractC18074c3, c17639l3);
                        break;
                    }
                    break;
                case "at_offer_action_4":
                    C19054d0 c19054d0M77966a = C19054d0.m77966a(context.getApplicationContext());
                    AbstractC18074c abstractC18074c4 = (AbstractC18074c) c19054d0M77966a.f70256b.remove(stringExtra);
                    if (abstractC18074c4 != null) {
                        C17639l c17639l4 = new C17639l();
                        C17629b c17629b4 = new C17629b();
                        c17639l4.f65420i = c17629b4;
                        c17629b4.f65380a = stringExtra2;
                        AbstractC19070p.m77974a(21, abstractC18074c4, c17639l4);
                        C19054d0.m77967a(abstractC18074c4, c17639l4);
                    }
                    if (c19054d0M77966a.f70256b.size() == 0) {
                        c19054d0M77966a.m77969b();
                        break;
                    }
                    break;
                case "at_offer_action_5":
                    C19054d0 c19054d0M77966a2 = C19054d0.m77966a(context.getApplicationContext());
                    AbstractC18074c abstractC18074c5 = (AbstractC18074c) c19054d0M77966a2.f70256b.remove(stringExtra);
                    c19054d0M77966a2.f70256b.size();
                    if (abstractC18074c5 != null) {
                        C19054d0.m77967a(abstractC18074c5, new C17639l());
                    }
                    if (c19054d0M77966a2.f70256b.size() == 0) {
                        c19054d0M77966a2.m77969b();
                        break;
                    }
                    break;
            }
        }
    }
}
