package defpackage;

import android.os.Bundle;
import net.metaquotes.channels.ChatMessage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class lt0 {
    private final ss1 a;
    private final pk2 b;

    public lt0(ss1 ss1Var, pk2 pk2Var) {
        this.a = ss1Var;
        this.b = pk2Var;
    }

    public void a(ChatMessage chatMessage) {
        if (chatMessage == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putLong("forward_message_id", chatMessage.id);
        this.a.d(this.b.a() ? ma2.w0 : ma2.s0, ma2.J2, bundle);
    }
}
