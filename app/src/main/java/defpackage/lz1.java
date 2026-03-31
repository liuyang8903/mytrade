package defpackage;

import android.content.Context;
import java.io.File;
import net.metaquotes.channels.DownloadDispatcher;
import net.metaquotes.channels.MessageAttachment;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class lz1 {
    private final b22 a;
    private final ih0 b;
    private final e2 c;
    private final DownloadDispatcher d;

    public lz1(b22 b22Var, e2 e2Var, ih0 ih0Var, DownloadDispatcher downloadDispatcher) {
        this.a = b22Var;
        this.b = ih0Var;
        this.c = e2Var;
        this.d = downloadDispatcher;
    }

    public void a(MessageAttachment messageAttachment, Context context) {
        if (messageAttachment == null || messageAttachment.isError() || messageAttachment.isPending() || !this.a.b(new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, ma2.W2)) {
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
