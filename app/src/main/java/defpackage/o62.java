package defpackage;

import defpackage.ik2;
import java.io.File;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class o62 implements ik2.c {
    private final String a;
    private final File b;
    private final Callable c;
    private final ik2.c d;

    public o62(String str, File file, Callable callable, ik2.c cVar) {
        v11.e(cVar, "mDelegate");
        this.a = str;
        this.b = file;
        this.c = callable;
        this.d = cVar;
    }

    @Override // ik2.c
    public ik2 a(ik2.b bVar) {
        v11.e(bVar, "configuration");
        return new n62(bVar.a, this.a, this.b, this.c, bVar.c.a, this.d.a(bVar));
    }
}
