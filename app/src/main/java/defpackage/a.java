package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class a extends CancellationException {
    public final transient wn0 m;

    public a(wn0 wn0Var) {
        super("Flow was aborted, no more elements needed");
        this.m = wn0Var;
    }

    @Override // java.lang.Throwable
    public Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }
}
