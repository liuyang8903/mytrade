package net.metaquotes.metatrader4.terminal;

import android.content.Context;
import defpackage.sy1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class TerminalPublisher extends TerminalNative {
    protected TerminalPublisher(Context context) {
        super(context);
    }

    public static boolean a(short s, sy1 sy1Var) {
        return Publisher.hasHandler(s, sy1Var);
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

    public void e(short s, sy1 sy1Var) {
        Publisher.subscribe(s, sy1Var);
    }

    public void f(short s, sy1 sy1Var) {
        Publisher.unsubscribe(s, sy1Var);
    }
}
