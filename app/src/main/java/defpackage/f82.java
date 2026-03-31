package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import net.metaquotes.metatrader4.terminal.Publisher;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class f82 extends Handler {
    public f82() {
        super(Looper.getMainLooper());
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        if (message != null) {
            Publisher.clearLast(message);
            Publisher.notifyHandlers(message.what, message.arg1, message.arg2, message.obj);
            net.metaquotes.channels.Publisher.clearLast(message);
            net.metaquotes.channels.Publisher.notifyHandlers(message.what, message.arg1, message.arg2, message.obj);
        }
    }
}
