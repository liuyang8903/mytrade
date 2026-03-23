package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import net.metaquotes.metatrader4.terminal.Publisher;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class uy1 extends Handler {
    public uy1() {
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
