package androidx.lifecycle;

import defpackage.dg0;
import defpackage.k61;
import defpackage.lb1;
import defpackage.uv2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class m {
    public static final lb1 a(i iVar) {
        j jVar;
        k61.e(iVar, "<this>");
        do {
            j jVar2 = (j) iVar.c().b();
            if (jVar2 != null) {
                return jVar2;
            }
            jVar = new j(iVar, uv2.b(null, 1, null).U(dg0.c().s0()));
        } while (!iVar.c().a(null, jVar));
        jVar.d();
        return jVar;
    }
}
