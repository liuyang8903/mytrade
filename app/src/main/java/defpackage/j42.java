package defpackage;

import defpackage.hw2;
import java.io.File;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class j42 implements hw2.c {
    private final String a;
    private final File b;
    private final Callable c;
    private final hw2.c d;

    public j42(String str, File file, Callable callable, hw2.c cVar) {
        k61.e(cVar, "delegate");
        this.a = str;
        this.b = file;
        this.c = callable;
        this.d = cVar;
    }

    @Override // hw2.c
    public hw2 a(hw2.b bVar) {
        k61.e(bVar, "configuration");
        return new i42(bVar.a, this.a, this.b, this.c, bVar.c.a, this.d.a(bVar));
    }
}
