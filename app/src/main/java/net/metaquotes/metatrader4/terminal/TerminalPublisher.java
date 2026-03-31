package net.metaquotes.metatrader4.terminal;

import android.content.Context;
import defpackage.d82;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class TerminalPublisher extends TerminalNative {
    protected TerminalPublisher(Context context) {
        super(context);
    }

    public static boolean a(short s, d82 d82Var) {
        return Publisher.hasHandler(s, d82Var);
    }

    public static void pumpMessage(int i, int i2, int i3, Object obj) {
        Publisher.pumpMessage(i, i2, i3, obj);
    }

    public void b(int i) {
        Publisher.publish(i);
    }

    public void c(int i, int i2, int i3) {
        Publisher.publish(i, i2, i3);
    }

    public void d(int i, int i2, int i3, Object obj) {
        Publisher.publish(i, i2, i3, obj);
    }

    public void e(short s, d82 d82Var) {
        Publisher.subscribe(s, d82Var);
    }

    public void f(short s, d82 d82Var) {
        Publisher.unsubscribe(s, d82Var);
    }
}
