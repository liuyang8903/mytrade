package defpackage;

import java.util.List;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class gx3 extends sc3 {
    private final Callable o;

    public gx3(String str, Callable callable) {
        super("internal.appMetadata");
        this.o = callable;
    }

    @Override // defpackage.sc3
    public final nd3 a(rl3 rl3Var, List list) {
        try {
            return mo3.b(this.o.call());
        } catch (Exception unused) {
            return nd3.e;
        }
    }
}
