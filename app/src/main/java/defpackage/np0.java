package defpackage;

import android.os.Bundle;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class np0 {
    private final gm1 a;
    private final t92 b;

    public np0(gm1 gm1Var, t92 t92Var) {
        this.a = gm1Var;
        this.b = t92Var;
    }

    public void a(ChatMessage chatMessage) {
        if (chatMessage == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("forward_message_id", chatMessage.id);
        this.a.d(this.b.a() ? c12.z0 : c12.v0, c12.O2, bundle);
    }
}
