package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import defpackage.nz1;
import net.metaquotes.channels.ChatDialog;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class oz1 {
    private final Context a;
    private final e2 b;

    public oz1(Context context, e2 e2Var) {
        k61.e(context, "context");
        k61.e(e2Var, "mql5Chat");
        this.a = context;
        this.b = e2Var;
    }

    private final nz1 b(Intent intent) {
        boolean a = k61.a("android.intent.action.SEND", intent.getAction());
        if (this.b.K0() == 1) {
            long longExtra = intent.getLongExtra("MainActivityPushBy", 0L);
            return a ? e(intent) : (longExtra == 0 || longExtra == this.b.D()) ? new nz1.a(new Bundle()) : d(longExtra);
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("registration", false);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("NAV_LOGIN_SCREEN", bundle);
        return new nz1.a(bundle2);
    }

    private final nz1 c(Intent intent) {
        String stringExtra = intent.getStringExtra("PUSH_GROUP");
        Bundle bundle = new Bundle();
        bundle.putString("PUSH_GROUP", stringExtra);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("NAV_PUSH_MESSAGES", bundle);
        return new nz1.a(bundle2);
    }

    private final nz1 d(long j) {
        ChatDialog J = this.b.J(j);
        if (J == null) {
            return nz1.b.a;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("chat_id", J.id);
        bundle.putString("chat_send", null);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("NAV_CHAT_MESSAGES", bundle);
        return new nz1.a(bundle2);
    }

    private final nz1 e(Intent intent) {
        String stringExtra = intent.getStringExtra("android.intent.extra.TEXT");
        Uri uri = (Uri) intent.getParcelableExtra("android.intent.extra.STREAM");
        Bundle bundle = new Bundle();
        bundle.putString("share_text", stringExtra);
        bundle.putParcelable("share_file_uri", uri);
        Bundle bundle2 = new Bundle();
        bundle2.putBundle("NAV_ACTION_SEND", bundle);
        return new nz1.a(bundle2);
    }

    public final nz1 a(Intent intent) {
        if (intent == null) {
            return nz1.b.a;
        }
        String stringExtra = k61.a("android.intent.action.SEND", intent.getAction()) ? "Chat" : intent.getStringExtra("PUSH_CATEGORY");
        if (stringExtra != null) {
            return i82.b(stringExtra) ? b(intent) : c(intent);
        }
        if (x82.g(this.a) >= 4) {
            x82.c(this.a);
        }
        return nz1.b.a;
    }
}
