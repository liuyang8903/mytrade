package defpackage;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.channels.MessageAttachment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class sp2 {
    private final Context a;
    private final v2 b;
    private final ih0 c;

    public sp2(v2 v2Var, Context context, ih0 ih0Var) {
        this.b = v2Var;
        this.a = context;
        this.c = ih0Var;
    }

    public void a(ChatMessage chatMessage) {
        MessageAttachment messageAttachment;
        File b;
        if (chatMessage == null || chatMessage.getAttachments().size() != 1 || (b = this.c.b((messageAttachment = chatMessage.getAttachments().get(0)))) == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", g93.a(b, this.a));
        if (messageAttachment.isImage()) {
            intent.setType("image/*");
        } else {
            intent.setType(bm1.a(b));
        }
        this.b.e(Intent.createChooser(intent, this.a.getResources().getText(hb2.P1)));
    }
}
