package androidx.lifecycle;

import defpackage.ae0;
import defpackage.m61;
import defpackage.v11;
import defpackage.vj2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class m {
    public static final m61 a(i iVar) {
        j jVar;
        v11.e(iVar, "<this>");
        do {
            j jVar2 = (j) iVar.c().b();
            if (jVar2 != null) {
                return jVar2;
            }
            jVar = new j(iVar, vj2.b(null, 1, null).N(ae0.c().j0()));
        } while (!iVar.c().a(null, jVar));
        jVar.f();
        return jVar;
    }
}
