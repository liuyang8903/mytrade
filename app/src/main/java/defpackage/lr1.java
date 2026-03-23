package defpackage;

import android.content.Context;
import java.io.File;
import net.metaquotes.channels.DownloadDispatcher;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class lr1 {
    private final tt1 a;
    private final cf0 b;
    private final d2 c;
    private final DownloadDispatcher d;

    public lr1(tt1 tt1Var, d2 d2Var, cf0 cf0Var, DownloadDispatcher downloadDispatcher) {
        this.a = tt1Var;
        this.b = cf0Var;
        this.c = d2Var;
        this.d = downloadDispatcher;
    }

    public void a(MessageAttachment messageAttachment, Context context) {
        if (messageAttachment == null || messageAttachment.isError() || messageAttachment.isPending() || !this.a.b(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, c12.b3)) {
            return;
        }
        if (this.d.i(messageAttachment.getId()) >= 0) {
            this.c.u(messageAttachment.getId());
            return;
        }
        File b = this.b.b(messageAttachment);
        if (b != null) {
            this.c.S(messageAttachment.getId(), messageAttachment.getFileSize(), b);
        }
    }
}
