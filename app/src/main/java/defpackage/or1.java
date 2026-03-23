package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import defpackage.nr1;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class or1 {
    private final Context a;
    private final d2 b;

    public or1(Context context, d2 d2Var) {
        v11.e(context, "context");
        v11.e(d2Var, "mql5Chat");
        this.a = context;
        this.b = d2Var;
    }

    private final nr1 b(Intent intent) {
        boolean a = v11.a("android.intent.action.SEND", intent.getAction());
        if (this.b.K0() == 1) {
            long longExtra = intent.getLongExtra("MainActivityPushBy", 0L);
            return a ? e(intent) : (longExtra == 0 || longExtra == this.b.D()) ? new nr1.a(new Bundle()) : d(longExtra);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("registration", false);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("NAV_LOGIN_SCREEN", bundle);
        return new nr1.a(bundle2);
    }

    private final nr1 c(Intent intent) {
        String stringExtra = intent.getStringExtra("PUSH_GROUP");
        Bundle bundle = new Bundle();
        bundle.putString("PUSH_GROUP", stringExtra);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("NAV_PUSH_MESSAGES", bundle);
        return new nr1.a(bundle2);
    }

    private final nr1 d(long j) {
        ChatDialog J = this.b.J(j);
        if (J == null) {
            return nr1.b.a;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", J.id);
        bundle.putString("chat_send", null);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("NAV_CHAT_MESSAGES", bundle);
        return new nr1.a(bundle2);
    }

    private final nr1 e(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.STREAM");
        Bundle bundle = new Bundle();
        bundle.putString("share_text", stringExtra);
        bundle.putParcelable("share_file_uri", uri);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("NAV_ACTION_SEND", bundle);
        return new nr1.a(bundle2);
    }

    public final nr1 a(Intent intent) {
        if (intent == null) {
            return nr1.b.a;
        }
        String stringExtra = v11.a("android.intent.action.SEND", intent.getAction()) ? "Chat" : intent.getStringExtra("PUSH_CATEGORY");
        if (stringExtra != null) {
            return xy1.b(stringExtra) ? b(intent) : c(intent);
        }
        if (nz1.g(this.a) >= 4) {
            nz1.c(this.a);
        }
        return nr1.b.a;
    }
}
