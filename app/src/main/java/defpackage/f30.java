package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class f30 {
    private static final AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(f30.class, "_handled");
    private volatile int _handled;
    public final Throwable a;

    public f30(Throwable th, boolean z) {
        this.a = th;
        this._handled = z ? 1 : 0;
    }

    public final boolean a() {
        return b.get(this) != 0;
    }

    public final boolean b() {
        return b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return ma0.a(this) + '[' + this.a + ']';
    }

    public /* synthetic */ f30(Throwable th, boolean z, int i, sa0 sa0Var) {
        this(th, (i & 2) != 0 ? false : z);
    }
}
